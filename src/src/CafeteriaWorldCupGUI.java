import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class CafeteriaWorldCupGUI extends JFrame {
    private static final int IMAGE_WIDTH = 220;
    private static final int IMAGE_HEIGHT = 170;

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel mainPanel = new JPanel(cardLayout);

    // 전체 급식 메뉴 풀 (실제 32개/64개 메뉴로 확장 가능)
    private final List<MenuItem> allMenus = new ArrayList<>();

    // 현재 진행 중인 토너먼트 상태
    private List<MenuItem> currentRoundMenus = new ArrayList<>();
    private List<MenuItem> nextRoundMenus = new ArrayList<>();
    private int matchIndex = 0;
    private int targetBracketSize = 32;

    // 2. 대결 화면 컴포넌트
    private JLabel roundInfoLabel;
    private JLabel leftImageLabel;
    private JLabel rightImageLabel;
    private JButton leftSelectButton;
    private JButton rightSelectButton;

    // 3. 결과 및 통계 화면 컴포넌트
    private JLabel winnerLabel;
    private JTextArea statsArea;

    public CafeteriaWorldCupGUI() {
        setTitle("급식 메뉴 월드컵");
        setSize(680, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initSampleMenus();
        initViews();

        cardLayout.show(mainPanel, "START");
        add(mainPanel);
    }

    // 샘플 메뉴 초기화 (실제 운영 시 32개 또는 64개 메뉴 + 이미지 경로로 채워 넣으세요)
    private void initSampleMenus() {
        String[] sampleNames = {
                "갈비조림 & 미역국 식단", "콘치즈볶음 & 면 식단", "만두 & 바지락면 식단",
                "튀김 & 카레·음료 식단", "보쌈 & 쌈채소·찌개 식단", "돼지볶음 & 도넛 식단",
                "고기볶음 & 모나카 식단", "돈까스·토스트 & 크림파스타 식단", "닭다리구이 & 카레 식단",
                "구운치킨 & 볶음밥·음료 식단", "고기볶음 & 찌개 식단", "고기반찬 & 쌈·음료 식단",
                "떡볶이 & 튀김 식단", "볶음밥 & 국 식단", "돈까스·볶음밥 식단", "고기볶음 & 음료 식단",
                "튀김·볶음 & 국 식단", "닭강정·볶음 & 면 식단", "튀김 & 크림수프 식단", "고기볶음 & 면·음료 식단",
                "볶음면 & 구이 식단", "고기볶음 & 국 식단", "볶음면 & 샐러드 식단", "볶음밥 & 면 식단", "갈비탕·백숙류 식단",
                "볶음밥 & 국 식단", "고기반찬 & 수프·간식 식단", "파스타 & 크림수프 식단", "붉은볶음 & 맑은국 식단",
                "고기볶음 & 과일·간식 식단", "고기볶음 & 간식 식단", "고기조림 & 음료 식단", "파스타 & 크림수프 식단",
                "파스타 & 크림수프 식단", "파스타 & 붉은소스 식단", "핫도그·파스타 & 수프 식단", "파스타 & 피자·토스트 식단",
                "토스트·볶음 & 면국 식단", "덮밥·조림 & 음료 식단", "고기볶음 & 찌개·음료 식단", "카레라이스 & 미역국·음료 식단",
                "고기볶음 & 국·음료 식단", "고기볶음 & 볶음밥·음료 식단", "붉은면·볶음 & 도넛 식단", "치킨·그라탱 & 수프 식단",
                "튀김·고기 & 음료 식단", "튀김·조림 & 음료 식단", "고기볶음 & 찌개 식단", "닭튀김 & 붉은볶음 식단",
                "고기반찬 & 찌개·우유 식단", "짜장면 & 볶음밥 식단", "고기볶음 & 나물·찌개 식단", "덮밥·계란후라이 & 음료 식단",
                "비빔면·냉면류 & 모나카 식단", "고기·햄버거류 & 음료 식단", "고기볶음 & 찌개·음료 식단", "볶음밥 & 미역국·간식 식단",
                "고기구이 & 샐러드·우유 식단", "고기·볶음 & 찌개·우유 식단", "볶음·튀김 & 우유 식단", "고기반찬 & 미역국·우유 식단",
                "볶음밥 & 수프·우유 식단", "볶음밥 & 과일·우유 식단", "고기볶음 & 국·우유 식단"
        };

        for (int i = 0; i < sampleNames.length; i++) {
            String path = "src/src/images/" + (i + 1) + ".jpg";
            MenuItem item = new MenuItem(sampleNames[i], path);
            item.setIcon(loadResizedIcon(path, sampleNames[i]));
            allMenus.add(item);
        }
    }

    // 이미지 파일이 있으면 불러오고, 없으면 메뉴명 배지가 담긴 대체 이미지 생성
    private ImageIcon loadResizedIcon(String path, String menuName) {
        File file = new File(path);
        if (file.exists()) {
            ImageIcon raw = new ImageIcon(path);
            Image scaled = raw.getImage().getScaledInstance(IMAGE_WIDTH, IMAGE_HEIGHT, Image.SCALE_SMOOTH);
            return new ImageIcon(scaled);
        }

        // 사진 파일이 아직 없을 때도 GUI 레이아웃을 바로 확인할 수 있도록 플레이스홀더 생성
        java.awt.image.BufferedImage placeholder = new java.awt.image.BufferedImage(
                IMAGE_WIDTH, IMAGE_HEIGHT, java.awt.image.BufferedImage.TYPE_INT_RGB);
        Graphics2D g2 = placeholder.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(new Color(245, 247, 250));
        g2.fillRect(0, 0, IMAGE_WIDTH, IMAGE_HEIGHT);
        g2.setColor(new Color(200, 208, 218));
        g2.drawRect(4, 4, IMAGE_WIDTH - 9, IMAGE_HEIGHT - 9);
        g2.setColor(new Color(90, 100, 115));
        g2.setFont(new Font("SansSerif", Font.BOLD, 14));
        String label = "[사진 준비중] " + menuName;
        FontMetrics fm = g2.getFontMetrics();
        int textX = Math.max(10, (IMAGE_WIDTH - fm.stringWidth(label)) / 2);
        int textY = IMAGE_HEIGHT / 2;
        g2.drawString(label, textX, textY);
        g2.dispose();
        return new ImageIcon(placeholder);
    }

    private void initViews() {
        mainPanel.add(createStartPanel(), "START");
        mainPanel.add(createMatchPanel(), "MATCH");
        mainPanel.add(createResultPanel(), "RESULT");
    }

    // 1. 월드컵 시작 화면 (32강 / 64강 선택)
    private JPanel createStartPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(36, 36, 36, 36));

        JLabel titleLabel = new JLabel("급식 메뉴 월드컵", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 28));

        JLabel descLabel = new JLabel(
                "<html><center>가장 좋아하는 급식 메뉴를 골라 최종 1위를 뽑아보세요!<br>" +
                        "원하는 대진 규모를 선택하면 바로 시작합니다.</center></html>",
                SwingConstants.CENTER
        );
        descLabel.setFont(new Font("SansSerif", Font.PLAIN, 15));

        JPanel centerBox = new JPanel(new GridLayout(2, 1, 0, 12));
        centerBox.add(titleLabel);
        centerBox.add(descLabel);

        JButton btn32 = new JButton("32강 시작하기");
        btn32.setFont(new Font("SansSerif", Font.BOLD, 16));
        btn32.setPreferredSize(new Dimension(180, 52));
        btn32.addActionListener(e -> startWorldCup(32));

        JButton btn64 = new JButton("64강 시작하기");
        btn64.setFont(new Font("SansSerif", Font.BOLD, 16));
        btn64.setPreferredSize(new Dimension(180, 52));
        btn64.addActionListener(e -> startWorldCup(64));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.add(btn32);
        buttonPanel.add(btn64);

        panel.add(centerBox, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        return panel;
    }

    // 2. 급식 메뉴 대결 화면
    private JPanel createMatchPanel() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBorder(new EmptyBorder(20, 24, 24, 24));

        roundInfoLabel = new JLabel("", SwingConstants.CENTER);
        roundInfoLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        panel.add(roundInfoLabel, BorderLayout.NORTH);

        JPanel cardsPanel = new JPanel(new GridLayout(1, 2, 20, 0));

        // 왼쪽 메뉴 카드
        JPanel leftCard = new JPanel(new BorderLayout(8, 8));
        leftImageLabel = new JLabel("", SwingConstants.CENTER);
        leftSelectButton = new JButton();
        leftSelectButton.setFont(new Font("SansSerif", Font.BOLD, 15));
        leftSelectButton.setPreferredSize(new Dimension(0, 46));
        leftSelectButton.addActionListener(e -> chooseMenu(true));
        leftCard.add(leftImageLabel, BorderLayout.CENTER);
        leftCard.add(leftSelectButton, BorderLayout.SOUTH);

        // 오른쪽 메뉴 카드
        JPanel rightCard = new JPanel(new BorderLayout(8, 8));
        rightImageLabel = new JLabel("", SwingConstants.CENTER);
        rightSelectButton = new JButton();
        rightSelectButton.setFont(new Font("SansSerif", Font.BOLD, 15));
        rightSelectButton.setPreferredSize(new Dimension(0, 46));
        rightSelectButton.addActionListener(e -> chooseMenu(false));
        rightCard.add(rightImageLabel, BorderLayout.CENTER);
        rightCard.add(rightSelectButton, BorderLayout.SOUTH);

        cardsPanel.add(leftCard);
        cardsPanel.add(rightCard);
        panel.add(cardsPanel, BorderLayout.CENTER);

        return panel;
    }

    // 3. 최종 우승 및 전체 통계 화면
    private JPanel createResultPanel() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBorder(new EmptyBorder(24, 24, 24, 24));

        winnerLabel = new JLabel("", SwingConstants.CENTER);
        winnerLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        panel.add(winnerLabel, BorderLayout.NORTH);

        statsArea = new JTextArea();
        statsArea.setEditable(false);
        statsArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        statsArea.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.add(new JScrollPane(statsArea), BorderLayout.CENTER);

        JButton restartButton = new JButton("처음 화면으로 돌아가기");
        restartButton.setFont(new Font("SansSerif", Font.BOLD, 15));
        restartButton.setPreferredSize(new Dimension(0, 44));
        restartButton.addActionListener(e -> cardLayout.show(mainPanel, "START"));
        panel.add(restartButton, BorderLayout.SOUTH);

        return panel;
    }

    // 선택된 강수(32 또는 64)로 월드컵 시작
    private void startWorldCup(int requestedSize) {
        if (allMenus.size() < 2) {
            JOptionPane.showMessageDialog(this, "메뉴 데이터가 부족합니다.", "알림", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 등록된 메뉴가 requestedSize보다 적으면 가능한 최대 2의 거듭제곱 강수로 자동 조정
        int actualSize = requestedSize;
        while (actualSize > allMenus.size() && actualSize > 2) {
            actualSize /= 2;
        }
        if (actualSize != requestedSize) {
            JOptionPane.showMessageDialog(
                    this,
                    "현재 등록된 메뉴가 " + allMenus.size() + "개여서 " + actualSize + "강으로 자동 시작합니다.\n" +
                            "메뉴를 추가하면 " + requestedSize + "강으로 진행할 수 있습니다.",
                    "안내",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }

        targetBracketSize = actualSize;
        List<MenuItem> shuffled = new ArrayList<>(allMenus);
        Collections.shuffle(shuffled);

        currentRoundMenus = new ArrayList<>(shuffled.subList(0, targetBracketSize));
        nextRoundMenus = new ArrayList<>();
        matchIndex = 0;

        updateMatchScreen();
        cardLayout.show(mainPanel, "MATCH");
    }

    private void updateMatchScreen() {
        int totalMatches = currentRoundMenus.size() / 2;
        String roundTitle = (currentRoundMenus.size() == 2)
                ? "결승전"
                : currentRoundMenus.size() + "강 (" + (matchIndex + 1) + " / " + totalMatches + ")";

        roundInfoLabel.setText(roundTitle);

        MenuItem left = currentRoundMenus.get(matchIndex * 2);
        MenuItem right = currentRoundMenus.get(matchIndex * 2 + 1);

        leftImageLabel.setIcon(left.getIcon());
        leftSelectButton.setText(left.getName());

        rightImageLabel.setIcon(right.getIcon());
        rightSelectButton.setText(right.getName());
    }

    private void chooseMenu(boolean isLeft) {
        MenuItem selected = isLeft
                ? currentRoundMenus.get(matchIndex * 2)
                : currentRoundMenus.get(matchIndex * 2 + 1);

        selected.incrementPickCount();
        nextRoundMenus.add(selected);
        matchIndex++;

        if (matchIndex * 2 < currentRoundMenus.size()) {
            updateMatchScreen();
            return;
        }

        // 현재 라운드 종료 -> 다음 라운드로 진출 또는 최종 우승 결정
        if (nextRoundMenus.size() == 1) {
            MenuItem champion = nextRoundMenus.get(0);
            champion.incrementWinCount();
            showResultScreen(champion);
        } else {
            currentRoundMenus = new ArrayList<>(nextRoundMenus);
            nextRoundMenus.clear();
            matchIndex = 0;
            updateMatchScreen();
        }
    }

    private void showResultScreen(MenuItem champion) {
        winnerLabel.setText("최종 우승 메뉴: " + champion.getName());

        List<MenuItem> sorted = new ArrayList<>(allMenus);
        sorted.sort(Comparator.comparingInt(MenuItem::getPickCount).reversed()
                .thenComparingInt(MenuItem::getWinCount).reversed());

        StringBuilder sb = new StringBuilder();
        sb.append("[ 전체 급식 메뉴 선호도 통계 ]\n");
        sb.append("--------------------------------------------------\n");
        sb.append(String.format("%-4s %-18s %8s %8s%n", "순위", "메뉴명", "선택횟수", "우승횟수"));
        sb.append("--------------------------------------------------\n");

        int rank = 1;
        for (MenuItem item : sorted) {
            if (item.getPickCount() == 0 && item.getWinCount() == 0) {
                continue;
            }
            sb.append(String.format("%-4d %-18s %7d회 %7d회%n",
                    rank++, item.getName(), item.getPickCount(), item.getWinCount()));
        }

        statsArea.setText(sb.toString());
        statsArea.setCaretPosition(0);
        cardLayout.show(mainPanel, "RESULT");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CafeteriaWorldCupGUI app = new CafeteriaWorldCupGUI();
            app.setVisible(true);
        });
    }
}