class pattern{
    public static void main(String[] args) {
        int i=6,j=6,k=7;
        for (i=1;i<7;i++){
            for(j=1;j<k;j++){
                System.out.print(j+" ");
            }
            k=k-1;
            System.out.println();
        }
    }
}