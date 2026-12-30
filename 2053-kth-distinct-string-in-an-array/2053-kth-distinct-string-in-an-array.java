class Solution {
    public String kthDistinct(String[] arr, int k) {
        
        HashMap<String , Integer> hmap= new HashMap<>();

        for( int i=0 ;i<arr.length ;i++){
            
            hmap.put(arr[i] , hmap.getOrDefault(arr[i] , 0)+1);
        }

        ArrayList<String> ls= new ArrayList<>();
        for(String it : hmap.keySet()){

            if(hmap.get(it)==1){
                ls.add(it);
            }
        }

       
       for(int i=0 ;i< arr.length ;i++){

        if(ls.contains(arr[i])){
            k--;
            if(k==0){
                return arr[i];
            }
        }
       }

       return "";
    }
}