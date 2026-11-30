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

    /**
     *  Function to generate Huffman codes
     *
     *  @param root: The root node of the Huffman tree
     *  @param codeLength: For recursion. Set to 0.
     *  @param codeMap: Reference to a Map with codeword lengths as keys
     *  and lists of all characters with that length as values.
      */
    fun codeGen(root : Node?, codeLength : Int, codeMap : MutableMap<Int, ArrayList<Char>>) {
        if (root == null) return
        if (root.left == null && root.right == null) {
            if (!(codeMap.containsKey(codeLength))) {
                codeMap[codeLength] = ArrayList()
            }
            codeMap[codeLength]!!.add(root.data)
            return
        }
        codeGen(root.left, codeLength + 1, codeMap)
        codeGen(root.right,codeLength + 1, codeMap)
    }

    // Main function implementing Huffman coding
    fun generateCHCCodebook(freqTable : MutableList<Pair<Char?, Int?>?>) : MutableMap<Char, String> {

        val charArr = freqTable.map{it!!.first!!} as ArrayList<Char>
        val freqArr = freqTable.map{it!!.second!!} as ArrayList<Int>

        // Priority queue to store heap tree
        val q : PriorityQueue<Node> = PriorityQueue<Node>();
        for (i in charArr.indices) {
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

        val codeMap : MutableMap<Int, ArrayList<Char>> = HashMap();
        codeGen(root, 0, codeMap);

        // Generate Canonical Huffman codes
        val canonicalMap : MutableMap<Char, String> = TreeMap();

        var cCode = 0
        var previousLength = 0

        for (length in TreeSet(codeMap.keys)) {
            val chars : List<Char>? = codeMap.get(length)?.sorted()
            cCode = cCode shl (length - previousLength)
            if (chars != null) {
                for (ch in chars) {
                    /* "%s" is used to sub in integer.tobinarystring - the number inbetween is an optional
                     component of the placeholder of the placeholder in stringFormat, which specifies
                     the minimum length of the string. If it is shorter, it appends empty spaces to the left.
                     The space is then replaced with 0s to pad it to the correct length.
                    */
                    canonicalMap[ch] = String.format("%" + length + "s", Integer.toBinaryString(cCode++))
                        .replace(' ', '0');
                }
            }
            previousLength = length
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
                throw IllegalArgumentException(i + " has characters other than 1 and 0")
            }
        }

        // creates a bytearray and manually sets each bit
        val bytes = ByteArray((string.length + 7) / 8)
        for (i in string.indices) {
            if (string[i] == '1') {
                val byteIndex = i / 8
                bytes[byteIndex] = (bytes[byteIndex].toInt() or (1 shl (7 - i % 8))).toByte()
            }
        }
        // use urlsafe so no sectionSeparator is used
        // default is "/" and "+" as last two characters of the base64 alphabet
        return Base64.UrlSafe.encode(bytes)
    }

    /**
     * Uses a huffman codebook to convert text into Huffman code of 1s and 0s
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
            ans += key + canonMap[key]!!.length.toString() + schema.fieldSeparator
        }
        return ans
    }

    override fun compressQR(
        result: CollectionResult
    ): String {
        val test_string : String = normalCompressor.compressQR(result)
        val generic_section : String= test_string.split(schema.sectionSeparator)[0]
        val specific_section : String = test_string.split(schema.sectionSeparator)[1]

        val freqTable : MutableList<Pair<Char?, Int?>?> =
            convertToFrequency(specific_section)
        val canonHC : MutableMap<Char, String> =
            generateCHCCodebook(freqTable)
        val huffmanString : String = encodeStringHuffman(canonHC, specific_section)

        return generic_section + schema.sectionSeparator +
        convertCodebookintoString(canonHC, schema) + schema.sectionSeparator +
                huffmanString.length + schema.sectionSeparator +
                convertIntoBase64(huffmanString)
    }
}
