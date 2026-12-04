/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.time.temporal.Temporal;
import java.util.ArrayList;
import java.util.Collections;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JTextField;
import modelo.Time;

/**
 *
 * @author Discentes
 */
public class ControladorTime {
    JTextField jTextField1, jTextField2, jTextField3, jTextField4;
    JList<String> jList;
    JButton jButton1, jButton2;
    
    ArrayList<Time> listaTime = new ArrayList<>();
    DefaultListModel<String> defaultListModel;
    
    int index;

    public ControladorTime(JTextField jTextField1, JTextField jTextField2, JTextField jTextField3, JTextField jTextField4, JList<String> jList, JButton jButton1, JButton jButton2) {
        this.jTextField1 = jTextField1;
        this.jTextField2 = jTextField2;
        this.jTextField3 = jTextField3;
        this.jTextField4 = jTextField4;
        this.jList = jList;
        this.jButton1 = jButton1;
        this.jButton2 = jButton2;
        limpar();
       
    }
    
    public void salvarEditar(){
        
        int id = Integer.parseInt(
                jTextField1.getText()
        );
        
        String nome = jTextField2.getText();
        String telefone = jTextField3.getText();
        String cpf = jTextField4.getText();
        
        Time time = new Time(id, nome, telefone, cpf);
        
        String textoBotao = jButton1.getText();
        
        if ( textoBotao.compareToIgnoreCase("Salvar") == 0 ){
            listaTime.add(time);
        }else{
            listaTime.set(index, time);
        } 
        
        carregarLista();
        limpar();
    }
    
    public void carregarLista(){
        defaultListModel = new DefaultListModel<>();
        ArrayList<String> listaAtualizada = new ArrayList<>();
        
        for (Time time : listaTime){
            listaAtualizada.add(time.id + " - " + time.nome);
        }
        
        Collections.sort(listaAtualizada);
        defaultListModel.addAll(listaAtualizada);
        jList.setModel(defaultListModel);
        
    }
    
    public void limpar(){
        jTextField1.setText(gerarId()+ "");
        jTextField2.setText("");
        jTextField3.setText("");
        jTextField4.setText("");
        jButton1.setText("Salvar");
    }

    public void selecionarTime(){
        String selecionado = jList.getSelectedValue();
        if (selecionado == null){
            return;
        }
        
        index=0;
        
        for ( Time time : listaTime ){
            String temp = time.id + " - " + time.nome;
            
            if ( temp.compareToIgnoreCase(selecionado) == 0 ){
                jTextField1.setText(time.id + "");
                jTextField2.setText(time.nome);
                jTextField3.setText(time.telefone);
                jTextField4.setText(time.cpf);
                jButton1.setText("Editar");
                
                break;
            }
        }
        
        index++;
        
    }
    
    public int gerarId(){
        if(listaTime.isEmpty()){
            return 1;
        }
        
        Time ultimo = listaTime.get(listaTime.size() - 1);
        
        return ultimo.id + 1;
    }
    
}
