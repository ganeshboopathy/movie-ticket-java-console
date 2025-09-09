package critical_task_java;
import java.io.IOException;
import java.util.Scanner;
import java.util.Random;
import java.io.File;
import java.io.FileWriter;
import java.time.LocalTime;
import java.time.LocalDate;

public class movieticket {
    static Scanner sc = new Scanner(System.in);
    public static final String RED = "\u001B[31m";
    public static final String RESET = "\u001B[0m";
    public static final String GREEN = "\u001B[32m";
    static movieticket dragon = new movieticket();
    static movieticket iruttu = new movieticket();
    static movieticket velaiyilla_pattathari = new movieticket();
    static Random ran = new Random();
    static File f = new File("D:\\textfile\\movieTicket.txt");
    static File f1 = new File("D:\\textfile\\movieTicketTotalHistory.txt");

    static String path = "D:\\textfile\\movieTicket.txt";
    static String overAllPath = "D:\\textfile\\movieTicketTotalHistory.txt";
    static int[][] arr = {
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},  
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},  
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},  
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},  
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}   
    };
    
    static String[][] arr1 = {
        {"A1", "A2", "A3", "A4", "A5", "A6", "A7", "A8", "A9", "A10"},  
        {"B1", "B2", "B3", "B4", "B5", "B6", "B7", "B8", "B9", "B10"},  
        {"C1", "C2", "C3", "C4", "C5", "C6", "C7", "C8", "C9", "C10"},  
        {"D1", "D2", "D3", "D4", "D5", "D6", "D7", "D8", "D9", "D10"},  
        {"E1", "E2", "E3", "E4", "E5", "E6", "E7", "E8", "E9", "E10"}   
    };

    static String[] movie_name = {"dragon", "iruttu", "velaiyilla pattathari"};
    static boolean exit = true;

    public static void main(String[] args) {
    	try {
			f.createNewFile();
			f1.createNewFile();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        while (exit) {
            System.out.println("\n📋 Choose the option:");
            System.out.println("1. 🎬 Check available movies");
            System.out.println("2. 🎟️ Check available seats");
            System.out.println("3. 🪑 Book multiple seats in one row");
            System.out.println("4. 🪑 Book one or more seats on different rows");
            System.out.println("5. 📋 Over all Bill History ");
            System.out.println("6. 🚪 Exit");
            System.out.print("👉 Enter your choice: ");
            int option = sc.nextInt();
            sc.nextLine();

            switch(option) {
            case 1:

                System.out.println("\n🎬 Available Movies:");
            	audio(" Available Movies:");

                for (String movie : movie_name) {
                    System.out.println("   📽️ " + movie);
                	audio(movie);

                  
                }
                break;


                case 2:
                    int count = 0;
                    int countBooked = 0;

                    System.out.println("\n🎬 Available Movies:");
                	audio(" Available Movies:");

                    for (String movie : movie_name) {
                        System.out.println("   🎞️ " + movie );
                    }


                    System.out.print("\n🎥 Enter the movie name: ");
                	audio("  Enter the movie name: ");

                    String name = sc.nextLine();

                    movieticket selected = null;
                    if(name.equalsIgnoreCase("dragon")) {
                        selected = dragon;
                    } else if(name.equalsIgnoreCase("iruttu")) {
                        selected = iruttu;
                    } else if(name.equalsIgnoreCase("velaiyilla pattathari")) {
                        selected = velaiyilla_pattathari;
                    } else {

                        System.out.println("❌ Invalid movie name.");
                    	audio(" Invalid movie name.");

                        break;
                    }

                    System.out.println("\n🗺️ Seat Map (🟩 Available, 🟥 Booked):\n");
                	audio(" Seat Map (🟩 Available, 🟥 Booked):");

                    char rowLabel = 'A';
                    for (int i = 0; i < selected.arr.length; i++) {
                        System.out.print("( " + rowLabel + " )  ");
                        for (int j = 0; j < selected.arr[i].length; j++) {
                            if (selected.arr[i][j] == 0) {
                                System.out.print(GREEN + "[" + arr1[i][j] + "]" + RESET + " ");
                                count++;
                            } else {

                                System.out.print(RED + "[" + arr1[i][j] + "]" + RESET + " ");
                                countBooked++;
                            }
                        }
                        System.out.println();
                        rowLabel++;
                    }

                    System.out.println("\n🟩 Available seats: " + count);
                	audio("\n🟩 Available seats: " + count);


                    System.out.println("🟥 Booked seats: " + countBooked);
                	audio("🟥 Booked seats: " + countBooked);
                    
                    break;

                case 3:
                    System.out.print("🎥 Enter the movie name: ");
                    audio(" Enter the movie name: ");

                    String movieRow = sc.nextLine().toLowerCase();
                    movieticket selectedRowMovie = null;

                    if (movieRow.equalsIgnoreCase("dragon")) {
                        selectedRowMovie = dragon;
                    } else if (movieRow.equalsIgnoreCase("iruttu")) {
                        selectedRowMovie = iruttu;
                    } else if (movieRow.equalsIgnoreCase("velaiyilla pattathari")) {
                        selectedRowMovie = velaiyilla_pattathari;
                    } else {
                        System.out.println("❌ Invalid movie name.");
                        audio("❌ Invalid movie name.");
                        break;
                    }

                    System.out.print("🔠 Enter the row name (A-E): ");
                    audio(" Enter the row name A to E: ");
                    char rowCharRow = sc.next().toUpperCase().charAt(0);
                    int rowIndexRow = rowCharRow - 'A';

                    System.out.print(" Enter the starting seat number (0-9): ");
                    audio(" Enter the starting seat number 0 to 9: ");
                    int startSeat = sc.nextInt();

                    System.out.print("🔢 Enter the ending seat number (1-10): ");
                    audio(" Enter the ending seat number 1 to 10: ");
                    int endSeat = sc.nextInt();

                    if (rowIndexRow >= 0 && rowIndexRow < arr.length &&
                        startSeat >= 0 && endSeat <= arr[0].length &&
                        startSeat < endSeat) {

                        boolean alreadyBooked = false;
                        for (int i = startSeat; i < endSeat; i++) {
                            if (selectedRowMovie.arr[rowIndexRow][i] == 1) {
                                System.out.println("❌ Seat " + arr1[rowIndexRow][i] + " is already booked.");
                                audio(" Seat " + arr1[rowIndexRow][i] + " is already booked.");
                                alreadyBooked = true;
                            }
                        }

                        if (!alreadyBooked) {
                            StringBuilder seatsBooked = new StringBuilder();
                            for (int i = startSeat; i < endSeat; i++) {
                                selectedRowMovie.arr[rowIndexRow][i] = 1;
                                seatsBooked.append(arr1[rowIndexRow][i]).append(" ");
                            }

                            String startSeatLabel = arr1[rowIndexRow][startSeat];
                            String endSeatLabel = arr1[rowIndexRow][endSeat - 1];

                            System.out.println("✅ Seats booked successfully in row " + rowCharRow +
                                               " from seat " + startSeatLabel + " to " + endSeatLabel);
                            audio(" Seats booked successfully in row " + rowCharRow +
                                  " from seat " + startSeatLabel + " to " + endSeatLabel);

                            try {
                                int billNo = new Random().nextInt(9000) + 1000;
                                String time = LocalTime.now().toString();
                                String date = LocalDate.now().toString();

                                String billContent =
                                        "\n\n🎫 Welcome to Ganesh Theatre 🎫\n" +
                                        "------------------------------------------------------------\n" +
                                        "🎬 Movie Name   : " + movieRow.toUpperCase() + "\n" +
                                        "🪑 Seats Booked : " + seatsBooked.toString().trim() + "\n" +
                                        "🔠 Row          : " + rowCharRow + "\n" +
                                        "⏳ Time         : " + time + "\n" +
                                        "📅 Date         : " + date + "\n" +
                                        "🧾 Bill Number  : " + billNo + "\n" +
                                        "------------------------------------------------------------\n";

                                // Write to both files
                                FileWriter fw = new FileWriter("D:\\textfile\\movieTicket.txt", true); // append mode
                                fw.write(billContent);
                                fw.close();

                                FileWriter fw1 = new FileWriter(f1 ,true); 
                                fw1.write(billContent);
                                fw1.close();
                                
                                System.out.println("Please wait, the bill is being generated......." );
                                audio("Please wait, the bill is being generated." );

                                try {
                					Runtime.getRuntime().exec("notepad "+path);
                				} catch (IOException e) {
                					// TODO Auto-generated catch block
                					e.printStackTrace();
                				}

                            } catch (IOException e) {
                                e.printStackTrace();
                            }

                        } else {
                            System.out.println("⚠️ Booking failed due to already booked seat(s).");
                            audio(" Booking failed due to already booked seat(s).");
                        }

                    } else {
                        System.out.println("❌ Invalid row or seat range.");
                        audio(" Invalid row or seat range.");
                    }
                    
                    break;



                case 4:

                    System.out.print("🎥 Enter the movie name: ");
                    audio(" Enter the movie name: ");

                    String movieChoiceDiff = sc.nextLine().toLowerCase();
                    movieticket selectedMovieDiff = null;

                    if (movieChoiceDiff.equalsIgnoreCase("dragon")) {
                        selectedMovieDiff = dragon;
                    } else if (movieChoiceDiff.equalsIgnoreCase("iruttu")) {
                        selectedMovieDiff = iruttu;
                    } else if (movieChoiceDiff.equalsIgnoreCase("velaiyilla pattathari")) {
                        selectedMovieDiff = velaiyilla_pattathari;
                    } else {
                        System.out.println("❌ Invalid movie name.");
                        break;
                    }

                    System.out.print("🔢 Enter number of seats to book in different rows: ");
                    audio("Enter number of seats to book in different rows: ");
                    int numberOfSeatsDiff = sc.nextInt();

                    StringBuilder bookedSeats = new StringBuilder();  // to collect booked seats for bill

                    for (int i = 0; i < numberOfSeatsDiff; i++) {
                        System.out.print("🔠 Enter row letter for seat " + (i + 1) + " (A-E): ");
                        audio(" Enter row letter for seat " + (i + 1) + " (A-E): ");
                        char rowCharDiff = sc.next().toUpperCase().charAt(0);
                        int rowIndexDiff = rowCharDiff - 'A';

                        System.out.print("🔢 Enter seat number in that row (0-9): ");
                        audio("Enter seat number in that row (0-9): ");
                        int seatIndexDiff = sc.nextInt();

                        if (rowIndexDiff >= 0 && rowIndexDiff < arr.length &&
                            seatIndexDiff >= 0 && seatIndexDiff < arr[0].length) {

                            if (selectedMovieDiff.arr[rowIndexDiff][seatIndexDiff] == 0) {
                                selectedMovieDiff.arr[rowIndexDiff][seatIndexDiff] = 1;

                                String seatLabel = arr1[rowIndexDiff][seatIndexDiff];
                                bookedSeats.append(seatLabel).append(" ");

                                System.out.println("✅ Seat booked: " + seatLabel);
                                audio("✅ Seat booked: " + seatLabel);
                                System.out.println("Please wait, the bill is being generated....." );
                                audio("Please wait, the bill is being generated." );

                                try {
                					Runtime.getRuntime().exec("notepad "+path);
                				} catch (IOException e) {
                					// TODO Auto-generated catch block
                					e.printStackTrace();
                				}

                            } else {
                                System.out.println("❌ Seat " + arr1[rowIndexDiff][seatIndexDiff] + " is already booked.");
                                audio(" Seat " + arr1[rowIndexDiff][seatIndexDiff] + " is already booked.");
                            }

                        } else {
                            System.out.println("⚠️ Invalid row or seat number.");
                            audio(" Invalid row or seat number.");
                        }
                    }

                    // 🧾 Write Bill if any seat was booked
                    if (bookedSeats.length() > 0) {
                        try {
                            FileWriter fw = new FileWriter("D:\\textfile\\movieTicket.txt"); // append mode
                            fw.write("\n\n🎫 Welcome to Ganesh Theatre 🎫\n");
                            fw.write("------------------------------------------------------------\n");
                            fw.write("🎬 Movie Name   : " + movieChoiceDiff.toUpperCase() + "\n");
                            fw.write("🪑 Seats Booked : " + bookedSeats.toString().trim() + "\n");
                            fw.write("🔢 Total Seats  : " + numberOfSeatsDiff + "\n");
                            fw.write("⏳ Time         : " + LocalTime.now() + "\n");
                            fw.write("📅 Date         : " + LocalDate.now() + "\n");
                            int billNo = new Random().nextInt(9000) + 1000;
                            fw.write("🧾 Bill Number  : " + billNo + "\n");
                            fw.write("------------------------------------------------------------\n");
                            fw.close();
                            
                            FileWriter fw1 = new FileWriter(f1 ,true); 
                            fw1.write("\n\n🎫 Welcome to Ganesh Theatre 🎫\n");
                            fw1.write("------------------------------------------------------------\n");
                            fw1.write("🎬 Movie Name   : " + movieChoiceDiff.toUpperCase() + "\n");
                            fw1.write("🪑 Seats Booked : " + bookedSeats.toString().trim() + "\n");
                            fw1.write("🔢 Total Seats  : " + numberOfSeatsDiff + "\n");
                            fw1.write("⏳ Time         : " + LocalTime.now() + "\n");
                            fw1.write("📅 Date         : " + LocalDate.now() + "\n");
                            int billNo1 = new Random().nextInt(9000) + 1000;
                            fw1.write("🧾 Bill Number  : " + billNo1 + "\n");
                            fw1.write("------------------------------------------------------------\n");
                            fw1.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                
                    break;
                    
                case 5:
                    audio("Please wait, the bill is being generated." );

				try {
					Runtime.getRuntime().exec("notepad "+overAllPath);
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				break;



                case 6:
                    System.out.println("👋 Exiting the system. Thank you!");
                	audio(" Exiting the system. Thank you!");

                    exit = false;
                    break;
                                    	
                	
                default:
                    System.out.println("❌ Invalid choice. Try again.");
                	audio(" Invalid choice. Try again.");

            }
        }
    }
    
    static void audio(String audio) {
        String ttText6 = audio;

        // Remove emojis and special characters for better speech clarity
        ttText6 = ttText6.replaceAll("[^a-zA-Z0-9\\s]", "");

        String command = "powershell -Command \"Add-Type –AssemblyName System.Speech; " +
                "$speak = New-Object System.Speech.Synthesis.SpeechSynthesizer; " +
                "$voice = $speak.GetInstalledVoices() | Where-Object { $_.VoiceInfo.Gender -eq 'Female' } | Select-Object -First 1; " +
                "$speak.SelectVoice($voice.VoiceInfo.Name); " +
                "$speak.Speak('" + ttText6 + "');\"";

        try {
            Process process = Runtime.getRuntime().exec(command);
            process.waitFor(); // Wait until audio finishes before printing
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }


}

 
