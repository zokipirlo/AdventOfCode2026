package aockt.y2026

import io.github.jadarma.aockt.AdventDay
import io.github.jadarma.aockt.AdventSpec

@AdventDay(2026, 5, "Rhythmic Factory")
class Y2026D05Test : AdventSpec<Y2026D05>({

    partOne {
        "[9] [*9] [/2] [1->9] [oct] [bksp]" shouldOutput 4268
    }

    partTwo(enabled = false) {
    }

})
