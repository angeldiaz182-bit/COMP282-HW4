// CSLinkedListDriver.java
// Starter file for the Linked List portion of the Data Structures assignment.
// DO NOT change the class name or the signature of main().
// Implement ONLY the method for your assigned task (e.g., runLL3_CourseWaitlist).

import java.util.Comparator;

public class CSLinkedListDriver {

    public static void main(String[] args) {
        // TODO: Uncomment EXACTLY ONE of the following lines,
        // then implement that method below.

        //runLL1_Playlist();
        //runLL2_TodoList();
        //runLL3_CourseWaitlist();
        //runLL4_TextEditorLines();
        //runLL5_RecentlyContacted();
        //runLL6_ShoppingListAddAfter();
        //runLL7_BusRouteStops();
        runLL8_EventScheduleSorted();
        //runLL9_BugTrackerRemoveById();
        //runLL10_PlaylistShuffleCopy();
    }

    // LL1 – Music Playlist Manager
    private static void runLL1_Playlist() {
        // TODO: Implement task LL1 here.
        CSLinkedList<String> list = new CSLinkedList<>();
        list.addLast("Song1"); // Adds three songs to the end of the music playlist
        System.out.println(list); //Printing out the new linked list after each change
        list.addLast("Song2");
        System.out.println(list);
        list.addLast("Song3");
        System.out.println(list);
        list.add(0, "Song4"); // adds a song to the beginning of the linked list
        System.out.println(list);
        int midIndex = list.size() / 2; // in order to remove the middle index i find it by dividing the list size by half
        list.remove(midIndex); // using the result from the previous line i remove what ever element is store in midIndex
        System.out.println(list);
        // See the assignment handout for the scenario description.
    }

    // LL2 – To-Do List with Priorities
    private static void runLL2_TodoList() {
        // TODO: Implement task LL2 here.
        CSLinkedList<String> todo = new CSLinkedList<>();
        //Add five chores two of them are urgent so they are priortized and the rest that are not go to the back
        todo.addLast("Cleaning");
        todo.addLast("Dishes");
        todo.add(0,"Feed the Dog");
        todo.addLast("Walk the dog");
        todo.add(0,"Washing Clothes");
        System.out.println(todo);//print the list to see the list of chores that I have
        //lets say I completed walking the dog and feeding the dog so now I would remove those
        todo.remove(1);
        todo.remove(3);
        System.out.println(todo);//now I print the list and the two chores should be removed
    }

    // LL3 – Course Waitlist (No Duplicates)
    private static void runLL3_CourseWaitlist() {
        // TODO: Implement task LL3 here.
        //First im going to add a bunch of students to the waitlist
        CSLinkedList<String> courseWaitlist = new CSLinkedList<>();
        courseWaitlist.addIfAbsent("Angel");
        courseWaitlist.addIfAbsent("Brian");
        courseWaitlist.addIfAbsent("David");
        courseWaitlist.addIfAbsent("Donald");
        //Now start to add the duplicates which shouldnt be added to the list
        courseWaitlist.addIfAbsent("Angel");
        courseWaitlist.addIfAbsent("David");
        //Time to print and if correct should return the waitlist with no duplicates
        System.out.println(courseWaitlist);

    }

    // LL4 – Text Editor Line Manager
    private static void runLL4_TextEditorLines() {
        // TODO: Implement task LL4 here.
        CSLinkedList<String> lines = new CSLinkedList<>();
        //First Im going to add three lines into the list and print after each change
        lines.add("Hello,Line 1");
        System.out.println(lines);
        lines.add("World,Line 2");
        System.out.println(lines);
        lines.add("About,Line 3");
        System.out.println(lines);
        //Then im going to insert a new line in the middle of the linkedList
        int mid = lines.size() / 2;
        lines.add(mid,"Test,Line 4");
        System.out.println(lines);
        //next im going to remove a line from the linked list
        lines.remove("World,Line 2");
        System.out.println(lines);
        //The line world should not be in the linked list anymore
    }

    // LL5 – Recently Contacted Friends (Move to Front)
    private static void runLL5_RecentlyContacted() {
        // TODO: Implement task LL5 here.
        CSLinkedList<String> recentlyContacted = new CSLinkedList<>();
        //So first im just going to add a few names into my contacts
        recentlyContacted.add("David");
        recentlyContacted.add("Donald");
        recentlyContacted.add("Angel");
        /*now using the new method I created when i call the method i should remove those
        from the index they are current add and put them in front of the linked list*/
        recentlyContacted.moveToFront("Angel");
        System.out.println(recentlyContacted);
        //So after Angel should be in the front to so now lets try the name Donald
        recentlyContacted.moveToFront("Donald");
        System.out.println(recentlyContacted);
        //Donald should now be in the front of the linked list
    }

