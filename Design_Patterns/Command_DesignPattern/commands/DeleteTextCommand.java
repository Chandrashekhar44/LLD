package Design_Patterns.Command_DesignPattern.commands;

import Design_Patterns.Command_DesignPattern.models.Editor;

public class DeleteTextCommand  implements  ICommand{

    private Editor editor;
    private int position;
    private int length;
    private String deleteText;

    public DeleteTextCommand(Editor editor,int position,int length){
        this.editor = editor;
        this.position = position;
        this.length = length;

    }

    @Override
    public void execute(){
        deleteText = editor.delete(position, length);
    }

    @Override
    public void undo(){
        editor.insert(position, deleteText);
    }

    
}
