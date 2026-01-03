import java.util.Scanner;

class JavaApplication{
	public static void execution(){
		// Student s = new Student();

		// System.out.println(s.getId());
		// System.out.println(s.getName());
		// s.setName("Samnoch");
		// s.setId(12);
		// System.out.println(s.getId());
		// System.out.println(s.getName());


	/*	Scanner sc = new Scanner(System.in);

		System.out.println("====================Enter your choice accordingly====================");
		System.out.println("1. Create");
		System.out.println("2. Insert");
		System.out.println("3. Read");
		System.out.println("4. Update");
		System.out.println("5. Delete");
		System.out.println("6. Exit");
		System.out.println("=====================================================================");
		
		Employee e = null; 
		boolean condition = true;
		do
		{
			System.out.print("Enter your choice : ");
			int choice = sc.nextInt();

			switch(choice)
			{
				case 1: {
					e = new Employee();
					System.out.println("Created a new employee");
				}break;
				case 2:{
					if(e == null){
						System.out.println("Initialize employee ");
						break;
					}
					System.out.print("Enter id : ");
					e.setId(sc.nextInt());
					System.out.print("Enter first name : ");
					e.setFirstName(sc.next());
					System.out.print("Enter last name : ");
					e.setLastName(sc.next());
					System.out.print("Enter role : ");
					e.setRole(sc.next());

					System.out.println("DATA SUCCESSFULLY ENTERED");
				}break;
				case 3:{
					if(e == null){
						System.out.println("Initialize employee ");
						break;
					}
					System.out.print("DATA AS FOLLOWING : ");
					System.out.print("Id : " + e.getId() + "\n");
					System.out.print("First Name : " + e.getFirstName()+ "\n");
					System.out.print("Last Name : " + e.getLastName()+ "\n");
					System.out.print("Role : " + e.getRole()+ "\n");
				}break;
				case 4:{
					if(e == null){
						System.out.println("Initialize employee ");
						break;
					}
					boolean updateCondition = true;
					System.out.println("====================Enter your choice accordingly====================");
					System.out.println("1. Id");
					System.out.println("2. First Name");
					System.out.println("3. Last Name");
					System.out.println("4. Role");
					System.out.println("5. Exit");
					do{
						System.out.print("Enter choice : ");
						int updateChoice = sc.nextInt();
						switch(updateChoice)
						{
							case 1:{
								System.out.print("Enter id : ");
								e.setId(sc.nextInt());
								System.out.println("Id set SUCCESSFULLY");
							}break;
							case 2:{
								System.out.print("Enter first name : ");
								e.setFirstName(sc.next());
								System.out.println("First name set SUCCESSFULLY");
							}break;
							case 3:{
								System.out.print("Enter last name : ");
								e.setLastName(sc.next());
								System.out.println("Last name set SUCCESSFULLY");
							}break;
							case 4:{
								System.out.print("Enter role : ");
								e.setRole(sc.next());
								System.out.println("Role set SUCCESSFULLY");
							}break;
							case 5: {
								System.out.println("EXITING");
								updateCondition = false;
							}break;
						default: System.out.println("ENTER A VALID CHOICE");
						}
					}while(updateCondition);
					
				}break;
				case 5:{
					if(e == null){
						System.out.println("Initialize employee ");
						break;
					}
					e = null;
				}break;
				case 6:{
					System.out.println("EXITING");
					condition = false;
				}break;
				default: {
					System.out.println("ENTER A VALID CHOICE");
				}
			}
		}while(condition);

	}

	*/


		//Engine engine = new Engine( === );
		MediaPlayer mediaPlayer = new MediaPlayer("Boat", "india", 13412.3);
		Car car = new Car("creta", "crimson", "india", 123.53); //engine;

		car.displayCarInfo();
		car.getEngine().displayEngineInfo();

		//dependency injection
		car.setMediaPlayer(mediaPlayer);
		car.getMediPlayer().displayMediaPlayerInfo();
	}
}