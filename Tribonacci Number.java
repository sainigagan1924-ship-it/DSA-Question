/*
Given a number n, find the n-th Tribonacci number Tn. Tribonacci Numbers are defined as Tn+3 = Tn + Tn+1 + Tn+2 for n >= 0 with base cases  T0 = 0, T1 = 1, T2 = 1.

Examples :

Input: 4
Output: 4
Explanation: T3 = 0 + 1 + 1 = 2, T4 = 1 + 1 + 2 = 4
Input: n = 25
Output: 1389537
Input: n = 10
Output: 149
Constraints:

0 ≤ n ≤ 37
*/

//CODE
class Solution {
  public:
    int nthTribonacci(int n) {
        // code here
       vector<int> dp(n + 1, -1);
        return solve(n,dp);
         }

         int solve(int n, vector<int> &dp) {
             if (n == 0) return 0;
             if (n == 1 || n == 2) return 1;
             
             if (dp[n] == -1) {
                 dp[n] = solve(n - 1, dp) + solve(n - 2, dp) + solve(n - 3, dp);
             }
             return dp[n];
         }
};
