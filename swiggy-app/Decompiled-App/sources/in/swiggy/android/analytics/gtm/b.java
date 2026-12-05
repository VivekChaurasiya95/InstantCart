package in.swiggy.android.analytics.gtm;

import android.content.Context;
import android.os.Bundle;
import androidx.work.ExistingWorkPolicy;
import androidx.work.impl.model.p;
import androidx.work.t;
import androidx.work.u;
import androidx.work.y;
import com.facebook.appevents.j;
import com.google.android.gms.measurement.internal.w;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.feature.fingerprint.TnsApiWorker;
import in.swiggy.android.perfkit.jankstats.i;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes.dex */
public final class b implements in.swiggy.android.deeplinks.services.c, io.reactivex.functions.b, io.reactivex.functions.d {
    public static String b = "-";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f30011c = "-";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static w f30012d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static b f30013e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f30014f = "-";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30015a;

    public /* synthetic */ b(int i2) {
        this.f30015a = i2;
    }

    public static in.swiggy.android.repositories.explore.a a(Bundle bundle) {
        return in.swiggy.android.feature.search.g.a(bundle);
    }

    public static void b(in.swiggy.android.perfkit.logging.a aVar) {
        String strN = defpackage.w.n("PerfKit/", aVar.c(), RemoteSettings.FORWARD_SLASH_STRING, aVar.b());
        StringBuilder sb = new StringBuilder();
        sb.append(aVar.e());
        if (!aVar.a().isEmpty()) {
            sb.append(" | ");
            sb.append(CollectionsKt.b0(aVar.a().entrySet(), null, null, null, new i(6), 31));
        }
        String string = sb.toString();
        int i2 = in.swiggy.android.perfkit.perfkit.d.f61948a[aVar.d().ordinal()];
        if (i2 == 1) {
            in.swiggy.android.commons.utils.w.e(strN, string);
            return;
        }
        if (i2 == 2) {
            in.swiggy.android.commons.utils.w.j(strN, string);
            return;
        }
        if (i2 == 3) {
            Throwable thF = aVar.f();
            if (thF != null) {
                in.swiggy.android.commons.utils.w.p(strN, string, thF);
                return;
            } else {
                in.swiggy.android.commons.utils.w.o(strN, string);
                return;
            }
        }
        if (i2 != 4) {
            p.j();
            return;
        }
        Throwable thF2 = aVar.f();
        if (thF2 != null) {
            in.swiggy.android.commons.utils.w.i(strN, string, thF2);
        } else {
            in.swiggy.android.commons.utils.w.h(strN, string);
        }
    }

    public static void c(String str) {
        f30011c = str;
        if (f30012d == null || str == null) {
            return;
        }
        w.r(str);
    }

    public static void d(String str) {
        if (!com.bumptech.glide.d.e0(str) || str.equals(b)) {
            return;
        }
        String str2 = b;
        f30011c = str2;
        b = str;
        if (f30012d != null) {
            w.r(str2);
        }
    }

    public static void e(Context context, IFeatureFlags iFeatureFlags, boolean z) {
        AppType appType;
        iFeatureFlags.getClass();
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        if ((applicationContext instanceof CommonAppApplication ? (CommonAppApplication) applicationContext : null) == null || (appType = AppType.Swiggy) == null) {
            appType = AppType.Swiggy;
        }
        if (j.O(iFeatureFlags.getValue(com.bumptech.glide.d.h0(appType) ? "android_enable_fna_signals_toing" : "android_enable_fna_signals"), false) && context != null) {
            Context applicationContext2 = context.getApplicationContext();
            applicationContext2.getClass();
            Object objY = m.y(applicationContext2, m.o0(iFeatureFlags));
            if (z) {
                TnsApiWorker.o.set(true);
            }
            AtomicBoolean atomicBoolean = TnsApiWorker.o;
            t tVar = new t(TnsApiWorker.class);
            Pair[] pairArr = {new Pair("should_update_session_tag", Boolean.valueOf(TnsApiWorker.o.get()))};
            y yVar = new y();
            Pair pair = pairArr[0];
            yVar.b((String) pair.f87263a, pair.b);
            tVar.f12388c.f12657e = yVar.a();
            m.m(objY, "TnsApiWorker", ExistingWorkPolicy.REPLACE, (u) tVar.b());
        }
    }

    @Override // io.reactivex.functions.d
    public boolean test(Object obj) {
        return true;
    }

    public String toString() {
        switch (this.f30015a) {
            case 14:
                return "EmptyConsumer";
            default:
                return super.toString();
        }
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
    }
}
