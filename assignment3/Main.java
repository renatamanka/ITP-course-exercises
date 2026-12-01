// r.mannanova@innopolis.university
//RenataManka - Codeforces

import java.util.ArrayList;
import java.util.List;
import java.util.EnumMap;
import java.util.Comparator; //Sorts objects in a specific order
import java.util.Locale; // Helps change text to uppercase correctly

import java.io.BufferedReader; // Reads input line by line
import java.io.IOException; // Handles possible input errors
import java.io.InputStreamReader; // Converts input into readable text

public class Main {
    /**
     * Reads commands and sends them to CommandProcessor
     * @param args command-line arguments
     * @throws IOException if reading the input fails
     */
    public static void main(String[] args) throws IOException {
        // Create one festival. It keeps all data while the program runs
        Festival festival = new Festival();
        CommandProcessor processor = new CommandProcessor(festival);

        // BufferedReader reads the input one line at a time
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        while (true) {
            // readLine() gets the next full command from the input
            String line = reader.readLine();
            
            // process() prints the answer and returns false after END
            boolean keepGoing = processor.process(line);
            //untill not false keep going
            if (!keepGoing) {
                break;
            }
        }
    }
}
/*
 * Stores ticket types and their prices
 */
enum TicketType {
    STANDARD(30),
    VIP(60),
    BACKSTAGE(100);

    // final means the price cannot change after it is set
    private final int price;
    
    // The constructor saves the price for each ticket option
    TicketType(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }
}
/*
 * Marks objects that can return a text report
 * Any Reportable class must provide this method
 */
interface Reportable {
    String getReport();
}

/*
 * Stores information shared by all performers
 * An abstract class shares fields and methods with child classes
 */
abstract class Performer implements Reportable {
    private final int id;
    private String name;
    private int duration;
    private int fee;

    public Performer(int id, String name, int duration, int fee) {
        this.id = id;
        this.name = name;
        this.duration = duration;
        this.fee = fee;
    }

    // Getters let other classes read private fields safely
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getDuration() {
        return duration;
    }
    public int getFee() {
        return fee;
    }
    // Child classes must write their own getType() and perform()
    public abstract String getType();
    public abstract String perform();
    // protected lets child classes reuse this part of the report
    protected String commonReportPart() {
        return "duration=" + duration + " | fee=" + fee;
    }
}

/*
 * Represents a singer with a voice type
 */
class Singer extends Performer {
    private String voiceType;

    public Singer(int id, String name, String voiceType,
                  int duration, int fee) {
        // super() sends the shared values to the Performer constructor
        super(id, name, duration, fee);
        this.voiceType = voiceType;
    }
    // @Override means Singer uses its own version of this method

    public String getType() {
        return "SINGER";
    }
    @Override
    public String perform() {
        return "SINGER: " + getName() + " is performing with " + voiceType + " voice.";
    }

    // Build one singer report using inherited and singer fields
    @Override
    public String getReport() {
        return "#" + getId() + " " + getType() + " " + getName()
                + " | voice=" + voiceType + " | " + commonReportPart();
    }
}

/*
 * Represents a band with a number of members
 */
class Band extends Performer {
    private int members;

    public Band(int id, String name, int members,
                int duration, int fee) {
        super(id, name, duration, fee);
        this.members = members;
    }
    @Override
    public String getType() {
        return "BAND";
    }
    @Override
    public String perform() {
        return "BAND: " + getName() + " are performing with " + members + " member(s).";
    }
    @Override
    public String getReport() {
        return "#" + getId() + " " + getType() + " " + getName()
                + " | members=" + members + " | " + commonReportPart();
    }
}

/*
 * Represents a DJ with a music genre
 */
class DJ extends Performer{
    private String genre;

    public DJ(int id, String name, String genre,
              int duration, int fee) {
        super(id, name, duration, fee);
        this.genre = genre;
    }
    @Override
    public String getType() {
        return "DJ";
    }
    @Override
    public String perform() {
        return "DJ: " + getName() + " is performing " + genre + " music.";
    }
    @Override
    public String getReport() {
        return "#" + getId() + " " + getType() + " " + getName()
                + " | genre=" + genre + " | " + commonReportPart();
    }
}

/*
 * Stores a stages and its scheduled shows
 */
class Stage {
    // Each stage has its own ID, name, and limit of shows
    private final int id;
    private String name;
    private int maxShows;
    private List<Performance> performances;

