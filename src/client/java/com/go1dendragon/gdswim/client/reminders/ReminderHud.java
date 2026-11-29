package com.go1dendragon.gdswim.client.reminders;
import com.go1dendragon.gdswim.client.FeatureManager;
import com.go1dendragon.gdswim.client.gui.Feature;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;

import java.util.ArrayList;

public class ReminderHud {
    private final DailyQuestTracker tracker;

    public ReminderHud(DailyQuestTracker tracker) {
        this.tracker = tracker;
    }

    private void addReminder(ArrayList<String> reminders, String featureId, boolean available, String message) {
        Feature feature = FeatureManager.getFeature(featureId);

        if (feature != null && feature.isEnabled() && available) {
            reminders.add(message);
        }
    }
    public void render(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker) {
        ArrayList<String> reminders = new ArrayList<>();

        addReminder(reminders, FeatureManager.MATRIARCH_ID, tracker.isMatriarchAvailable(), "!!! Matriarch Ready !!!");
        addReminder(reminders, FeatureManager.EXPERIMENTS_ID, tracker.isExperimentsAvailable(), "!!! Experiments Ready !!!");

        if (reminders.size() == 0) {
            return;
        }

        int screenWidth = graphics.guiWidth();

        graphics.fill((screenWidth / 2) - 120,
                40,
                (screenWidth / 2) + 120,
                30 + (35 * reminders.size()),
                0xFFCC0000);
        for (int i = 0; i < reminders.size(); i++) {
            // Translates the text to position before scaling,
            // so it stays centered after a size increase.
            graphics.pose().pushMatrix();
            graphics.pose().translate(screenWidth / 2f, 55f + (30f * i));
            graphics.pose().scale(2f, 2f);
            graphics.centeredText(Minecraft.getInstance().font,
                    reminders.get(i),
                    0,
                    -4,
                    0xFFFFFFFF);

            graphics.pose().popMatrix();
        }
    }

}
