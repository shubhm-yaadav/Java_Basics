class myAnimalList{

    private Animal[] Animals = new Animal[5];
    private int nextIndex = 0;

    public void add(Animal a){
        if (nextIndex < Animals.length) {
            Animals[nextIndex] = a;
            System.out.println("Animal added at " + nextIndex);
            nextIndex++;
            
        }     
    }
}

public class animalTestDrive {
    public static void main(String[] args){
        myAnimalList list = new myAnimalList();
        Dog dog = new Dog();
        Cat cat = new Cat();
        list.add(dog);
        list.add(cat);

        System.out.println(cat.getClass());
        if (dog.equals(cat)){
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }
}
