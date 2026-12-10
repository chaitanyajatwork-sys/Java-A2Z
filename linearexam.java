class linearexam{
    public static void main(String[] args) {
        int a[]={4,7,9,2};
        int target=9;
        int index=-1;

        for(int i=0;i<a.length;i++){
            if(a[i]==target){
                index=i;
            }
        }

        if(index!=-1){
            System.out.println("Target found");
            System.out.println("index="+index);
        }else{
            System.out.println("Target not found");
        }
    }
}