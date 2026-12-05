(ns aoc2026.day05
  (:require [clojure.string :as str]))

(defn parse-input [input]
  (->> (str/split input #"\s+")
       (map #(str/replace % #"\[|\]" ""))
       (map (fn [button]
              (let [num (parse-long button)]
                (cond
                  (number? num) [:append num]
                  (str/starts-with? button "*") [:mul (parse-long (subs button 1))]
                  (str/starts-with? button "/") [:div (parse-long (subs button 1))]
                  (= button "oct") [:oct]
                  (= button "bksp") [:bksp]
                  :else (->> (str/split button #"->")
                             (mapv parse-long)
                             (into [:replace]))))))))

(defn press [n [button a b]]
  (case button
    :append (if (zero? n) a (+ (* n 10) a))
    :mul (* n a)
    :div (quot n a)
    :oct (parse-long (format "%o" n))
    :bksp (quot n 10)
    :replace (parse-long (str/replace (str n) (str a) (str b)))))

(defn solve-part1 [input]
  (apply +
         (-> #{}
             (into (for [b1 input]
                     (press 0 b1)))
             (into (for [b1 input
                         b2 input]
                     (reduce press 0 [b1 b2])))
             (into (for [b1 input
                         b2 input
                         b3 input]
                     (reduce press 0 [b1 b2 b3]))))))

(defn solve-part2 [input]
  (loop [visited #{0}
         wk '(0)]
    (if (empty? wk)
      (apply + visited)
      (let [n (peek wk)
            next-numbers (->> (map #(press n %) input)
                              (filter #(< % 10000))
                              (remove visited))]
        (recur
         (into visited next-numbers)
         (into (pop wk) next-numbers))))))
