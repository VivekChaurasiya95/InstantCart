package in.swiggy.android.mxn.grid.viewmodels;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridStoryDiscoveryCardSection;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.widget.commons.mediapolicy.VideoAutoplayPolicyFeatureConfig$Surface;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.b1;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends in.swiggy.swiggy.mxn_kit.common.a implements in.swiggy.android.widget.commons.grid.a {
    public boolean A;
    public final Lazy B;
    public final in.swiggy.swiggy.mxn_kit.common.d C;
    public boolean D;
    public final boolean E;
    public int F;
    public int G;
    public int H;
    public final r I;
    public final r J;
    public List K;
    public final Lazy L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final GridStoryDiscoveryCardSection f59707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f59708f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final GridLayout f59709g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.mxn.grid.basevm.c f59710h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f59711i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.mvvm.e f59712j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f59713k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f59714l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59715m;
    public final in.swiggy.android.analytics.newrelic.b n;
    public final SharedPreferences o;
    public final String p;
    public final in.swiggy.android.repositories.interfaces.b q;
    public final Function1 r;
    public final BusinessLine s;
    public final IFeatureFlags t;
    public dagger.b u;
    public io.reactivex.processors.b v;
    public final io.reactivex.disposables.a w;
    public final io.reactivex.android.schedulers.e x;
    public final io.reactivex.s y;
    public final ArrayList z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v7, types: [in.swiggy.android.mxn.grid.viewmodels.r] */
    /* JADX WARN: Type inference failed for: r3v8, types: [in.swiggy.android.mxn.grid.viewmodels.r] */
    public t(GridStoryDiscoveryCardSection gridStoryDiscoveryCardSection, String str, GridLayout gridLayout, in.swiggy.android.mxn.grid.basevm.c cVar, String str2, in.swiggy.android.mvvm.e eVar, in.swiggy.android.commons.utils.contextservice.c cVar2, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.analytics.newrelic.b bVar, SharedPreferences sharedPreferences, String str3, in.swiggy.android.repositories.interfaces.b bVar2, Function1 function1, BusinessLine businessLine, ThemeInfo themeInfo, IFeatureFlags iFeatureFlags) {
        super(gridLayout, gridLayout.getRows(), gridLayout.getColumns(), cVar2);
        str.getClass();
        gridLayout.getClass();
        str2.getClass();
        eVar.getClass();
        cVar2.getClass();
        kVar.getClass();
        aVar.getClass();
        businessLine.getClass();
        this.f59707e = gridStoryDiscoveryCardSection;
        this.f59708f = str;
        this.f59709g = gridLayout;
        this.f59710h = cVar;
        this.f59711i = str2;
        this.f59712j = eVar;
        this.f59713k = cVar2;
        this.f59714l = kVar;
        this.f59715m = aVar;
        this.n = bVar;
        this.o = sharedPreferences;
        this.p = str3;
        this.q = bVar2;
        this.r = function1;
        this.s = businessLine;
        this.t = iFeatureFlags;
        this.w = new io.reactivex.disposables.a();
        this.x = io.reactivex.android.schedulers.b.a();
        io.reactivex.s sVar = io.reactivex.schedulers.f.f86927c;
        sVar.getClass();
        this.y = sVar;
        this.z = new ArrayList();
        final int i2 = 1;
        this.B = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.r
            public final /* synthetic */ t b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                t tVar = this.b;
                switch (i3) {
                    case 0:
                        if (tVar.D) {
                            if (tVar.f59709g.getRows() == 1) {
                                int i4 = tVar.H;
                                int size = tVar.K.size() - 1;
                                Function1 function2 = tVar.r;
                                if (i4 == size) {
                                    function2.invoke(Boolean.TRUE);
                                    kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                                    kotlinx.coroutines.n.w(b1.f87717a, kotlinx.coroutines.internal.m.f88127a, null, new GridStoryDiscoveryCardSectionViewModel$moveToNextCard$1$1(tVar, null), 2);
                                } else {
                                    function2.invoke(Boolean.FALSE);
                                    tVar.c();
                                }
                            } else {
                                tVar.c();
                            }
                        }
                        return Unit.f87273a;
                    case 1:
                        return new in.swiggy.android.mxn.feature.home.video.b(com.bumptech.glide.d.n0(in.swiggy.android.network.interceptors.v.r(tVar.t).a(VideoAutoplayPolicyFeatureConfig$Surface.MXN_HOME)), tVar.f59715m);
                    case 2:
                        tVar.w.dispose();
                        tVar.F = 1;
                        tVar.G = 0;
                        tVar.H = 0;
                        return Unit.f87273a;
                    default:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String str4 = tVar.p;
                        String str5 = tVar.f59708f;
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str4, str5);
                }
            }
        });
        this.C = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, gridStoryDiscoveryCardSection.getStyle().getWidth(), gridStoryDiscoveryCardSection.getStyle().getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
        List<Object> info = gridStoryDiscoveryCardSection.getInfo();
        ArrayList arrayList = new ArrayList();
        for (Object obj : info) {
            if (obj instanceof VideoCard) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        final int i3 = 0;
        this.E = size == 1;
        this.F = 1;
        this.I = new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.r
            public final /* synthetic */ t b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                t tVar = this.b;
                switch (i4) {
                    case 0:
                        if (tVar.D) {
                            if (tVar.f59709g.getRows() == 1) {
                                int i5 = tVar.H;
                                int size2 = tVar.K.size() - 1;
                                Function1 function2 = tVar.r;
                                if (i5 == size2) {
                                    function2.invoke(Boolean.TRUE);
                                    kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                                    kotlinx.coroutines.n.w(b1.f87717a, kotlinx.coroutines.internal.m.f88127a, null, new GridStoryDiscoveryCardSectionViewModel$moveToNextCard$1$1(tVar, null), 2);
                                } else {
                                    function2.invoke(Boolean.FALSE);
                                    tVar.c();
                                }
                            } else {
                                tVar.c();
                            }
                        }
                        return Unit.f87273a;
                    case 1:
                        return new in.swiggy.android.mxn.feature.home.video.b(com.bumptech.glide.d.n0(in.swiggy.android.network.interceptors.v.r(tVar.t).a(VideoAutoplayPolicyFeatureConfig$Surface.MXN_HOME)), tVar.f59715m);
                    case 2:
                        tVar.w.dispose();
                        tVar.F = 1;
                        tVar.G = 0;
                        tVar.H = 0;
                        return Unit.f87273a;
                    default:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String str4 = tVar.p;
                        String str5 = tVar.f59708f;
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str4, str5);
                }
            }
        };
        final int i4 = 2;
        this.J = new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.r
            public final /* synthetic */ t b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                t tVar = this.b;
                switch (i5) {
                    case 0:
                        if (tVar.D) {
                            if (tVar.f59709g.getRows() == 1) {
                                int i6 = tVar.H;
                                int size2 = tVar.K.size() - 1;
                                Function1 function2 = tVar.r;
                                if (i6 == size2) {
                                    function2.invoke(Boolean.TRUE);
                                    kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                                    kotlinx.coroutines.n.w(b1.f87717a, kotlinx.coroutines.internal.m.f88127a, null, new GridStoryDiscoveryCardSectionViewModel$moveToNextCard$1$1(tVar, null), 2);
                                } else {
                                    function2.invoke(Boolean.FALSE);
                                    tVar.c();
                                }
                            } else {
                                tVar.c();
                            }
                        }
                        return Unit.f87273a;
                    case 1:
                        return new in.swiggy.android.mxn.feature.home.video.b(com.bumptech.glide.d.n0(in.swiggy.android.network.interceptors.v.r(tVar.t).a(VideoAutoplayPolicyFeatureConfig$Surface.MXN_HOME)), tVar.f59715m);
                    case 2:
                        tVar.w.dispose();
                        tVar.F = 1;
                        tVar.G = 0;
                        tVar.H = 0;
                        return Unit.f87273a;
                    default:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String str4 = tVar.p;
                        String str5 = tVar.f59708f;
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str4, str5);
                }
            }
        };
        this.K = EmptyList.f87280a;
        final int i5 = 3;
        this.L = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.r
            public final /* synthetic */ t b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                t tVar = this.b;
                switch (i6) {
                    case 0:
                        if (tVar.D) {
                            if (tVar.f59709g.getRows() == 1) {
                                int i7 = tVar.H;
                                int size2 = tVar.K.size() - 1;
                                Function1 function2 = tVar.r;
                                if (i7 == size2) {
                                    function2.invoke(Boolean.TRUE);
                                    kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                                    kotlinx.coroutines.n.w(b1.f87717a, kotlinx.coroutines.internal.m.f88127a, null, new GridStoryDiscoveryCardSectionViewModel$moveToNextCard$1$1(tVar, null), 2);
                                } else {
                                    function2.invoke(Boolean.FALSE);
                                    tVar.c();
                                }
                            } else {
                                tVar.c();
                            }
                        }
                        return Unit.f87273a;
                    case 1:
                        return new in.swiggy.android.mxn.feature.home.video.b(com.bumptech.glide.d.n0(in.swiggy.android.network.interceptors.v.r(tVar.t).a(VideoAutoplayPolicyFeatureConfig$Surface.MXN_HOME)), tVar.f59715m);
                    case 2:
                        tVar.w.dispose();
                        tVar.F = 1;
                        tVar.G = 0;
                        tVar.H = 0;
                        return Unit.f87273a;
                    default:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String str4 = tVar.p;
                        String str5 = tVar.f59708f;
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str4, str5);
                }
            }
        });
    }

    public final void b() {
        t tVar = this;
        in.swiggy.android.mvvm.e eVar = tVar.f59712j;
        in.swiggy.swiggy.mxn_kit.common.d dVar = tVar.C;
        eVar.g(dVar);
        ArrayList arrayList = new ArrayList();
        GridStoryDiscoveryCardSection gridStoryDiscoveryCardSection = tVar.f59707e;
        int i2 = 0;
        for (Object obj : gridStoryDiscoveryCardSection.getInfo()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            tVar = this;
            in.swiggy.android.mxn.feature.home.b bVar = new in.swiggy.android.mxn.feature.home.b(obj, dVar.e(), dVar.d(), tVar.o, tVar.f59710h, i3, tVar.f59714l, tVar.f59713k, tVar.I, (Map) tVar.L.getF87262a(), tVar.f59715m, tVar.E, tVar.f59711i, tVar.f59708f, tVar.q, tVar.n, tVar.J, new GridStoryDiscoveryCardSectionViewModel$initData$1$storyCardViewModel$1(1, tVar, t.class, "playOrStopBasedOnViewPort", "playOrStopBasedOnViewPort(Z)V", 0), gridStoryDiscoveryCardSection.getCardCornerRadius(), gridStoryDiscoveryCardSection.getCollectionId(), new GridStoryDiscoveryCardSectionViewModel$initData$1$storyCardViewModel$2(0, tVar, t.class, "resetVariables", "resetVariables()V", 0), new GridStoryDiscoveryCardSectionViewModel$initData$1$storyCardViewModel$3(0, tVar, t.class, "fetchCurrentIndex", "fetchCurrentIndex()I", 0), tVar.s, (in.swiggy.android.mxn.feature.home.video.b) tVar.B.getF87262a());
            dagger.b bVar2 = tVar.u;
            if (bVar2 == null) {
                Intrinsics.l("storyCardViewModelInjector");
                throw null;
            }
            bVar2.injectMembers(bVar);
            arrayList.add(bVar);
            i2 = i3;
        }
        ArrayList arrayListA = tVar.a(arrayList, dVar.d(), dVar.e());
        ArrayList arrayList2 = tVar.z;
        arrayList2.addAll(arrayListA);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (obj2 instanceof in.swiggy.android.mxn.feature.home.b) {
                arrayList3.add(obj2);
            }
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        io.reactivex.processors.b bVar3 = tVar.v;
        if (bVar3 == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        io.reactivex.disposables.b bVarK = bVar3.k(new f(5, new s(tVar, 1)));
        io.reactivex.disposables.a aVar = tVar.w;
        aVar.b(bVarK);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (obj3 instanceof in.swiggy.android.mxn.feature.home.b) {
                arrayList4.add(obj3);
            }
        }
        tVar.K = arrayList4;
        io.reactivex.subjects.b bVar4 = in.swiggy.android.mxn.utils.g.f60107a;
        aVar.b(bVar4.subscribeOn(tVar.y).observeOn(tVar.x).subscribe(new f(3, new s(tVar, 0)), new f(4, new in.swiggy.android.mxn.feature.reels.analytics.a(7))));
        bVar4.onNext(0);
    }

    public final void c() {
        this.G = this.F % this.K.size();
        if (this.D) {
            in.swiggy.android.mxn.feature.home.video.f fVar = ((in.swiggy.android.mxn.feature.home.b) this.K.get(this.H)).x;
            if (fVar != null) {
                fVar.l();
            }
            in.swiggy.android.mxn.feature.home.video.f fVar2 = ((in.swiggy.android.mxn.feature.home.b) this.K.get(this.G)).x;
            if (fVar2 != null) {
                fVar2.i();
            }
        }
        this.H = this.G;
        this.F++;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final boolean d() {
        return this.f59709g.getRows() == 1;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return this.C.e();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.C.d();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.z;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return this.f59709g.getRows() * this.C.d();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final void onRelease() {
        this.w.dispose();
    }
}
