package in.swiggy.android.dish.dishviewmodels;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.usecases.n1;
import in.swiggy.android.menucommons.datamodel.h1;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public final class e0 implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43535a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f43536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f43537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f43538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f43539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f43540g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f43541h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f43542i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f43543j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f43544k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f43545l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f43546m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;

    public /* synthetic */ e0(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9, dagger.internal.e eVar10, dagger.internal.e eVar11, dagger.internal.e eVar12, dagger.internal.e eVar13, dagger.internal.e eVar14, dagger.internal.e eVar15, int i2) {
        this.f43535a = i2;
        this.b = eVar;
        this.f43536c = eVar2;
        this.f43537d = eVar3;
        this.f43538e = eVar4;
        this.f43539f = eVar5;
        this.f43540g = eVar6;
        this.f43541h = eVar7;
        this.f43542i = eVar8;
        this.f43543j = eVar9;
        this.f43544k = eVar10;
        this.f43545l = eVar11;
        this.f43546m = eVar12;
        this.n = eVar13;
        this.o = eVar14;
        this.p = eVar15;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f43535a;
        dagger.internal.e eVar = this.p;
        dagger.internal.e eVar2 = this.o;
        dagger.internal.e eVar3 = this.n;
        dagger.internal.e eVar4 = this.f43546m;
        dagger.internal.e eVar5 = this.f43545l;
        dagger.internal.e eVar6 = this.f43544k;
        dagger.internal.e eVar7 = this.f43543j;
        dagger.internal.e eVar8 = this.f43542i;
        dagger.internal.e eVar9 = this.f43541h;
        dagger.internal.e eVar10 = this.f43540g;
        dagger.internal.e eVar11 = this.f43539f;
        dagger.internal.e eVar12 = this.f43538e;
        dagger.internal.e eVar13 = this.f43537d;
        dagger.internal.e eVar14 = this.f43536c;
        dagger.internal.e eVar15 = this.b;
        switch (i2) {
            case 0:
                d0 d0Var = (d0) obj;
                d0Var.b = (in.swiggy.android.listingkit.interfaces.k) eVar15.get();
                d0Var.f43523c = (h1) eVar14.get();
                d0Var.f43526f = (in.swiggy.dls.componentkit.menuitem.usecase.a) eVar13.get();
                d0Var.f43527g = (in.swiggy.android.apputils.usecase.d) eVar12.get();
                d0Var.f43529i = (IFeatureFlags) eVar10.get();
                d0Var.f43530j = (in.swiggy.android.commonsui.utils.dls.j) eVar9.get();
                d0Var.f43531k = (in.swiggy.android.commonsui.utils.dls.i) eVar8.get();
                d0Var.f43532l = (in.swiggy.android.commons.utils.a) eVar7.get();
                d0Var.f43533m = (in.swiggy.android.differentialapps.b) eVar6.get();
                d0Var.n = (in.swiggy.android.dish.badge.d) eVar5.get();
                d0Var.o = (in.swiggy.android.apputils.c0) eVar4.get();
                d0Var.f43524d = (in.swiggy.android.listingkit.handlers.a) eVar3.get();
                d0Var.f43525e = (in.swiggy.android.listingkit.handlers.c) eVar2.get();
                d0Var.f43528h = (in.swiggy.android.dishkit.interfaces.a) eVar.get();
                break;
            case 1:
                in.swiggy.android.mxn.feature.dynamicwidget.e eVar16 = (in.swiggy.android.mxn.feature.dynamicwidget.e) obj;
                eVar16.V = dagger.internal.b.a(eVar15);
                eVar16.W = dagger.internal.b.a(eVar14);
                eVar16.X = (in.swiggy.android.commonsui.utils.dls.i) eVar13.get();
                eVar16.Y = (in.swiggy.android.listingkit.interfaces.k) eVar12.get();
                eVar16.Z = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) eVar11.get();
                eVar16.c0 = (in.swiggy.android.cappingsdk.b) eVar10.get();
                eVar16.p0 = (in.swiggy.android.analytics.newrelic.b) eVar9.get();
                eVar16.A0 = (in.swiggy.android.listingkit.utils.h) eVar8.get();
                eVar16.C0 = (in.swiggy.android.mxn.feature.dynamicwidget.h) eVar7.get();
                eVar16.c1 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) eVar6.get();
                eVar16.e1 = (io.reactivex.processors.b) eVar5.get();
                eVar16.g1 = (in.swiggy.android.mxn_common.helpers.d) eVar4.get();
                eVar16.p1 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) eVar3.get();
                eVar16.x1 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) eVar2.get();
                eVar16.y1 = (IFeatureFlags) eVar.get();
                break;
            default:
                in.swiggy.android.mxn.grid.nativemxn.u uVar = (in.swiggy.android.mxn.grid.nativemxn.u) obj;
                uVar.A = (io.reactivex.d) eVar15.get();
                uVar.B = (in.swiggy.android.mxn.grid.nativemxn.j) eVar14.get();
                uVar.C = ((Boolean) eVar13.get()).booleanValue();
                uVar.D = new WeakReference((in.swiggy.android.listingkit.handlers.c) eVar12.get());
                uVar.y3 = (in.swiggy.android.commonsui.utils.dls.j) eVar11.get();
                uVar.z3 = (in.swiggy.android.apputils.d0) eVar10.get();
                uVar.A3 = (in.swiggy.android.widget.commons.relevance.b) eVar9.get();
                uVar.B3 = (n1) eVar8.get();
                uVar.G3 = (in.swiggy.android.utils.d0) eVar7.get();
                uVar.H3 = (in.swiggy.android.cappingsdk.b) eVar6.get();
                uVar.K3 = (in.swiggy.android.mxn_common.helpers.d) eVar5.get();
                uVar.L3 = dagger.internal.b.a(eVar4);
                uVar.M3 = dagger.internal.b.a(eVar3);
                uVar.I3 = (in.swiggy.android.listingkit.handlers.a) eVar2.get();
                uVar.J3 = (in.swiggy.android.commonsui.lifecycle.a) eVar.get();
                break;
        }
    }
}
