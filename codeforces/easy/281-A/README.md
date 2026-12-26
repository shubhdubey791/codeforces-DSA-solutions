# Word Capitalization

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green) ![Rating](https://img.shields.io/badge/Rating-*800-blue) ![Contest](https://img.shields.io/badge/Contest-Codeforces%20Round%201144%20(Div.%202)-orange)

## Problem

A. Word Capitalization
 **time limit per test:** 2 seconds
 **memory limit per test:** 256 megabytes

Capitalization is writing a word with its first letter as a capital letter. Your task is to capitalize the given word.

Note, that during capitalization all the letters except the first one remains unchanged.

Input

A single line contains a non-empty word. This word consists of lowercase and uppercase English letters. The length of the word will not exceed 103.

Output

Output the given word after capitalization.

Examples
input
```
ApPLe

```
output
```
ApPLe

```
input
```
konjac

```
output
```
Konjac

```

## Solution

**Language:** Java  
**Runtime:** 500 ms  
**Memory:** 1900 KB  
**Submitted:** 2026-12-26T18:30:14.051Z  

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.println(Character.toUpperCase(s.charAt(0)) + s.substring(1));
    }
}
```

---

[View on Codeforces](https://codeforces.com/problemset/status?my=on)