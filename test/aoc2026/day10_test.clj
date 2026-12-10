(ns aoc2026.day10-test
  (:require [clojure.test :refer [deftest is testing]]
            [aoc2026.day10 :refer [parse-input solve-part1 solve-part2]]
            [clojure.java.io :as io]))

(def example-input "###################
#@#...#@....#@....#
#.#.#.#.###.#.#####
#...#.#.#.#.#.#...#
#.#####.#.#.#.#.#.#
#....S#...#S#...#S#
###################

#########################
#@..#.#@....#@..#.#@....#
#.###.#.#####.#.#.#####.#
#.....#.#...#.#.#.#.#...#
#####.#.#.###.###.#.#.###
#....S#....S#....S#....S#
#########################

#########################
#@..#...#@....#.#@......#
#.#.#.#.#.#####.#.#.#####
#.#...#.#.#.....#.#.....#
#.#######.#.###.#.#####.#
#...#...#.#...#.#.#...#.#
#.#.#.###.###.#.#.###.#.#
#.#....S#.....#S#...#..S#
#########################")

(deftest works
  (testing "with example input"
    (is (= 48384 (solve-part1 (parse-input example-input))))
    (is (= 11424 (solve-part2 (parse-input example-input)))))

  (testing "with real input"
    (let [input (parse-input (slurp (io/resource "day10.txt")))]
      (is (= 34749388800 (solve-part1 input)))
      (is (= 616917600 (solve-part2 input))))))

