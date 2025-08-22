import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        int continueOuterLoop;
        do {
            int choice = animalChoiceMenu(keyboard);

            Animal selectedAnimal = null;
            switch (choice) {
                case 1:
                    selectedAnimal = new Tiger();
                    break;
                case 2:
                    selectedAnimal = new Dolphin();
                    break;
                case 3:
                    selectedAnimal = new Penguin();
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            if (selectedAnimal != null) {
                System.out.println("The animal which is chosen is : " + selectedAnimal.getNameOfAnimal());
                handleAnimalDetailsMenu(keyboard, selectedAnimal);
            }

            System.out.println("Do you want to choose another animal? (Enter 1 for yes/ 2 for no):");
            continueOuterLoop = keyboard.nextInt();
        } while (continueOuterLoop == 1);

        keyboard.close();
    }

    private static void handleAnimalDetailsMenu(Scanner keyboard, Animal animal) {
        int continueInnerLoop;
        do {
            int menuChoice = animalDetailsManipulationMenu(keyboard, animal);

            switch (menuChoice) {
                case 1: // Set properties
                    System.out.print("Enter name: ");
                    animal.setNameOfAnimal(keyboard.next());

                    System.out.print("Enter age: ");
                    animal.setAge(keyboard.nextInt());

                    System.out.print("Enter weight: ");
                    animal.setWeight(keyboard.nextInt());

                    System.out.print("Enter height: ");
                    animal.setHeight(keyboard.nextInt());

                    // Extra fields for specific animals
                    if (animal instanceof Tiger) {
                        Tiger tiger = (Tiger) animal;
                        System.out.print("Enter number of stripes: ");
                        tiger.setNumberOfStripes(keyboard.nextInt());
                        System.out.print("Enter speed: ");
                        tiger.setSpeed(keyboard.nextInt());
                        System.out.print("Enter roar sound level: ");
                        tiger.setSoundLevelOfRoar(keyboard.nextInt());
                    } else if (animal instanceof Dolphin) {
                        Dolphin dolphin = (Dolphin) animal;
                        System.out.print("Enter dolphin color: ");
                        dolphin.setColorOfDolphin(keyboard.nextInt());
                        System.out.print("Enter dolphin swim speed (km/h): ");
                        dolphin.setSpeed(keyboard.nextInt());;
                    } else if (animal instanceof Penguin) {
                        Penguin penguin = (Penguin) animal;
                        System.out.print("Enter penguin walk speed (km/h): ");
                        penguin.setWalkSpeed(keyboard.nextInt());
                        System.out.print("Enter penguin swim speed (km/h): ");
                        penguin.setSwimSpeed(keyboard.nextInt());
                        System.out.print("Is the penguin swimming? (true/false): ");
                        penguin.setSwimming(keyboard.nextBoolean());
                    }
                    break;

                case 2: // Display properties
                    System.out.println("Name: " + animal.getNameOfAnimal());
                    System.out.println("Age: " + animal.getAge());
                    System.out.println("Weight: " + animal.getWeight());
                    System.out.println("Height: " + animal.getHeight());

                    if (animal instanceof Tiger tiger) {
                        System.out.println("Number of stripes: " + tiger.getNumberOfStripes());
                        System.out.println("Speed: " + tiger.getSpeed());
                        System.out.println("Roar sound level: " + tiger.getSoundLevelOfRoar());
                    } else if (animal instanceof Dolphin dolphin) {
                        System.out.println("Dolphin color: " + dolphin.getColorOfDolphin());
                        System.out.println("Dolphin swim speed: " + dolphin.getSpeed() + " km/h");
                    } else if (animal instanceof Penguin penguin) {
                        System.out.println("Is swimming: " + penguin.isSwimming());
                        System.out.println("Walk speed: " + penguin.getWalkSpeed() + " km/h");
                        System.out.println("Swim speed: " + penguin.getSwimSpeed() + " km/h");
                    }
                    break;

                case 3: // Display movement
                    if (animal instanceof Tiger) {
                        ((Tiger) animal).walking();
                    } else if (animal instanceof Dolphin) {
                        ((Dolphin) animal).swimming();
                    } else if (animal instanceof Penguin) {
                        Penguin penguin = (Penguin) animal;
                        if (penguin.isSwimming()) {
                            penguin.swimming();
                        } else {
                            penguin.walking();
                        }
                    } else {
                        System.out.println("Movement not supported for this animal.");
                    }
                    break;

                case 4: // Display eating
                    animal.eatingFood();
                    animal.eatingCompleted();
                    break;

                default:
                    System.out.println("Not supported");
            }

            System.out.println("Continue with this animal ? (Enter 1 for yes/ 2 for no):");
            continueInnerLoop = keyboard.nextInt();
        } while (continueInnerLoop == 1);
    }

    private static int animalChoiceMenu(Scanner keyboard) {
        int choiceGivenByUser;

        System.out.println("******* ZOO ANIMAL choice menu ******");
        System.out.println("1. Tiger");
        System.out.println("2. Dolphin");
        System.out.println("3. Penguin");

        System.out.println("Enter choice of animal:");
        choiceGivenByUser = keyboard.nextInt();
        return choiceGivenByUser;
    }

    private static int animalDetailsManipulationMenu(Scanner keyboard, Animal animal) {
        int choiceGivenByUser;

        System.out.println("******* ANIMAL details menu for: " + animal.getNameOfAnimal() + " ******");
        System.out.println("1. Set properties");
        System.out.println("2. Display properties");
        System.out.println("3. Display movement");
        System.out.println("4. Display eating");

        System.out.println("Enter choice (1-4):");
        choiceGivenByUser = keyboard.nextInt();
        return choiceGivenByUser;
    }
}
