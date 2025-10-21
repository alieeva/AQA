package HomeWork_6.Farm;

    public class Cow extends FarmAnimal {
        String animal;
        public  Cow(){
            super("ест траву", "нуждается в выпасе", "дает молоко");
        }
        @Override
        public void print() {
            System.out.print("Корова ");
            super.print();
        }

}
