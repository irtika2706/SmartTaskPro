package components;

import dao.TaskDAO;
import model.Task;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class TaskTable extends JPanel {

    private JTable table;
    private DefaultTableModel model;

    public TaskTable() {

        setLayout(new BorderLayout());
        setBackground(new Color(245,247,250));

        String[] columns={
                "ID",
                "Task",
                "Category",
                "Priority",
                "Status",
                "Due Date"
        };

        model=new DefaultTableModel(columns,0){

            @Override
            public boolean isCellEditable(int row,int column){
                return false;
            }

        };

        table=new JTable(model);

        table.setRowHeight(35);
        table.setFont(new Font("Segoe UI",Font.PLAIN,14));
        table.setSelectionBackground(new Color(187,222,251));
        table.setSelectionForeground(Color.BLACK);
        table.setGridColor(new Color(230,230,230));

        table.getTableHeader().setBackground(new Color(33,150,243));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Segoe UI",Font.BOLD,15));
        table.getTableHeader().setReorderingAllowed(false);

        // Center renderer

        DefaultTableCellRenderer center=new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);

        table.getColumnModel().getColumn(0).setCellRenderer(center);
        table.getColumnModel().getColumn(2).setCellRenderer(center);
        table.getColumnModel().getColumn(5).setCellRenderer(center);

        // Priority Renderer

        table.getColumnModel().getColumn(3).setCellRenderer(new DefaultTableCellRenderer(){

            @Override
            public Component getTableCellRendererComponent(
                    JTable table,Object value,
                    boolean isSelected,
                    boolean hasFocus,
                    int row,int column){

                JLabel label=(JLabel)super.getTableCellRendererComponent(
                        table,value,isSelected,hasFocus,row,column);

                label.setHorizontalAlignment(SwingConstants.CENTER);

                String priority=value.toString();

                if(priority.equalsIgnoreCase("High")){

                    label.setForeground(Color.RED);

                }else if(priority.equalsIgnoreCase("Medium")){

                    label.setForeground(new Color(255,140,0));

                }else{

                    label.setForeground(new Color(0,128,0));

                }

                return label;

            }

        });

        // Status Renderer

        table.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer(){

            @Override
            public Component getTableCellRendererComponent(
                    JTable table,Object value,
                    boolean isSelected,
                    boolean hasFocus,
                    int row,int column){

                JLabel label=(JLabel)super.getTableCellRendererComponent(
                        table,value,isSelected,hasFocus,row,column);

                label.setHorizontalAlignment(SwingConstants.CENTER);

                String status=value.toString();

                if(status.equalsIgnoreCase("Completed")){

                    label.setForeground(new Color(34,139,34));

                }else{

                    label.setForeground(new Color(255,140,0));

                }

                return label;

            }

        });

        JScrollPane scrollPane=new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        add(scrollPane,BorderLayout.CENTER);

        loadTasks();

    }

    public void loadTasks(){

        TaskDAO dao=new TaskDAO();

        loadTasks(dao.getAllTasks());

    }

    public void loadTasks(ArrayList<Task> tasks){

        model.setRowCount(0);

        for(Task task:tasks){

            model.addRow(new Object[]{
                    task.getId(),
                    task.getTask(),
                    task.getCategory(),
                    task.getPriority(),
                    task.getStatus(),
                    task.getDueDate()
            });

        }

    }

    public void refreshTable(){

        loadTasks();

    }

    public int getSelectedTaskId(){

        int row=table.getSelectedRow();

        if(row==-1){

            return -1;

        }

        return Integer.parseInt(model.getValueAt(row,0).toString());

    }

    public Task getSelectedTask(){

        int row=table.getSelectedRow();

        if(row==-1){

            return null;

        }

        return new Task(
                Integer.parseInt(model.getValueAt(row,0).toString()),
                model.getValueAt(row,1).toString(),
                model.getValueAt(row,2).toString(),
                model.getValueAt(row,3).toString(),
                model.getValueAt(row,4).toString(),
                model.getValueAt(row,5).toString()
        );

    }

    public JTable getTable(){

        return table;

    }

    public DefaultTableModel getModel(){

        return model;

    }

}