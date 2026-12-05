package in.swiggy.android.tejas.feature.meal;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final String DEFAULT = "Final Price";

    @NotNull
    public static final a INSTANCE = new a();

    @NotNull
    public static final String KEY = "android_final_price_label";

    private a() {
    }

    public static String a(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue(KEY);
        return value == null ? DEFAULT : value;
    }
}
