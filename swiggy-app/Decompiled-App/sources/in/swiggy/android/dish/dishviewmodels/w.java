package in.swiggy.android.dish.dishviewmodels;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dagger.a6;
import in.swiggy.android.dagger.v1;

/* JADX INFO: loaded from: classes6.dex */
public final class w implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43708a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f43709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f43710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f43711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f43712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f43713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f43714h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f43715i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f43716j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f43717k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f43718l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f43719m;
    public final dagger.internal.e n;

    public w(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, a6 a6Var, a6 a6Var2, a6 a6Var3, a6 a6Var4, a6 a6Var5, v1 v1Var, v1 v1Var2, a6 a6Var6, dagger.internal.e eVar5) {
        this.f43708a = 3;
        this.b = eVar;
        this.f43709c = eVar2;
        this.f43710d = eVar3;
        this.f43711e = eVar4;
        this.f43712f = a6Var;
        this.f43713g = a6Var2;
        this.f43714h = a6Var3;
        this.f43715i = a6Var4;
        this.f43716j = a6Var5;
        this.f43717k = v1Var;
        this.f43718l = v1Var2;
        this.n = a6Var6;
        this.f43719m = eVar5;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f43708a;
        dagger.internal.e eVar = this.f43719m;
        dagger.internal.e eVar2 = this.n;
        dagger.internal.e eVar3 = this.f43718l;
        dagger.internal.e eVar4 = this.f43717k;
        dagger.internal.e eVar5 = this.f43716j;
        dagger.internal.e eVar6 = this.f43715i;
        dagger.internal.e eVar7 = this.f43714h;
        dagger.internal.e eVar8 = this.f43713g;
        dagger.internal.e eVar9 = this.f43712f;
        dagger.internal.e eVar10 = this.f43711e;
        dagger.internal.e eVar11 = this.f43710d;
        dagger.internal.e eVar12 = this.f43709c;
        dagger.internal.e eVar13 = this.b;
        switch (i2) {
            case 0:
                v vVar = (v) obj;
                vVar.b = (in.swiggy.android.mvvm.services.k) eVar13.get();
                vVar.f43697c = (in.swiggy.android.commons.utils.contextservice.c) eVar12.get();
                vVar.f43698d = (SharedPreferences) eVar11.get();
                vVar.f43699e = (in.swiggy.android.apputils.f) eVar10.get();
                vVar.f43700f = (in.swiggy.android.analytics.interfaces.a) eVar9.get();
                vVar.f43701g = (in.swiggy.android.commonsui.view.fonts.d) eVar8.get();
                vVar.f43702h = (in.swiggy.android.repositories.interfaces.a) eVar7.get();
                vVar.f43705k = (in.swiggy.android.repositories.interfaces.b) eVar6.get();
                vVar.f43706l = (in.swiggy.android.dish.impl.a) eVar5.get();
                vVar.f43707m = (in.swiggy.android.apputils.configurablerating.b) eVar4.get();
                vVar.n = ((Long) eVar3.get()).longValue();
                vVar.f43703i = (in.swiggy.android.listingkit.handlers.a) eVar.get();
                vVar.f43704j = (in.swiggy.android.dish.impl.c) eVar2.get();
                break;
            case 1:
                in.swiggy.android.instamart_widgets.crossitems.b bVar = (in.swiggy.android.instamart_widgets.crossitems.b) obj;
                bVar.f54516k = (in.swiggy.android.imCart.y) eVar13.get();
                bVar.f54517l = (in.swiggy.android.gridsectionfactory.view.a) eVar12.get();
                bVar.f54518m = (in.swiggy.android.analytics.interfaces.a) eVar11.get();
                bVar.n = (in.swiggy.android.mvvm.services.k) eVar10.get();
                bVar.o = (in.swiggy.android.listingkit.interfaces.k) eVar9.get();
                bVar.p = dagger.internal.b.a(eVar8);
                bVar.q = (in.swiggy.android.commonsui.utils.dls.j) eVar7.get();
                bVar.r = (IFeatureFlags) eVar5.get();
                bVar.s = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) eVar4.get();
                bVar.t = (SharedPreferences) eVar3.get();
                bVar.u = dagger.internal.b.a(eVar);
                bVar.v = (in.swiggy.android.listingkit.handlers.c) eVar2.get();
                break;
            case 2:
                in.swiggy.android.instamart_widgets.inlinebanner.d dVar = (in.swiggy.android.instamart_widgets.inlinebanner.d) obj;
                dVar.n = dagger.internal.b.a(eVar13);
                dVar.o = dagger.internal.b.a(eVar12);
                dVar.p = dagger.internal.b.a(eVar11);
                dVar.q = dagger.internal.b.a(eVar10);
                dVar.r = dagger.internal.b.a(eVar9);
                dVar.s = dagger.internal.b.a(eVar8);
                dVar.t = dagger.internal.b.a(eVar7);
                dVar.u = dagger.internal.b.a(eVar6);
                dVar.w = dagger.internal.b.a(eVar5);
                dVar.x = dagger.internal.b.a(eVar4);
                dVar.y = dagger.internal.b.a(eVar3);
                dVar.v = (in.swiggy.android.listingkit.handlers.c) eVar.get();
                dVar.c0 = (in.swiggy.android.commonsui.lifecycle.a) eVar2.get();
                break;
            default:
                in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) obj;
                hVar.f67559l = (in.swiggy.android.mxn_common.helpers.d) eVar13.get();
                hVar.f67560m = (in.swiggy.android.track.v4.repository.e) eVar12.get();
                hVar.n = (SharedPreferences) eVar11.get();
                hVar.o = (in.swiggy.android.exoplayer.b) eVar10.get();
                hVar.p = dagger.internal.b.a(eVar9);
                hVar.q = dagger.internal.b.a(eVar8);
                hVar.r = dagger.internal.b.a(eVar7);
                hVar.s = dagger.internal.b.a(eVar6);
                hVar.t = dagger.internal.b.a(eVar5);
                hVar.u = dagger.internal.b.a(eVar4);
                hVar.v = dagger.internal.b.a(eVar3);
                hVar.w = dagger.internal.b.a((a6) eVar2);
                hVar.x = dagger.internal.b.a(eVar);
                break;
        }
    }

    public /* synthetic */ w(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9, dagger.internal.e eVar10, dagger.internal.e eVar11, dagger.internal.e eVar12, dagger.internal.e eVar13, int i2) {
        this.f43708a = i2;
        this.b = eVar;
        this.f43709c = eVar2;
        this.f43710d = eVar3;
        this.f43711e = eVar4;
        this.f43712f = eVar5;
        this.f43713g = eVar6;
        this.f43714h = eVar7;
        this.f43715i = eVar8;
        this.f43716j = eVar9;
        this.f43717k = eVar10;
        this.f43718l = eVar11;
        this.f43719m = eVar12;
        this.n = eVar13;
    }
}
