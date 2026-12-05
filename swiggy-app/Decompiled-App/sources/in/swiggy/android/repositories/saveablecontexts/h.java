package in.swiggy.android.repositories.saveablecontexts;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.ArrayMap;
import androidx.work.impl.b0;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.i;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commons.utils.w;
import java.io.File;
import java.io.FileReader;
import java.io.Reader;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001R4\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0004\u0010\u0005\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lin/swiggy/android/repositories/saveablecontexts/h;", "Lin/swiggy/android/repositories/interfaces/b;", "", "", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Ljava/util/Map;", "getPersistedExperimentsMap", "()Ljava/util/Map;", "setPersistedExperimentsMap", "(Ljava/util/Map;)V", "getPersistedExperimentsMap$annotations", "()V", "persistedExperimentsMap", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class h implements in.swiggy.android.repositories.interfaces.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient Context f62853a;
    public final transient SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient SharedPreferences f62854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("experiments_map")
    @NotNull
    private Map<String, String> persistedExperimentsMap;

    public h(SwiggyApplication swiggyApplication) {
        swiggyApplication.getClass();
        swiggyApplication.getClass();
        this.f62853a = swiggyApplication;
        SharedPreferences sharedPreferencesF = in.swiggy.android.feature.logout.a.F(swiggyApplication);
        sharedPreferencesF.getClass();
        this.b = sharedPreferencesF;
        SharedPreferences sharedPreferencesF2 = in.swiggy.android.feature.logout.a.F(swiggyApplication);
        sharedPreferencesF2.getClass();
        this.f62854c = sharedPreferencesF2;
        this.persistedExperimentsMap = new LinkedHashMap();
        Executors.newSingleThreadExecutor().execute(new i(this, 22));
    }

    public static void a(h hVar) {
        String str = "";
        SharedPreferences sharedPreferences = hVar.b;
        Object objA = null;
        if (j.C(Boolean.valueOf(sharedPreferences.getBoolean("xp_experiment.PRODUCTION.old_deleted", false)))) {
            File file = new File(hVar.f62853a.getFilesDir(), "xp_experiment.PRODUCTION");
            if (file.exists()) {
                try {
                    w.e("XpExperimentContext", "Loading from file:" + file);
                    FileReader fileReader = new FileReader(file);
                    Gson gson = in.swiggy.android.tejas.commons.utils.a.a().f31976a;
                    objA = gson == null ? gson.fromJson((Reader) fileReader, h.class) : GsonInstrumentation.fromJson(gson, (Reader) fileReader, h.class);
                } catch (Throwable th) {
                    w.l("XpExperimentContext", th);
                }
            }
            synchronized (hVar) {
                x.E(new com.amazonaws.waf.mobilesdk.j.f(hVar, 7), io.reactivex.schedulers.f.f86927c);
            }
            com.facebook.appevents.internal.e.P(sharedPreferences, "xp_experiment.PRODUCTION.old_deleted", Boolean.TRUE);
        } else {
            try {
                String string = sharedPreferences.getString("xp_experiment.PRODUCTION", "");
                if (string != null) {
                    str = string;
                }
                objA = in.swiggy.android.tejas.commons.utils.a.a().a(str, h.class);
            } catch (Exception unused) {
            }
        }
        h hVar2 = (h) objA;
        if (hVar2 != null) {
            hVar.persistedExperimentsMap = hVar2.persistedExperimentsMap;
        }
        hVar.c();
    }

    public final String b(String str, String str2) {
        str.getClass();
        str2.getClass();
        String str3 = this.persistedExperimentsMap.get(str);
        if (str3 != null) {
            return str3;
        }
        String string = this.f62854c.getString(str, str2);
        return string == null ? "" : string;
    }

    public final void c() {
        for (Map.Entry<String, String> entry : this.persistedExperimentsMap.entrySet()) {
            String string = this.f62854c.getString("xp_experiment_" + ((Object) entry.getKey()), "");
            if (string == null) {
                string = "";
            }
            if (!string.equals("")) {
                this.persistedExperimentsMap.put(entry.getKey(), string);
            }
        }
    }

    public final synchronized void d() {
        x.E(new b0(4, this, this), io.reactivex.schedulers.f.f86927c);
    }

    public final void e(ArrayMap arrayMap) {
        this.persistedExperimentsMap = arrayMap == null ? new LinkedHashMap<>() : arrayMap;
        c();
        w.e("XpExperimentContext", arrayMap != null ? m.t().c(arrayMap) : null);
        d();
    }

    public final void f(HashMap map) {
        this.persistedExperimentsMap.putAll(map == null ? new LinkedHashMap() : map);
        c();
        w.e("XpExperimentContext", map != null ? m.t().c(map) : null);
        d();
    }

    public final boolean g(String str) {
        str.getClass();
        return this.persistedExperimentsMap.containsKey(str);
    }
}
