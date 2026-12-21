package Design_Patterns.Command_DesignPattern.commands;

import Design_Patterns.Command_DesignPattern.models.Editor;

public class InsertTextCommand implements ICommand{

    private Editor editor;
    private int position;
    private String text;

    public InsertTextCommand(Editor editor,int position,String text){
        this.editor = editor;
        this.position = position;
        this.text = text;

    }

    @Override
    public void execute(){

        editor.insert(position, text);

    }

    @Override 
    public void undo(){
        editor.delete(position, text.length());



    }




    
}
