package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

import javax.swing.JOptionPane;

import model.ThiSinh;
import model.Tinh;
import view.QLSVView;

public class QLSVController implements ActionListener {
	public QLSVView view;
	public QLSVController(QLSVView view) {
		super();
		this.view = view;
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		String actionCommand  = e.getActionCommand();
		//JOptionPane.showMessageDialog(view, "Click " + actionCommand);
		if(actionCommand == "Thêm") {
			view.xoaForm();
			this.view.model.setLuaChon("Thêm");
		}else if(actionCommand == "Lưu") {
			try {
				ThiSinh ts = this.view.thiSinh();
				
				if (this.view.model.getLuaChon().equals("") || this.view.model.getLuaChon().equals("Thêm")) {
					this.view.themThiSinh(ts);
				} else if (this.view.model.getLuaChon().equals("Cập nhật")) {
					//this.view.updateThiSinh(ts);
				} 
			} catch (Exception e1) {
				e1.printStackTrace();
			}
		}
	}

}
