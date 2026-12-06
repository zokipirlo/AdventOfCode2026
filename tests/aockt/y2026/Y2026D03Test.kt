package aockt.y2026

import io.github.jadarma.aockt.AdventDay
import io.github.jadarma.aockt.AdventSpec
import io.github.jadarma.aockt.ExecMode

@AdventDay(2026, 3, "Foggy Forest")
class Y2026D03Test : AdventSpec<Y2026D03>({

    partOne {
        """
            #...#
            .....
            .....
            .....
            #...#
        """.trimIndent() shouldOutput 1
        """
            .#..#
            .....
            .....
            .#..#
            .....
        """.trimIndent() shouldOutput 1
        """
            .....
            .....
            .##..
            .##..
            .....
        """.trimIndent() shouldOutput 1
        """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
        """.trimIndent() shouldOutput 1
        """
            #..#
            .##.
            .##.
            #..#
        """.trimIndent() shouldOutput 2
        """
            #...#
            .....
            ..#.#
            .....
            #.#.#
        """.trimIndent() shouldOutput 2
        """
            #...#..
            .......
            ..#...#
            .......
            #...#..
            .......
            ..#...#
        """.trimIndent() shouldOutput 2
        """
            .##..
            .##.#
            .....
            #.##.
            ..##.
        """.trimIndent() shouldOutput 2
        """
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
        """.trimIndent() shouldOutput 5
        """
            #####
            #####
            #####
            #####
            #####
        """.trimIndent() shouldOutput 30
    }

    partTwo {
        """
            #...#
            .....
            .....
            .....
            #...#
        """.trimIndent() shouldOutput 1
        """
            .#...
            ....#
            .....
            #....
            ...#.
        """.trimIndent() shouldOutput 1
        """
            ..#..
            .....
            #...#
            .....
            ..#..
        """.trimIndent() shouldOutput 1
        """
            ....#..
            .......
            #......
            .......
            ......#
            .......
            ..#....
        """.trimIndent() shouldOutput 1
        """
            #..#..#
            .......
            .......
            #..#..#
            .......
            .......
            #..#..#
        """.trimIndent() shouldOutput 6
        """
            ..#....
            ....#..
            .#....#
            ...#...
            #....#.
            ..#....
            ....#..
        """.trimIndent() shouldOutput 6
        """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
        """.trimIndent() shouldOutput 5
        """
            #######
            #######
            #######
            #######
            #######
            #######
            #######
        """.trimIndent() shouldOutput 196
    }

})
