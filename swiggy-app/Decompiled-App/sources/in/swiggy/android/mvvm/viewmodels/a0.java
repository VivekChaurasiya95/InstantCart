package in.swiggy.android.mvvm.viewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.mvvm.home.d1;
import in.swiggy.android.overlay.data.OverlayRemovalState;
import in.swiggy.android.overlay.data.OverlayType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commoninterfaces.h f57988a;
    public final d1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.reactivex.disposables.a f57989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public io.reactivex.processors.a f57990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public io.reactivex.processors.a f57991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public io.reactivex.processors.a f57992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.a f57993g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.a f57994h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.a f57995i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f57996j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.commoninterfaces.f f57997k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.i f57998l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.a f57999m;
    public final Lazy n;
    public final ObservableBoolean o;
    public final ObservableField p;
    public boolean q;
    public boolean r;
    public final ObservableField s;
    public final ObservableField t;
    public final ObservableField u;
    public final q0 v;
    public final q0 w;
    public final q0 x;
    public final q0 y;

    public a0(in.swiggy.android.commoninterfaces.h hVar, d1 d1Var, io.reactivex.disposables.a aVar) {
        d1Var.getClass();
        aVar.getClass();
        this.f57988a = hVar;
        this.b = d1Var;
        this.f57989c = aVar;
        this.n = LazyKt.lazy(new in.swiggy.android.feature.bottombar.c(this, 13));
        this.o = new ObservableBoolean(false);
        this.p = new ObservableField();
        this.s = new ObservableField();
        this.t = new ObservableField();
        this.u = new ObservableField(Boolean.FALSE);
        q0 q0VarA = kotlinx.coroutines.flow.i.a(new in.swiggy.dls.componentkit.basecrouton.ui.a(false));
        this.v = q0VarA;
        this.w = q0VarA;
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(new in.swiggy.dls.componentkit.basecrouton.ui.a(false));
        this.x = q0VarA2;
        this.y = q0VarA2;
    }

    public final io.reactivex.processors.a a() {
        io.reactivex.processors.a aVar = this.f57990d;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("croutonDetails");
        throw null;
    }

    public final dagger.a b() {
        dagger.a aVar = this.f57993g;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public final io.reactivex.processors.a c() {
        io.reactivex.processors.a aVar = this.f57992f;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("paymentCrouton");
        throw null;
    }

    public final io.reactivex.processors.a d() {
        io.reactivex.processors.a aVar = this.f57991e;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("refundCrouton");
        throw null;
    }

    public final void e(boolean z) {
        in.swiggy.android.tejas.oldapi.network.responses.f fVarC;
        in.swiggy.android.tejas.oldapi.network.responses.f fVarC2;
        String subtitle;
        in.swiggy.android.tejas.oldapi.network.responses.f fVarC3;
        String title;
        q0 q0Var = this.v;
        ObservableField observableField = this.t;
        if (!z) {
            in.swiggy.dls.componentkit.basecrouton.ui.c cVar = (in.swiggy.dls.componentkit.basecrouton.ui.c) this.w.getValue();
            cVar.getClass();
            if (cVar instanceof in.swiggy.dls.componentkit.basecrouton.ui.b) {
                dagger.a aVar = this.f57996j;
                if (aVar == null) {
                    Intrinsics.l("overlayUseCase");
                    throw null;
                }
                Object obj = aVar.get();
                obj.getClass();
                in.swiggy.android.overlay.data.g gVar = new in.swiggy.android.overlay.data.g(OverlayType.PAYMENT_OVERLAY, OverlayRemovalState.ALL_SCREENS);
                String str = in.swiggy.android.overlay.handler.b.f61314k;
                ((in.swiggy.android.overlay.handler.b) obj).a(gVar, false);
                observableField.f(null);
                in.swiggy.dls.componentkit.basecrouton.ui.a aVar2 = new in.swiggy.dls.componentkit.basecrouton.ui.a(this.q);
                q0Var.getClass();
                q0Var.l(null, aVar2);
                this.q = false;
                return;
            }
            return;
        }
        dagger.a aVar3 = this.f57999m;
        if (aVar3 == null) {
            Intrinsics.l("croutonProvider");
            throw null;
        }
        in.swiggy.android.croutonFramework.a aVar4 = (in.swiggy.android.croutonFramework.a) aVar3.get();
        ObservableField observableField2 = this.p;
        in.swiggy.android.tejas.oldapi.network.responses.p pVar = (in.swiggy.android.tejas.oldapi.network.responses.p) observableField2.b;
        String str2 = (pVar == null || (fVarC3 = pVar.c()) == null || (title = fVarC3.getTitle()) == null) ? "" : title;
        in.swiggy.android.tejas.oldapi.network.responses.p pVar2 = (in.swiggy.android.tejas.oldapi.network.responses.p) observableField2.b;
        String str3 = (pVar2 == null || (fVarC2 = pVar2.c()) == null || (subtitle = fVarC2.getSubtitle()) == null) ? "" : subtitle;
        in.swiggy.android.tejas.oldapi.network.responses.p pVar3 = (in.swiggy.android.tejas.oldapi.network.responses.p) observableField2.b;
        String icon = (pVar3 == null || (fVarC = pVar3.c()) == null) ? null : fVarC.getIcon();
        in.swiggy.dls.componentkit.basecrouton.models.v vVar = in.swiggy.dls.componentkit.basecrouton.models.v.f80159c;
        in.swiggy.android.commonsui.utils.dls.i iVar = this.f57998l;
        if (iVar == null) {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
        in.swiggy.dls.componentkit.basecrouton.models.i iVarA = aVar4.a(new in.swiggy.dls.componentkit.basecrouton.models.q(str2, str3, icon, Integer.valueOf(com.bumptech.glide.d.Q()), in.swiggy.android.commonsui.utils.dls.i.c(iVar, 0, false, null, false, 31), vVar, new x(this, 2), new x(this, 3)));
        observableField.f(iVarA);
        Object aVar5 = iVarA != null ? in.swiggy.dls.componentkit.basecrouton.ui.b.f80207a : new in.swiggy.dls.componentkit.basecrouton.ui.a(false);
        q0Var.getClass();
        q0Var.l(null, aVar5);
    }

    public final void f(boolean z) {
        in.swiggy.android.tejas.oldapi.network.responses.f refundsDetail;
        in.swiggy.android.tejas.oldapi.network.responses.f refundsDetail2;
        in.swiggy.android.tejas.oldapi.network.responses.f refundsDetail3;
        if (!z) {
            h();
            return;
        }
        boolean zI = i();
        dagger.a aVar = this.f57999m;
        if (aVar == null) {
            Intrinsics.l("croutonProvider");
            throw null;
        }
        in.swiggy.android.croutonFramework.a aVar2 = (in.swiggy.android.croutonFramework.a) aVar.get();
        ObservableField observableField = this.p;
        in.swiggy.android.tejas.oldapi.network.responses.p pVar = (in.swiggy.android.tejas.oldapi.network.responses.p) observableField.b;
        String title = (pVar == null || (refundsDetail3 = pVar.getRefundsDetail()) == null) ? null : refundsDetail3.getTitle();
        String str = title == null ? "" : title;
        in.swiggy.android.tejas.oldapi.network.responses.p pVar2 = (in.swiggy.android.tejas.oldapi.network.responses.p) observableField.b;
        String subtitle = (pVar2 == null || (refundsDetail2 = pVar2.getRefundsDetail()) == null) ? null : refundsDetail2.getSubtitle();
        in.swiggy.dls.componentkit.basecrouton.models.i iVarA = aVar2.a(new in.swiggy.dls.componentkit.basecrouton.models.r(str, subtitle == null ? "" : subtitle, Integer.valueOf(in.swiggy.android.commonapp.g.refunds_imp_rupee_sign), Integer.valueOf(com.bumptech.glide.d.Q()), in.swiggy.dls.componentkit.basecrouton.models.v.f80159c, new x(this, 0), new x(this, 1)));
        this.s.f(iVarA);
        if (iVarA != null) {
            this.u.f(Boolean.TRUE);
        }
        Object aVar3 = iVarA != null ? in.swiggy.dls.componentkit.basecrouton.ui.b.f80207a : new in.swiggy.dls.componentkit.basecrouton.ui.a(false);
        q0 q0Var = this.x;
        q0Var.getClass();
        q0Var.l(null, aVar3);
        if (zI || !i()) {
            return;
        }
        in.swiggy.android.commoninterfaces.f fVar = this.f57997k;
        if (fVar == null) {
            Intrinsics.l("screenNameFromActivityProvider");
            throw null;
        }
        String strR = fVar.R();
        in.swiggy.android.tejas.oldapi.network.responses.p pVar3 = (in.swiggy.android.tejas.oldapi.network.responses.p) a().s();
        if (pVar3 == null || (refundsDetail = pVar3.getRefundsDetail()) == null) {
            return;
        }
        in.swiggy.android.analytics.gtm.c cVarF = ((in.swiggy.android.analytics.interfaces.a) b().get()).f(9999, strR, "impression-refund-crouton", "", refundsDetail.a());
        cVarF.getClass();
        ((in.swiggy.android.analytics.interfaces.a) b().get()).a(cVarF);
    }

    public final boolean g() {
        in.swiggy.android.tejas.oldapi.network.responses.p pVar = (in.swiggy.android.tejas.oldapi.network.responses.p) a().s();
        return (pVar != null ? pVar.c() : null) != null;
    }

    public final void h() {
        this.s.f(null);
        in.swiggy.dls.componentkit.basecrouton.ui.a aVar = new in.swiggy.dls.componentkit.basecrouton.ui.a(this.r);
        q0 q0Var = this.x;
        q0Var.getClass();
        q0Var.l(null, aVar);
        this.u.f(Boolean.FALSE);
        this.r = false;
    }

    public final boolean i() {
        in.swiggy.dls.componentkit.basecrouton.ui.c cVar = (in.swiggy.dls.componentkit.basecrouton.ui.c) this.y.getValue();
        cVar.getClass();
        return cVar instanceof in.swiggy.dls.componentkit.basecrouton.ui.b;
    }

    public final boolean j() {
        in.swiggy.android.tejas.oldapi.network.responses.p pVar;
        in.swiggy.android.feature.groupcart.c cVarP4;
        in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar;
        if (g() && (pVar = (in.swiggy.android.tejas.oldapi.network.responses.p) a().s()) != null && pVar.c() != null) {
            Boolean bool = (Boolean) c().s();
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.e(bool, bool2)) {
                boolean zE = Intrinsics.e((Boolean) d().s(), bool2);
                in.swiggy.android.mvvm.home.viewmodel.w wVar = (in.swiggy.android.mvvm.home.viewmodel.w) this.f57988a;
                boolean z = wVar.O5() || wVar.u5().g() || ((cVarP4 = wVar.P4()) != null && cVarP4.c()) || wVar.C3.b || !wVar.B3.b || zE || wVar.v5().k2.b || wVar.D4 || ((fVar = wVar.b4) != null && fVar.a().b);
                if (wVar.s.b && wVar.N5()) {
                    boolean z2 = !z;
                    if (wVar.g5().e()) {
                        z2 = true;
                    }
                    if (z2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean k() {
        in.swiggy.android.tejas.oldapi.network.responses.p pVar;
        in.swiggy.android.feature.groupcart.c cVarP4;
        in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar;
        in.swiggy.android.tejas.oldapi.network.responses.f refundsDetail;
        in.swiggy.android.tejas.oldapi.network.responses.p pVar2 = (in.swiggy.android.tejas.oldapi.network.responses.p) this.p.b;
        if (com.google.android.play.core.appupdate.b.z0((pVar2 == null || (refundsDetail = pVar2.getRefundsDetail()) == null) ? null : refundsDetail.getRefundId()) && (pVar = (in.swiggy.android.tejas.oldapi.network.responses.p) a().s()) != null && pVar.getRefundsDetail() != null && Intrinsics.e((Boolean) d().s(), Boolean.TRUE)) {
            in.swiggy.android.mvvm.home.viewmodel.w wVar = (in.swiggy.android.mvvm.home.viewmodel.w) this.f57988a;
            boolean z = wVar.O5() || wVar.u5().g() || ((cVarP4 = wVar.P4()) != null && cVarP4.c()) || wVar.C3.b || !wVar.B3.b || wVar.D4 || wVar.v5().k2.b || ((fVar = wVar.b4) != null && fVar.a().b);
            if (wVar.s.b && wVar.N5()) {
                boolean z2 = !z;
                if (wVar.g5().e()) {
                    z2 = true;
                }
                if (z2) {
                    return true;
                }
            }
        }
        return false;
    }
}
