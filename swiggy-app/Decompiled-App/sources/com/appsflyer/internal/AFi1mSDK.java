package com.appsflyer.internal;

import com.appsflyer.internal.platform_extension.Plugin;
import com.appsflyer.internal.platform_extension.PluginInfo;
import com.payu.threeDS2.constants.LoggingConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class AFi1mSDK implements AFi1lSDK {

    @NotNull
    private PluginInfo getCurrencyIso4217Code = new PluginInfo(Plugin.NATIVE, "6.17.0", null, 4, null);

    @Override // com.appsflyer.internal.AFi1lSDK
    public final void AFAdRevenueData(@NotNull PluginInfo pluginInfo) {
        pluginInfo.getClass();
        this.getCurrencyIso4217Code = pluginInfo;
    }

    @Override // com.appsflyer.internal.AFi1lSDK
    @NotNull
    public final Map<String, Object> getMediationNetwork() {
        LinkedHashMap linkedHashMapI = p0.i(new Pair("platform", this.getCurrencyIso4217Code.getPlugin().getPluginName()), new Pair(LoggingConstants.VERSION_KEY, this.getCurrencyIso4217Code.getVersion()));
        if (!this.getCurrencyIso4217Code.getAdditionalParams().isEmpty()) {
            linkedHashMapI.put("extras", this.getCurrencyIso4217Code.getAdditionalParams());
        }
        return linkedHashMapI;
    }
}
