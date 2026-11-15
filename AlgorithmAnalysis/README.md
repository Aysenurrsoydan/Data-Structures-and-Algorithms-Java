# CIF 203 - Data Structures & Algorithms (Java)

This repository contains Java implementations and complexity analyses of fundamental data structures and algorithms covered in the Data Structures course.

## 1. Algorithm Analysis (Big-O & Master Theorem)
* **Growth Rate Hierarchy:** $O(1) < O(\log n) < O(\sqrt{n}) < O(n) < O(n \log n) < O(n^2) < O(n^3) < O(2^n) < O(n!)$
* **Asymptotic Notations:**
  * $O(g(n))$: Upper bound ($\le$)
  * $\Omega(g(n))$: Lower bound ($\ge$)
  * $\Theta(g(n))$: Tight bound ($=$)
* **Master Theorem ($T(n) = aT(n/b) + f(n)$):** Compare $f(n)$ with $n^{\log_b a}$; the asymptotically larger term dominates, and in case of a tie, multiply by $\log n$.