    public Stage(int id, String name, int maxShows) {
        this.id = id;
        this.name = name;
        this.maxShows = maxShows;

        // Start every stage with an empty schedule
        this.performances = new ArrayList<>();
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    // A stage is full when it has reached maxShows
    public boolean isFull() {
        return performances.size() >= maxShows;
    }
    /**
     * Checks if a new show overlaps with a show on this stage
     * @param start start hour of the new show
     * @param end end hour of the new show
     * @return true if the time is already used
     */
    public boolean overlaps(int start, int end) {
        // Check the new time against every show already on this stage.
        for (Performance p : performances) {
            if (start < p.getEndHour() && p.getStartHour() < end) {
                return true;
            }
        }
        // If no show conflicts, the new time is free
        return false;
    }
    // Save the new show in this stage's schedule
    public void addPerformance(Performance p) {
        performances.add(p);
    }
}

/*
 * Connects a performer, a stage, and a start time
 */
class Performance implements Reportable {
    // One Performance links an existing performer to an existing stage
    private Performer performer;
    private Stage stage;
    private int startHour;

    public Performance(Performer performer, Stage stage, int startHour) {
        this.performer = performer;
        this.stage = stage;
        this.startHour = startHour;
    }

    public int getStartHour() {
        return startHour;
    }
    /**
     * Finds the end hour using the start hour and show duration
     * @return end hour of the show
     */
    public int getEndHour() {
        return startHour + performer.getDuration();
    }

    // Festival uses these getters to check and sort shows
    public Performer getPerformer() {
        return performer;
    }
    public Stage getStage() {
        return stage;
    }

    // Return one line with the time, stage, name, and type
    @Override
    public String getReport() {
        return startHour + ":00-" + getEndHour() + ":00 | " + stage.getName() + " | "
        + performer.getName() + " (" + performer.getType() + ")";
    }
}

/*
 * Stores one sold ticket and its buyer
 */
class Ticket implements Reportable{
    // Store the buyer and the selected ticket type in one Ticket
    private final int id;
    private String purchaserName;
    private TicketType type;

    public Ticket(int id, String purchaser, TicketType type) {
        this.id = id;
        this.purchaserName = purchaser;
        this.type = type;
    }

    // This line is used in the TICKETS report
    @Override 
    public String getReport() {
        return "#" + id + " " + purchaserName + " | " + type + " | " + type.getPrice();
    }

    // This is the message shown right after a sale
    public String getSaleConfirmation() {
        return "Ticket #" + id + " sold: " + type + " - " + type.getPrice();
    }
}

/*
 * Stores festival data and manages shows, tickets, and money
 */
class Festival {
    // Constants store fixed rules instead of repeating numbers, no magic numbers
    private static final int INITIAL_BUDGET = 2000;
    private static final int MAX_TICKETS = 200;
    private static final int OPENING_HOUR = 10;
    private static final int LAST_START_HOUR = 22;
    private static final int CLOSING_HOUR = 23;
    private static final int MAIN_STAGE_LIMIT = 4;
    private static final int ALPHA_STAGE_LIMIT = 3;
    private static final int BETA_STAGE_LIMIT = 2;

    // Lists keep the performers, stages, shows, and tickets
    private List<Performer> performers;
    private List<Stage> stages;
    private List<Performance> performances;
    private List<Ticket> tickets;

    // Budget is money left. Revenue is ticket income. Expenses are fees
    private int budget;
    private int ticketRevenue;
    private int performerExpenses;

    // EnumMap connects each ticket type to the number of sold tickets (dictionary)
    private EnumMap<TicketType, Integer> ticketCounts;

    /*
     * Creates empty lists and adds the three stages
     */
    // Prepare the festival before the first command arrives
    public Festival() {
        performers = new ArrayList<>();
        stages = new ArrayList<>();
        performances = new ArrayList<>();
        tickets = new ArrayList<>();

        // TicketType.class tells EnumMap which enum to use as keys
        ticketCounts = new EnumMap<>(TicketType.class);

        // Start the count for every ticket type at zero
        for (TicketType type : TicketType.values()) {
            ticketCounts.put(type, 0);
        }

        // Start with 2000 in the budget and no income or costs
        budget = INITIAL_BUDGET;
        ticketRevenue = 0;
        performerExpenses = 0;

        // The three stages already exist when the festival starts
        stages.add(new Stage(1, "Main Stage", MAIN_STAGE_LIMIT));
        stages.add(new Stage(2, "Alpha Stage", ALPHA_STAGE_LIMIT));
        stages.add(new Stage(3, "Beta Stage", BETA_STAGE_LIMIT));
    }

    /**
     * Registers a singer with the next available ID
     * @param voiceType singer voice type
     * @return registration message
     */
    public String addSinger(String name, String voiceType, int duration, int fee) {
        int id = performers.size() + 1; //index starts with 0, id starts with 1//
        // A Singer can be stored as Performer because Singer extends Performer
        Performer singer = new Singer(id, name, voiceType, duration, fee);
        performers.add(singer);
        return "Performer #" + id + " registered: " + name;
    }
    /**
     * Registers a band with the next available ID
     * @param members number of band members
     */
    public String addBand(String name, int members, int duration, int fee) {
        int id = performers.size() + 1;
        Performer band = new Band(id, name, members, duration, fee);
        performers.add(band);
        return "Performer #" + id + " registered: " + name;
    }

