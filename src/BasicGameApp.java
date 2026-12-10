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
		randomNumber1 = (int)(Math.random() * 1000) +1;
		randomNumber2 = (int)(Math.random() * 700) +1;
		randomNumber3 = (int)(Math.random() * 1000) +1;
		randomNumber4 = (int)(Math.random() * 700) +1;
		randomNumber5 = (int)(Math.random() * 1000) +1;
		randomNumber6 = (int)(Math.random() * 700) +1;
		System.out.println(randomNumber1);
		System.out.println("2: "+ randomNumber2);
		monsterPic = Toolkit.getDefaultToolkit().getImage("monster.png"); //load the picture
		fishPic = Toolkit.getDefaultToolkit().getImage("fish.png");
		squidPic = Toolkit.getDefaultToolkit().getImage("squid.png");
		background1 = Toolkit.getDefaultToolkit().getImage("background1.jpg");
		background2 = Toolkit.getDefaultToolkit().getImage("background2.jpg");
		monster1 = new Monster(randomNumber1,randomNumber2);
		squid1 = new Squid(randomNumber3,randomNumber4);
		fish1 = new Fish(randomNumber5,randomNumber6);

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


	public void moveThings()
	{
      //calls the move( ) code in the objects
		monster1.move();
		squid1.move();
		fish1.move();

	}
	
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

      //draw the image of the astronaut
		g.drawImage(background1, 0, 0, WIDTH, HEIGHT, null);
		g.drawImage(monsterPic, monster1.xpos, monster1.ypos, monster1.width, monster1.height, null);
		g.drawImage(fishPic, fish1.xpos, fish1.ypos, fish1.width, fish1.height, null);
		g.drawImage(squidPic, squid1.xpos, squid1.ypos, squid1.width, squid1.height, null);
		g.dispose();

		bufferStrategy.show();
	}
}