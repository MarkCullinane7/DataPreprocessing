/*
 * Author:		Mark Cullinane
 * Title:		Data Preprocessing
 * 
 * Given a valid input file from the user, the program
 * will create and fill another file (named with the user 
 * file's name with "_Difference" at the end before the file 
 * type) with the data from the user file with slight variations.
 * First, the date format will be changed from 
 * MM/DD/YYYY to YYYY/MM/DD. Next, three
 * additional headers/columns will be added, being Section1_Diff, 
 * Section2_Diff, and Total_Avg. In the column where 
 * Section1_Diff sits at the top, the data for each row
 * will be the difference between Sensor_2278 and 
 * Sensor_3276's speed data for that row
 * (Sensor_2278 - Sensor_3276). In the column where 
 * Section2_Diff sits at the top, the data for each row 
 * will be the difference between Sensor_4689 and 
 * Sensor_5032's speed data for that row
 * (Sensor_4689 - Sensor_5032). In the column where
 * Total_Avg sits at the top, the data for each row
 * will be the average speed from all four sensors.
 * As the program does the above, it will print
 * messages notifying the user of which part of the
 * process it is currently in. If the file name given
 * is not able to be found, or the file data is not 
 * in the format used by the program, it will notify
 * the user of the error, and prompt 
 * the user to enter another file name.
 * */

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

/**
 * Takes a file full of date, time, and sensor speed data
 * and creates a copy of the file with additional relevant information
 * regarding the speed, including the difference between sensors
 * 2278 and 3276 and the difference between sensors 4689 and 5032,
 * as well as the average of all of the sensor speed data in each row.
 * Also changes the date column format from MM/DD/YYYY to YYYY/MM/DD.
 */
public class Project2 {
	
	//ArrayLists which will hold the values in each column.
	public static ArrayList<String> dates = new ArrayList<String>();
	public static ArrayList<String> times = new ArrayList<String>();
	public static ArrayList<Double> sensor2278 = new ArrayList<Double>();
	public static ArrayList<Double> sensor3276 = new ArrayList<Double>();
	public static ArrayList<Double> sensor4689 = new ArrayList<Double>();
	public static ArrayList<Double> sensor5032 = new ArrayList<Double>();
	public static ArrayList<Double> section1Diff = new ArrayList<Double>();
	public static ArrayList<Double> section2Diff = new ArrayList<Double>();
	public static ArrayList<Double> totalAvg = new ArrayList<Double>();
	
	
	/**Converts the date format in the dates ArrayList from MM/DD/YYYY to YYYY/MM/DD.
	 * 
	 * @return boolean Returns false if the method faces a 
	 * ParseException, and returns true otherwise.
	 */
	public static boolean convertDates() {
		
		//Create desired format for the dates and the current format to extract the dates.
		SimpleDateFormat currentFormat = new SimpleDateFormat("MM/dd/yyyy");
		SimpleDateFormat desiredFormat = new SimpleDateFormat("YYYY/MM/dd"); 
		
		//Create empty String to hold dates after the conversion.
		String finalDate = "";
		
		//Create empty date for the current date pre-conversion.
		Date currentDate;
		
		System.out.println("Converting Dates from MM/DD/YYYY to YYYY/MM/DD");
		
		//Convert the strings from dates to actual dates. Use try/catch because of parse.
		try {
			for(int i = 0; i < dates.size(); i++) {
				currentDate = currentFormat.parse(dates.get(i));
				finalDate = desiredFormat.format(currentDate);
				dates.set(i, finalDate);
			}
			
			
		}
		catch(ParseException p) {
			System.out.printf("*Bad Date Data in CSV File.*\nCheck CSV file data and try again.\n");
			return false;
		}
		
		return true;
	}
	
	/**Goes through the given file and filters out each separate piece
	 * of information and places it into its appropriate ArrayList.
	 * 
	 * @param fileName The name of the file given by the user.
	 * @return boolean Returns false if the method faces a FileNotFoundException,
	 * a NumberFormatException, or if the file is empty. Returns true otherwise.
	 */
	public static boolean checkFileFilter(String fileName) {
		File userFile = new File(fileName);
		String currentItem = "";
		int headerChecker = 0;
		int filePos = 0;
		System.out.printf("Reading in Data from the file %s\n", fileName);
		
		try {
			
			Scanner fileScnr = new Scanner(userFile);
			fileScnr.useDelimiter(",|\\n");
			boolean trueEnd = false;
			if(fileScnr.hasNext()) {
				
				while(!trueEnd) {
					
					if(fileScnr.hasNext()) {
						currentItem = fileScnr.next();
					}
					if(headerChecker > 5) {
						if(filePos == 0) {
							dates.add(currentItem);
							filePos++;
						}
						else if(filePos == 1) {
							times.add(currentItem);
							filePos++;
						}
						else if(filePos == 2) {
							sensor2278.add(Double.parseDouble(currentItem));
							filePos++;
						}
						else if(filePos == 3) {
							sensor3276.add(Double.parseDouble(currentItem));
							filePos++;
						}
						else if(filePos == 4) {
							sensor4689.add(Double.parseDouble(currentItem));
							filePos++;
						}
						else if(filePos == 5) {
							sensor5032.add(Double.parseDouble(currentItem));
							filePos = 0;
						}
					}
					
					headerChecker++;
					if(!fileScnr.hasNext()) {
						trueEnd = true;	
	
					}
				}
			}
			else {
				fileScnr.close();
				System.out.printf("*File is empty.*\nPlease try again.\n");
				return false;
			}
			fileScnr.close();
			
			return true;
			} 
		catch (FileNotFoundException e) {
			System.out.printf("*File does not exist or path was entered incorrectly.*\nPlease try again.\n");
			return false;
			}
		
		catch (NumberFormatException f) {
			System.out.printf("*Bad Number Data in CSV File.*\nCheck CSV file data and try again.\n");
			return false;
		}
		
	}

