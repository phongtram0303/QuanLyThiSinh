package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import model.QLSVModel;
import model.ThiSinh;
import model.Tinh;

import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.Box;
import javax.swing.ButtonGroup;
import javax.swing.border.BevelBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JSeparator;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

import controller.QLSVController;

import javax.swing.JRadioButton;
import java.awt.Button;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Date;
import java.awt.event.ActionEvent;

public class QLSVView extends JFrame {
	public QLSVModel model;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	public JTextField txt_maSV;
	public JTable table;
	public JTextField txt_maSV2;
	public JTextField txt_hoTen;
	public JTextField txt_ngaySinh;
	public JTextField txt_mon1;
	public JTextField txt_mon2;
	public JTextField txt_mon3;

	public JComboBox cbb_queQuan_1;

	public ButtonGroup btnGroup;

	private JRadioButton rdo_nam;

	private JRadioButton rdo_nu;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					QLSVView frame = new QLSVView();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public QLSVView() {
		this.model = new QLSVModel();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 844, 649);
		
		ActionListener action = new QLSVController(this);
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		JMenu mnNewMenu = new JMenu("File");
		menuBar.add(mnNewMenu);
		
		JMenuItem mntmNewMenuItem = new JMenuItem("Open");
		mnNewMenu.add(mntmNewMenuItem);
		
		JMenuItem mntmNewMenuItem_1 = new JMenuItem("Close");
		mnNewMenu.add(mntmNewMenuItem_1);
		
		JMenuItem mntmNewMenuItem_3 = new JMenuItem("Exit");
		mnNewMenu.add(mntmNewMenuItem_3);
		
		JMenu mnNewMenu_1 = new JMenu("About");
		menuBar.add(mnNewMenu_1);
		
		JMenuItem mntmNewMenuItem_2 = new JMenuItem("About me");
		mnNewMenu_1.add(mntmNewMenuItem_2);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lbl_queQuan = new JLabel("Quê quán");
		lbl_queQuan.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lbl_queQuan.setBounds(10, 10, 60, 25);
		contentPane.add(lbl_queQuan);
		
		JLabel lbl_maSinhVien = new JLabel("Mã sinh viên");
		lbl_maSinhVien.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lbl_maSinhVien.setBounds(412, 10, 82, 25);
		contentPane.add(lbl_maSinhVien);
		
		JComboBox cbb_queQUan = new JComboBox();
		ArrayList<Tinh> listTinh = Tinh.getDSTinh();
		cbb_queQUan.addItem("");
		for(Tinh tinh:listTinh) {
			cbb_queQUan.addItem(tinh.getTenTinh());
		}
		
		cbb_queQUan.setBounds(80, 13, 254, 22);
		contentPane.add(cbb_queQUan);
		
		txt_maSV = new JTextField();
		txt_maSV.setBounds(502, 13, 244, 21);
		contentPane.add(txt_maSV);
		txt_maSV.setColumns(10);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(10, 64, 810, 2);
		contentPane.add(separator);
		
		JLabel lbl_queQuan_1 = new JLabel("Danh sách thí sinh");
		lbl_queQuan_1.setToolTipText("");
		lbl_queQuan_1.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lbl_queQuan_1.setBounds(10, 87, 104, 25);
		contentPane.add(lbl_queQuan_1);
		
