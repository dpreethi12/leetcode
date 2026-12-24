class Solution {
    public int bulbSwitch(int n) {

/*
1. Parity of Toggles. Because every bulb starts OFF, it ends up ON only if it is toggled an odd number of times.
2. Divisor Mapping. Bulb k is toggled during pass d if and only if d is a divisor of k. For example, bulb 6 is toggled on passes 1, 2, 3, and 6 (4 times → OFF).
3. Perfect Squares. Divisors normally come in pairs (d, k/d), giving most numbers an even count of factors. The only numbers with an odd number of divisors are perfect squares, where one factor pairs with itself (d × d = k).
4. Final Count. For N = 100, the bulbs that stay ON are 1, 4, 9, 16, 25, 36, 49, 64, 81, and 100 (10 bulbs total). For any N, the count of perfect squares from 1 to N is \(\lfloor\sqrt{N}\rfloor\)
*/
        if(n == 0) return 0;
        return (int)Math.sqrt(n);
    }
}