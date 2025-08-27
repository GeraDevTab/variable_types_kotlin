fun main(){
    val text  = "hello, I am studying Kotlin now"
    val n = 1

    println(text)
    println(n)

    //this is how we declare a variable with type inference
    // var/val identifier = initialization

    // you can also specify the type of a variable when declaring it
    //val/var identifier: Type = initialization

    // note, the type name alays starts with an uppercase letter

    val text2: String = "Hello, I am studying Kotlin"
    val n2: Int = 1

    /*
    val greeting //error

    greeting = "hello"
    */
    val greeting: String //ok
    greeting = "hello"
    println(greeting)

    //val n: Int = "abc" // trown type mismatch error
}