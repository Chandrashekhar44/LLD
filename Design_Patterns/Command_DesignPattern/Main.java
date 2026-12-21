package Design_Patterns.Command_DesignPattern;

import Design_Patterns.Command_DesignPattern.commands.DeleteTextCommand;
import Design_Patterns.Command_DesignPattern.commands.ICommand;
import Design_Patterns.Command_DesignPattern.commands.InsertTextCommand;
import Design_Patterns.Command_DesignPattern.controllers.EditorController;
import Design_Patterns.Command_DesignPattern.models.Editor;

public class Main {

    public static void main(String[] args) {

        Editor editor = new Editor();

        EditorController controller =
            new EditorController();

        ICommand insert1 =
            new InsertTextCommand(
                editor, 0, "Hello "
            );

        ICommand insert2 =
            new InsertTextCommand(
                editor, 6, "Java "
            );

        ICommand insert3 =
            new InsertTextCommand(
                editor, 11, "World"
            );

        controller.executeCommand(insert1);
        controller.executeCommand(insert2);
        controller.executeCommand(insert3);

        System.out.println(editor.getContent());

        ICommand delete =
            new DeleteTextCommand(
                editor, 6, 5
            );

        controller.executeCommand(delete);

        System.out.println(editor.getContent());

        controller.undo();

        System.out.println(editor.getContent());

        controller.undo();
        controller.undo();

        System.out.println(editor.getContent());
    }
}
