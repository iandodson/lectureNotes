// #Sireum #Logika

import org.sireum._

//"Unit" is like a void return type
def makeFirstZero(seq: ZS): Unit = {
<<<<<<< HEAD
=======
  Contract(
    Requires(seq.size > 0),
    Modifies(seq),
    Ensures(
      //describe how seq changes
      seq(0) == 0,
      //"In" is the sequence at the beginning of the function call
      //just "seq" is the sequence at the end of the function call
      All(1 until seq.size) (k => seq(k) == In(seq)(k) )
    )
  )

>>>>>>> 69ca482f29ab793b56b43c114dd6503a266b760e
  //how would we write the function contract?
    //what do we want to require of seq?
    //how can we describe how seq will change?

  //what should the code do?
<<<<<<< HEAD
=======
  seq(0) = 0
>>>>>>> 69ca482f29ab793b56b43c114dd6503a266b760e
}

///// Test code ///////////

var nums: ZS = ZS(1,2,3)
makeFirstZero(nums)

<<<<<<< HEAD
//---> what should we assert?
=======
//---> what should we assert?
assert(nums == ZS(0,2,3))
>>>>>>> 69ca482f29ab793b56b43c114dd6503a266b760e
