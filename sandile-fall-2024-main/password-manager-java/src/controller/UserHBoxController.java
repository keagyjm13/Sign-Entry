package controller;

import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import user.InternetAccount;
import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;

public class UserHBoxController extends HBox 
{
    private InternetAccount internetAccount;

    public void initialize(InternetAccount internetAccount) 
	{
        this.internetAccount = internetAccount;
    }

    @FXML
    public void copyUsernameButtonOnAction() 
	{
        copy(internetAccount.getUserName());
    }

    @FXML
    public void copyPasswordButtonOnAction() 
	{
        copy(internetAccount.getPassword());
    }

    @FXML
    private void buttonOnEnter(MouseEvent event) 
	{
        // Optional: Add hover effect
    }

    @FXML
    private void buttonOnExit(MouseEvent event) 
	{
        // Optional: Remove hover effect
    }

    private void copy(String string) 
	{
        Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
        clipboard.setContents(new StringSelection(string), null);
    }
}
