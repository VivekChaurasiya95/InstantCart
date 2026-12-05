package in.swiggy.android.dodigitalmenu.curation;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;

/* JADX INFO: loaded from: classes6.dex */
public final class i {
    public static boolean a(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("wp_dm_llm_curation_config");
        if (value == null) {
            value = "{\"enabled\":false,\"header_asset\":\"\",\"ai_disclaimer\":\"✨ Recommendations powered by Gemini\",\"ai_info_message\":\"On supported Android devices, Gemini Nano ranks these menu picks on your device. Your menu and taste profile are not sent to a cloud AI model. AI can occasionally miss the mark.\",\"max_suggestions\":8}";
        }
        h.Companion.getClass();
        return g.a(value).f45879a;
    }
}
