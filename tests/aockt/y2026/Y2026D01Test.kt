package aockt.y2026

import io.github.jadarma.aockt.AdventDay
import io.github.jadarma.aockt.AdventSpec
import io.github.jadarma.aockt.ExecMode

/**
 * A test for a fictitious puzzle.
 *
 * ```text
 * The input is a string of numbers separated by a comma.
 * Part 1: Return the sum of the odd numbers.
 * Part 2: Return the product of the numbers.
 * ```
 */
@AdventDay(2026, 1, "Dusty Shed")
class Y2026D01Test : AdventSpec<Y2026D01>({

    partOne {
        """
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
        """.trimIndent() shouldOutput 186276
//        "1,2,3" shouldOutput 4
//        listOf("0", "2,4,6,8", "2,2,2,2") shouldAllOutput 0
//        "1,2,5" shouldOutput 6
    }

    partTwo {
        """
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
        """.trimIndent() shouldOutput 193050
    }

})