    // LL6 – Shopping List: Insert After Item
    private static void runLL6_ShoppingListAddAfter() {
        // TODO: Implement task LL6 here.
        CSLinkedList<String> shoppingList = new CSLinkedList<>();
        /*Lets say if I want to buy Cereal I also need to buy milk this method adds the item
        right after to the list so if I get cereal milk is added*/
        //first im going to add three things to my shopping list
        shoppingList.add("Cereal");
        shoppingList.add("Cookies");
        shoppingList.add("Bread");
        //now lets say I want to buy milk
        shoppingList.addAfter("Cereal","Milk");
        System.out.println(shoppingList);
        //Now another example lets say I buy coffee now I want sugar so let me add coffee somewhere in the list
        shoppingList.add(3,"Coffee");
        shoppingList.addAfter("Coffee","Sugar");
        System.out.println(shoppingList); // Sugar should now come after coffee
    }

    // LL7 – Bus Route Stops
    private static void runLL7_BusRouteStops() {
        // TODO: Implement task LL7 here.
        CSLinkedList<String> busRouteStops = new CSLinkedList<>();
        //Lets add 4 stops for the bus route
        busRouteStops.add("S1");
        busRouteStops.add("S2");
        busRouteStops.add("S3");
        busRouteStops.add("S4");
        //Print the bus stop route after all 4 are added
        System.out.println(busRouteStops);
        // Now I want to add a bus stop in the middle of the bus route
        //So now im going to find the middle index by dividing the size by two
        int mid =  busRouteStops.size() / 2;
        //Now im going to add the stop to the middle index found by dividing the size by two
        busRouteStops.add(mid,"S5");
        System.out.println(busRouteStops);// print the route after the fifth stop was added
        //Now lets say S3 closed so now lets remove that from the route
        busRouteStops.remove("S3");
        System.out.println(busRouteStops);
    }

    // LL8 – Event Schedule (Insert by Time)
    private static void runLL8_EventScheduleSorted() {
        // TODO: Implement task LL8 here.
        CSLinkedList<String> eventSchedule = new CSLinkedList<>();
        Comparator<String> cmp = (s1,s2) -> CSLinkedList.timeToMinutes(s1) - CSLinkedList.timeToMinutes(s2);

        eventSchedule.addInOrder("9:00 AM Breakfast", cmp );
        eventSchedule.addInOrder("12:00 PM Lunch", cmp );
        eventSchedule.addInOrder("11:00 PM Sleep", cmp );
        eventSchedule.addInOrder("8:00 PM Dinner", cmp );
        System.out.println(eventSchedule);
    }

    // LL9 – Bug Tracker List (Remove by ID)
    private static void runLL9_BugTrackerRemoveById() {
        // TODO: Implement task LL9 here.
        //Add 4 bugs into the list
        CSLinkedList<String> bugTracker = new CSLinkedList<>();
        bugTracker.add("S1");
        bugTracker.add("S2");
        bugTracker.add("S3");
        bugTracker.add("S4");
        // Now its time to add duplicates into the list
        bugTracker.add("S2");
        bugTracker.add("S3");
        // Now we are going to remove the first Occurence of these bugs
        bugTracker.removeFirstOccurrence("S2");
        bugTracker.removeFirstOccurrence("S3");
        System.out.println(bugTracker);
        //Should remove the first occurence of S2 and S3
    }

    // LL10 – Playlist Shuffle Copy
    private static void runLL10_PlaylistShuffleCopy() {
        // TODO: Implement task LL10 here.
        //First im going to add some songs into my playlist
        CSLinkedList<String> playlist = new CSLinkedList<>();
        playlist.add("S1");
        playlist.add("S2");
        playlist.add("S3");
        playlist.add("S4");
        playlist.add("S5");
        System.out.println(playlist);
        // now im going to get the shuffled playlist
        CSLinkedList<String> copy = playlist.copy();
        // then im going to remove two of the songs that I dont want
        copy.remove("S3");
        copy.remove("S4");
        System.out.println(copy);
    //Should print out the same playlist but with songs 3 and 4 removed
    }
}
