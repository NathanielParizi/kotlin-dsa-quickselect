import kotlin.random.Random

fun kthSmallest(a: IntArray, k: Int, random: Random = Random.Default): Int {
    require(k in 1..a.size)
    fun swap(i: Int, j: Int) { val t = a[i]; a[i] = a[j]; a[j] = t }
    var left = 0
    var right = a.size
    while (true) {
        val pivot = a[random.nextInt(left,right)]
        var less = left
        var scan = left
        var greater = right
        while (scan < greater) when {
            a[scan] < pivot -> swap(less++,scan++)
            a[scan] > pivot -> swap(scan,--greater)
            else -> scan++
        }
        when {
            k-1 < less -> right = less
            k-1 >= greater -> left = greater
            else -> return pivot
        }
    }
}

fun main() {
    println(kthSmallest(intArrayOf(7,2,5,2,9,4),2))
}
