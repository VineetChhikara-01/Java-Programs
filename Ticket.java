
class Ticket extends Thread{
    
    private static int  index=0;
    private static final int total_seats=100;
    private static int[] seat = new int[total_seats];
    static{
        for(int i=0;i<100;i++){
        seat[i]=i+1;
        }
    }
    

    public synchronized void bookTicket(String name,String starting,String destination){
        if(index>=seat.length){
            System.out.println("All the seats are booked");
            return;
        }else{
            int seat_number = seat[index];
            index++;
            System.out.println("\'Ticket Booked Successfully\',for "+name+"'s Journey from "+starting+" to "+destination+" with seat number "+seat_number);
        }
    }
    
    
}
class Passenger extends Thread{
    private String name,destination,starting;
    private Ticket t;
    void passengerDetails(String name,String start,String destination, Ticket t){
        this.starting=start;
        this.destination=destination;
        this.name=name;
        this.t=t;
    }

    public void run(){
        t.bookTicket(name, starting, destination);
    }
}
class Main{
    public static void main(String[] args){
        
        Ticket t = new Ticket();
        Passenger m =new Passenger();
        m.passengerDetails("vineet", "delhi", "china",t);
        m.start();
        Passenger m2 =new Passenger();
        m2.passengerDetails("vineet", "delhi", "china",t);
        m2.start();
    }
}