    /**
     * Registers a DJ with the next available ID
     * @param genre type of music
     */
    public String addDJ(String name, String genre, int duration, int fee) {
        int id = performers.size() + 1;
        Performer dj = new DJ(id, name, genre, duration, fee);
        performers.add(dj);
        return "Performer #" + id + " registered: " + name;
    }

    /**
     * Sells a ticket if there is space left
     * @param purchaserName buyer name
     * @param type selected ticket type
     * @return sale message or an error
     */
    public String sell(String purchaserName, TicketType type) {

        // Stop the sale before creating a ticket if all are sold
        if (tickets.size() >= MAX_TICKETS) {
            return "Error: Maximum ticket capacity reached";
        }
        int id = tickets.size() + 1;
        Ticket ticket = new Ticket(id, purchaserName, type);
        tickets.add(ticket);

        // Update the number of sold tickets for this type
        int count = ticketCounts.get(type);
        ticketCounts.put(type, count + 1);

        // A sale increases both the available budget and total revenue
        int price = type.getPrice();
        budget += price;
        ticketRevenue += price;

        // Use Ticket's method to make the sale message
        return ticket.getSaleConfirmation();
    }

    /**
     * Schedules a show after checking all festival rules.
     *
     * @param performerID ID of the performer
     * @param stageID ID of the stage
     * @param startHour hour when the show starts
     * @return schedule message or an error
     */
    public String schedule(int performerID, int stageID, int startHour) {

        // Check IDs first, so get() cannot use an invalid list index
        if (performerID < 1 || performerID > performers.size() || 
            stageID < 1 || stageID > stages.size()) {
                return "Error: Impossible scheduling";
            }

        // IDs start at 1, but list indexes start at 0
        Performer performer = performers.get(performerID -1);
        Stage stage = stages.get(stageID - 1);

        // Look through all shows to see if this performer is already booked
        for (Performance p : performances) {
            if (p.getPerformer().getId() == performerID) {
                return "Error: Performer already scheduled";
            }
        }

        int endHour = startHour + performer.getDuration();
        // Shows must start from 10 to 22 and end no later than 23
        if (startHour < OPENING_HOUR || startHour > LAST_START_HOUR || endHour > CLOSING_HOUR) {
            return "Error: Timing problem";
        }

        // Check the stage limit before checking its time conflicts
        if (stage.isFull()) {
            return "Error: Stage has reached its maximum number of performances";
        }

        // overlaps() checks time conflicts on this stage only
        if (stage.overlaps(startHour, endHour)) {
            return "Error: Overlapping";
        }

        // Pay a performer only if enough money is available
        if (budget < performer.getFee()) {
            return "Error: Insufficient budget";
        }

        // All checks passed. Save the show and pay the performer, create the Performance
        Performance performance = new Performance(performer, stage, startHour);
        performances.add(performance);
        stage.addPerformance(performance);

        // Take the fee from the budget and add it to expenses
        budget -= performer.getFee();
        performerExpenses += performer.getFee();

        // Return a success message
        return performer.getName() + " scheduled on " + stage.getName() + " at " + startHour + ":00";
    }

    /*Returns a list of all registered performers*/
    public String performersReport() {

        // StringBuilder joins many report lines into one string
        StringBuilder result = new StringBuilder("PERFORMERS:");

        if (performers.isEmpty()) {
            result.append("\nNo performers registered.");
        } else {
            // For each performer, get one report line using getReport()
            for (Performer performer : performers) {
                result.append("\n");
                result.append(performer.getReport());
            }
        }
        // toString() turns StringBuilder into a normal String
        return result.toString();
    }

     /* Returns a list of sold tickets*/
    public String ticketsReport() {

        // Collect all ticket lines in one text report
        StringBuilder result = new StringBuilder("TICKETS:");

        if (tickets.isEmpty()) {
            result.append("\nNo tickets sold.");
        } else {
            for (Ticket ticket : tickets) {
                result.append("\n");
                result.append(ticket.getReport());
            }
        }
        return result.toString();
    }

    /**
     * Calculates income minus performer costs
     *  @return festival profit
     */
    public int getProfit() {
        int profit = ticketRevenue - performerExpenses;
        return profit;
    }

    /**
     * Returns the budget, revenue, expenses, and profit
     * @return money report
     */
    public String budgetReport() {
    return "Budget: " + budget +
           "\nRevenue: " + ticketRevenue +
           "\nExpenses: " + performerExpenses +
           "\nProfit: " + getProfit();
    }

