package com.notepad.ui;

import java.awt.*;
import javax.swing.*;

public class NotepadFrame extends JFrame {
  private EditorPanel editorPanel;

  public NotepadFrame() {
    this.editorPanel = new EditorPanel();
    add(editorPanel, BorderLayout.CENTER);

    JMenuBar menuBar = new MenuBar(editorPanel);
    setJMenuBar(menuBar);
  }
}
