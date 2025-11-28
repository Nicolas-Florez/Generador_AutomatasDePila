package com.automatas;

import Vista.MainView;
import Modelo.GeneradorPDA;
import Control.MainController;

import javax.swing.UIManager;

public class MainApp {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            MainView view = new MainView();
            GeneradorPDA generador = new GeneradorPDA();
            new MainController(view, generador);
            view.setVisible(true);
        });
    }
}

