package backend;

public class PredictionEngine {

    public static String predictStage(int mmse){

        if(mmse >= 27){
            return "Normal";
        }

        else if(mmse >= 21){
            return "Mild Cognitive Impairment";
        }

        else if(mmse >= 10){
            return "Moderate Alzheimer";
        }

        else{
            return "Severe Alzheimer";
        }

    }

}