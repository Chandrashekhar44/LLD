package Design_Patterns.Command_DesignPattern.models;

public class Editor {

    private StringBuilder content = new StringBuilder();

    public void insert(int position, String text){

        content.insert(position, text);

    }

    public String delete(int position,int length){

        String deleted = content.substring(position,position+length);

        content.delete(position, position+length);

        return deleted;

    }

    public String getContent(){
        return content.toString();
    }


    
}
