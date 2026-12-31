class ContinueStatement{
    public static void main(String[] args) {
        for(int i=1; i<=5;i++){
            switch(i){
                case 1:
                case 2:
                    System.out.println(i);
                    break;
                case 3:
                    continue;
                case 4:
                    System.out.println(i);
                    break;
                default:
                    System.out.println("Invalid");
            }
        }
    }
}