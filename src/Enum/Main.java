package Enum;

public class Main{
        public static void main(String[] args) {

            //1.Usage of Values and Ordinal
            for(EnumSample sample: EnumSample.values()){
                System.out.println(sample.ordinal());
            }

            //2.Usage of ValueOf() and name()

            EnumSample enumSample  = EnumSample.valueOf("FRIDAY");
            System.out.println(enumSample.name());
}
}
