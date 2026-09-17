package com.example.scoutingapp.export

import com.example.scoutingapp.data.CollectionResult
import java.math.BigInteger
import java.util.Collections
import java.util.PriorityQueue
import java.util.TreeMap
import java.util.TreeSet
import kotlin.io.encoding.Base64


class HuffmanQRCompressor(val normalCompressor : GenericQRCompressor, val schema : QrSchema) : IQRCompressor{

    // Node class to store data and its frequency
    inner class Node(val data: Char, val freq: Int) : Comparable<Node> {
        var left : Node? = null
        var right : Node? = null

        // Comparator
        override fun compareTo(other: Node): Int {
            return freq - other.freq;
        }
    }

    fun convertToFrequency(string: String): MutableList<Pair<Char?, Int?>?> {
        val hash = HashMap<Char?, Int?>()
        for (i in string.toCharArray()) {
            if (hash.containsKey(i)) {
                hash.put(i, hash.get(i)!! + 1)
            } else { hash.put(i, 1) }
        }
        val list: MutableList<MutableMap.MutableEntry<Char?, Int?>> = ArrayList(hash.entries)
        Collections.sort(
            list,
            object : Comparator<MutableMap.MutableEntry<Char?, Int?>?> {
                override fun compare(
                    o1: MutableMap.MutableEntry<Char?, Int?>?,
                    o2: MutableMap.MutableEntry<Char?, Int?>?
                ): Int {
                    // smallfer freq first
                    if (o1!!.value !== o2!!.value) return o1!!.value!! - o2!!.value!!
                    return Character.compare(o1!!.key!!, o2!!.key!!)
                }
            })
        val ans: MutableList<Pair<Char?, Int?>?> = ArrayList()
        for (i in list) {
            ans.add(Pair(i.key, i.value))
        }
        return ans
    }

    // Function to generate Huffman codes
    fun codeGen(root : Node?, codeLength : StringBuilder, codeMap : MutableMap<Int, List<Char>>) {
        if (root == null) return;
        if (root.left == null && root.right == null) {
            if (!(codeMap.containsKey(codeLength.length))) {
                val arr = ArrayList<Char>()
                arr.add(root.data)
                codeMap[codeLength.length] = arr
            }
            return;
        }
        codeGen(root.left, codeLength.append('0'), codeMap);
        codeLength.deleteCharAt(codeLength.length - 1);
        codeGen(root.right, codeLength.append('1'), codeMap);
        codeLength.deleteCharAt(codeLength.length - 1);
    }

    // Main function implementing Huffman coding
    fun generateCHCCodebook(charArr : ArrayList<Char>, freqArr : ArrayList<Int>) : MutableMap<Char, String> {

        // Priority queue to store heap tree
        val q : PriorityQueue<Node> = PriorityQueue<Node>();
        for (i in 1..charArr.size) {
            q.add(Node(charArr[i], freqArr[i]))
        }
        while (q.size > 1) {
            val left : Node = q.poll();
            val right : Node = q.poll();
            val merged : Node = Node('-', left.freq + right.freq);
            merged.left = left;
            merged.right = right;
            q.add(merged);
        }
        val root : Node  = q.poll();

        val codeMap : MutableMap<Int, List<Char>> = HashMap();
        codeGen(root, StringBuilder(), codeMap);

        // Generate Canonical Huffman codes
        val canonicalMap : MutableMap<Char, String> = TreeMap();

        var cCode = 0;
        for (length in TreeSet(codeMap.keys)) {
            val chars : List<Char>? = codeMap.get(length)
            if (chars != null) {
                for (ch in chars) {
                    canonicalMap[ch] = String.format("%" + length + "s", Integer.toBinaryString(cCode++))
                        .replace(' ', '0');
                }
            }
            cCode *= 2;
        }

//        // Print Canonical Huffman codes
//        for (ch in canonicalMap.keys) {
//            println(ch.toString() + ": " + canonicalMap.get(ch));
//        }
        return canonicalMap
    }

    /**
     * Turns a string (of 0s and 1s) into a BitSet, then turns the BitSet into Base64 string
     */
    fun convertIntoBase64(string: String) : String{
        for (i in string){
            if (i != '0' && i != '1'){
                throw IllegalArgumentException()
            }
        }

        // neat trick - turn into integer of arbitary size, then into bytearray, then into base64string
        // use urlsafe so no sectionSeparator is used
        // default is "/" and "+" as last two characters of the base64 alphabet
        return Base64.UrlSafe.encode(
            ByteArray((string.length + 7) / 8).also {
                BigInteger(string, 2).toByteArray()
            }
        )
    }

    /**
     * Uses a huffman codebook to convert text into Huffman code
     */
    fun encodeStringHuffman(canonMap: MutableMap<Char, String>, string: String) : String{
        var ans = ""
        for (char in string) {
            ans += canonMap[char]
        }
        return ans
    }

    /**
     * Converts the codebook into bit lengths + characters so it can be reconstructed
     */
    fun convertCodebookintoString(canonMap : MutableMap<Char, String>, schema: QrSchema) : String{
        var ans = ""
        for (key in canonMap.keys) {
            ans += key + canonMap[key]!!.length + schema.fieldSeparator
        }
        return ans
    }

    override fun compress(
        result: CollectionResult,
        compressionType: String
    ): String {
        val test_string = normalCompressor.compress(result, compressionType = "H")
        val generic_section = test_string.split(schema.sectionSeparator)[0]
        val specific_section = test_string.split(schema.sectionSeparator)[1]

        val freqTable = convertToFrequency(specific_section)
        val canonHC = generateCHCCodebook(
            freqTable.map{it!!.first!!} as ArrayList<Char>,
            freqTable.map{it!!.second!!} as ArrayList<Int>
        )
        val huffmanString = encodeStringHuffman(specific_section, canonHC)

        return generic_section + schema.sectionSeparator +
        convertCodebookintoString(canonHC, schema) + schema.sectionSeparator +
                huffmanString.length + schema.sectionSeparator +
                convertIntoBase64(huffmanString)
    }
}
