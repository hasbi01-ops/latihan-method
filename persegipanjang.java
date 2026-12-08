public class persegipanjang {
    static int luas  (int panjang , int lebar){
        return panjang * lebar;
       
        
    }
    static int keliling (int panjang , int lebar){
        return 2 * (panjang+lebar);
    }
    public static void main(String[] args) {
        System.out.println("luasnya : "+luas(10,6));
        System.out.println("kelilingnya: "+keliling(10,6));
    
}
    
}
