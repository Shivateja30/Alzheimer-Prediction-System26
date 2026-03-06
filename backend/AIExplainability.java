package backend;

public class AIExplainability {

    public static String explain(int mmse,int sleep,int heart){

        String explanation = "";

        explanation += "MMSE score strongly influenced prediction. ";

        if(sleep < 5)
            explanation += "Low sleep rate increases dementia risk. ";

        if(heart > 100)
            explanation += "High heart rate affects brain health.";

        return explanation;
    }

}