		table = new JTable();
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
					"M\u00E3 SV", "H\u1ECD t\u00EAn", "Qu\u00EA qu\u00E1n", "Ngày sinh", "Gi\u1EDBi t\u00EDnh", "\u0110i\u1EC3m 1", "\u0110i\u1EC3m 2", "\u0110i\u1EC3m 3"
			}
		));
		
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(10, 122, 810, 178);
		contentPane.add(scrollPane);
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setBounds(10, 324, 810, 2);
		contentPane.add(separator_1);
		
		JLabel lbl_queQuan_1_1 = new JLabel("Thông tin thí sinh");
		lbl_queQuan_1_1.setToolTipText("");
		lbl_queQuan_1_1.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lbl_queQuan_1_1.setBounds(10, 340, 104, 25);
		contentPane.add(lbl_queQuan_1_1);
		
		JLabel lbl_maSinhVien_1 = new JLabel("Mã sinh viên");
		lbl_maSinhVien_1.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lbl_maSinhVien_1.setBounds(10, 375, 82, 25);
		contentPane.add(lbl_maSinhVien_1);
		
		txt_maSV2 = new JTextField();
		txt_maSV2.setColumns(10);
		txt_maSV2.setBounds(100, 379, 244, 21);
		contentPane.add(txt_maSV2);
		
		JLabel lbl_maSinhVien_1_1 = new JLabel("Họ tên");
		lbl_maSinhVien_1_1.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lbl_maSinhVien_1_1.setBounds(10, 414, 82, 25);
		contentPane.add(lbl_maSinhVien_1_1);
		
		txt_hoTen = new JTextField();
		txt_hoTen.setColumns(10);
		txt_hoTen.setBounds(100, 418, 244, 21);
		contentPane.add(txt_hoTen);
		
		JLabel lbl_maSinhVien_1_1_1 = new JLabel("Quê quán");
		lbl_maSinhVien_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lbl_maSinhVien_1_1_1.setBounds(10, 449, 82, 25);
		contentPane.add(lbl_maSinhVien_1_1_1);
		
		JLabel lbl_maSinhVien_1_1_2 = new JLabel("Ngày sinh");
		lbl_maSinhVien_1_1_2.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lbl_maSinhVien_1_1_2.setBounds(10, 484, 82, 25);
		contentPane.add(lbl_maSinhVien_1_1_2);
		
		txt_ngaySinh = new JTextField();
		txt_ngaySinh.setColumns(10);
		txt_ngaySinh.setBounds(100, 488, 244, 21);
		contentPane.add(txt_ngaySinh);
		
		cbb_queQuan_1 = new JComboBox();
		cbb_queQuan_1.addItem("");
		for(Tinh tinh:listTinh) {
			cbb_queQuan_1.addItem(tinh.getTenTinh());
		}
		
		cbb_queQuan_1.setBounds(100, 452, 244, 22);
		contentPane.add(cbb_queQuan_1);
		
		JLabel lbl_maSinhVien_1_1_3 = new JLabel("Môn 1");
		lbl_maSinhVien_1_1_3.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lbl_maSinhVien_1_1_3.setBounds(412, 414, 82, 25);
		contentPane.add(lbl_maSinhVien_1_1_3);
		
		txt_mon1 = new JTextField();
		txt_mon1.setColumns(10);
		txt_mon1.setBounds(502, 418, 244, 21);
		contentPane.add(txt_mon1);
		
		JLabel lbl_maSinhVien_1_1_3_1 = new JLabel("Môn 2");
		lbl_maSinhVien_1_1_3_1.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lbl_maSinhVien_1_1_3_1.setBounds(412, 449, 82, 25);
		contentPane.add(lbl_maSinhVien_1_1_3_1);
		
		txt_mon2 = new JTextField();
		txt_mon2.setColumns(10);
		txt_mon2.setBounds(502, 453, 244, 21);
		contentPane.add(txt_mon2);
		
		JLabel lbl_maSinhVien_1_1_3_2 = new JLabel("Môn 3");
		lbl_maSinhVien_1_1_3_2.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lbl_maSinhVien_1_1_3_2.setBounds(412, 484, 82, 25);
		contentPane.add(lbl_maSinhVien_1_1_3_2);
		
		txt_mon3 = new JTextField();
		txt_mon3.setColumns(10);
		txt_mon3.setBounds(502, 488, 244, 21);
		contentPane.add(txt_mon3);
		
		rdo_nam = new JRadioButton("Nam");
		rdo_nam.setBounds(502, 378, 82, 20);
		rdo_nam.addActionListener(action);
		contentPane.add(rdo_nam);
		
		rdo_nu = new JRadioButton("Nữ");
		rdo_nu.setBounds(603, 378, 82, 20);
		rdo_nu.addActionListener(action);
		contentPane.add(rdo_nu);
		
		btnGroup = new ButtonGroup();
		btnGroup.add(rdo_nam);
		btnGroup.add(rdo_nu);
		
		JLabel lbl_maSinhVien_1_1_3_3 = new JLabel("Giới tính");
		lbl_maSinhVien_1_1_3_3.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lbl_maSinhVien_1_1_3_3.setBounds(412, 375, 82, 25);
		contentPane.add(lbl_maSinhVien_1_1_3_3);
		
		JButton btn_them = new JButton("Thêm");
		btn_them.addActionListener(action);
		btn_them.setBounds(10, 533, 119, 30);
		contentPane.add(btn_them);
		
		JButton btn_xoa = new JButton("Xóa");
		btn_xoa.addActionListener(action);
		btn_xoa.setBounds(175, 533, 119, 30);
		contentPane.add(btn_xoa);
		
		JButton btn_capNhat = new JButton("Cập nhật");
		btn_capNhat.addActionListener(action);
		btn_capNhat.setBounds(353, 533, 119, 30);
		contentPane.add(btn_capNhat);
		
		JButton btn_luu = new JButton("Lưu");
		btn_luu.addActionListener(action);
		btn_luu.setBounds(526, 533, 119, 30);
		contentPane.add(btn_luu);
		
		JButton btn_huy = new JButton("Hủy");
		btn_huy.addActionListener(action);
		btn_huy.setBounds(701, 533, 119, 30);
		contentPane.add(btn_huy);

		this.setVisible(true);
	}
	
	public ThiSinh thiSinh() {
		try {
			int maSV = Integer.valueOf(this.txt_maSV2.getText());
			String tenSV = this.txt_hoTen.getText();
			int queQuan = this.cbb_queQuan_1.getSelectedIndex();
			Tinh tinh = Tinh.getTinhByID(queQuan);
			Date ngaySinh = new Date(this.txt_ngaySinh.getText());
			boolean gioiTinh = true;
			// System.out.println(chonGioiTinh);
			if (this.getRdo_nam().isSelected()) {
				gioiTinh = true;
			} else if (this.getRdo_nu().isSelected()) {
				gioiTinh = false;
			}else {
				throw new RuntimeException("Chua du du lieu");
			}
			int mon1 = Integer.valueOf(this.txt_mon1.getText());
			int mon2 = Integer.valueOf(this.txt_mon2.getText());
			int mon3 = Integer.valueOf(this.txt_mon3.getText());
			return new ThiSinh(maSV, tenSV, tinh, ngaySinh, gioiTinh, mon1, mon2, mon3);
			
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Lỗi");
			throw e;
		}

	}
	
	public JRadioButton getRdo_nam() {
		return rdo_nam;
	}

	public void setRdo_nam(JRadioButton rdo_nam) {
		this.rdo_nam = rdo_nam;
	}

	public JRadioButton getRdo_nu() {
		return rdo_nu;
	}

	public void setRdo_nu(JRadioButton rdo_nu) {
		this.rdo_nu = rdo_nu;
	}

	public void xoaForm() {
		txt_hoTen.setText("");
		txt_maSV2.setText("");
		txt_ngaySinh.setText("");
		txt_mon1.setText("");
		txt_mon2.setText("");
		txt_mon3.setText("");
		cbb_queQuan_1.setSelectedIndex(-1);
		if(btnGroup != null) {
			btnGroup.clearSelection();
		}	
	}
	
	public void themThiSinh(ThiSinh ts) {
		this.model.insert(ts);
		DefaultTableModel model = (DefaultTableModel) table.getModel();
		model.addRow(new Object[]{
				ts.getMaThiSinh()+"",
				ts.getTenThiSinh(),
				ts.getQueQuan().getTenTinh(),
				ts.getNgaySinh().getDate() + "/" + (ts.getNgaySinh().getMonth() + 1) + "/" + (ts.getNgaySinh().getYear() + 1900),
				(ts.getGioiTinh()==true?"Nam":"Nữ").toString(),
				ts.getDiem1()+"",
				ts.getDiem2()+"",
				ts.getDiem3()+"",
		});
		
	}

	public void capNhatThiSinh(ThiSinh ts) {
		// TODO Auto-generated method stub
		
	}
}