	public static void main(String[] args) throws IOException {
		
		//Variable declarations
		String fileName = "";
		Scanner userScnr = new Scanner(System.in);
		boolean fileCheck = false;
		
		//Notify the user of the name of the program
		System.out.println("Project 2 Data Preprocessing");
		System.out.println();
		
		//Repeat until a file is received with a format that is valid for the entire program.
		while(!fileCheck) {
			
			//Clear ArrayLists for new loop
			dates.clear();
			times.clear();
			sensor2278.clear();
			sensor3276.clear();
			sensor4689.clear();
			sensor5032.clear();
			
			//Prompt the user for input
			System.out.println("Enter file name & location.");
			
			//Receive input from user
			fileName = userScnr.next();
			
			//Fill the ArrayLists and check if there were any exceptions
			fileCheck = checkFileFilter(fileName);
			
			//Only proceed if there were no exceptions
			if(fileCheck) {
				
				//Goes through the dates column and converts them from MM/DD/YYYY to YYYY/MM/DD.
				fileCheck = convertDates();
			}
		}
		
		//Notifies the user that the program will begin calculating the differences in speed values.
		System.out.println("Calculating Speed Difference");
		
		//For each row in the data table:
		for(int i = 0; i < sensor2278.size(); i++) {
			
			//add the difference between sensor2278 and sensor3276's speed data to section1Diff
			section1Diff.add(sensor2278.get(i) - sensor3276.get(i));
			
			//add the difference between sensor4689 and sensor5032's speed data to section2Diff
			section2Diff.add(sensor4689.get(i) - sensor5032.get(i));
			
		}
		
		//Notifies the user that the program will begin calculating the average speed data in each row.
		System.out.println("Calculating Speed Average");
		
		//For each row in the data table:
		for(int i = 0; i < sensor2278.size(); i++) {
			
			//add the average of all of the sensors speed data to totalAvg
			totalAvg.add((sensor2278.get(i) + sensor3276.get(i) + sensor4689.get(i) + sensor5032.get(i))/4);
			
		}
		
		//Create a variable to hold the portion of the user file name that is before .csv
		String fileWithoutType = "";
		
		//Create a variable to keep track of how far into the name the program is
		int pos = fileName.length() - 1;
		
		//Create a variable to keep track of the last period in the file name.
		int periodPos = -1;
		
		//Create a variable to see if a period has been found at the end of the file name.
		boolean periodCheck = false;
		
		//Repeat until the position of the period is not -1.
		while(periodPos == -1) {
			
			

			
			//If the current character is a period
			if(fileName.charAt(pos) == '.') {
				
				//The last period position is the current position
				periodPos = pos;
			}
			
			//Decrease the position by one.
			pos--;
		}
		
		for(int i = 0; i < periodPos; i++) {
			fileWithoutType += fileName.charAt(i);
		}
			
		
		//Create a new file for output
		File outputFile = new File(fileWithoutType + "_Difference.csv");
		outputFile.createNewFile();
		
		//Create a fileWriter to write information to the output file.
		FileWriter fileFiller = new FileWriter(outputFile);
		
		//Initialize the first line of the output file as the header.
		fileFiller.write("Date,Time,Sensor_2278,Sensor_3276,Sensor_4689,"
				+ "Sensor_5032,Section1_Diff,Section2_Diff"
				+ ",Total_Avg\n");
		
		//Notify the user that the program is writing data to the new file.
		System.out.printf("Writing data to file %s_Difference.csv\n", fileWithoutType);
		
		//For every row in the initial file:
		for(int i = 0; i < dates.size(); i++) {
			
			//Variable to hold the full line with commas between each word instead of a space
			String fullLine = "";
			fullLine = (dates.get(i) + "," + times.get(i) + ","
						+ sensor2278.get(i) + "," + sensor3276.get(i)
						+ "," + sensor4689.get(i) + "," + sensor5032.get(i)
						+ "," + section1Diff.get(i) + "," + section2Diff.get(i)
						+ "," + totalAvg.get(i));
			
			//Add the full line to the newly created file.
			fileFiller.write(fullLine + '\n');
			
		}
		
		//Close the FileWriter and userScnr
		fileFiller.close();
		userScnr.close();
		
		//The end of the program
		System.out.println("Done! Exiting Program");
	}
}
