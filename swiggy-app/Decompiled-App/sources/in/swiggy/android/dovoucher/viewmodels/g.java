package in.swiggy.android.dovoucher.viewmodels;

import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.w;
import in.swiggy.android.mxn.grid.viewmodels.q;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47527a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f47528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f47529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f47530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f47531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f47532g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f47533h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f47534i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f47535j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f47536k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f47537l;

    public g(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9, dagger.internal.c cVar, dagger.internal.e eVar10) {
        this.f47527a = 4;
        this.b = eVar;
        this.f47528c = eVar2;
        this.f47529d = eVar3;
        this.f47530e = eVar4;
        this.f47531f = eVar5;
        this.f47532g = eVar6;
        this.f47533h = eVar7;
        this.f47534i = eVar8;
        this.f47535j = eVar9;
        this.f47537l = cVar;
        this.f47536k = eVar10;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f47527a;
        dagger.internal.e eVar = this.f47536k;
        dagger.internal.e eVar2 = this.f47537l;
        dagger.internal.e eVar3 = this.f47535j;
        dagger.internal.e eVar4 = this.f47534i;
        dagger.internal.e eVar5 = this.f47533h;
        dagger.internal.e eVar6 = this.f47532g;
        dagger.internal.e eVar7 = this.f47531f;
        dagger.internal.e eVar8 = this.f47530e;
        dagger.internal.e eVar9 = this.f47529d;
        dagger.internal.e eVar10 = this.f47528c;
        dagger.internal.e eVar11 = this.b;
        switch (i2) {
            case 0:
                f fVar = (f) obj;
                fVar.f47512c = (in.swiggy.android.mvvm.services.k) eVar11.get();
                fVar.f47513d = (in.swiggy.android.dovoucher.usecase.f) eVar10.get();
                fVar.f47514e = (in.swiggy.android.dovoucher.usecase.d) eVar9.get();
                fVar.f47526m = (in.swiggy.android.analytics.interfaces.a) eVar8.get();
                fVar.n = (in.swiggy.android.analytics.impl.a) eVar7.get();
                fVar.o = (in.swiggy.android.commonsui.utils.dls.j) eVar6.get();
                fVar.p = (in.swiggy.android.commonsui.utils.dls.i) eVar5.get();
                fVar.q = (in.swiggy.android.commons.utils.contextservice.c) eVar4.get();
                fVar.r = (in.swiggy.android.listingkit.interfaces.k) eVar3.get();
                fVar.s = (d0) eVar2.get();
                break;
            case 1:
                j jVar = (j) obj;
                jVar.f47512c = (in.swiggy.android.mvvm.services.k) eVar11.get();
                jVar.f47513d = (in.swiggy.android.dovoucher.usecase.f) eVar10.get();
                jVar.f47514e = (in.swiggy.android.dovoucher.usecase.d) eVar9.get();
                jVar.f47541m = (in.swiggy.android.analytics.interfaces.a) eVar8.get();
                jVar.n = (in.swiggy.android.analytics.impl.a) eVar7.get();
                jVar.o = (in.swiggy.android.commonsui.utils.dls.j) eVar6.get();
                jVar.p = (in.swiggy.android.commonsui.utils.dls.i) eVar5.get();
                jVar.q = (in.swiggy.android.commons.utils.contextservice.c) eVar4.get();
                jVar.r = (in.swiggy.android.listingkit.interfaces.k) eVar3.get();
                jVar.s = (in.swiggy.android.repositories.interfaces.a) eVar.get();
                jVar.t = (d0) eVar2.get();
                break;
            case 2:
                in.swiggy.android.mxn.grid.viewmodels.remotelottie.e eVar12 = (in.swiggy.android.mxn.grid.viewmodels.remotelottie.e) obj;
                eVar12.H = (d0) eVar11.get();
                eVar12.I = (io.reactivex.d) eVar10.get();
                eVar12.J = (in.swiggy.android.cappingsdk.b) eVar9.get();
                eVar12.K = (w) eVar8.get();
                eVar12.L = (IFeatureFlags) eVar7.get();
                eVar12.N = (in.swiggy.android.mxn_common.helpers.d) eVar5.get();
                eVar12.O = (in.swiggy.android.commonsui.utils.p) eVar4.get();
                eVar12.P = (in.swiggy.android.commonsui.utils.dls.j) eVar3.get();
                eVar12.Q = (in.swiggy.android.commonsui.utils.dls.i) eVar.get();
                eVar12.M = (in.swiggy.android.listingkit.handlers.c) eVar2.get();
                break;
            case 3:
                in.swiggy.android.widget_item_booking_card.c cVar = (in.swiggy.android.widget_item_booking_card.c) obj;
                cVar.f79281e = (dagger.b) eVar11.get();
                cVar.f79282f = (in.swiggy.android.analytics.impl.a) eVar10.get();
                cVar.f79283g = (in.swiggy.android.commonsui.utils.dls.i) eVar9.get();
                cVar.f79284h = (in.swiggy.android.commonsui.utils.dls.j) eVar8.get();
                cVar.f79285i = (in.swiggy.android.listingkit.interfaces.k) eVar7.get();
                cVar.f79286j = (in.swiggy.android.analytics.interfaces.a) eVar6.get();
                cVar.f79287k = (in.swiggy.android.commons.utils.contextservice.c) eVar5.get();
                cVar.f79288l = (in.swiggy.android.commonsui.view.fonts.d) eVar4.get();
                cVar.f79289m = (in.swiggy.android.mvvm.services.k) eVar3.get();
                cVar.n = (in.swiggy.android.differentialapps.b) eVar.get();
                break;
            default:
                q qVar = (q) obj;
                qVar.F = (d0) eVar11.get();
                qVar.G = (in.swiggy.android.dynamicwidget.common.theme.d) eVar10.get();
                qVar.H = (dagger.b) eVar9.get();
                qVar.I = (dagger.b) eVar8.get();
                qVar.J = (dagger.b) eVar7.get();
                qVar.K = (dagger.b) eVar6.get();
                qVar.L = (in.swiggy.android.commonsui.utils.dls.j) eVar5.get();
                qVar.M = (in.swiggy.android.mndutils.interfaces.p) eVar4.get();
                qVar.N = (in.swiggy.android.commonsui.utils.dls.i) eVar3.get();
                qVar.S = (dagger.b) ((dagger.internal.c) eVar2).f27364a;
                break;
        }
    }

    public /* synthetic */ g(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9, dagger.internal.e eVar10, dagger.internal.e eVar11, int i2) {
        this.f47527a = i2;
        this.b = eVar;
        this.f47528c = eVar2;
        this.f47529d = eVar3;
        this.f47530e = eVar4;
        this.f47531f = eVar5;
        this.f47532g = eVar6;
        this.f47533h = eVar7;
        this.f47534i = eVar8;
        this.f47535j = eVar9;
        this.f47536k = eVar10;
        this.f47537l = eVar11;
    }
}
