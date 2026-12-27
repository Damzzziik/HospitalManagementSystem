public class AppointmentDetails {
    private String date;
    private String time;
    private String room;

    public AppointmentDetails(String date , String time, String room){
        if (date!=null && !date.isBlank()){
            this.date = date;
        }
        else{
            this.date = "Not assigned";
        }
        if (time!=null && !time.isBlank()){
            this.time = time;
        }
        else{
            this.time = "Not assigned";
        }
        if (room!=null && !room.isBlank()){
            this.room = room;
        }
        else{
            this.room = "Not assigned";
        }
    }

    public void displayInfo(){
        System.out.println(date+" "+time+" "+room);
    }
}
