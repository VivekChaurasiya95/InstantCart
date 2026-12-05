package in.swiggy.android.perfmetrics.startup;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.appevents.internal.e;
import com.facebook.appevents.j;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hypersdk.core.Constants;
import in.swiggy.android.commons.featureFlags.IFeatureFlagStorage;
import java.util.Map;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0011\u001a\u00020\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/perfmetrics/startup/StartupConfig;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlagStorage;", "Landroid/content/Context;", LogCategory.CONTEXT, "<init>", "(Landroid/content/Context;)V", "", PayU3DS2Constants.KEY, "defaultValue", "getValue", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "value", "", "setValue", "(Ljava/lang/String;Ljava/lang/String;)V", "", "map", "setValues", "(Ljava/util/Map;)V", "", "validateKillSwitch", "(Ljava/lang/String;)Z", "Landroid/content/SharedPreferences;", Constants.KEY_ORIGIN_SHARED_PREF, "Landroid/content/SharedPreferences;", "Companion", "in/swiggy/android/perfmetrics/startup/a", "perfmetrics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StartupConfig implements IFeatureFlagStorage {
    public static final int $stable = 8;

    @NotNull
    public static final a Companion = new a();

    @NotNull
    private static final String PREFS_NAME = "startup_config";

    @NotNull
    private final SharedPreferences sharedPref;

    public StartupConfig(@NotNull Context context) {
        context.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_NAME, 0);
        sharedPreferences.getClass();
        this.sharedPref = sharedPreferences;
    }

    @Override // in.swiggy.android.commons.featureFlags.IFeatureFlagStorage
    @NotNull
    public String getValue(@NotNull String key, @NotNull String defaultValue) {
        key.getClass();
        defaultValue.getClass();
        String string = this.sharedPref.getString(key, defaultValue);
        return string == null ? "" : string;
    }

    @Override // in.swiggy.android.commons.featureFlags.IFeatureFlagStorage
    public void setValue(@NotNull String key, @NotNull String value) {
        key.getClass();
        value.getClass();
        e.P(this.sharedPref, key, value);
    }

    @Override // in.swiggy.android.commons.featureFlags.IFeatureFlagStorage
    public void setValues(@NotNull Map<String, String> map) {
        map.getClass();
        SharedPreferences.Editor editorEdit = this.sharedPref.edit();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            editorEdit.putString(entry.getKey(), entry.getValue());
        }
        editorEdit.apply();
    }

    @Override // in.swiggy.android.commons.featureFlags.IFeatureFlagStorage
    public boolean validateKillSwitch(String value) {
        return !j.O(value, false);
    }
}
