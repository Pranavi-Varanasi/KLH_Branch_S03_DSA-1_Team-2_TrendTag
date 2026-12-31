# KLH_Branch_S03_DSA-1_Team-2_TrendTag# TrendTag

A Data Structures and Algorithms (DSA-1) team project that finds trending hashtags in a collection of posts.

## Problem statement

Social media platforms handle millions of posts every hour. Analysts need to know which hashtags are trending, how much engagement a conversation generates and when activity peaks. TrendTag is a Java system that answers these questions using core data structures and algorithms.

## Features and techniques

| Feature | Brute force | Efficient version |
|---|---|---|
| Most used hashtag | Compare every pair, O(n^2) | Hashing, O(n) average |
| Reply thread engagement | Explicit stack, O(n) | Post-order recursion, O(n) |
| Posts per hour in a range | Add each hour, O(h) per query | Prefix sums, O(1) per query after O(n + h) setup |
| Spelling variants | Compare with every group, up to O(n^2) | Hash of sorted letters, O(n) for short tags |
| Posts in a time window | Scan all posts, O(n) | Two binary searches, O(log n) |
| Top k tags | Repeated selection, O(u * k) after counting | Bucket sort, O(n) plus ordering of ties |

*n = posts or tags, h = hours, u = unique tags.*

## Testing

`TrendTagTests` checks each efficient version against its brute-force reference on random inputs and edge cases. `GrowthDemo` counts operations as the input doubles. All data comes from a linear congruential generator, so results are reproducible.

## How to run

Needs a JDK.

```bash
git clone https://github.com/Pranavi-Varanasi/KLH_Branch_S03_DSA-1_Team-2_TrendTag.git
cd KLH_Branch_S03_DSA-1_Team-2_TrendTag
javac -d out src/*.java
java -cp out TrendTagApp
java -cp out TrendTagTests
java -cp out GrowthDemo
```


## Team

**Team 2, Section S03, KLH**

| Name | Roll number |
|---|---|
| Varanasi Pranavi | 2620080126 |
| Tanishkha Nalluri | 2620030685 |
