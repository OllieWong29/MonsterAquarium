//Basic Game Application
//Version 2
// Basic Object, Image, Movement
// Astronaut moves to the right.
// Threaded

//K. Chun 8/2018

//*******************************************************************************
//Import Section
//Add Java libraries needed for the game
//import java.awt.Canvas;

//Graphics Libraries
import java.awt.Graphics2D;
import java.awt.image.BufferStrategy;
import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;


//*******************************************************************************
// Class Definition Section

public class BasicGameApp implements Runnable {

   //Variable Definition Section
   //Declare the variables used in the program 
   //You can set their initial values too
   
   //Sets the width and height of the program window
	final int WIDTH = 1000;
	final int HEIGHT = 700;

   //Declare the variables needed for the graphics
	public JFrame frame;
	public Canvas canvas;
   public JPanel panel;
   
	public BufferStrategy bufferStrategy;
	public Image monsterPic;
	public Image squidPic;
	public Image fishPic;
	public Image background1;
	public Image background2;
	public int randomNumber1;
	public int randomNumber2;
	public int randomNumber3;
	public int randomNumber4;
	public int randomNumber5;
	public int randomNumber6;


   //Declare the objects used in the program
   //These are things that are made up of more than one variable type
	private Monster monster1;
	private Squid squid1;
	private Fish fish1;
	private Fish fish2;
	private Fish fish3;
	private Fish fish4;
	private Fish fish5;
	private Fish fish6;
	private Fish fish7;
	private Fish fish8;





   // Main method definition
   // This is the code that runs first and automatically
	public static void main(String[] args) {
		BasicGameApp ex = new BasicGameApp();   //creates a new instance of the game
		new Thread(ex).start();                 //creates a threads & starts up the code in the run( ) method  
	}


   // Constructor Method
   // This has the same name as the class
   // This section is the setup portion of the program
   // Initialize your variables and construct your program objects here.
	public BasicGameApp() {
      
      setUpGraphics();
       
      //variable and objects
      //create (construct) the objects needed for the game and load up
		//i made variables for Math.random integers but also put Math.random integers into the parameters directly
		randomNumber1 = (int)(Math.random() * 1000) +1;
		randomNumber2 = (int)(Math.random() * 700) +1;
		randomNumber3 = (int)(Math.random() * 1000) +1;
		randomNumber4 = (int)(Math.random() * 700) +1;
		randomNumber5 = (int)(Math.random() * 1000) +1;
		randomNumber6 = (int)(Math.random() * 700) +1;
		//sets the image for the monster, fishes, squid, and background
		monsterPic = Toolkit.getDefaultToolkit().getImage("monster.png"); //load the picture
		fishPic = Toolkit.getDefaultToolkit().getImage("fish.png");
		squidPic = Toolkit.getDefaultToolkit().getImage("squid.png");
		background1 = Toolkit.getDefaultToolkit().getImage("background1.jpg");
		background2 = Toolkit.getDefaultToolkit().getImage("background2.jpg");
		monster1 = new Monster(randomNumber1,randomNumber2);
		squid1 = new Squid(randomNumber3,randomNumber4);
		fish1 = new Fish(randomNumber5,randomNumber6);
		fish2 = new Fish((int)(Math.random() * 1000) +1, (int)(Math.random() * 700) +1);
		fish3 = new Fish((int)(Math.random() * 1000) +1, (int)(Math.random() * 700) +1);
		fish4 = new Fish((int)(Math.random() * 1000) +1, (int)(Math.random() * 700) +1);
		fish5 = new Fish((int)(Math.random() * 1000) +1, (int)(Math.random() * 700) +1);
		fish6 = new Fish((int)(Math.random() * 1000) +1, (int)(Math.random() * 700) +1);
		fish7 = new Fish((int)(Math.random() * 1000) +1, (int)(Math.random() * 700) +1);
		fish8 = new Fish((int)(Math.random() * 1000) +1, (int)(Math.random() * 700) +1);
	}// BasicGameApp()

   
//*******************************************************************************
//User Method Section
//
// put your code to do things here.

   // main thread
   // this is the code that plays the game after you set things up
	public void run() {

      //for the moment we will loop things forever.
		while (true) {

         moveThings();  //move all the game objects
         render();  // paint the graphics
         pause(20); // sleep for 10 ms
		}
	}

//this is where all the methods are called
	public void moveThings() {
      //calls the move( ) code in the objects
		inking();
		eating1();
		eating2();
		eating3();
		eating4();
		eating5();
		eating6();
		eating7();
		eating8();
		monster1.move();
		squid1.move();
		fish1.move();
		fish2.move();
		fish3.move();
		fish4.move();
		fish5.move();
		fish6.move();
		fish7.move();
		fish8.move();


	}//end of movethings


	//when the squid intersects with the monster, the squid beats the monster (teleporting him far away)
	//when the squid and fishes win, the background changes
	public void inking(){
		if(squid1.hitbox.intersects(monster1.hitbox) && monster1.isCrashing == false){
			System.out.println("ink");
			System.out.println(monster1.isCrashing);
			monster1.ypos = 10000000;
			background1 = Toolkit.getDefaultToolkit().getImage("background2.jpg");
		}//end of if
	}//end of eating1


