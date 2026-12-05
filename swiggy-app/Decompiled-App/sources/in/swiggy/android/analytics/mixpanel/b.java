package in.swiggy.android.analytics.mixpanel;

import android.app.Application;
import android.view.View;
import com.facebook.appevents.j;
import com.google.android.material.internal.l;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.mixpanel.android.mpmetrics.t;
import com.mixpanel.android.sessionreplay.i;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mndutils.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.collections.EmptySet;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile String f30074a = "";
    public static double b = 100.0d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f30075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f30076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Set f30077e;

    static {
        Set setSynchronizedSet = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        setSynchronizedSet.getClass();
        f30077e = setSynchronizedSet;
    }

    public static void a(View view, String str) {
        if (view == null) {
            return;
        }
        try {
            f30077e.remove(view);
            i iVar = i.f23641a;
            if (i.b != null) {
                com.mixpanel.android.sessionreplay.sensitive_views.c.f23731d.remove(view);
            }
        } catch (Exception e2) {
            w.k(e2);
        }
    }

    public static t b(Application application) {
        String str = f30074a;
        if (StringsKt.T(str)) {
            str = null;
        }
        if (str == null) {
            return null;
        }
        try {
            n nVar = new n(11);
            nVar.f57224c = "https://api-in.mixpanel.com";
            return t.g(application, str, new in.swiggy.android.web.intentChooser.a(nVar));
        } catch (Exception e2) {
            w.k(e2);
            return null;
        }
    }

    public static void c(t tVar, in.swiggy.android.repositories.interfaces.a aVar) {
        in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) aVar;
        tVar.i(fVar.t(), true);
        l lVar = tVar.f23560f;
        String strB = fVar.B();
        if (strB != null && !StringsKt.T(strB)) {
            lVar.E("$name", fVar.B());
        }
        String strD = fVar.D();
        if (strD != null && !StringsKt.T(strD)) {
            lVar.E("$phone", fVar.D());
        }
        lVar.E(PaymentConstants.CUSTOMER_ID, fVar.t());
        String strN = fVar.N();
        if (strN == null || StringsKt.T(strN)) {
            return;
        }
        lVar.E("user_type", fVar.N());
    }

    public static void d(View view, String str) {
        if (view == null) {
            return;
        }
        try {
            f30077e.add(view);
            i iVar = i.f23641a;
            if (i.b != null) {
                com.mixpanel.android.sessionreplay.sensitive_views.c.f23731d.add(view);
            }
        } catch (Exception e2) {
            w.k(e2);
        }
    }

    public static void e(Application application, in.swiggy.android.repositories.interfaces.a aVar) {
        application.getClass();
        try {
            t tVarB = b(application);
            if (tVarB == null) {
                return;
            }
            c(tVarB, aVar);
            i iVar = i.f23641a;
            com.mixpanel.android.sessionreplay.h hVar = i.b;
            if (hVar != null) {
                String strT = ((in.swiggy.android.repositories.saveablecontexts.f) aVar).t();
                strT.getClass();
                com.mixpanel.android.sessionreplay.services.a aVar2 = hVar.f23634g;
                aVar2.getClass();
                com.mixpanel.android.sessionreplay.network.b bVar = aVar2.f23767e;
                bVar.getClass();
                bVar.f23720a = strT;
            }
        } catch (Exception e2) {
            w.k(e2);
        }
    }

    public static void f(Application application) {
        application.getClass();
        try {
            t tVarB = b(application);
            if (tVarB == null) {
                return;
            }
            i iVar = i.f23641a;
            com.mixpanel.android.sessionreplay.h hVar = i.b;
            if (hVar != null) {
                hVar.f23634g.b(new androidx.navigationevent.compose.c(11));
            }
            tVarB.l();
            if (hVar != null) {
                String strA = tVarB.f23561g.a();
                strA.getClass();
                com.mixpanel.android.sessionreplay.services.a aVar = hVar.f23634g;
                aVar.getClass();
                com.mixpanel.android.sessionreplay.network.b bVar = aVar.f23767e;
                bVar.getClass();
                bVar.f23720a = strA;
            }
        } catch (Exception e2) {
            w.k(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00ff A[Catch: Exception -> 0x0149, TryCatch #1 {Exception -> 0x0149, blocks: (B:50:0x00ef, B:52:0x00f8, B:54:0x0119, B:53:0x00ff), top: B:65:0x00ef }] */
    public static void g(String str, Application application, IFeatureFlags iFeatureFlags, in.swiggy.android.repositories.interfaces.a aVar) {
        Object objB;
        String strT;
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("im_session_replay_config");
        if (value == null) {
            value = "{\"im_session_replay_enabled\":false,\"sampling_percentage\":100.0}";
        }
        String value2 = iFeatureFlags.getValue("im_session_replay_configutaion");
        if (value2 == null) {
            value2 = "{\"flush_interval\":20,\"wifi_only\":false}";
        }
        String str2 = value2;
        if (j.O(iFeatureFlags.getValue("im_session_replay_kill_switch"), true)) {
            i();
            return;
        }
        r rVar = in.swiggy.android.commons.utils.t.f32023a;
        a aVar2 = null;
        objB = null;
        Object objB2 = null;
        if (StringsKt.T(value)) {
            objB = null;
        } else {
            try {
                r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                rVar2.getClass();
                objB = rVar2.b(value, h.Companion.serializer());
            } catch (Throwable th) {
                w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
                objB = null;
            }
        }
        h hVar = (h) objB;
        if (hVar != null) {
            r rVar3 = in.swiggy.android.commons.utils.t.f32023a;
            if (!StringsKt.T(str2)) {
                try {
                    r rVar4 = in.swiggy.android.commons.utils.t.f32023a;
                    rVar4.getClass();
                    objB2 = rVar4.b(str2, e.Companion.serializer());
                } catch (Throwable th2) {
                    w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th2.getMessage())));
                }
            }
            e eVar = (e) objB2;
            if (eVar == null) {
                eVar = new e();
            }
            aVar2 = new a(hVar.f30081a, hVar.b, eVar.f30079a, eVar.b);
        }
        if (aVar2 == null) {
            i();
            return;
        }
        if (!aVar2.f30071a) {
            i();
            return;
        }
        if (StringsKt.T("2f9f8a1bdce68a32ac1c1aeb5944a78b") || aVar2.b <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            i();
            return;
        }
        f30074a = "2f9f8a1bdce68a32ac1c1aeb5944a78b";
        b = kotlin.ranges.r.b(aVar2.b, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 100.0d);
        i iVar = i.f23641a;
        com.mixpanel.android.sessionreplay.h hVar2 = i.b;
        if (hVar2 != null) {
            h(hVar2);
            return;
        }
        if (f30075c) {
            return;
        }
        if (aVar != null) {
            try {
                if (((in.swiggy.android.repositories.saveablecontexts.f) aVar).T()) {
                    strT = ((in.swiggy.android.repositories.saveablecontexts.f) aVar).t();
                } else {
                    n nVar = new n(11);
                    nVar.f57224c = "https://api-in.mixpanel.com";
                    strT = t.g(application, "2f9f8a1bdce68a32ac1c1aeb5944a78b", new in.swiggy.android.web.intentChooser.a(nVar)).f23561g.a();
                }
            } catch (Exception e2) {
                if (f30076d < 2) {
                    f30075c = false;
                }
                w.k(e2);
                return;
            }
        } else {
            n nVar2 = new n(11);
            nVar2.f57224c = "https://api-in.mixpanel.com";
            strT = t.g(application, "2f9f8a1bdce68a32ac1c1aeb5944a78b", new in.swiggy.android.web.intentChooser.a(nVar2)).f23561g.a();
        }
        boolean z = aVar2.f30073d;
        long j2 = aVar2.f30072c;
        EmptySet emptySet = EmptySet.f87282a;
        emptySet.getClass();
        com.mixpanel.android.sessionreplay.models.d dVar = new com.mixpanel.android.sessionreplay.models.d();
        dVar.f23655a = z;
        dVar.b = j2;
        dVar.f23656c = false;
        dVar.f23657d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        dVar.f23658e = emptySet;
        dVar.f23659f = false;
        f30075c = true;
        f30076d++;
        strT.getClass();
        com.mixpanel.android.sessionreplay.c.a(application, strT, dVar, new in.swiggy.android.accounts.components.ui.header.e(27));
    }

    public static void h(com.mixpanel.android.sessionreplay.h hVar) {
        ArrayList<View> arrayList;
        Set set = f30077e;
        synchronized (set) {
            arrayList = new ArrayList(set);
        }
        for (View view : arrayList) {
            try {
                view.getClass();
                hVar.getClass();
                com.mixpanel.android.sessionreplay.sensitive_views.c.f23731d.add(view);
            } catch (Exception e2) {
                w.k(e2);
            }
        }
        if (hVar.f23640m) {
            return;
        }
        hVar.e(b);
    }

    public static void i() {
        try {
            i iVar = i.f23641a;
            com.mixpanel.android.sessionreplay.h hVar = i.b;
            if (hVar != null) {
                hVar.f();
            }
        } catch (Exception e2) {
            w.k(e2);
        }
    }
}
