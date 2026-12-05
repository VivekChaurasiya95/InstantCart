package in.swiggy.android.track.mxncards.factories;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.commonsui.view.fonts.d;
import in.swiggy.android.differentialapps.b;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.track.v4.data.criticalcomms.model.g;
import in.swiggy.android.track.v4.data.statuswidget.model.o;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import in.swiggy.android.track.v4.viewmodels.k;
import in.swiggy.android.viewmodelfactoryutils.e;
import java.util.Set;
import kotlin.collections.x;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.flow.j0;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements e {
    public final j A;
    public final in.swiggy.android.track.v4.navigation.a B;
    public final b C;
    public final in.swiggy.android.analytics.newrelic.b D;
    public final in.swiggy.android.viewmodelfactoryutils.b E;
    public final d0 F;
    public final dagger.a G;
    public final in.swiggy.android.commons.utils.a H;
    public in.swiggy.android.track.v4.viewmodels.j I;
    public final in.swiggy.android.commonapp.search.compose.result.overlays.b J;
    public String K;
    public boolean L;
    public String M;
    public k N;
    public TrackOrderType O;
    public final j0 P;
    public final kotlinx.coroutines.flow.d0 Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.e f66360a;
    public final dagger.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.b f66361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.b f66362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.b f66363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.b f66364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.b f66365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.b f66366h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.b f66367i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.b f66368j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f66369k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f66370l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d f66371m;
    public final in.swiggy.android.analytics.interfaces.a n;
    public final in.swiggy.android.mvvm.e o;
    public final c p;
    public final in.swiggy.android.listingkit.interfaces.k q;
    public final p r;
    public final io.reactivex.internal.disposables.a s;
    public final dagger.a t;
    public final MutableLiveData u;
    public final IFeatureFlags v;
    public final in.swiggy.android.repositories.interfaces.b w;
    public final dagger.b x;
    public final dagger.b y;
    public final i z;

    public a(in.swiggy.android.listingkit.interfaces.e eVar, dagger.b bVar, dagger.b bVar2, dagger.b bVar3, dagger.b bVar4, dagger.b bVar5, dagger.b bVar6, dagger.b bVar7, dagger.b bVar8, dagger.b bVar9, String str, in.swiggy.android.mvvm.services.k kVar, d dVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.mvvm.e eVar2, c cVar, in.swiggy.android.listingkit.interfaces.k kVar2, p pVar, io.reactivex.internal.disposables.a aVar2, dagger.a aVar3, MutableLiveData mutableLiveData, IFeatureFlags iFeatureFlags, in.swiggy.android.repositories.interfaces.b bVar10, dagger.b bVar11, dagger.b bVar12, i iVar, j jVar, in.swiggy.android.track.v4.navigation.a aVar4, b bVar13, in.swiggy.android.analytics.newrelic.b bVar14, in.swiggy.android.viewmodelfactoryutils.b bVar15, d0 d0Var, dagger.a aVar5, in.swiggy.android.commons.utils.a aVar6) {
        eVar.getClass();
        bVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        bVar4.getClass();
        bVar5.getClass();
        bVar6.getClass();
        bVar7.getClass();
        bVar8.getClass();
        bVar9.getClass();
        str.getClass();
        kVar.getClass();
        dVar.getClass();
        aVar.getClass();
        eVar2.getClass();
        cVar.getClass();
        kVar2.getClass();
        pVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        mutableLiveData.getClass();
        iFeatureFlags.getClass();
        bVar10.getClass();
        bVar11.getClass();
        bVar12.getClass();
        iVar.getClass();
        jVar.getClass();
        aVar4.getClass();
        bVar13.getClass();
        bVar14.getClass();
        d0Var.getClass();
        aVar5.getClass();
        aVar6.getClass();
        this.f66360a = eVar;
        this.b = bVar;
        this.f66361c = bVar2;
        this.f66362d = bVar3;
        this.f66363e = bVar4;
        this.f66364f = bVar5;
        this.f66365g = bVar6;
        this.f66366h = bVar7;
        this.f66367i = bVar8;
        this.f66368j = bVar9;
        this.f66369k = str;
        this.f66370l = kVar;
        this.f66371m = dVar;
        this.n = aVar;
        this.o = eVar2;
        this.p = cVar;
        this.q = kVar2;
        this.r = pVar;
        this.s = aVar2;
        this.t = aVar3;
        this.u = mutableLiveData;
        this.v = iFeatureFlags;
        this.w = bVar10;
        this.x = bVar11;
        this.y = bVar12;
        this.z = iVar;
        this.A = jVar;
        this.B = aVar4;
        this.C = bVar13;
        this.D = bVar14;
        this.E = bVar15;
        this.F = d0Var;
        this.G = aVar5;
        this.H = aVar6;
        this.J = new in.swiggy.android.commonapp.search.compose.result.overlays.b(this, 1);
        this.K = "null";
        j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 1, null, 5);
        this.P = j0VarB;
        this.Q = kotlinx.coroutines.flow.i.c(j0VarB);
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final Set a() {
        return x.U(new kotlin.reflect.c[]{q.a(GridEntity.class), q.a(in.swiggy.android.tejas.feature.fyibanner.model.b.class), q.a(in.swiggy.android.tejas.feature.listing.habitforming.models.a.class), q.a(in.swiggy.android.track.v4.data.nba.model.b.class), q.a(g.class), q.a(in.swiggy.android.track.v4.data.actionableinfo.model.c.class), q.a(o.class), q.a(in.swiggy.android.track.v4.data.c.class), q.a(in.swiggy.android.track.v4.data.mapwidget.model.d.class), q.a(in.swiggy.android.track.v4.data.toolbarwidget.model.e.class), q.a(in.swiggy.android.track.v4.data.orderdetailssummarywidget.model.d.class), q.a(in.swiggy.android.track.v4.data.fyiscrollablebanner.model.b.class), q.a(in.swiggy.android.track.v4.data.savingswidget.model.d.class), q.a(in.swiggy.android.track.v4.data.orderitemscallout.model.d.class), q.a(in.swiggy.android.tejas.feature.listing.faq.model.a.class)});
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final in.swiggy.android.mvvm.base.a c(int r26, in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity r27, java.util.List r28, java.util.HashMap r29, in.swiggy.android.commons.utils.imageutil.BusinessLine r30, kotlin.jvm.functions.Function0 r31, java.util.HashMap r32) {
        /*
            Method dump skipped, instruction units count: 994
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.track.mxncards.factories.a.c(int, in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity, java.util.List, java.util.HashMap, in.swiggy.android.commons.utils.imageutil.BusinessLine, kotlin.jvm.functions.Function0, java.util.HashMap):in.swiggy.android.mvvm.base.a");
    }
}
