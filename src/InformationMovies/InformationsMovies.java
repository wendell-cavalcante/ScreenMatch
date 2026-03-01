package InformationMovies;

import com.google.gson.annotations.SerializedName;

public class InformationsMovies {

    private String name;
    private int year;
    private int runTime;
    private int released;

    public InformationsMovies(TitlesOmdb moviesInformation) {

        this.name = moviesInformation.title();
        this.year = Integer.valueOf(moviesInformation.year());
        this.runTime = Integer.valueOf(moviesInformation.runtime().substring(0,2));
        this.released = Integer.valueOf(moviesInformation.released());

    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getRunTime() {
        return runTime;
    }

    public void setRunTime(int runTime) {
        this.runTime = runTime;
    }

    public int getReleased() {
        return released;
    }

    public void setReleased(int released) {
        this.released = released;
    }


    @Override
    public String toString() {
        return "name='" + name + '\'' +
                ", year=" + year + ", runtime=" + runTime + ", released=" + released +
                '}';
    }
}
