package in.swiggy.android.discovery.usecases;

import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.LifecycleCoroutineScope;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.dls.theme.ThemeColorMode;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f42846a;
    public volatile boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.mndutils.model.h f42847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f42848d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public kotlinx.coroutines.u1 f42850f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.discovery.services.i f42855k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.discovery.services.k f42856l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.discovery.services.k f42857m;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f42849e = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashMap f42851g = new LinkedHashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f42852h = new ObservableBoolean(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f42853i = new ObservableBoolean(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final kotlinx.coroutines.flow.q0 f42854j = kotlinx.coroutines.flow.i.a(new in.swiggy.android.dlsutils.state.a("", "", new r(this, 3), new in.swiggy.android.dls.compose.superbutton.o(null), in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.a.f44472c, in.swiggy.android.dls.compose.superbutton.e.f44492a, null, null, null, ThemeColorMode.InstamartLight, AppType.Instamart, null, 106240));

    public i1(a aVar) {
        this.f42846a = aVar;
    }

    public final void a(LifecycleCoroutineScope lifecycleCoroutineScope, in.swiggy.android.discovery.services.t tVar, in.swiggy.android.discovery.services.s sVar) {
        lifecycleCoroutineScope.getClass();
        in.swiggy.android.mndutils.model.h hVar = this.f42847c;
        if (hVar == null) {
            return;
        }
        kotlinx.coroutines.u1 u1Var = this.f42850f;
        if (u1Var == null || !u1Var.a()) {
            this.f42850f = kotlinx.coroutines.n.w(lifecycleCoroutineScope, null, null, new ItemPassWrapperUseCase$activatePass$1(this, hVar, tVar, sVar, null), 3);
        }
    }

    public final void b(String str, String str2, double d2, boolean z) {
        in.swiggy.android.discovery.services.k kVar;
        str.getClass();
        LinkedHashMap linkedHashMap = this.f42851g;
        if (z) {
            linkedHashMap.put(str, new in.swiggy.android.tejas.im.activatePass.g(str2, d2));
        } else {
            linkedHashMap.remove(str);
        }
        boolean z2 = this.f42848d > 0 && linkedHashMap.size() >= this.f42848d;
        this.f42852h.f(z2);
        this.f42853i.f(true ^ linkedHashMap.isEmpty());
        if (!linkedHashMap.isEmpty()) {
            kotlinx.coroutines.flow.q0 q0Var = this.f42854j;
            in.swiggy.android.dlsutils.state.a aVarA = in.swiggy.android.dlsutils.state.a.a((in.swiggy.android.dlsutils.state.a) q0Var.getValue(), this.f42849e, null, null, null, null, 131070);
            q0Var.getClass();
            q0Var.l(null, aVarA);
        }
        if (z && z2 && (kVar = this.f42857m) != null) {
            kVar.invoke();
        }
    }

    public final void c() {
        d(false);
        this.f42851g.clear();
        this.f42852h.f(false);
        this.f42853i.f(false);
        this.f42847c = null;
        this.f42848d = 0;
        this.f42849e = "";
        kotlinx.coroutines.flow.q0 q0Var = this.f42854j;
        in.swiggy.android.dlsutils.state.a aVarA = in.swiggy.android.dlsutils.state.a.a((in.swiggy.android.dlsutils.state.a) q0Var.getValue(), "", null, null, null, null, 131070);
        q0Var.getClass();
        q0Var.l(null, aVarA);
        this.f42855k = null;
        this.f42856l = null;
        this.f42857m = null;
    }

    public final void d(boolean z) {
        kotlinx.coroutines.flow.q0 q0Var = this.f42854j;
        in.swiggy.android.dlsutils.state.a aVarA = in.swiggy.android.dlsutils.state.a.a((in.swiggy.android.dlsutils.state.a) q0Var.getValue(), null, null, z ? in.swiggy.android.dls.compose.superbutton.v.f44518a : in.swiggy.android.dls.compose.superbutton.w.f44519a, null, null, 131067);
        q0Var.getClass();
        q0Var.l(null, aVarA);
    }
}
