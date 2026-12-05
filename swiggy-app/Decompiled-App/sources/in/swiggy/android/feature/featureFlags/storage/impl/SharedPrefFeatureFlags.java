package in.swiggy.android.feature.featureFlags.storage.impl;

import android.content.SharedPreferences;
import com.facebook.appevents.internal.e;
import com.facebook.appevents.j;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import in.swiggy.android.commoninterfaces.d;
import in.swiggy.android.commons.featureFlags.IFeatureFlagStorage;
import in.swiggy.android.feature.featureFlags.model.g;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\f\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001%B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001c\u001a\u00020\u00172\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u001e\u0010\u0012J\u001f\u0010\u001f\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lin/swiggy/android/feature/featureFlags/storage/impl/SharedPrefFeatureFlags;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlagStorage;", "Landroid/content/SharedPreferences;", "sharedPrefs", "Lin/swiggy/android/commoninterfaces/d;", "buildConfigDataProvider", "<init>", "(Landroid/content/SharedPreferences;Lin/swiggy/android/commoninterfaces/d;)V", "", PayU3DS2Constants.KEY, "updatedValue", "Lin/swiggy/android/feature/featureFlags/model/g;", "versionedFeatureFlag", "parseJsonForValue", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/feature/featureFlags/model/g;)Ljava/lang/String;", "json", "", "isValidJson", "(Ljava/lang/String;)Z", "defaultValue", "getValue", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "value", "", "setValue", "(Ljava/lang/String;Ljava/lang/String;)V", "", "map", "setValues", "(Ljava/util/Map;)V", "validateKillSwitch", "determineValueSetter", "Landroid/content/SharedPreferences;", "Lin/swiggy/android/commoninterfaces/d;", "getBuildConfigDataProvider", "()Lin/swiggy/android/commoninterfaces/d;", "Companion", "in/swiggy/android/feature/featureFlags/storage/impl/a", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SharedPrefFeatureFlags implements IFeatureFlagStorage {
    public static final int $stable = 8;

    @NotNull
    public static final a Companion = new a();

    @NotNull
    public static final String TAG = "SharedPrefFeatureFlags";

    @NotNull
    private final d buildConfigDataProvider;

    @NotNull
    private final SharedPreferences sharedPrefs;

    public SharedPrefFeatureFlags(@NotNull SharedPreferences sharedPreferences, @NotNull d dVar) {
        sharedPreferences.getClass();
        dVar.getClass();
        this.sharedPrefs = sharedPreferences;
        this.buildConfigDataProvider = dVar;
    }

    private final boolean isValidJson(String json) {
        try {
            try {
                new JSONObject(json);
                return true;
            } catch (JSONException unused) {
                new JSONArray(json);
                return true;
            }
        } catch (JSONException unused2) {
            return false;
        }
    }

    private final String parseJsonForValue(String key, String updatedValue, g versionedFeatureFlag) {
        String enabledValue;
        String appVersion = versionedFeatureFlag.getAppVersion();
        Integer intOrNull = appVersion != null ? StringsKt.toIntOrNull(appVersion) : null;
        if (intOrNull == null || (enabledValue = versionedFeatureFlag.getEnabledValue()) == null || enabledValue.length() == 0) {
            return updatedValue;
        }
        if (!validateKillSwitch(versionedFeatureFlag.getKillSwitch())) {
            androidx.compose.ui.unit.a.s(this.sharedPrefs, key);
            return null;
        }
        int iIntValue = intOrNull.intValue();
        this.buildConfigDataProvider.getClass();
        return iIntValue <= 1895 ? versionedFeatureFlag.getEnabledValue() : versionedFeatureFlag.getDisabledValue();
    }

    public final String determineValueSetter(@NotNull String key, @NotNull String updatedValue) {
        g gVar;
        key.getClass();
        updatedValue.getClass();
        try {
            if (isValidJson(updatedValue) && (gVar = (g) in.swiggy.android.tejas.commons.utils.a.a().b(updatedValue, new SharedPrefFeatureFlags$determineValueSetter$$inlined$fromJson$1().getType())) != null) {
                return parseJsonForValue(key, updatedValue, gVar);
            }
        } catch (Exception unused) {
        }
        return updatedValue;
    }

    @NotNull
    public final d getBuildConfigDataProvider() {
        return this.buildConfigDataProvider;
    }

    @Override // in.swiggy.android.commons.featureFlags.IFeatureFlagStorage
    public String getValue(@NotNull String key, @NotNull String defaultValue) {
        String string;
        key.getClass();
        defaultValue.getClass();
        try {
            return this.sharedPrefs.getString(key, defaultValue);
        } catch (ClassCastException unused) {
            Object obj = this.sharedPrefs.getAll().get(key);
            if (obj != null && (string = obj.toString()) != null) {
                defaultValue = string;
            }
            this.sharedPrefs.edit().putString(key, defaultValue).apply();
            return defaultValue;
        }
    }

    @Override // in.swiggy.android.commons.featureFlags.IFeatureFlagStorage
    public void setValue(@NotNull String key, @NotNull String value) {
        key.getClass();
        value.getClass();
        String strDetermineValueSetter = determineValueSetter(key, value);
        if (strDetermineValueSetter != null) {
            e.P(this.sharedPrefs, key, strDetermineValueSetter);
        }
    }

    @Override // in.swiggy.android.commons.featureFlags.IFeatureFlagStorage
    public void setValues(@NotNull Map<String, String> map) {
        map.getClass();
        SharedPreferences.Editor editorEdit = this.sharedPrefs.edit();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String strDetermineValueSetter = determineValueSetter(key, entry.getValue());
            if (strDetermineValueSetter != null) {
                editorEdit.putString(key, strDetermineValueSetter);
            }
        }
        editorEdit.apply();
    }

    @Override // in.swiggy.android.commons.featureFlags.IFeatureFlagStorage
    public boolean validateKillSwitch(String value) {
        return !j.O(value, false);
    }
}
