package in.swiggy.android.tejas.feature.settings.transformers;

import com.swiggy.sf.foundation.gateway.v1.SettingsInfo;
import com.swiggy.sf.foundation.gateway.v1.SettingsResponse;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.oldapi.network.responses.g0;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Map<String, String> mapC;
        Map<String, String> mapC2;
        SettingsResponse settingsResponse = (SettingsResponse) obj;
        settingsResponse.getClass();
        HashMap<String, String> map = new HashMap<>();
        SettingsInfo info = settingsResponse.getInfo();
        if (info == null || (mapC = info.getXp_config_params()) == null) {
            mapC = p0.c();
        }
        map.putAll(mapC);
        HashMap<String, String> map2 = new HashMap<>();
        map2.putAll(settingsResponse.getApp_config_list());
        int status_code = settingsResponse.getStatus_code();
        String status_message = settingsResponse.getStatus_message();
        g0 g0Var = new g0();
        SettingsInfo info2 = settingsResponse.getInfo();
        if (info2 == null || (mapC2 = info2.getOptions()) == null) {
            mapC2 = p0.c();
        }
        g0Var.options = mapC2;
        g0Var.xpConfigMap = map;
        g0Var.appConfigList = map2;
        return new in.swiggy.android.tejas.commons.api.models.a(null, Integer.valueOf(status_code), "", status_message, settingsResponse.getTid(), settingsResponse.getSid(), g0Var);
    }
}
