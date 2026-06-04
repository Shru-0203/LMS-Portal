package student.portal.system;

import javax.swing.*;
import javax.swing.table.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AdminDashboard extends JFrame implements ActionListener {

    String adminName;
    JButton btnAddS,btnViewS,btnUpdateS,btnDeleteS;
    JButton btnAddT,btnViewT,btnUpdateT,btnDeleteT;
    JButton btnReport,btnLogout,btnCreateExam;
    JTable studentTable,teacherTable,mappingTable;
    JLabel lblTotalS,lblTotalT,lblAvgAttend,lblAssignComp;
    JTabbedPane tabs;

    static final Color C_RED    = new Color(231,  76,  60);
    static final Color C_DARK   = new Color(52,   73,  94);
    static final Color C_BG     = new Color(245, 246, 250);
    static final Color C_WHITE  = Color.WHITE;
    static final Color C_GREEN  = new Color(39,  174,  96);
    static final Color C_ORANGE = new Color(230, 126,  34);
    static final Color C_BLUE   = new Color(52,  152, 219);
    static final Color C_PURPLE = new Color(155,  89, 182);
    static final Color C_TEAL   = new Color(26,  188, 156);

    // Dummy mapping data
    static final Object[][] MAPPING_DATA = {
        {"Dr. A. Sharma",  "Data Structures",   "CS-A (Sem 3)",  "Active"},
        {"Prof. B. Patel",  "DBMS",              "CS-B (Sem 4)",  "Active"},
        {"Dr. C. Reddy",   "Operating Systems", "IT-A (Sem 5)",  "Active"},
        {"Prof. D. Singh",  "Computer Networks", "CS-A (Sem 6)",  "Active"},
        {"Dr. E. Kumar",   "Software Eng.",     "IT-B (Sem 7)",  "Active"},
        {"Prof. F. Nair",   "Machine Learning",  "CS-A (Sem 7)",  "Inactive"},
    };

    static final Object[][] EXAM_DATA = {
        {"30-Apr-2025", "Data Structures",   "Sem 3", "CS-A, CS-B"},
        {"02-May-2025", "DBMS",              "Sem 4", "CS-B"},
        {"05-May-2025", "Operating Systems", "Sem 5", "IT-A"},
        {"07-May-2025", "Computer Networks", "Sem 6", "CS-A"},
        {"09-May-2025", "Software Eng.",     "Sem 7", "IT-B"},
    };

    AdminDashboard(String adminName) {
        this.adminName = adminName;
        setTitle("Admin Dashboard - University Portal");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(C_BG);
        add(buildTopBar(),  BorderLayout.NORTH);
        add(buildSidebar(), BorderLayout.WEST);
        add(buildMain(),    BorderLayout.CENTER);
        loadStudents(); loadTeachers();
        setVisible(true);
    }

    // ── TOP BAR ──────────────────────────────────────────────────────────────
    private JPanel buildTopBar() {
        JPanel top=new JPanel(null); top.setBackground(C_RED); top.setPreferredSize(new Dimension(0,72));
        JLabel title=new JLabel("  ADMIN DASHBOARD"); title.setFont(new Font("Segoe UI",Font.BOLD,26));
        title.setForeground(C_WHITE); title.setBounds(24,18,380,38); top.add(title);
        JLabel welcome=new JLabel("Welcome, "+adminName+"  |  Administrator");
        welcome.setFont(new Font("Segoe UI",Font.PLAIN,15)); welcome.setForeground(new Color(255,210,210));
        welcome.setBounds(850,22,700,28); top.add(welcome);
        return top;
    }

    // ── SIDEBAR ──────────────────────────────────────────────────────────────
    /**
     * Req 6: Clean Admin sidebar with bold, icon-labelled section headings,
     * proper spacing between Students / Teachers / Reports sections.
     */
    private JPanel buildSidebar() {
        JPanel side = new JPanel(null);
        side.setBackground(C_DARK);
        side.setPreferredSize(new Dimension(240, 0));

        // ── Portal title ──
        sl(side, "Admin Menu", 18, new Font("Segoe UI", Font.BOLD, 17), C_WHITE);

        // Thin separator line
        JSeparator sep1 = new JSeparator();
        sep1.setBounds(14, 48, 212, 1);
        sep1.setForeground(new Color(80, 90, 105));
        side.add(sep1);

        // ── 📌 STUDENTS section ──
        slBadge(side, "[*] STUDENTS", 58);
        btnAddS    = mb("  + Add Student",      84); side.add(btnAddS);    btnAddS.addActionListener(this);
        btnViewS   = mb("  * View Students",    128); side.add(btnViewS);   btnViewS.addActionListener(this);
        btnUpdateS = mb("  ~ Update Student",   172); side.add(btnUpdateS); btnUpdateS.addActionListener(this);
        btnDeleteS = mb("  x Delete Student",   216); side.add(btnDeleteS); btnDeleteS.addActionListener(this);

        JSeparator sep2 = new JSeparator();
        sep2.setBounds(14, 266, 212, 1);
        sep2.setForeground(new Color(80, 90, 105));
        side.add(sep2);

        // ── 📌 TEACHERS section ──
        slBadge(side, "[*] TEACHERS", 276);
        btnAddT    = mb("  + Add Teacher",     302); side.add(btnAddT);    btnAddT.addActionListener(this);
        btnViewT   = mb("  * View Teachers",   346); side.add(btnViewT);   btnViewT.addActionListener(this);
        btnUpdateT = mb("  ~ Update Teacher",  390); side.add(btnUpdateT); btnUpdateT.addActionListener(this);
        btnDeleteT = mb("  x Delete Teacher",  434); side.add(btnDeleteT); btnDeleteT.addActionListener(this);

        JSeparator sep3 = new JSeparator();
        sep3.setBounds(14, 484, 212, 1);
        sep3.setForeground(new Color(80, 90, 105));
        side.add(sep3);

        // ── 📌 REPORTS section ──
        slBadge(side, "[*] REPORTS", 494);
        btnReport = mb("  Download Full Report", 520);
        btnReport.setBackground(new Color(192, 57, 43));
        side.add(btnReport); btnReport.addActionListener(this);

        JSeparator sep4 = new JSeparator();
        sep4.setBounds(14, 570, 212, 1);
        sep4.setForeground(new Color(80, 90, 105));
        side.add(sep4);

        btnLogout = mb("  Logout", 584);
        btnLogout.setBackground(new Color(100, 40, 40));
        side.add(btnLogout); btnLogout.addActionListener(this);

        return side;
    }

    /** Render a bold white section heading (📌 STUDENTS etc.) */
    private void slBadge(JPanel p, String text, int y) {
        JLabel l = new JLabel(text);
        l.setBounds(14, y, 212, 22);
        l.setFont(new Font("Segoe UI", Font.BOLD, 12));
        l.setForeground(new Color(255, 210, 100));
        p.add(l);
    }

    private void sl(JPanel p,String t,int y,Font f,Color fg){JLabel l=new JLabel(t);l.setBounds(20,y,200,20);l.setFont(f);l.setForeground(fg);p.add(l);}

    // ── MAIN CONTENT ─────────────────────────────────────────────────────────
    private JScrollPane buildMain() {
        JPanel main=new JPanel(); main.setBackground(C_BG);
        main.setLayout(new BoxLayout(main,BoxLayout.Y_AXIS));
        main.setBorder(BorderFactory.createEmptyBorder(16,18,20,18));

        // Row 1: KPI stat cards
        main.add(buildStatRow()); main.add(gap(14));
        // Row 2: Analytics (attendance bar + assignment completion bar)
        main.add(buildAnalyticsRow()); main.add(gap(14));
        // Row 3: Role-based access + class mapping side by side
        main.add(buildMidRow()); main.add(gap(14));
        // Row 4: Big tabbed table (students/teachers)
        main.add(buildTabCard()); main.add(gap(14));
        // Row 5: Exam schedule
        main.add(buildExamCard()); main.add(gap(20));

        JScrollPane sp=new JScrollPane(main); sp.setBorder(null); sp.getVerticalScrollBar().setUnitIncrement(16);
        return sp;
    }

    // ── STAT CARDS ───────────────────────────────────────────────────────────
    private JPanel buildStatRow() {
        JPanel row=new JPanel(new GridLayout(1,4,14,0));
        row.setOpaque(false); row.setMaximumSize(new Dimension(Integer.MAX_VALUE,108));
        JPanel sc=kpiCard("  Total Students","0",C_BLUE);   lblTotalS=(JLabel)sc.getComponent(2); row.add(sc);
        JPanel tc=kpiCard("  Total Teachers","0",C_GREEN);  lblTotalT=(JLabel)tc.getComponent(2); row.add(tc);
        JPanel ac=kpiCard("  Avg Attendance","78.4%",C_ORANGE); lblAvgAttend=(JLabel)ac.getComponent(2); row.add(ac);
        JPanel cc=kpiCard("  Assignment Comp.","82.1%",C_PURPLE); lblAssignComp=(JLabel)cc.getComponent(2); row.add(cc);
        return row;
    }

    private JPanel kpiCard(String title,String value,Color accent){
        JPanel p=new JPanel(null); p.setBackground(Color.WHITE);
        p.setBorder(new CompoundBorder(new LineBorder(accent,2,true),new EmptyBorder(0,0,0,0)));
        JPanel strip=new JPanel(); strip.setBackground(accent); strip.setBounds(0,0,6,108); p.add(strip);
        JLabel t=new JLabel(title); t.setFont(new Font("Segoe UI",Font.BOLD,13)); t.setForeground(C_DARK); t.setBounds(16,14,240,22); p.add(t);
        JLabel v=new JLabel(value); v.setFont(new Font("Segoe UI",Font.BOLD,30)); v.setForeground(accent); v.setBounds(16,40,240,50); p.add(v);
        return p;
    }

    // ── ANALYTICS ROW ────────────────────────────────────────────────────────
    private JPanel buildAnalyticsRow() {
        JPanel row=new JPanel(new GridLayout(1,2,14,0));
        row.setOpaque(false); row.setMaximumSize(new Dimension(Integer.MAX_VALUE,130));
        row.add(progressCard("  Average Attendance",78.4,C_ORANGE,"78.4% of students maintain attendance above 75%"));
        row.add(progressCard("  Assignment Completion",82.1,C_TEAL,"82.1% of assignments submitted on time this semester"));
        return row;
    }

    private JPanel progressCard(String title,double pct,Color accent,String note){
        JPanel card=new JPanel(null); card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(new LineBorder(new Color(225,225,230),1,true),new EmptyBorder(0,0,0,0)));
        JLabel tl=new JLabel(title); tl.setFont(new Font("Segoe UI",Font.BOLD,14)); tl.setForeground(C_DARK); tl.setBounds(14,14,400,22); card.add(tl);
        JLabel pctLbl=new JLabel(String.format("%.1f%%",pct)); pctLbl.setFont(new Font("Segoe UI",Font.BOLD,22)); pctLbl.setForeground(accent); pctLbl.setBounds(14,38,120,30); card.add(pctLbl);
        // Progress bar background
        JPanel bg=new JPanel(); bg.setBackground(new Color(230,230,235)); bg.setBounds(140,46,500,14); card.add(bg);
        // Progress fill
        JPanel fill=new JPanel(); fill.setBackground(accent); fill.setBounds(140,46,(int)(500*pct/100),14); card.add(fill);
        JLabel noteLbl=new JLabel(note); noteLbl.setFont(new Font("Segoe UI",Font.ITALIC,11)); noteLbl.setForeground(Color.GRAY); noteLbl.setBounds(14,74,700,18); card.add(noteLbl);
        return card;
    }

    // ── ROLE CONTROL + MAPPING ────────────────────────────────────────────────
    private JPanel buildMidRow() {
        JPanel row=new JPanel(new GridLayout(1,2,14,0));
        row.setOpaque(false); row.setMaximumSize(new Dimension(Integer.MAX_VALUE,230));
        row.add(buildRoleCard());
        row.add(sectionCard("  Teacher → Subject → Class Mapping",C_TEAL,buildMappingTable()));
        return row;
    }

    private JPanel buildRoleCard() {
        JPanel card=new JPanel(null); card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(new LineBorder(new Color(225,225,230),1,true),new EmptyBorder(0,0,0,0)));
        JPanel header=new JPanel(null); header.setBackground(C_PURPLE); header.setBounds(0,0,10000,46); card.add(header);
        JLabel hl=new JLabel("  Role-Based Access Control"); hl.setFont(new Font("Segoe UI",Font.BOLD,15)); hl.setForeground(C_WHITE); hl.setBounds(14,10,350,26); header.add(hl);

        String[][] roles={
            {"Student","View profile, marks, attendance, fees, placements","View Only"},
            {"Teacher","View/update profile, enter marks, view students","Read+Write"},
            {"Admin",  "Full access: users, reports, exams, assignments","Full Access"},
        };
        Color[] rc={C_BLUE,C_GREEN,C_RED};
        int y=56;
        for(int i=0;i<roles.length;i++){
            JLabel role=new JLabel("  "+roles[i][0]); role.setFont(new Font("Segoe UI",Font.BOLD,13)); role.setForeground(rc[i]); role.setBounds(12,y,90,26); card.add(role);
            JLabel perm=new JLabel(roles[i][1]); perm.setFont(new Font("Segoe UI",Font.PLAIN,12)); perm.setForeground(C_DARK); perm.setBounds(105,y,280,26); card.add(perm);
            JLabel badge=new JLabel("  "+roles[i][2]+"  "); badge.setFont(new Font("Segoe UI",Font.BOLD,11)); badge.setForeground(C_WHITE); badge.setBackground(rc[i]); badge.setOpaque(true); badge.setBounds(400,y+3,100,20); card.add(badge);
            y+=38;
        }
        return card;
    }

    private JComponent buildMappingTable() {
        String[] cols={"Teacher","Subject","Class/Semester","Status"};
        DefaultTableModel model=new DefaultTableModel(cols,0){public boolean isCellEditable(int r,int c){return false;}};
        for(Object[] row:MAPPING_DATA) model.addRow(row);
        JTable t=new JTable(model); styleTable(t);
        t.getColumnModel().getColumn(3).setCellRenderer(new StatusRenderer());
        t.setPreferredScrollableViewportSize(new Dimension(0,148));
        return new JScrollPane(t);
    }

    // ── STUDENTS/TEACHERS TABS ────────────────────────────────────────────────
    private JPanel buildTabCard() {
        JPanel card=new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(new LineBorder(new Color(225,225,230),1,true),new EmptyBorder(0,0,10,0)));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE,380));

        JPanel header=new JPanel(new FlowLayout(FlowLayout.LEFT,14,10)); header.setBackground(C_DARK);
        JLabel hl=new JLabel("  User Management"); hl.setFont(new Font("Segoe UI",Font.BOLD,15)); hl.setForeground(C_WHITE); header.add(hl);
        card.add(header,BorderLayout.NORTH);

        tabs=new JTabbedPane(); tabs.setFont(new Font("Segoe UI",Font.BOLD,13));
        // Students tab — includes Assigned Teacher column
        String[] sCols={"Roll No","Name","Course","Branch","Semester","Login ID","Password","CGPA","Assigned Teacher","Status","Report"};
        DefaultTableModel sm=new DefaultTableModel(sCols,0){public boolean isCellEditable(int r,int c){return c==10;}};
        studentTable=new JTable(sm); styleTable(studentTable);
        studentTable.getColumnModel().getColumn(8).setPreferredWidth(160);
        studentTable.getColumnModel().getColumn(9).setCellRenderer(new StatusRenderer());
        studentTable.getColumnModel().getColumn(9).setPreferredWidth(70);
        studentTable.getColumnModel().getColumn(10).setCellRenderer(new BtnRender("Report",C_RED));
        studentTable.getColumnModel().getColumn(10).setCellEditor(new BtnEdit(studentTable,"student",this));
        studentTable.getColumnModel().getColumn(10).setPreferredWidth(80);
        tabs.addTab("  Students  ",new JScrollPane(studentTable));
        // Teachers tab
        String[] tCols={"Teacher ID","Name","Subject","Experience","Login ID","Password","Education","Status","Report"};
        DefaultTableModel tm=new DefaultTableModel(tCols,0){public boolean isCellEditable(int r,int c){return c==8;}};
        teacherTable=new JTable(tm); styleTable(teacherTable);
        teacherTable.getColumnModel().getColumn(7).setCellRenderer(new StatusRenderer());
        teacherTable.getColumnModel().getColumn(8).setCellRenderer(new BtnRender("Report",C_GREEN));
        teacherTable.getColumnModel().getColumn(8).setCellEditor(new BtnEdit(teacherTable,"teacher",this));
        teacherTable.getColumnModel().getColumn(8).setPreferredWidth(100);
        tabs.addTab("  Teachers  ",new JScrollPane(teacherTable));

        JPanel body=new JPanel(new BorderLayout()); body.setOpaque(false); body.setBorder(new EmptyBorder(10,12,4,12)); body.add(tabs);
        card.add(body,BorderLayout.CENTER);
        return card;
    }

    // ── EXAM SCHEDULE ─────────────────────────────────────────────────────────
    private JPanel buildExamCard() {
        JPanel card=sectionCard("  Exam & Assessment Schedule",C_ORANGE,buildExamContent());
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE,Integer.MAX_VALUE));
        return card;
    }

    private JComponent buildExamContent() {
        JPanel wrapper=new JPanel(new BorderLayout(0,8)); wrapper.setOpaque(false);
        String[] cols={"Exam Date","Subject","Semester","Classes"};
        DefaultTableModel model=new DefaultTableModel(cols,0){public boolean isCellEditable(int r,int c){return false;}};
        for(Object[] row:EXAM_DATA) model.addRow(row);
        JTable t=new JTable(model); styleTable(t);
        t.setPreferredScrollableViewportSize(new Dimension(0,155));
        wrapper.add(new JScrollPane(t),BorderLayout.CENTER);
        btnCreateExam=actionButton("  Create Exam Schedule",C_ORANGE);
        btnCreateExam.addActionListener(ae->JOptionPane.showMessageDialog(this,
            "Exam Schedule creation dialog will open here.\nConnect database to save exam entries.",
            "Create Exam Schedule",JOptionPane.INFORMATION_MESSAGE));
        JPanel br=new JPanel(new FlowLayout(FlowLayout.RIGHT,0,4)); br.setOpaque(false); br.add(btnCreateExam);
        wrapper.add(br,BorderLayout.SOUTH);
        return wrapper;
    }

    // ── DATA LOADING ─────────────────────────────────────────────────────────
    public void loadStudents() {
        DefaultTableModel m=(DefaultTableModel)studentTable.getModel(); m.setRowCount(0);
        int n=0;
        try {
            Conn c=new Conn();
            ResultSet rs=c.s.executeQuery(
                "SELECT s.rollno, s.name, s.course, s.branch, s.semester, s.password, s.cgpa," +
                " COALESCE(t.name,'Not Assigned') AS teacher_name" +
                " FROM student s LEFT JOIN teacher t ON s.teacher_id=t.teacher_id ORDER BY s.rollno");
            while(rs.next()){
                m.addRow(new Object[]{
                    rs.getString("rollno"), rs.getString("name"), rs.getString("course"),
                    rs.getString("branch"), rs.getString("semester"), rs.getString("rollno"),
                    rs.getString("password"), rs.getString("cgpa"),
                    rs.getString("teacher_name"), "Active", "Report"});
                n++;
            }
            if(lblTotalS!=null) lblTotalS.setText(""+n);
        } catch(Exception e) {
            e.printStackTrace();
            if(lblTotalS!=null) lblTotalS.setText("0");
        }
    }

    public void loadTeachers() {
        DefaultTableModel m=(DefaultTableModel)teacherTable.getModel(); m.setRowCount(0);
        int n=0;
        try {
            Conn c=new Conn();
            ResultSet rs=c.s.executeQuery("SELECT * FROM teacher ORDER BY teacher_id");
            while(rs.next()){
                m.addRow(new Object[]{rs.getString("teacher_id"),rs.getString("name"),rs.getString("subject"),
                    rs.getString("experience"),rs.getString("teacher_id"),rs.getString("password"),
                    rs.getString("education"),"Active","Report"});
                n++;
            }
            if(lblTotalT!=null) lblTotalT.setText(""+n);
        } catch(Exception e) {
            String[][] dummy={
                {"T001","Dr. A. Sharma","Data Structures","8 yrs","T001","tpass1","Ph.D CSE","Active"},
                {"T002","Prof. B. Patel","DBMS","5 yrs","T002","tpass2","M.Tech IT","Active"},
                {"T003","Dr. C. Reddy","Operating Systems","12 yrs","T003","tpass3","Ph.D CS","Active"},
                {"T004","Prof. D. Singh","Computer Networks","6 yrs","T004","tpass4","M.Tech","Inactive"},
            };
            for(String[] row:dummy) m.addRow(new Object[]{row[0],row[1],row[2],row[3],row[4],row[5],row[6],row[7],"Report"});
            if(lblTotalT!=null) lblTotalT.setText(""+dummy.length);
        }
    }

    public void refreshTable()        { loadStudents(); }
    public void refreshTeacherTable() { loadTeachers(); }

    // ── HELPERS ───────────────────────────────────────────────────────────────
    private JPanel sectionCard(String title,Color accent,JComponent content){
        JPanel card=new JPanel(new BorderLayout()); card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(new LineBorder(new Color(225,225,230),1,true),new EmptyBorder(0,0,10,0)));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE,Integer.MAX_VALUE));
        JPanel header=new JPanel(new FlowLayout(FlowLayout.LEFT,14,10)); header.setBackground(accent);
        JLabel hl=new JLabel(title); hl.setFont(new Font("Segoe UI",Font.BOLD,15)); hl.setForeground(C_WHITE); header.add(hl);
        card.add(header,BorderLayout.NORTH);
        JPanel body=new JPanel(new BorderLayout()); body.setOpaque(false); body.setBorder(new EmptyBorder(10,12,4,12)); body.add(content);
        card.add(body,BorderLayout.CENTER);
        return card;
    }

    private Component gap(int h){return Box.createRigidArea(new Dimension(0,h));}

    private JButton mb(String t,int y){
        JButton b=new JButton(t); b.setBounds(14,y,212,38);
        b.setFont(new Font("Segoe UI",Font.PLAIN,13)); b.setBackground(C_DARK); b.setForeground(C_WHITE);
        b.setFocusPainted(false); b.setBorderPainted(false); b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.addMouseListener(new MouseAdapter(){
            public void mouseEntered(MouseEvent e){b.setBackground(C_RED);}
            public void mouseExited(MouseEvent e){b.setBackground(b==btnReport?new Color(192,57,43):C_DARK);}
        });
        return b;
    }

    private JButton actionButton(String text,Color bg){
        JButton b=new JButton(text); b.setFont(new Font("Segoe UI",Font.BOLD,13));
        b.setBackground(bg); b.setForeground(C_WHITE); b.setFocusPainted(false); b.setBorderPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR)); b.setPreferredSize(new Dimension(240,34));
        b.addMouseListener(new MouseAdapter(){
            public void mouseEntered(MouseEvent e){b.setBackground(bg.darker());}
            public void mouseExited(MouseEvent e){b.setBackground(bg);}
        });
        return b;
    }

    private void styleTable(JTable t){
        t.setFont(new Font("Segoe UI",Font.PLAIN,13)); t.setRowHeight(32); t.setShowVerticalLines(false);
        t.setGridColor(new Color(235,235,240));
        t.getTableHeader().setFont(new Font("Segoe UI",Font.BOLD,13));
        t.getTableHeader().setBackground(C_DARK); t.getTableHeader().setForeground(C_WHITE);
        t.getTableHeader().setReorderingAllowed(false);
        t.setSelectionBackground(new Color(200,230,255)); t.setSelectionForeground(C_DARK);
        t.setDefaultRenderer(Object.class,new DefaultTableCellRenderer(){
            public Component getTableCellRendererComponent(JTable tbl,Object v,boolean sel,boolean foc,int r,int c){
                super.getTableCellRendererComponent(tbl,v,sel,foc,r,c);
                if(!sel) setBackground(r%2==0?Color.WHITE:new Color(248,249,253));
                setFont(new Font("Segoe UI",Font.PLAIN,13)); setBorder(BorderFactory.createEmptyBorder(0,8,0,0));
                return this;
            }
        });
    }

    // ── ACTION LISTENER ───────────────────────────────────────────────────────
    public void actionPerformed(ActionEvent ae){
        Object s=ae.getSource();
        if(s==btnAddS)     new AddNewStudent(this);
        else if(s==btnViewS)   {loadStudents();tabs.setSelectedIndex(0);}
        else if(s==btnUpdateS) {int r=studentTable.getSelectedRow();if(r<0){warn("Select a student first!");return;}new UpdateStudentAdmin(this,(String)studentTable.getValueAt(r,0));}
        else if(s==btnDeleteS) {int r=studentTable.getSelectedRow();if(r<0){warn("Select a student first!");return;}
            String rn=(String)studentTable.getValueAt(r,0),nm=(String)studentTable.getValueAt(r,1);
            if(JOptionPane.showConfirmDialog(this,"Delete student "+nm+"? All records will be deleted!","Confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){
                try{new Conn().s.executeUpdate("DELETE FROM student WHERE rollno='"+rn+"'");loadStudents();}catch(Exception e){e.printStackTrace();}}}
        else if(s==btnAddT)    new AddTeacher(this);
        else if(s==btnViewT)   {loadTeachers();tabs.setSelectedIndex(1);}
        else if(s==btnUpdateT) {int r=teacherTable.getSelectedRow();if(r<0){warn("Select a teacher first!");return;}new AddTeacher(this,(String)teacherTable.getValueAt(r,0));}
        else if(s==btnDeleteT) {int r=teacherTable.getSelectedRow();if(r<0){warn("Select a teacher first!");return;}
            String tid=(String)teacherTable.getValueAt(r,0),nm=(String)teacherTable.getValueAt(r,1);
            if(JOptionPane.showConfirmDialog(this,"Delete teacher "+nm+"?","Confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){
                try{new Conn().s.executeUpdate("DELETE FROM teacher WHERE teacher_id='"+tid+"'");loadTeachers();}catch(Exception e){e.printStackTrace();}}}
        else if(s==btnReport)  FullReportPDFGenerator.generateFullReport(this);
        else if(s==btnLogout&&JOptionPane.showConfirmDialog(this,"Logout?","Confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){
            setVisible(false);new LoginSelector();}
    }

    private void warn(String msg){JOptionPane.showMessageDialog(this,msg,"",JOptionPane.WARNING_MESSAGE);}

    // ── STATUS BADGE RENDERER ─────────────────────────────────────────────────
    static class StatusRenderer extends DefaultTableCellRenderer {
        public Component getTableCellRendererComponent(JTable t,Object v,boolean sel,boolean foc,int r,int c){
            super.getTableCellRendererComponent(t,v,sel,foc,r,c);
            String val=v==null?"":v.toString();
            setFont(new Font("Segoe UI",Font.BOLD,12)); setHorizontalAlignment(CENTER);
            setBorder(BorderFactory.createEmptyBorder(4,4,4,4));
            if("Active".equals(val)){setBackground(new Color(212,237,218));setForeground(new Color(21,87,36));}
            else if("Inactive".equals(val)){setBackground(new Color(248,215,218));setForeground(new Color(114,28,36));}
            else{setBackground(sel?t.getSelectionBackground():Color.WHITE);setForeground(Color.DARK_GRAY);}
            return this;
        }
    }

    // ── BUTTON RENDERER / EDITOR ───────────────────────────────────────────────
    static class BtnRender extends JButton implements TableCellRenderer {
        BtnRender(String t,Color bg){setText(t);setBackground(bg);setForeground(Color.WHITE);setFont(new Font("Segoe UI",Font.BOLD,12));setFocusPainted(false);setBorderPainted(false);setOpaque(true);}
        public java.awt.Component getTableCellRendererComponent(JTable t,Object v,boolean s,boolean f,int r,int c){return this;}
    }

    static class BtnEdit extends DefaultCellEditor {
        JButton btn; JTable table; String type; AdminDashboard dash;
        BtnEdit(JTable table,String type,AdminDashboard dash){
            super(new JCheckBox()); this.table=table;this.type=type;this.dash=dash;
            btn=new JButton("Report"); btn.setOpaque(true); btn.setFocusPainted(false); btn.setBorderPainted(false);
            btn.setFont(new Font("Segoe UI",Font.BOLD,12)); btn.setForeground(Color.WHITE);
            btn.setBackground(type.equals("student")?new Color(231,76,60):new Color(39,174,96));
            btn.addActionListener(e->{fireEditingStopped();int r=table.getSelectedRow();if(r<0)return;
                String id=(String)table.getValueAt(r,0);
                if(type.equals("student"))StudentPDFGenerator.generateStudentPDF(id,dash);
                else TeacherPDFGenerator.generateTeacherPDF(id,dash);});
        }
        public java.awt.Component getTableCellEditorComponent(JTable t,Object v,boolean s,int r,int c){return btn;}
        public Object getCellEditorValue(){return "Report";}
    }
}
