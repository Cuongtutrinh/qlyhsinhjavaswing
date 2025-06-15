/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hocsinh.controller;

/**
 *
 * @author cuong
 */
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.JPanel;
import javax.swing.JLabel;
import hocsinh.view.TrangChuJPanel;
import hocsinh.view.HocsinhJPanel; // Assuming you have this panel
import hocsinh.bean.DanhmucBean;
import hocsinh.view.LichhocJPanel;
import hocsinh.view.LophocJPanel;
import hocsinh.view.ThongkeJPanel;
import hocsinh.view.DiemJPanel;

public class Chuyenmanhinh {
    private JPanel root;
    private String kindSelected ="";
    
    private List<DanhmucBean> listItem= null;

    public Chuyenmanhinh(JPanel root) {
        this.root = root;
    }
    public void setView(JPanel jpnItem, JLabel jlbItem) {
       kindSelected = "TrangChu";
       jpnItem.setBackground(new Color(96, 100, 191));
       jlbItem.setBackground(new Color(96, 100, 191));
      
       root.removeAll();
       root.setLayout(new BorderLayout());
       root.add(new TrangChuJPanel());
       root.validate();
       root.repaint();
    }
    public void setEvent(List<DanhmucBean> listItem) {
     this.listItem = listItem;
     for (DanhmucBean item : listItem) {
           item.getJlb().addMouseListener(new LabelEvent(item.getKind(), item.getJpn(), item.getJlb()));
     }
    }

    class LabelEvent implements MouseListener {

      private JPanel node;
      private String kind;

      private JPanel jpnItem;
      private JLabel jlbItem;

      public LabelEvent(String kind, JPanel jpnItem, JLabel jlbItem) {
           this.kind = kind;
           this.jpnItem = jpnItem;
           this.jlbItem = jlbItem;
      }

      @Override
      public void mouseClicked(MouseEvent e) {
            switch (kind) {
                case "TrangChu":
                    node = new TrangChuJPanel();
                    break;
                case "Hocsinh":
                    node = new HocsinhJPanel();
                    break;
                // more
                case "Lichhoc":
                    node =new LichhocJPanel();
                    break;
                case "Lophoc":
                    node=new LophocJPanel();
                    break;
                case "Thongke":
                    node=new ThongkeJPanel();
                    break;
                case "Diem":
                    node=new DiemJPanel();
                    break;
                default:
                    break;
           }
           root.removeAll();
           root.setLayout(new BorderLayout());
           root.add(node);
           root.validate();
           root.repaint();
           setChangeBackground(kind);
      }

        @Override
      public void mousePressed(MouseEvent e) {
           kindSelected = kind;
           jpnItem.setBackground(new Color(96, 100, 191));
           jlbItem.setBackground(new Color(96, 100, 191));
      }

      @Override
      public void mouseReleased(MouseEvent e) {

      }

      @Override
      public void mouseEntered(MouseEvent e) {
          jpnItem.setBackground(new Color(96, 100, 191));
          jlbItem.setBackground(new Color(96, 100, 191));
      }

      @Override
      public void mouseExited(MouseEvent e) {
          if (!kindSelected.equalsIgnoreCase(kind)) {
                jpnItem.setBackground(new Color(76, 175, 80));
                jlbItem.setBackground(new Color(76, 175, 80));
          }
        }
      private void setChangeBackground(String kind){
          for(DanhmucBean item:listItem){
              if(item.getKind().equalsIgnoreCase(kind)){
                  item.getJpn().setBackground(new Color(96, 100, 191));
                  item.getJlb().setBackground(new Color(96, 100, 191));
              }else{
                  item.getJpn().setBackground(new Color(76, 175, 80));
                  item.getJlb().setBackground(new Color(76, 175, 80));
              }
          }
      }
        

}
}


