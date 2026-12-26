# temporary: print the Minecraft signatures that the port depends on
jar=$(find "$HOME/.gradle" .gradle -name '*.jar' -path '*26.4.1*' 2>/dev/null | while read -r j; do unzip -l "$j" net/minecraft/world/inventory/Slot.class >/dev/null 2>&1 && echo "$j" && break; done)
echo "JAR $jar"
p() { javap -p -cp "$jar" "$@" 2>&1; }
p 'net.minecraft.world.inventory.Slot$Section' net.minecraft.world.inventory.Slot net.minecraft.commands.CommandBox net.minecraft.commands.SuggestionBox net.minecraft.commands.Commands net.minecraft.world.SimpleContainer
p -s net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl net.minecraft.client.multiplayer.ClientPacketListener | grep -A1 -E 'handleCommands|handleLogin|sendCommand'
p net.minecraft.client.multiplayer.ClientSuggestionContext | head -30
p -s net.minecraft.world.entity.Entity | grep -A1 -E ' (saveWithoutId|load|readAdditionalSaveData)\('
p -s net.minecraft.world.level.storage.SavedDataStorage net.minecraft.util.datafix.DataFixTypes | grep -A1 -E 'tryWrite|update\('
p -s net.minecraft.server.level.ServerLevel | grep -A1 -E 'getDataStorage|ServerLevel\('
for c in ServerboundCustomPayloadPacket ClientboundCustomPayloadPacket; do p -c net.minecraft.network.protocol.common.$c | grep 'CustomPacketPayload.codec'; done
echo CHEST; p -c net.minecraft.world.inventory.ChestMenu | grep -E 'Section|new '
echo SUGGEST; p net.minecraft.commands.suggestions.SuggestionProviders net.minecraft.commands.suggestions.ServerOnlyCustomSuggestion net.minecraft.commands.suggestions.CustomSuggestion
p -c -s net.minecraft.commands.suggestions.ServerOnlyCustomSuggestion
echo LOGIN; p -s net.minecraft.server.network.ServerLoginPacketListenerImpl
