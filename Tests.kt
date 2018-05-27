object Tests {
    @JvmStatic
    fun main(args: Array<String>) {
        val rng = kotlin.random.Random(20)
        repeat(100) {
            val a = IntArray(20) { rng.nextInt(9) }
            val sorted = a.sortedArray()
            for (k in 1..a.size) check(kthSmallest(a,k,rng) == sorted[k-1])
        }
        println("Tests passed")
    }
}
