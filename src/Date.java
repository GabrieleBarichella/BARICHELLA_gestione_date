public class Date {

    private int[] months  = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

    private int day;
    private int month;
    private int year;

    public Date(){
        day = 1;
        month = 1;
        year = 2000;
    }

    public Date(int day, int month, int year) throws DateException {

        if (year < 1 || month < 1 || month > 12 || day < 1 || day > months[month - 1])
            if(!(month == 2 && checkLeapYear(year) && day == 29))
                throw new DateException("Parametri Non Validi.");

        this.day = day;
        this.month = month;
        this.year = year;
    }

    public int differenceInDays(Date firstDate, Date secondDate){

        int firstDateDays = firstDate.day, secondDateDays = secondDate.day;

        for(int i = 0; i < firstDate.month - 1; i++)
            firstDateDays += months[i];
        if(checkLeapYear(firstDate.year) && firstDate.month > 2)
            firstDateDays++;

        for(int i = 0; i < secondDate.month - 1; i++)
            secondDateDays += months[i];
        if(checkLeapYear(secondDate.year) && secondDate.month > 2)
            secondDateDays++;

        for(int i = 1; i < firstDate.year; i++)
            if(checkLeapYear(i)) firstDateDays += 366;
            else firstDateDays += 365;

        for(int i = 1; i < secondDate.year; i++)
            if(checkLeapYear(i)) secondDateDays += 366;
            else secondDateDays += 365;

        return Math.abs(firstDateDays - secondDateDays);
    }

    private boolean checkLeapYear(int year){
        if (year % 400 == 0) return true;
        if (year % 100 == 0) return false;
        return year % 4 == 0;
    }

    public String getDate(){
        return day + "/" + month + "/" + year;
    }

    public void setDate(int day, int month, int year) throws DateException {

        if (year < 1 || month < 1 || month > 12 || day < 1 || day > months[month - 1])
            if(!(month == 2 && checkLeapYear(year) && day == 29))
                throw new DateException("Parametri Non Validi.");

        this.day = day;
        this.month = month;
        this.year = year;
    }
}
