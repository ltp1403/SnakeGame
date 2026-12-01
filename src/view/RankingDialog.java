package view;

import java.awt.*;
import java.util.List;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import controller.ScoreDAO;
import model.ScoreRecord;

public class RankingDialog extends JDialog {
	private static final long serialVersionUID= 1L;
	
	private final ScoreDAO dao;
	private final DefaultTableModel model= new DefaultTableModel(
			new String[] {"ID", "Nguoi choi", "Diem", "Do dai", "So moi", "Thoi gian"}, 0) {
		private static final long serialVersionUID= 1L;
		
		@Override
		public boolean isCellEditable(int r, int c) {
			return false;
		}
	};
	private final JTable table= new JTable(model);
	private final JTextField txtSearch= new JTextField(15);
	
	public RankingDialog(JFrame owner, ScoreDAO dao) {
		super(owner, "Bang xep hang", true);
		this.dao=dao;
		
		JButton btnSearch= new JButton("Tim");
		JButton btnAll= new JButton("Tat ca");
		JButton btnEdit= new JButton("Sua ten");
		JButton btnDelete= new JButton("Xoa");
		
		btnSearch.addActionListener(e -> load(txtSearch.getText().trim()));
		btnAll.addActionListener(e -> { txtSearch.setText(""); load(""); });
		btnEdit.addActionListener(e -> editSelected());
		btnDelete.addActionListener(e -> deleteSelected());
		
		JPanel top= new JPanel(new FlowLayout(FlowLayout.LEFT));
		top.add(new JLabel("Ten:"));
		top.add(txtSearch);
		top.add(btnSearch);
		top.add(btnAll);
		
		JPanel botton= new JPanel(new FlowLayout(FlowLayout.RIGHT));
		botton.add(btnEdit);
		botton.add(btnDelete);
		
		setLayout(new BorderLayout());
		add(top, BorderLayout.NORTH);
		add(new JScrollPane(table), BorderLayout.CENTER);
		add(botton, BorderLayout.SOUTH);
		
		setSize(650, 400);
		setLocationRelativeTo(owner);
		load("");
	}
	private void load(String keyword) {
		model.setRowCount(0);
		List<ScoreRecord> list= dao.search(keyword);
		for (ScoreRecord r: list) {
			model.addRow(new Object[] {r.getId(), r.getPlayerName(), r.getScore(),
					r.getLength(), r.getFoodEaten(), r.getPlayedAt()});
		}
	}
	private void editSelected() {
		int row= table.getSelectedRow();
		if (row<0) {
			JOptionPane.showMessageDialog(this, "Hay chon mot dong");
			return;
		}
		int id= (int) model.getValueAt(row, 0);
		String old= (String) model.getValueAt(row, 1);
		String name= JOptionPane.showInputDialog(this, "Ten moi:", old);
		if (name!= null && !name.trim().isEmpty()) {
			dao.updatePlayer(id, name.trim());
			load(txtSearch.getText().trim());
		}
	}
	private void deleteSelected() {
		int row= table.getSelectedRow();
		if (row<0) {
			JOptionPane.showMessageDialog(this, "Hay chon mot dong");
			return;
		}
		int id= (int) model.getValueAt(row, 0);
		if (JOptionPane.showConfirmDialog(this, "Xoa dong nay", "Xac nhan",
				JOptionPane.YES_NO_CANCEL_OPTION)==JOptionPane.YES_OPTION) {
			dao.delete(id);
			load(txtSearch.getText().trim());
		}
	}
}
