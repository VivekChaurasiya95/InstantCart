package in.swiggy.android.config;

import android.content.SharedPreferences;
import com.facebook.appevents.j;
import com.google.firebase.FirebaseApp;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigValue;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.apputils.h;
import in.swiggy.android.commonapp.p;
import in.swiggy.android.commons.utils.w;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class c implements in.swiggy.android.commoninterfaces.e, h, in.swiggy.android.commons.remoteConfig.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CommonAppApplication f39041a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commoninterfaces.d f39042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f39043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dagger.a f39044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final FirebaseRemoteConfig f39045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashSet f39046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Map f39047h;

    public c(CommonAppApplication commonAppApplication, SharedPreferences sharedPreferences, in.swiggy.android.commoninterfaces.d dVar, in.swiggy.android.analytics.gtm.b bVar, dagger.a aVar) {
        commonAppApplication.getClass();
        sharedPreferences.getClass();
        dVar.getClass();
        aVar.getClass();
        this.f39041a = commonAppApplication;
        this.b = sharedPreferences;
        this.f39042c = dVar;
        this.f39043d = aVar;
        FirebaseRemoteConfig firebaseRemoteConfig = null;
        try {
            FirebaseApp firebaseAppInitializeApp = FirebaseApp.initializeApp(commonAppApplication);
            if (firebaseAppInitializeApp != null) {
                firebaseRemoteConfig = FirebaseRemoteConfig.getInstance(firebaseAppInitializeApp);
            }
        } catch (Exception e2) {
            w.f("FirebaseConfig", "exception when initializing firebase remote config", e2);
        }
        this.f39045f = firebaseRemoteConfig;
        this.f39046g = new HashSet();
        if (firebaseRemoteConfig != null) {
            firebaseRemoteConfig.setDefaultsAsync(p.remote_config_defaults);
        }
        this.f39047h = new LinkedHashMap();
    }

    public final boolean a(String str, boolean z) {
        FirebaseRemoteConfig firebaseRemoteConfig = this.f39045f;
        SharedPreferences sharedPreferences = this.b;
        try {
            if (sharedPreferences.contains(str)) {
                return j.O(sharedPreferences.getString(str, String.valueOf(z)), z);
            }
            FirebaseRemoteConfigValue firebaseRemoteConfigValue = (FirebaseRemoteConfigValue) this.f39047h.get(str);
            if (firebaseRemoteConfigValue != null) {
                return firebaseRemoteConfigValue.asBoolean();
            }
            return firebaseRemoteConfig != null ? firebaseRemoteConfig.getBoolean(str) : z;
        } catch (IllegalArgumentException e2) {
            w.l("FirebaseConfig", e2);
            return firebaseRemoteConfig != null ? firebaseRemoteConfig.getBoolean(str) : z;
        }
    }

    public final long b(String str, long j2) {
        long jAsLong;
        FirebaseRemoteConfig firebaseRemoteConfig = this.f39045f;
        SharedPreferences sharedPreferences = this.b;
        try {
            if (sharedPreferences.contains(str)) {
                return j.U(j2, sharedPreferences.getString(str, String.valueOf(j2)));
            }
            FirebaseRemoteConfigValue firebaseRemoteConfigValue = (FirebaseRemoteConfigValue) this.f39047h.get(str);
            if (firebaseRemoteConfigValue != null) {
                jAsLong = firebaseRemoteConfigValue.asLong();
            } else {
                jAsLong = firebaseRemoteConfig != null ? firebaseRemoteConfig.getLong(str) : j2;
            }
            return jAsLong == 0 ? j2 : jAsLong;
        } catch (IllegalArgumentException e2) {
            w.l("FirebaseConfig", e2);
            long j3 = firebaseRemoteConfig != null ? firebaseRemoteConfig.getLong(str) : j2;
            return j3 == 0 ? j2 : j3;
        }
    }

    public final String c(String str) {
        String string;
        String string2;
        FirebaseRemoteConfig firebaseRemoteConfig = this.f39045f;
        SharedPreferences sharedPreferences = this.b;
        try {
            if (sharedPreferences.contains(str)) {
                String string3 = sharedPreferences.getString(str, "true");
                if (string3 != null && !StringsKt.T(string3)) {
                    return string3;
                }
            } else {
                FirebaseRemoteConfigValue firebaseRemoteConfigValue = (FirebaseRemoteConfigValue) this.f39047h.get(str);
                String strAsString = firebaseRemoteConfigValue != null ? firebaseRemoteConfigValue.asString() : null;
                if (strAsString != null && !StringsKt.T(strAsString)) {
                    return strAsString;
                }
                if (firebaseRemoteConfig != null && (string2 = firebaseRemoteConfig.getString(str)) != null) {
                    return string2;
                }
            }
            return "true";
        } catch (IllegalArgumentException e2) {
            w.l("FirebaseConfig", e2);
            return (firebaseRemoteConfig == null || (string = firebaseRemoteConfig.getString(str)) == null) ? "true" : string;
        }
    }

    public final String d(String str, String str2) {
        FirebaseRemoteConfigValue value;
        String strAsString;
        str.getClass();
        FirebaseRemoteConfig firebaseRemoteConfig = this.f39045f;
        return (firebaseRemoteConfig == null || (value = firebaseRemoteConfig.getValue(str)) == null || (strAsString = value.asString()) == null) ? str2 : strAsString;
    }
}
