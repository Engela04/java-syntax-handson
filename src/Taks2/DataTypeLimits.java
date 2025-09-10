package Taks2;

class DataTypeLimits {
    public static void main(String[] args) {
        //Eksplorasi batas nilai untuk setiap tipe data
        System.out.println("=== BATAS NILAI TIPE DATA ===");
        //Byte

        byte minByte = Byte.MIN_VALUE;
        byte maxByte = Byte.MAX_VALUE;
        System.out.println("Byte-min:" + minByte + ",Max" + maxByte);
        //Short
        short minShort = Short.MIN_VALUE;
        short maxShort = Short.MAX_VALUE;
        System.out.println("Short-Min:" + minShort + ",Max:" + maxShort);
        //int
         int minlnt = Integer.MIN_VALUE;
         int maxlnt = Integer.MAX_VALUE;
         System.out.println("Int-Min:" + minlnt + ",Max:" + maxlnt);
         //Long
        long mingLong = Long.MIN_VALUE;
        long maxLong = Long.MAX_VALUE;
        System.out.println("Long-Min:" + minlnt + ",max:" + maxLong);
        //Float
        float minFloat = Float.MIN_VALUE;
        float maxFloat = Float.MAX_VALUE;
        System.out.println("Float-Min:" + minFloat + ",Max:" + maxFloat);
        //Double
        double minDouble = Double.MIN_VALUE;
        double maxDouble = Double.MAX_VALUE;
        System.out.println("Double-Min:" + minDouble + ",Max:" + maxDouble);

        System.out.println("\n===EKSPERIMEN===");


        //Eksperimen: Coba assign nilai luar batas
        //byte testByte = 200;// Uncomment dan lihat apa yang terjadi
        //Test dengan operasi yang menyebabkan overflow
        byte result = (byte)(maxByte + 1);
        System.out.println("Overflow byte:" + maxByte +" + 1 ="+ result);

        int resultnt = maxlnt + 1;
        System.out.println("Overflow int:" + maxlnt + " + 1 ="+ result);

        long resultlnt = maxlnt + 1;
        System.out.println("Overflow long:"+ maxlnt + " + 1 ="+ result);
    }
}