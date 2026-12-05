package in.swiggy.android.compose.search.navigation;

import android.view.View;
import androidx.compose.ui.platform.f2;
import androidx.compose.ui.platform.j1;
import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import in.swiggy.android.compose.screen.host.NavigationBackOutcome;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.screen.host.a2;
import in.swiggy.android.compose.screen.host.h3;
import in.swiggy.android.compose.screen.host.lc;
import in.swiggy.android.compose.screen.host.o2;
import in.swiggy.android.compose.screen.host.u0;
import in.swiggy.android.compose.screen.host.u1;
import in.swiggy.android.compose.search.core.q0;
import in.swiggy.android.compose.search.core.r0;
import in.swiggy.android.compose.search.core.s0;
import in.swiggy.android.compose.search.core.t0;
import in.swiggy.android.compose.search.core.v0;
import in.swiggy.android.compose.search.core.w0;
import in.swiggy.android.compose.search.core.x0;
import in.swiggy.android.compose.search.core.y0;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class w implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.focus.r f36427a;
    public final /* synthetic */ f2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.focus.j f36428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f36429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SearchRoute f36430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f36431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.search.state.l f36432g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c0 f36433h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f36434i;

    public w(androidx.compose.ui.focus.r rVar, f2 f2Var, androidx.compose.ui.focus.j jVar, o2 o2Var, SearchRoute searchRoute, a0 a0Var, in.swiggy.android.compose.search.state.l lVar, c0 c0Var, View view) {
        this.f36427a = rVar;
        this.b = f2Var;
        this.f36428c = jVar;
        this.f36429d = o2Var;
        this.f36430e = searchRoute;
        this.f36431f = a0Var;
        this.f36432g = lVar;
        this.f36433h = c0Var;
        this.f36434i = view;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        NavigationBackOutcome navigationBackOutcome;
        y0 y0Var = (y0) obj;
        c0 c0Var = this.f36433h;
        in.swiggy.android.listingkit.interfaces.k kVar = c0Var.q;
        if (y0Var instanceof w0) {
            androidx.compose.ui.focus.r.a(this.f36427a);
        } else {
            boolean z = y0Var instanceof x0;
            f2 f2Var = this.b;
            if (z) {
                if (f2Var != null) {
                    ((j1) f2Var).b();
                }
            } else if (y0Var instanceof r0) {
                ((androidx.compose.ui.focus.m) this.f36428c).c(false);
                if (f2Var != null) {
                    ((j1) f2Var).a();
                }
            } else if (Intrinsics.e(y0Var, t0.f36145a)) {
                String str = this.f36430e.f34591h;
                o2 o2Var = this.f36429d;
                o2Var.getClass();
                str.getClass();
                h3 h3Var = o2Var.f35321a;
                h3Var.getClass();
                ComposeHostRoute composeHostRouteB = h3Var.b();
                if (composeHostRouteB == null) {
                    navigationBackOutcome = NavigationBackOutcome.AtActivityRoot;
                } else if (Intrinsics.e(composeHostRouteB.getF34558e(), str)) {
                    u0 u0Var = h3Var.f34994c;
                    u0Var.getClass();
                    androidx.navigation3.runtime.f fVar = (androidx.navigation3.runtime.f) u0Var.f35669a.get(str);
                    if (fVar != null) {
                        fVar.clear();
                    }
                    u0Var.b.remove(str);
                    navigationBackOutcome = (NavigationBackOutcome) h3Var.f34996e.b(new lc(4, h3Var, str));
                } else {
                    navigationBackOutcome = NavigationBackOutcome.SourceMismatch;
                }
                if (navigationBackOutcome == NavigationBackOutcome.AtActivityRoot) {
                    a2 a2Var = o2Var.b;
                    a2Var.f34619a.a(u1.f35670a);
                }
            } else {
                boolean z2 = y0Var instanceof in.swiggy.android.compose.search.core.u0;
                a0 a0Var = this.f36431f;
                in.swiggy.android.compose.search.state.l lVar = this.f36432g;
                if (z2) {
                    if (a0Var.a()) {
                        in.swiggy.android.compose.search.core.u0 u0Var2 = (in.swiggy.android.compose.search.core.u0) y0Var;
                        if (!lVar.x && lVar.C && Intrinsics.e(lVar.t.f34590g, u0Var2.b)) {
                            in.swiggy.android.listingkit.interfaces.k.v(kVar, "deeplink", u0Var2.f36147a, null, 4);
                        }
                    }
                } else if (y0Var instanceof v0) {
                    if (a0Var.a()) {
                        v0 v0Var = (v0) y0Var;
                        in.swiggy.android.compose.search.result.b0 b0Var = v0Var.f36149a;
                        in.swiggy.android.compose.search.result.a0 a0Var2 = v0Var.b;
                        in.swiggy.android.compose.search.result.m mVar = lVar.p0;
                        if (!lVar.x && lVar.C && mVar.p(b0Var, a0Var2)) {
                            in.swiggy.android.listingkit.interfaces.k.v(kVar, a0Var2.f36546a, a0Var2.b, null, 4);
                            if (!lVar.x && mVar.p(b0Var, a0Var2)) {
                                mVar.y = null;
                                mVar.z = b0Var;
                            }
                        }
                    }
                } else if (y0Var instanceof q0) {
                    View view = this.f36434i;
                    view.announceForAccessibility(view.getContext().getString(in.swiggy.android.compose.search.a.search_content_loaded));
                } else {
                    if (!Intrinsics.e(y0Var, s0.f36143a)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    ((in.swiggy.android.commonapp.search.compose.voice.b) c0Var.f36350k).c(new t(a0Var, 2), new g(lVar));
                }
            }
        }
        return Unit.f87273a;
    }
}
