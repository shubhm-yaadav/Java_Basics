// 1. Cricket scoreboard
// Create a Batsman class (name, runs, balls) with a constructor and a strikeRate() method. Create a Team class holding Batsman[11]. Add addRuns(index, runs), totalScore(), topScorer() and printScorecard().

class batsman{
    String name;
    int runs;
    int balls;

    public batsman(String name, int runs, int balls){
        this.name = name;
        this.runs = runs;
        this.balls = balls;
    }
    public double strikeRate(){
        return (runs / balls) * 100;
    }
}

class team{
    batsman[]  b = new batsman[2];

    public void addRuns(int index, int runs){
        b[index].runs += runs;
    }

    public int totalScore(){
        int totalscore = 0;
         for(int i = 0; i < b.length; i++){
            totalscore += b[i].runs;
         }
         return totalscore;
    }
    
    public batsman topScorer(){
        batsman topscorer = b[0];
        for (int i = 0; i < b.length; i++){
            if (topscorer.runs < b[i].runs){
                topscorer = b[i];
            }
        }
        return topscorer;
    }

    public void printScorecard(){
        for(int i = 0; i < b.length; i++){
            System.out.println(" The scorecard are here ");
            System.out.println(b[i].name +" " + b[i].runs);
        }
    }

}
public class cricketScoreboard {
    public static void main(String[] args) {
        team t = new team();

        t.b[0]= new batsman("shubham", 100, 30);
        t.printScorecard();
    }
}
