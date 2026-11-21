package xyz.iwolfking.woldsvaults.client.gui.screen;

import iskallia.vault.client.gui.framework.ScreenRenderers;
import iskallia.vault.client.gui.framework.ScreenTextures;
import iskallia.vault.client.gui.framework.element.NineSliceTextInputElement;
import iskallia.vault.client.gui.framework.element.NineSliceButtonElement;
import iskallia.vault.client.gui.framework.render.ScreenTooltipRenderer;
import iskallia.vault.client.gui.framework.screen.AbstractElementScreen;
import iskallia.vault.client.gui.framework.spatial.Spatials;
import iskallia.vault.client.gui.framework.text.TextBorder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextComponent;
import xyz.iwolfking.woldsvaults.client.data.ClientDiscoveredCapesData;
import xyz.iwolfking.woldsvaults.client.gui.framework.element.CapeSelectorElement;
import xyz.iwolfking.woldsvaults.client.gui.framework.element.PlayerPreviewElement;
import xyz.iwolfking.woldsvaults.configs.PlayerCapesConfig;
import xyz.iwolfking.woldsvaults.init.ModConfigs;
import xyz.iwolfking.woldsvaults.init.additions.ModNetwork;
import xyz.iwolfking.woldsvaults.network.message.SelectCapeMessage;
import xyz.iwolfking.woldsvaults.api.extension.CapeDiscoveryConfigExtension;
import java.util.*;

public class CapeSelectionScreen extends AbstractElementScreen {
    private final Screen parent;
    private String selectedCapeId = ClientDiscoveredCapesData.getSelectedCape();
    private String capeSearch = "";
    private final CapeSelectorElement capeSelector;

    public CapeSelectionScreen(Screen parent) {
        super(new TextComponent("Capes"), ScreenRenderers.getImmediate(), ScreenTooltipRenderer::create);
        this.parent = parent;
        setGuiSize(Spatials.size(280, 170));
        capeSelector = new CapeSelectorElement(Spatials.positionXY(8, 30).size(160, 110), buildCapeEntries(), entry -> {
            if (!entry.discovered()) return;
            selectedCapeId = entry.id();
            ModNetwork.sendToServer(new SelectCapeMessage(entry.id(), entry.id() != null));
        });
        addElement(capeSelector.layout(translateWorldSpatial()));
        addElement(new NineSliceTextInputElement<>(Spatials.positionXY(8, 10).size(160, 14),
                ScreenTextures.INSET_GREY_BACKGROUND, TextBorder.DEFAULT_FONT.get())
                .setPlaceholderText("Search...").setTextColor(0xFF3f3f3f)
                .onTextChanged(text -> { capeSearch = text; refreshCapeSelector(); }).layout(translateWorldSpatial()));
        addElement(new PlayerPreviewElement<>(Spatials.positionXY(180, 10).size(80, 130)).layout(translateWorldSpatial()));
        NineSliceButtonElement<?> backButton = new NineSliceButtonElement<>(
                Spatials.positionXY(8, 146).size(70, 20), ScreenTextures.BUTTON_EMPTY_TEXTURES, this::onClose);
        backButton.label(() -> new TextComponent("Back"));
        addElement(backButton.layout(translateWorldSpatial()));
        refreshCapeSelector();
    }

    @Override public void onClose() { minecraft.setScreen(parent); }
    @Override public boolean isPauseScreen() { return false; }
    private List<CapeSelectorElement.CapeEntry> buildCapeEntries() {
        List<CapeSelectorElement.CapeEntry> entries = new ArrayList<>();
        entries.add(new CapeSelectorElement.CapeEntry(null, "None", null, true));
        PlayerCapesConfig config = ModConfigs.PLAYER_CAPES;
        if (config == null) {
            return entries;
        }

        Set<String> discovered = ClientDiscoveredCapesData.getDiscoveredCapes();
        String search = this.capeSearch.toLowerCase(java.util.Locale.ROOT);
        for (Map.Entry<String, PlayerCapesConfig.Cape> configEntry : config.getAll().entrySet()) {
            PlayerCapesConfig.Cape cape = configEntry.getValue();
            if (search.isEmpty() || cape.getDisplayName().toLowerCase(java.util.Locale.ROOT).contains(search)) {
                boolean isDiscovered = discovered.contains(configEntry.getKey());
                Component requirementText = null;
                if (!isDiscovered && iskallia.vault.init.ModConfigs.CUSTOMISATION_DISCOVERY
                        instanceof CapeDiscoveryConfigExtension extension) {
                    requirementText = extension.woldsvaults$getCapeRequirementText(configEntry.getKey());
                }
                entries.add(new CapeSelectorElement.CapeEntry(configEntry.getKey(), cape.getDisplayName(),
                        cape.getDescription(), isDiscovered, requirementText));
            }
        }
        return entries;
    }


    private void refreshCapeSelector() {
        if (this.capeSelector == null) {
            return;
        }
        this.capeSelector.setEntries(this.buildCapeEntries());
        if (this.selectedCapeId != null) {
            this.capeSelector.selectEntry(entry -> Objects.equals(entry.id(), this.selectedCapeId));
        }
    }
}