	//eating1-eating8 is when the monster intersects with the fish, he "eats" them by teleporting them far awaay
	public void eating1(){
		if(monster1.hitbox.intersects(fish1.hitbox) && fish1.isCrashing == false){
			System.out.println("crash");
			System.out.println(fish1.isCrashing);
			fish1.xpos = 1000000000;
		}//end of if
	}//end of eating1

	public void eating2(){
		if(monster1.hitbox.intersects(fish2.hitbox) && fish2.isCrashing == false){
			System.out.println("crash");
			System.out.println(fish2.isCrashing);
			fish2.xpos = 1000000000;
		}//end of if
	}//end of eating2

	public void eating3(){
		if(monster1.hitbox.intersects(fish3.hitbox) && fish3.isCrashing == false){
			System.out.println("crash");
			System.out.println(fish3.isCrashing);
			fish3.xpos = 1000000000;
		}//end of if
	}//end of eating3

	public void eating4(){
		if(monster1.hitbox.intersects(fish4.hitbox) && fish4.isCrashing == false){
			System.out.println("crash");
			System.out.println(fish4.isCrashing);
			fish4.xpos = 1000000000;
		}//end of if
	}//end of eating4

	public void eating5(){
		if(monster1.hitbox.intersects(fish5.hitbox) && fish5.isCrashing == false){
			System.out.println("crash");
			System.out.println(fish5.isCrashing);
			fish5.xpos = 1000000000;
		}//end of if
	}//end of eating5

	public void eating6(){
		if(monster1.hitbox.intersects(fish6.hitbox) && fish6.isCrashing == false){
			System.out.println("crash");
			System.out.println(fish6.isCrashing);
			fish6.xpos = 1000000000;
		}//end of if
	}//end of eating6

	public void eating7(){
		if(monster1.hitbox.intersects(fish7.hitbox) && fish7.isCrashing == false){
			System.out.println("crash");
			System.out.println(fish7.isCrashing);
			fish7.xpos = 1000000000;
		}//end of if
	}//end of eating7

	public void eating8(){
		if(monster1.hitbox.intersects(fish8.hitbox) && fish8.isCrashing == false){
			System.out.println("crash");
			System.out.println(fish8.isCrashing);
			fish8.xpos = 1000000000;
		}//end of if
	}//end of eating8
	
   //Pauses or sleeps the computer for the amount specified in milliseconds
   public void pause(int time ){
   		//sleep
			try {
				Thread.sleep(time);
			} catch (InterruptedException e) {

			}
   }

   //Graphics setup method
   private void setUpGraphics() {
      frame = new JFrame("Application Template");   //Create the program window or frame.  Names it.
   
      panel = (JPanel) frame.getContentPane();  //sets up a JPanel which is what goes in the frame
      panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));  //sizes the JPanel
      panel.setLayout(null);   //set the layout
   
      // creates a canvas which is a blank rectangular area of the screen onto which the application can draw
      // and trap input events (Mouse and Keyboard events)
      canvas = new Canvas();  
      canvas.setBounds(0, 0, WIDTH, HEIGHT);
      canvas.setIgnoreRepaint(true);
   
      panel.add(canvas);  // adds the canvas to the panel.
   
      // frame operations
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //makes the frame close and exit nicely
      frame.pack();  //adjusts the frame and its contents so the sizes are at their default or larger
      frame.setResizable(false);   //makes it so the frame cannot be resized
      frame.setVisible(true);      //IMPORTANT!!!  if the frame is not set to visible it will not appear on the screen!
      
      // sets up things so the screen displays images nicely.
      canvas.createBufferStrategy(2);
      bufferStrategy = canvas.getBufferStrategy();
      canvas.requestFocus();
      System.out.println("DONE graphic setup");
   
   }


	//paints things on the screen using bufferStrategy
	private void render() {
		Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
		g.clearRect(0, 0, WIDTH, HEIGHT);

      //draw the image of the monster, squid, background, and 8 fish
		g.drawImage(background1, 0, 0, WIDTH, HEIGHT, null);
		g.drawImage(monsterPic, monster1.xpos, monster1.ypos, monster1.width, monster1.height, null);
		g.drawImage(fishPic, fish1.xpos, fish1.ypos, fish1.width, fish1.height, null);
		g.drawImage(fishPic, fish2.xpos, fish2.ypos, fish2.width, fish2.height, null);
		g.drawImage(fishPic, fish3.xpos, fish3.ypos, fish3.width, fish3.height, null);
		g.drawImage(fishPic, fish4.xpos, fish4.ypos, fish4.width, fish4.height, null);
		g.drawImage(fishPic, fish5.xpos, fish5.ypos, fish5.width, fish5.height, null);
		g.drawImage(fishPic, fish6.xpos, fish6.ypos, fish6.width, fish6.height, null);
		g.drawImage(fishPic, fish7.xpos, fish7.ypos, fish7.width, fish7.height, null);
		g.drawImage(fishPic, fish8.xpos, fish8.ypos, fish8.width, fish8.height, null);
		g.drawImage(squidPic, squid1.xpos, squid1.ypos, squid1.width, squid1.height, null);
		g.dispose();

		bufferStrategy.show();
	}
}