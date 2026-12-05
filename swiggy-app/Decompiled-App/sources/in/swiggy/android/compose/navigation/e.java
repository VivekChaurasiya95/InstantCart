package in.swiggy.android.compose.navigation;

import androidx.camera.camera2.internal.l;
import androidx.compose.foundation.lazy.layout.r1;
import androidx.work.impl.model.p;
import defpackage.w;
import in.swiggy.android.compose.screen.host.NavigationBackOutcome;
import in.swiggy.android.compose.screen.host.h3;
import in.swiggy.android.compose.screen.host.lc;
import in.swiggy.android.compose.screen.host.u1;
import in.swiggy.android.compose.screen.host.u2;
import in.swiggy.android.compose.screen.host.v2;
import java.util.LinkedHashMap;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f33839a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r1 f33840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v2 f33841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f33842e;

    public e(Object obj, String str, r1 r1Var, v2 v2Var, in.swiggy.android.analytics.interfaces.a aVar) {
        obj.getClass();
        r1Var.getClass();
        v2Var.getClass();
        aVar.getClass();
        this.f33839a = obj;
        this.b = str;
        this.f33840c = r1Var;
        this.f33841d = v2Var;
        this.f33842e = aVar;
        r1Var.f();
        LinkedHashMap linkedHashMap = (LinkedHashMap) r1Var.f4070d;
        Object cVar = linkedHashMap.get(obj);
        if (cVar == null) {
            cVar = new c();
            linkedHashMap.put(obj, cVar);
        }
        kotlinx.coroutines.flow.i.r(((c) cVar).f33835a);
    }

    public final void a(in.swiggy.android.compose.navigation.kit.a aVar) {
        r1 r1Var = this.f33840c;
        r1Var.getClass();
        Object obj = this.f33839a;
        obj.getClass();
        com.payu.crashlogger.e.p();
        LinkedHashMap linkedHashMap = (LinkedHashMap) r1Var.f4070d;
        c cVar = (c) linkedHashMap.get(obj);
        if ((cVar != null ? cVar.b : null) != null) {
            String str = aVar.f33847a;
            in.swiggy.android.analytics.interfaces.a aVar2 = this.f33842e;
            aVar2.d(aVar2.t("compose_host", "navigation_dropped", str, 9999));
            return;
        }
        String str2 = aVar.b;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) r1Var.f4071e;
        str2.getClass();
        r1Var.f();
        if (!(obj instanceof String)) {
            com.google.gson.internal.c.t("Navigation result restoration requires a String content key");
            return;
        }
        if (StringsKt.T(str2)) {
            com.google.gson.internal.c.t("requestId must not be blank");
            return;
        }
        Object obj2 = linkedHashMap2.get(str2);
        if (obj2 != null && !obj2.equals(obj)) {
            p.g(w.D("requestId ", str2, " is already registered to another navigation entry"));
            return;
        }
        Object cVar2 = linkedHashMap.get(obj);
        if (cVar2 == null) {
            cVar2 = new c();
            linkedHashMap.put(obj, cVar2);
        }
        c cVar3 = (c) cVar2;
        if (cVar3.b != null) {
            p.g(l.m(obj, "Navigation entry ", " already has an unresolved request"));
            return;
        }
        cVar3.b = str2;
        linkedHashMap2.put(str2, obj);
        r1Var.t();
        try {
            v2 v2Var = this.f33841d;
            v2Var.getClass();
            if (((NavigationInvocationOutcome) v2Var.f35767f.b(new u2(0, v2Var, obj, aVar))).getExpectsResult()) {
                return;
            }
            r1Var.g(obj, str2);
        } catch (Throwable th) {
            r1Var.g(obj, str2);
            throw th;
        }
    }

    public final void b() {
        NavigationBackOutcome navigationBackOutcome;
        NavigationBackOutcome navigationBackOutcome2;
        int i2 = 4;
        u1 u1Var = u1.f35670a;
        Object obj = this.f33839a;
        String str = this.b;
        v2 v2Var = this.f33841d;
        if (str == null) {
            v2Var.getClass();
            obj.getClass();
            h3 h3Var = v2Var.f35766e.f35821a;
            if (h3Var == null || (navigationBackOutcome2 = (NavigationBackOutcome) h3Var.f34996e.b(new lc(i2, h3Var, obj))) == null) {
                navigationBackOutcome2 = NavigationBackOutcome.AtActivityRoot;
            }
            if (navigationBackOutcome2 == NavigationBackOutcome.AtActivityRoot) {
                v2Var.f35765d.f34619a.a(u1Var);
                return;
            }
            return;
        }
        v2Var.getClass();
        obj.getClass();
        h3 h3Var2 = v2Var.f35766e.f35821a;
        if (h3Var2 == null || (navigationBackOutcome = (NavigationBackOutcome) h3Var2.f34996e.b(new lc(i2, h3Var2, obj))) == null) {
            navigationBackOutcome = NavigationBackOutcome.AtActivityRoot;
        }
        if (navigationBackOutcome == NavigationBackOutcome.AtActivityRoot) {
            v2Var.f35765d.f34619a.a(u1Var);
        }
    }
}
