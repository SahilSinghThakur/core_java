class N{
    String String;

    int Float;

    void info(){
        String = "hello";
        Float = 12;

        System.out.println(String);
        System.out.println(Float);
    }

    public static void main(String[] args){
        N n = new N();

        n.info();
    }
}