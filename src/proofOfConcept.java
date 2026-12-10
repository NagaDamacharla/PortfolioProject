import java.util.Map;

public class proofOfConcept {

    public proofOfConcept()

    {

        enum progress{
            inProgress,
            Completed,
            Unread,
            Rereading;

        }

    public void add(Map.Pair<String s, progress prog>)
        {
            for(int i = 0; i < this.length; i++)
            {
                if(this[i].key().equals(""))
                {
                    this[i] = Map.Pair<s, prog>;
                }
            }
        }

        public Map.Pair<String, enum>

    donate(String s)
        {
            Map.Pair<String, enum> donated;
            for(int i = 0; i < this.length; i++)
            {
                if(this[i].key().equals(s))
                {
                    donated = this[i];
                    for(int c = i+1; c <this.length; c++)
                    {
                        this[c-1] = this.[c];
                    }
                    this[this.length-1] = null;

                }
            }
            return donated;
        }

    public boolean contains(String s) {
        boolean contained = false;
        for (int i = 0; i < this.length; i++) {
            if (this[i].key().equals(s)) {
                contained = true;
            }
        }
        return contained;
    }

    public static void main(String[] args) {

        Map.Pair<String, Progress>[] shelf = new Map.Pair<String, Progress>[10];
        shelf.add(<"Moby Dick", Progress.Unread>);
        shelf.contains("Moby Dick");
        Map.Pair<String, Progress> donated = shelf.donate("Moby Dick");

    }

}