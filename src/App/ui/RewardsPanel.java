package App.ui;

import App.controller.ApplicationController;
import App.model.UserSession;
import Mascot.Reward;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class RewardsPanel extends BaseScreen {
    private final JPanel rewardsGrid;
    private final JLabel xpLabel;

    public RewardsPanel(ApplicationController controller) {
        super(controller);
        setLayout(new BorderLayout(12, 12));
        setBackground(Theme.PALE_LIME);
        setBorder(new EmptyBorder(14, 16, 14, 16));
        JLabel title = new JLabel("Rewards & Badges");
        title.setFont(new Font(Theme.UI_FONT, Font.BOLD, 20));
        title.setForeground(Theme.TEXT_DARK);
        xpLabel = new JLabel();
        xpLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 14));
        xpLabel.setForeground(Theme.DEEP_TEAL);
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(title, BorderLayout.WEST);
        header.add(xpLabel, BorderLayout.EAST);
        rewardsGrid = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        rewardsGrid.setBackground(Theme.PALE_LIME);
        add(header, BorderLayout.NORTH);
        add(rewardsGrid, BorderLayout.CENTER);
    }

    @Override
    public void refresh() {
        rewardsGrid.removeAll();
        if (!controller.getSession().isStudentSession()) return;
        UserSession.StudentRecord student = controller.getSession().getCurrentStudent();
        xpLabel.setText(student.getXp() + " XP");
        for (Reward reward : Reward.getAchievements()) {
            addReward(reward, student.hasReward(reward.getId()));
        }
        rewardsGrid.revalidate();
        rewardsGrid.repaint();
    }

    private void addReward(Reward reward, boolean earned) {
        JPanel card = Theme.createRoundedCard(
                earned ? Theme.BRIGHT_LIME : Theme.WHITE, 12);
        card.setLayout(new GridBagLayout());
        card.setBorder(new EmptyBorder(10, 12, 10, 12));
        card.setPreferredSize(new Dimension(200, 104));
        card.setMaximumSize(new Dimension(200, 104));
        JLabel nameLabel = new JLabel(reward.getName());
        nameLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 14));
        nameLabel.setForeground(Theme.TEXT_DARK);
        JLabel descriptionLabel = new JLabel(reward.getDescription());
        descriptionLabel.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 12));
        descriptionLabel.setForeground(Theme.TEXT_DARK);
        JLabel status = new JLabel(earned ? "UNLOCKED" : "LOCKED");
        status.setFont(new Font(Theme.UI_FONT, Font.BOLD, 10));
        status.setForeground(earned ? Theme.DEEP_TEAL : new Color(120, 120, 120));

        GridBagConstraints row = new GridBagConstraints();
        row.gridx = 0;
        row.weightx = 1;
        row.fill = GridBagConstraints.HORIZONTAL;
        row.anchor = GridBagConstraints.WEST;
        row.insets = new Insets(0, 0, 4, 0);
        row.gridy = 0;
        card.add(nameLabel, row);
        row.gridy = 1;
        card.add(descriptionLabel, row);
        row.gridy = 2;
        row.insets = new Insets(2, 0, 0, 0);
        card.add(status, row);
        rewardsGrid.add(card);
    }
}
