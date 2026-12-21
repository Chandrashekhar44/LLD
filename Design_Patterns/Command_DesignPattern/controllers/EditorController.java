package Design_Patterns.Command_DesignPattern.controllers;

import java.util.Stack;

import Design_Patterns.Command_DesignPattern.commands.ICommand;


public class EditorController {
    private Stack<ICommand> history = new Stack<>();

    public void executeCommand(ICommand command){
        command.execute();
        history.push(command);

    }

    public void undo(){
        if(!history.isEmpty()){
            ICommand command = history.pop();
            command.undo();

        }
    }
    
}
