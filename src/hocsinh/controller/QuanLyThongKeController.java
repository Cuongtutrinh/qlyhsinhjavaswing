/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hocsinh.controller;

/**
 *
 * @author cuong
 */
import hocsinh.bean.HocKyBean;
import hocsinh.bean.LopHocBean;
import hocsinh.services.ThongKeService;
import hocsinh.services.ThongKeServiceImpl;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.util.List;
import javax.swing.JPanel;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.gantt.Task;
import org.jfree.data.gantt.TaskSeries;
import org.jfree.data.gantt.TaskSeriesCollection;
import org.jfree.data.time.SimpleTimePeriod;

public class QuanLyThongKeController {
    private ThongKeService thongKeService = null;

    public QuanLyThongKeController() {
        this.thongKeService = new ThongKeServiceImpl();
    }
    
     public void setDataToChart(JPanel jpnItem) {
        List<LopHocBean> listItem = thongKeService.getListByLopHoc();

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        if (listItem != null) {
            for (LopHocBean item : listItem) {
                dataset.addValue(item.getSo_luong_hoc_sinh(), "Học sinh", item.getLop_hoc());
            }
        }

        JFreeChart barChart = ChartFactory.createBarChart(
                "Biểu đồ thống kê số lượng học sinh trong 1 lớp".toUpperCase(),
                "Lớp học".toUpperCase(), "Số lượng".toUpperCase(),
                dataset, PlotOrientation.VERTICAL, false, true, false);

        ChartPanel chartPanel = new ChartPanel(barChart);
        chartPanel.setPreferredSize(new Dimension(jpnItem.getWidth(), 321));

        jpnItem.removeAll();
        jpnItem.setLayout(new CardLayout());
        jpnItem.add(chartPanel);
        jpnItem.validate();
        jpnItem.repaint();
    }
    
    public void setDataToChart2(JPanel jpnItem) {
        List<HocKyBean> listItem = thongKeService.getListByHocKy();
        if (listItem != null){
             TaskSeriesCollection ds = new TaskSeriesCollection();
             JFreeChart ganttChart = ChartFactory.createGanttChart(
                "BIỂU ĐỒ THEO DÕI TÌNH TRẠNG HỌC KỲ".toUpperCase(),
                "Học kỳ".toUpperCase(), "Thời gian".toUpperCase(), ds, true, false, false
             );

            TaskSeries taskSeries;
            Task task;
            for (HocKyBean item : listItem) {
                taskSeries = new TaskSeries(item.getTenhocky());
                task = new Task(item.getTenhocky(), new SimpleTimePeriod(item.getNgaybatdau(), item.getNgayketthuc()));
                taskSeries.add(task);
                ds.add(taskSeries);
            }
        
            ChartPanel chartPanel = new ChartPanel(ganttChart);
            chartPanel.setPreferredSize(new Dimension(jpnItem.getWidth(), 321));

            jpnItem.removeAll();
            jpnItem.setLayout(new CardLayout());
            jpnItem.add(chartPanel);
            jpnItem.validate();
            jpnItem.repaint(); }
    }
     
}
