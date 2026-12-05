package in.swiggy.android.commonapp.search.compose.result.filters;

import android.app.Application;
import android.content.SharedPreferences;
import androidx.databinding.n;
import androidx.navigation.p0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.search.result.filters.t0;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.smart_filters.f f31537a;
    public final in.swiggy.android.smart_filters.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.smart_filters.j f31538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.smart_filters.i f31539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f31540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f31541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f31542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f31543h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f31544i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Function0 f31545j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p0 f31546k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q0 f31547l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e0 f31548m;
    public final q0 n;
    public final e0 o;
    public final List p;
    public final androidx.databinding.b q;
    public final coil3.disk.a r;

    public l(in.swiggy.android.smart_filters.repository.a aVar, dagger.a aVar2, in.swiggy.android.smart_filters.f fVar, in.swiggy.android.analytics.interfaces.a aVar3, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commons.utils.contextservice.c cVar, Application application, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags) {
        aVar2.getClass();
        fVar.getClass();
        aVar3.getClass();
        jVar.getClass();
        cVar.getClass();
        application.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        this.f31537a = fVar;
        in.swiggy.android.smart_filters.g gVar = new in.swiggy.android.smart_filters.g();
        gVar.f64446a = aVar3;
        this.b = gVar;
        in.swiggy.android.smart_filters.j jVar2 = new in.swiggy.android.smart_filters.j(aVar, aVar2, fVar, gVar, aVar3, jVar, cVar, application, iFeatureFlags);
        this.f31538c = jVar2;
        in.swiggy.android.smart_filters.i iVar = jVar2.f64476m;
        this.f31539d = iVar;
        this.f31540e = new in.swiggy.android.dls.imageloading.a(new i(1), in.swiggy.android.commonsui.utils.dls.i.b(new in.swiggy.android.commonsui.utils.dls.i(sharedPreferences, application, cVar), null, null, 3));
        this.f31541f = new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.a(jVar, BusinessLine.Food, null, null, false, false, 1022), in.swiggy.android.commonsui.utils.dls.i.b(new in.swiggy.android.commonsui.utils.dls.i(sharedPreferences, application, cVar), null, null, 3));
        this.f31545j = new in.swiggy.android.cappingsdk.periodic.module.b(15);
        q0 q0VarA = kotlinx.coroutines.flow.i.a(null);
        this.f31547l = q0VarA;
        this.f31548m = kotlinx.coroutines.flow.i.d(q0VarA);
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(e());
        this.n = q0VarA2;
        this.o = kotlinx.coroutines.flow.i.d(q0VarA2);
        List listJ = a0.j(jVar2.f64473j, jVar2.f64474k, iVar.f64459h, iVar.f64460i, iVar.f64461j, iVar.f64462k, iVar.f64464m, iVar.o, iVar.p, iVar.q, iVar.t);
        this.p = listJ;
        this.q = new androidx.databinding.b(this, 2);
        this.r = new coil3.disk.a(this, 24);
        Iterator it = listJ.iterator();
        while (it.hasNext()) {
            ((n) it.next()).z(this.q);
        }
    }

    public final boolean a() {
        return !this.f31542g && ((Boolean) this.f31545j.invoke()).booleanValue();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f31542g) {
            return;
        }
        reset();
        this.f31542g = true;
        Iterator it = this.p.iterator();
        while (it.hasNext()) {
            ((n) it.next()).y3(this.q);
        }
        in.swiggy.android.smart_filters.j jVar = this.f31538c;
        u1 u1Var = jVar.f64469f;
        if (u1Var != null) {
            u1Var.e(null);
        }
        jVar.f64469f = null;
        in.swiggy.android.smart_filters.g gVar = this.b;
        gVar.b = "";
        gVar.f64449e = null;
        gVar.f64450f = null;
        gVar.f64451g = "";
        gVar.f64448d = "explore";
    }

    public final void d() {
        in.swiggy.android.compose.search.result.filters.q0 q0Var;
        boolean zA = a();
        q0 q0Var2 = this.f31547l;
        if (zA) {
            in.swiggy.android.smart_filters.j jVar = this.f31538c;
            if (jVar.f64473j.b) {
                String str = (String) jVar.f64474k.b;
                String str2 = this.f31544i;
                in.swiggy.android.compose.search.result.filters.q0 q0Var3 = (in.swiggy.android.compose.search.result.filters.q0) q0Var2.getValue();
                if (Intrinsics.e(q0Var3 != null ? q0Var3.f36819a : null, str)) {
                    in.swiggy.android.compose.search.result.filters.q0 q0Var4 = (in.swiggy.android.compose.search.result.filters.q0) q0Var2.getValue();
                    if (Intrinsics.e(q0Var4 != null ? q0Var4.b : null, str2) && (q0Var = (in.swiggy.android.compose.search.result.filters.q0) q0Var2.getValue()) != null && q0Var.f36821d == this.f31543h) {
                        return;
                    }
                }
                in.swiggy.android.compose.search.result.filters.q0 q0Var5 = new in.swiggy.android.compose.search.result.filters.q0(this.f31541f, str, str2, this.f31543h);
                q0Var2.getClass();
                q0Var2.l(null, q0Var5);
                return;
            }
        }
        q0Var2.k(null);
    }

    public final t0 e() {
        in.swiggy.android.smart_filters.i iVar = this.f31539d;
        boolean z = iVar.f64459h.b;
        String str = (String) iVar.f64460i.b;
        if (str == null) {
            str = "";
        }
        return new t0(z, str, iVar.f64461j.b, iVar.f64462k.b, iVar.f64464m.b, iVar.o.b, iVar.p.b, iVar.q.b, iVar.t.b, this.f31540e);
    }

    public final void reset() {
        if (this.f31542g) {
            return;
        }
        this.f31545j = new in.swiggy.android.cappingsdk.periodic.module.b(15);
        this.f31546k = null;
        this.f31543h = false;
        this.f31544i = null;
        this.f31547l.k(null);
        this.f31538c.i();
    }
}
