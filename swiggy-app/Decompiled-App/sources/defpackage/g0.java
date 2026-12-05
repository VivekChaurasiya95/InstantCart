package defpackage;

import androidx.activity.a;
import androidx.camera.camera2.internal.l;
import com.bureau.base.Environment;
import com.bureau.devicefingerprint.usecases.IOCoroutineDispatcher;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IOCoroutineDispatcher f27478a;
    public final Gson b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f27479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f27481e;

    public g0(Environment environment, IOCoroutineDispatcher iOCoroutineDispatcher, Gson gson, boolean z) {
        Deobfuscator$devicefingerprint$Release.getString(-81494560068995L);
        environment.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-81546099676547L);
        iOCoroutineDispatcher.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-81640588957059L);
        gson.getClass();
        this.f27478a = iOCoroutineDispatcher;
        this.b = gson;
        this.f27479c = z;
        this.f27480d = environment == Environment.ENV_PRODUCTION ? "https://dia.bureau.id" : "https://dia.stg.bureau.id";
        this.f27481e = LazyKt.lazy(new b0.LPT9(this));
    }

    public static String a(int i2) {
        if (i2 == 400) {
            return Deobfuscator$devicefingerprint$Release.getString(-81898286994819L);
        }
        if (i2 == 401) {
            return Deobfuscator$devicefingerprint$Release.getString(-82014251111811L);
        }
        if (i2 == 403) {
            return Deobfuscator$devicefingerprint$Release.getString(-82070085686659L);
        }
        if (i2 == 409) {
            return Deobfuscator$devicefingerprint$Release.getString(-82177459869059L);
        }
        if (i2 == 429) {
            return Deobfuscator$devicefingerprint$Release.getString(-82254769280387L);
        }
        if (i2 != 500) {
            return i2 != 503 ? l.i(i2, "Request failed with status ") : Deobfuscator$devicefingerprint$Release.getString(-82435157906819L);
        }
        return Deobfuscator$devicefingerprint$Release.getString(-82340668626307L);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x007e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a6  */
    public static final String b(g0 g0Var, String str, int i2) {
        String strA;
        Object obj;
        String string;
        Object obj2;
        Object obj3;
        g0Var.getClass();
        if (StringsKt.T(str)) {
            return a(i2);
        }
        Gson gson = g0Var.b;
        Object objFromJson = gson == null ? gson.fromJson(str, Map.class) : GsonInstrumentation.fromJson(gson, str, Map.class);
        String str2 = null;
        Map map = objFromJson instanceof Map ? (Map) objFromJson : null;
        Object obj4 = map != null ? map.get(Deobfuscator$devicefingerprint$Release.getString(-81743668172163L)) : null;
        Map map2 = obj4 instanceof Map ? (Map) obj4 : null;
        if (map2 == null || (obj3 = map2.get(Deobfuscator$devicefingerprint$Release.getString(-81769437975939L))) == null || (strA = obj3.toString()) == null) {
            if (map2 != null || (obj2 = map2.get(Deobfuscator$devicefingerprint$Release.getString(-81803797714307L))) == null || (strA = obj2.toString()) == null || StringsKt.T(strA)) {
                strA = null;
            }
            if (strA == null) {
                if (map2 != null && (obj = map2.get(Deobfuscator$devicefingerprint$Release.getString(-81855337321859L))) != null && (string = obj.toString()) != null && !StringsKt.T(string)) {
                    str2 = string;
                }
                if (str2 == null) {
                    strA = a(i2);
                } else {
                    strA = str2;
                }
            }
        } else {
            if (StringsKt.T(strA)) {
                strA = null;
            }
            if (strA == null) {
                if (map2 != null) {
                    strA = null;
                } else {
                    strA = null;
                }
                if (strA == null) {
                    if (map2 != null) {
                        str2 = string;
                    }
                    if (str2 == null) {
                        strA = a(i2);
                    } else {
                        strA = str2;
                    }
                }
            }
        }
        if (i2 == 400) {
            return w.k("Bad request: ", strA);
        }
        if (i2 == 401) {
            return w.k("Authentication failed: ", strA);
        }
        if (i2 == 403) {
            return w.k("Access denied: ", strA);
        }
        if (i2 == 409) {
            return w.k("Conflict: ", strA);
        }
        if (i2 == 429) {
            return w.k("Too many requests: ", strA);
        }
        if (i2 != 500) {
            return i2 != 503 ? a.i(i2, "Request failed (", "): ", strA) : w.k("Service unavailable: ", strA);
        }
        return w.k("Server error: ", strA);
    }
}