    /**
     * Returns the festival schedule in time order
     * @param includeMessages true to add the performers' show messages
     * @return festival program
     */
    // This method makes the PROGRAM output and the END program.
    public String programReport(boolean includeMessages){
        StringBuilder result = new StringBuilder("FESTIVAL PROGRAM:");

        if (performances.isEmpty()) {
            result.append("\nNo performances scheduled.");
            return result.toString();
        }

        // Copy the list so sorting does not change the original list
        List<Performance> sorted = new ArrayList<>(performances);
        // Sort by start hour, then stage ID, then performer ID
        sorted.sort(Comparator.comparingInt((Performance p) -> p.getStartHour())
                    .thenComparingInt((Performance p) -> p.getStage().getId())
                    .thenComparingInt((Performance p) -> p.getPerformer().getId()));
        
        // Read the sorted shows one by one to build the final text
        for (Performance p : sorted) {
            result.append("\n").append(p.getReport());
        
            // false means short PROGRAM; true adds perform() messages for END
            if (includeMessages) {
                result.append("\n").append(p.getPerformer().perform());
            }
        }
        return result.toString();
    }

    /**
     * Returns the full program, ticket counts, and money report
     * @return final festival report
     */
    public String finalReport() {
        StringBuilder result = new StringBuilder(programReport(true));

        // Then add the final statistics below the program
        result.append("\nFESTIVAL STATISTICS:");
        result.append("\nRegistered performers: ")
              .append(performers.size());

        result.append("\nScheduled performances: ")
              .append(performances.size());

        result.append("\nTickets sold: ")
              .append(tickets.size());

        result.append("\nSTANDARD tickets: ")
              .append(ticketCounts.get(TicketType.STANDARD));

        result.append("\nVIP tickets: ")
              .append(ticketCounts.get(TicketType.VIP));

        result.append("\nBACKSTAGE tickets: ")
              .append(ticketCounts.get(TicketType.BACKSTAGE));

        result.append("\n").append(budgetReport());

        return result.toString();
    }
}

/*
 * Reads commands and asks Festival to do the work
 */
class CommandProcessor {
    // This is a reference to the Festival made in Main.
    private Festival festival;
    public CommandProcessor(Festival festival) {
        this.festival = festival;
    }

    /**
     * Reads one text command and runs the right action
     * @param line one line of input
     * @return false after END, true otherwise
     */
    public boolean process(String line) {
        
        // trim() removes extra spaces at the ends
        // split() separates words at one or more spaces or tabs
        String[] tokens = line.trim().split("\\s+");

        // Only command words change to upper case
        String command = tokens[0].toUpperCase(Locale.ROOT);

        // switch chooses one action based on the first word
        switch (command) {
            case "ADD":
                // Use processAdd() because ADD has three performer types
                System.out.println(processAdd(tokens));
                break;
        
            case "PERFORMERS":
                System.out.println(festival.performersReport());
                break;

            case "SCHEDULE":
                // All tokens are Strings, so parse number tokens into ints
                // parseInt() converts number text into an int
                int performerID = Integer.parseInt(tokens[1]);
                int stageID = Integer.parseInt(tokens[2]);
                int startHour = Integer.parseInt(tokens[3]);

                System.out.println(festival.schedule(performerID, stageID, startHour));
                break;

            case "PROGRAM":
                // false shows the schedule without perform() messages
                System.out.println(festival.programReport(false));
                break;
            case "SELL":
                TicketType ticketType = TicketType.valueOf(tokens[2].toUpperCase(Locale.ROOT));
                System.out.println(festival.sell(tokens[1], ticketType));
                break;
            case "TICKETS":
                System.out.println(festival.ticketsReport());
                break;
            case "BUDGET":
                System.out.println(festival.budgetReport());
                break;
            case "END":
                // END prints the full report before stopping the input loop
                System.out.println(festival.finalReport());
                return false;
            default:
                throw new IllegalArgumentException("Unknown command: " + command);
        }
        // For a normal command, return true so Main keeps reading
        return true;
    }

    /**
     * Reads the performer type and registers the right performer
     * @param tokens words from the ADD command
     */
    private String processAdd(String[] tokens) {
        // tokens[1] is the type; tokens[2] is the pefrormer name
        String type = tokens[1].toUpperCase(Locale.ROOT);
        String name = tokens[2];

        // tokens[4] and tokens[5] are duration and feee
        int duration = Integer.parseInt(tokens[4]);
        int fee = Integer.parseInt(tokens[5]);

        // The second word decides which performer class to create
        switch (type) {
            case "SINGER":
                return festival.addSinger(name, tokens[3], duration, fee);
            
            case "BAND":
                int members = Integer.parseInt(tokens[3]);
                return festival.addBand(name, members, duration, fee);
            
            case "DJ":
                return festival.addDJ(name, tokens[3], duration, fee);
            
            default:
                throw new IllegalArgumentException("Unknown performer type: " + type);
        }
    }
}