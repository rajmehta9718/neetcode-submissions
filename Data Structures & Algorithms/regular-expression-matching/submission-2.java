class Solution {
    public boolean isMatch(String s, String p) {
        
        Boolean[][] memo = new Boolean[s.length()][p.length()];
        return solve(0, 0, s, p, memo);
    }

    private boolean solve(int sidx, int pidx, String s, String p, Boolean[][] memo){
        if(pidx == p.length() && sidx!=s.length()){
            return false;
        }

        if (sidx == s.length()) {
    for (int i = pidx; i < p.length(); i += 2) {                // jump one "x*" unit at a time
        if (i + 1 >= p.length() || p.charAt(i + 1) != '*') {    // no star after this letter
            return false;                                       // so it needs a character, but s is empty
        }
    }
    return true;                                                // everything left was "x*" pairs
}

        if(memo[sidx][pidx]!=null){
            return memo[sidx][pidx];
        }

        boolean match = s.charAt(sidx) == p.charAt(pidx) || p.charAt(pidx) == '.';

// is the NEXT pattern character a star? If so, treat "x*" as one unit
        if (pidx + 1 < p.length() && p.charAt(pidx + 1) == '*') {
            boolean zero = solve(sidx, pidx+2, s, p, memo);           // skip the whole "x*" unit: how far does pidx move?
            boolean many = match && solve(sidx+1, pidx, s, p, memo);  // use one character of s, stay on "x*": what moves?
            return memo[sidx][pidx] = zero || many;
        }

// no star: must match exactly one character, then both move by 1
        return memo[sidx][pidx] = match && solve(sidx + 1, pidx + 1, s, p, memo);
    
    }
}
