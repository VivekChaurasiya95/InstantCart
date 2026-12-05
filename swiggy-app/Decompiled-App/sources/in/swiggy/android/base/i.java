package in.swiggy.android.base;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.utils.w;

/* JADX INFO: loaded from: classes.dex */
public final class i implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30506a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f30507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f30508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f30509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f30510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f30511g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f30512h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f30513i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f30514j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f30515k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f30516l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f30517m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;
    public final dagger.internal.e q;

    public /* synthetic */ i(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9, dagger.internal.e eVar10, dagger.internal.e eVar11, dagger.internal.e eVar12, dagger.internal.e eVar13, dagger.internal.e eVar14, dagger.internal.e eVar15, dagger.internal.e eVar16, int i2) {
        this.f30506a = i2;
        this.b = eVar;
        this.f30507c = eVar2;
        this.f30508d = eVar3;
        this.f30509e = eVar4;
        this.f30510f = eVar5;
        this.f30511g = eVar6;
        this.f30512h = eVar7;
        this.f30513i = eVar8;
        this.f30514j = eVar9;
        this.f30515k = eVar10;
        this.f30516l = eVar11;
        this.f30517m = eVar12;
        this.n = eVar13;
        this.o = eVar14;
        this.p = eVar15;
        this.q = eVar16;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f30506a;
        dagger.internal.e eVar = this.q;
        dagger.internal.e eVar2 = this.p;
        dagger.internal.e eVar3 = this.o;
        dagger.internal.e eVar4 = this.n;
        dagger.internal.e eVar5 = this.f30517m;
        dagger.internal.e eVar6 = this.f30516l;
        dagger.internal.e eVar7 = this.f30515k;
        dagger.internal.e eVar8 = this.f30514j;
        dagger.internal.e eVar9 = this.f30513i;
        dagger.internal.e eVar10 = this.f30512h;
        dagger.internal.e eVar11 = this.f30511g;
        dagger.internal.e eVar12 = this.f30510f;
        dagger.internal.e eVar13 = this.f30509e;
        dagger.internal.e eVar14 = this.f30508d;
        dagger.internal.e eVar15 = this.f30507c;
        dagger.internal.e eVar16 = this.b;
        switch (i2) {
            case 0:
                h hVar = (h) obj;
                hVar.f30499g = (in.swiggy.koordinates.compass.core.b) eVar16.get();
                hVar.f30500h = (in.swiggy.android.compass.defaulting.d) eVar14.get();
                hVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) eVar12.get();
                hVar.f30502j = (in.swiggy.android.repositories.interfaces.a) eVar11.get();
                hVar.f30503k = (SharedPreferences) eVar10.get();
                hVar.f30504l = (k) eVar9.get();
                hVar.f30505m = (k) eVar8.get();
                hVar.n = (in.swiggy.android.analytics.interfaces.a) eVar7.get();
                hVar.o = (in.swiggy.android.commons.utils.contextservice.c) eVar6.get();
                hVar.p = (in.swiggy.android.commons.utils.contextservice.c) eVar5.get();
                hVar.q = (in.swiggy.android.repositories.interfaces.b) eVar4.get();
                hVar.r = (in.swiggy.android.analytics.impl.a) eVar3.get();
                hVar.s = (in.swiggy.android.analytics.newrelic.b) eVar2.get();
                hVar.t = (in.swiggy.android.commonsui.view.fonts.d) eVar.get();
                break;
            default:
                in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) obj;
                iVar.G = (in.swiggy.android.analytics.firebase.b) eVar16.get();
                iVar.H = (in.swiggy.android.commons.utils.contextservice.c) eVar15.get();
                iVar.I = (w) eVar14.get();
                iVar.T = (in.swiggy.android.analytics.interfaces.a) eVar13.get();
                iVar.U = (in.swiggy.android.analytics.newrelic.b) eVar12.get();
                iVar.V = (in.swiggy.android.analytics.impl.a) eVar11.get();
                iVar.W = (io.reactivex.processors.a) eVar5.get();
                iVar.X = (in.swiggy.android.instamart.repository.k) eVar3.get();
                iVar.Y = (IFeatureFlags) eVar2.get();
                iVar.w0 = (in.swiggy.android.widget.restaurant.commons.services.i) eVar.get();
                break;
        }
    }
}
