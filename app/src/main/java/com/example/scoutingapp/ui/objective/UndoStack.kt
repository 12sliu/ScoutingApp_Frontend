class Stack<T>{
    private var array : ArrayList<T>  = ArrayList<T>()

    fun push(x : T){
        array.add(x)
    }

    fun pop() : T {
        if (array.isEmpty()){
            throw ArrayIndexOutOfBoundsException()
        }
        val value : T = array.get(array.size - 1)
        array.removeAt(array.size - 1)
        return value
    }

    fun clear(){
        array = ArrayList<T>();
    }

    fun size() : Int {
        return array.size
    }

    fun isEmpty() : Boolean {
        return array.isEmpty()
    }

    fun peek() : T {
        if (array.isEmpty()){
            throw ArrayIndexOutOfBoundsException()
        }
        return array.get(array.size - 1)
    }
}