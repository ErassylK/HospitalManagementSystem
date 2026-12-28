public class AppointmentDetails {
    private String date;
    private String time;
    private String room;
    public AppointmentDetails(String date, String time, String room){
        this.date = "Not assigned";
        this.time = "Not assigned";
        this.room = "Not assigned";
        setDate(date);
        setTime(time);
        setRoom(room);
    }
    public String getDate(){
        return date;
    }
    public String getTime(){
        return time;
    }
    public String getRoom(){
        return room;
    }

    public void setDate(String date) {
        if (date != null && !date.isBlank()){
            this.date = date;
        }
    }

    public void setTime(String time) {
        if (time != null && !time.isBlank()){
            this.time = time;
        }
    }

    public void setRoom(String room) {
        if (room != null && !room.isBlank()){
            this.room = room;
        }
    }
    public void displayInfo(){
        System.out.println("Date: " + date);
        System.out.println("Time: "+ time);
        System.out.println("Room: "+ room);
    }
}
