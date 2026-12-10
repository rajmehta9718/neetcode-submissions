class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
       for(int i = 0; i < gas.length; i++){
        if(can(i,gas,cost)){
            return i;
        }
       }
       return -1; 
    }

    private boolean can(int i, int[] gas, int[] cost){

        int j = i;
        int remainingGas = gas[j];

        if(cost[j]<=remainingGas){
            remainingGas-=cost[j];
            j++;
        }else return false;

        j = j%gas.length;
        remainingGas+=gas[j];
        while(j!=i){

            if(cost[j]<=remainingGas){
            remainingGas-=cost[j];
            j++;
            }else return false;
            

            j = j%gas.length;
            remainingGas+=gas[j];
        }

        return true;
    }
}
