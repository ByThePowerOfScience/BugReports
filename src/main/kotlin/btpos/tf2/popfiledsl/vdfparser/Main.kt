package btpos.tf2.popfiledsl.vdfparser

fun main() {
	val testfile = ClassLoader.getSystemClassLoader().getResourceAsStream("attributes.txt")!!.readAllBytes().toString(Charsets.UTF_8)
	
	VdfParser.parse(testfile, throwOnError=true).let { println(it) }//.take(12).forEach(::println)
}