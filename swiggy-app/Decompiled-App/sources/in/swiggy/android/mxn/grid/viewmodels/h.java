package in.swiggy.android.mxn.grid.viewmodels;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.grid.model.CollectionDiscoveryCard;
import in.swiggy.android.tejas.commons.listing.grid.model.GridCollectionDiscoveryCardSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.widget.commons.mediapolicy.VideoAutoplayPolicyFeatureConfig$Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.b1;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends in.swiggy.swiggy.mxn_kit.common.a implements in.swiggy.android.widget.commons.grid.a {
    public io.reactivex.processors.b A;
    public final io.reactivex.disposables.a B;
    public final io.reactivex.android.schedulers.e C;
    public final io.reactivex.s D;
    public final ArrayList E;
    public String F;
    public boolean G;
    public final Lazy H;
    public final in.swiggy.swiggy.mxn_kit.common.d I;
    public boolean J;
    public final boolean K;
    public int L;
    public int M;
    public int N;
    public boolean O;
    public final g P;
    public final g Q;
    public List R;
    public final Lazy S;
    public in.swiggy.android.mxn.feature.home.a T;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final GridCollectionDiscoveryCardSection f59609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f59610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final GridLayout f59611g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.mxn.grid.basevm.c f59612h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f59613i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.mvvm.e f59614j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f59615k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f59616l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59617m;
    public final in.swiggy.android.analytics.newrelic.b n;
    public final SharedPreferences o;
    public final String p;
    public final in.swiggy.android.repositories.interfaces.b q;
    public final BusinessLine r;
    public final Function0 s;
    public final Map t;
    public final Function1 u;
    public final in.swiggy.address.formV2.ui.buildingPhoto.e v;
    public final Function0 w;
    public final IFeatureFlags x;
    public final ThemeInfo y;
    public dagger.b z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v7, types: [in.swiggy.android.mxn.grid.viewmodels.g] */
    /* JADX WARN: Type inference failed for: r3v8, types: [in.swiggy.android.mxn.grid.viewmodels.g] */
    public h(GridCollectionDiscoveryCardSection gridCollectionDiscoveryCardSection, String str, GridLayout gridLayout, in.swiggy.android.mxn.grid.basevm.c cVar, String str2, in.swiggy.android.mvvm.e eVar, in.swiggy.android.commons.utils.contextservice.c cVar2, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.analytics.newrelic.b bVar, SharedPreferences sharedPreferences, String str3, in.swiggy.android.repositories.interfaces.b bVar2, BusinessLine businessLine, Function0 function0, Map map, Function1 function1, in.swiggy.address.formV2.ui.buildingPhoto.e eVar2, Function0 function2, IFeatureFlags iFeatureFlags, ThemeInfo themeInfo) {
        super(gridLayout, gridLayout.getRows(), gridLayout.getColumns(), cVar2);
        str.getClass();
        gridLayout.getClass();
        str2.getClass();
        eVar.getClass();
        cVar2.getClass();
        kVar.getClass();
        aVar.getClass();
        businessLine.getClass();
        this.f59609e = gridCollectionDiscoveryCardSection;
        this.f59610f = str;
        this.f59611g = gridLayout;
        this.f59612h = cVar;
        this.f59613i = str2;
        this.f59614j = eVar;
        this.f59615k = cVar2;
        this.f59616l = kVar;
        this.f59617m = aVar;
        this.n = bVar;
        this.o = sharedPreferences;
        this.p = str3;
        this.q = bVar2;
        this.r = businessLine;
        this.s = function0;
        this.t = map;
        this.u = function1;
        this.v = eVar2;
        this.w = function2;
        this.x = iFeatureFlags;
        this.y = themeInfo;
        this.B = new io.reactivex.disposables.a();
        this.C = io.reactivex.android.schedulers.b.a();
        io.reactivex.s sVar = io.reactivex.schedulers.f.f86927c;
        sVar.getClass();
        this.D = sVar;
        this.E = new ArrayList();
        this.F = "LEFT";
        final int i2 = 1;
        this.H = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.g
            public final /* synthetic */ h b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                h hVar = this.b;
                switch (i3) {
                    case 0:
                        boolean z = hVar.J;
                        GridLayout gridLayout2 = hVar.f59611g;
                        Function1 function3 = hVar.u;
                        if (z) {
                            if (gridLayout2.getRows() == 1) {
                                if (hVar.M == hVar.R.size() - 1) {
                                    in.swiggy.android.mxn.feature.home.video.f fVar = ((in.swiggy.android.mxn.feature.home.a) hVar.R.get(hVar.M)).A;
                                    if (fVar != null) {
                                        fVar.l();
                                    }
                                    ((in.swiggy.android.mxn.feature.home.a) hVar.R.get(hVar.M)).K0();
                                    GridImageItem viewMoreCard = hVar.f59609e.getViewMoreCard();
                                    String imageId = viewMoreCard != null ? viewMoreCard.getImageId() : null;
                                    if (imageId == null || StringsKt.T(imageId)) {
                                        function3.invoke(Boolean.TRUE);
                                        kotlinx.coroutines.scheduling.e eVar3 = o0.f88175a;
                                        kotlinx.coroutines.n.w(b1.f87717a, kotlinx.coroutines.internal.m.f88127a, null, new GridCollectionDiscoveryCardSectionViewModel$moveToNextCard$1$1(hVar, null), 2);
                                    } else {
                                        function3.invoke(Boolean.FALSE);
                                        hVar.e(true);
                                    }
                                } else {
                                    function3.invoke(Boolean.FALSE);
                                    hVar.c();
                                    hVar.e(false);
                                }
                            } else if (gridLayout2.getRows() > 1) {
                                hVar.c();
                            }
                        }
                        return Unit.f87273a;
                    case 1:
                        return new in.swiggy.android.mxn.feature.home.video.b(com.bumptech.glide.d.n0(in.swiggy.android.network.interceptors.v.r(hVar.x).a(VideoAutoplayPolicyFeatureConfig$Surface.MXN_HOME)), hVar.f59617m);
                    case 2:
                        in.swiggy.android.mxn.feature.home.video.f fVar2 = ((in.swiggy.android.mxn.feature.home.a) hVar.R.get(hVar.M)).A;
                        if (fVar2 != null) {
                            fVar2.j();
                            in.swiggy.android.widget.commons.helpers.a aVar2 = fVar2.A;
                            if (aVar2 != null) {
                                aVar2.f69579a.stop();
                            }
                            in.swiggy.android.discovery.b.x(fVar2.p1, false);
                        }
                        hVar.B.dispose();
                        hVar.e(false);
                        hVar.L = 1;
                        hVar.M = 0;
                        hVar.N = 0;
                        return Unit.f87273a;
                    default:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String str4 = hVar.p;
                        String str5 = hVar.f59610f;
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str4, str5);
                }
            }
        });
        this.I = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, gridCollectionDiscoveryCardSection.getStyle().getWidth(), gridCollectionDiscoveryCardSection.getStyle().getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
        List<CollectionDiscoveryCard> info = gridCollectionDiscoveryCardSection.getInfo();
        ArrayList arrayList = new ArrayList();
        for (Object obj : info) {
            if (obj instanceof VideoCard) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        final int i3 = 0;
        this.K = size == 1;
        this.L = 1;
        this.P = new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.g
            public final /* synthetic */ h b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                h hVar = this.b;
                switch (i4) {
                    case 0:
                        boolean z = hVar.J;
                        GridLayout gridLayout2 = hVar.f59611g;
                        Function1 function3 = hVar.u;
                        if (z) {
                            if (gridLayout2.getRows() == 1) {
                                if (hVar.M == hVar.R.size() - 1) {
                                    in.swiggy.android.mxn.feature.home.video.f fVar = ((in.swiggy.android.mxn.feature.home.a) hVar.R.get(hVar.M)).A;
                                    if (fVar != null) {
                                        fVar.l();
                                    }
                                    ((in.swiggy.android.mxn.feature.home.a) hVar.R.get(hVar.M)).K0();
                                    GridImageItem viewMoreCard = hVar.f59609e.getViewMoreCard();
                                    String imageId = viewMoreCard != null ? viewMoreCard.getImageId() : null;
                                    if (imageId == null || StringsKt.T(imageId)) {
                                        function3.invoke(Boolean.TRUE);
                                        kotlinx.coroutines.scheduling.e eVar3 = o0.f88175a;
                                        kotlinx.coroutines.n.w(b1.f87717a, kotlinx.coroutines.internal.m.f88127a, null, new GridCollectionDiscoveryCardSectionViewModel$moveToNextCard$1$1(hVar, null), 2);
                                    } else {
                                        function3.invoke(Boolean.FALSE);
                                        hVar.e(true);
                                    }
                                } else {
                                    function3.invoke(Boolean.FALSE);
                                    hVar.c();
                                    hVar.e(false);
                                }
                            } else if (gridLayout2.getRows() > 1) {
                                hVar.c();
                            }
                        }
                        return Unit.f87273a;
                    case 1:
                        return new in.swiggy.android.mxn.feature.home.video.b(com.bumptech.glide.d.n0(in.swiggy.android.network.interceptors.v.r(hVar.x).a(VideoAutoplayPolicyFeatureConfig$Surface.MXN_HOME)), hVar.f59617m);
                    case 2:
                        in.swiggy.android.mxn.feature.home.video.f fVar2 = ((in.swiggy.android.mxn.feature.home.a) hVar.R.get(hVar.M)).A;
                        if (fVar2 != null) {
                            fVar2.j();
                            in.swiggy.android.widget.commons.helpers.a aVar2 = fVar2.A;
                            if (aVar2 != null) {
                                aVar2.f69579a.stop();
                            }
                            in.swiggy.android.discovery.b.x(fVar2.p1, false);
                        }
                        hVar.B.dispose();
                        hVar.e(false);
                        hVar.L = 1;
                        hVar.M = 0;
                        hVar.N = 0;
                        return Unit.f87273a;
                    default:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String str4 = hVar.p;
                        String str5 = hVar.f59610f;
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str4, str5);
                }
            }
        };
        final int i4 = 2;
        this.Q = new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.g
            public final /* synthetic */ h b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                h hVar = this.b;
                switch (i5) {
                    case 0:
                        boolean z = hVar.J;
                        GridLayout gridLayout2 = hVar.f59611g;
                        Function1 function3 = hVar.u;
                        if (z) {
                            if (gridLayout2.getRows() == 1) {
                                if (hVar.M == hVar.R.size() - 1) {
                                    in.swiggy.android.mxn.feature.home.video.f fVar = ((in.swiggy.android.mxn.feature.home.a) hVar.R.get(hVar.M)).A;
                                    if (fVar != null) {
                                        fVar.l();
                                    }
                                    ((in.swiggy.android.mxn.feature.home.a) hVar.R.get(hVar.M)).K0();
                                    GridImageItem viewMoreCard = hVar.f59609e.getViewMoreCard();
                                    String imageId = viewMoreCard != null ? viewMoreCard.getImageId() : null;
                                    if (imageId == null || StringsKt.T(imageId)) {
                                        function3.invoke(Boolean.TRUE);
                                        kotlinx.coroutines.scheduling.e eVar3 = o0.f88175a;
                                        kotlinx.coroutines.n.w(b1.f87717a, kotlinx.coroutines.internal.m.f88127a, null, new GridCollectionDiscoveryCardSectionViewModel$moveToNextCard$1$1(hVar, null), 2);
                                    } else {
                                        function3.invoke(Boolean.FALSE);
                                        hVar.e(true);
                                    }
                                } else {
                                    function3.invoke(Boolean.FALSE);
                                    hVar.c();
                                    hVar.e(false);
                                }
                            } else if (gridLayout2.getRows() > 1) {
                                hVar.c();
                            }
                        }
                        return Unit.f87273a;
                    case 1:
                        return new in.swiggy.android.mxn.feature.home.video.b(com.bumptech.glide.d.n0(in.swiggy.android.network.interceptors.v.r(hVar.x).a(VideoAutoplayPolicyFeatureConfig$Surface.MXN_HOME)), hVar.f59617m);
                    case 2:
                        in.swiggy.android.mxn.feature.home.video.f fVar2 = ((in.swiggy.android.mxn.feature.home.a) hVar.R.get(hVar.M)).A;
                        if (fVar2 != null) {
                            fVar2.j();
                            in.swiggy.android.widget.commons.helpers.a aVar2 = fVar2.A;
                            if (aVar2 != null) {
                                aVar2.f69579a.stop();
                            }
                            in.swiggy.android.discovery.b.x(fVar2.p1, false);
                        }
                        hVar.B.dispose();
                        hVar.e(false);
                        hVar.L = 1;
                        hVar.M = 0;
                        hVar.N = 0;
                        return Unit.f87273a;
                    default:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String str4 = hVar.p;
                        String str5 = hVar.f59610f;
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str4, str5);
                }
            }
        };
        this.R = EmptyList.f87280a;
        final int i5 = 3;
        this.S = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.g
            public final /* synthetic */ h b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                h hVar = this.b;
                switch (i6) {
                    case 0:
                        boolean z = hVar.J;
                        GridLayout gridLayout2 = hVar.f59611g;
                        Function1 function3 = hVar.u;
                        if (z) {
                            if (gridLayout2.getRows() == 1) {
                                if (hVar.M == hVar.R.size() - 1) {
                                    in.swiggy.android.mxn.feature.home.video.f fVar = ((in.swiggy.android.mxn.feature.home.a) hVar.R.get(hVar.M)).A;
                                    if (fVar != null) {
                                        fVar.l();
                                    }
                                    ((in.swiggy.android.mxn.feature.home.a) hVar.R.get(hVar.M)).K0();
                                    GridImageItem viewMoreCard = hVar.f59609e.getViewMoreCard();
                                    String imageId = viewMoreCard != null ? viewMoreCard.getImageId() : null;
                                    if (imageId == null || StringsKt.T(imageId)) {
                                        function3.invoke(Boolean.TRUE);
                                        kotlinx.coroutines.scheduling.e eVar3 = o0.f88175a;
                                        kotlinx.coroutines.n.w(b1.f87717a, kotlinx.coroutines.internal.m.f88127a, null, new GridCollectionDiscoveryCardSectionViewModel$moveToNextCard$1$1(hVar, null), 2);
                                    } else {
                                        function3.invoke(Boolean.FALSE);
                                        hVar.e(true);
                                    }
                                } else {
                                    function3.invoke(Boolean.FALSE);
                                    hVar.c();
                                    hVar.e(false);
                                }
                            } else if (gridLayout2.getRows() > 1) {
                                hVar.c();
                            }
                        }
                        return Unit.f87273a;
                    case 1:
                        return new in.swiggy.android.mxn.feature.home.video.b(com.bumptech.glide.d.n0(in.swiggy.android.network.interceptors.v.r(hVar.x).a(VideoAutoplayPolicyFeatureConfig$Surface.MXN_HOME)), hVar.f59617m);
                    case 2:
                        in.swiggy.android.mxn.feature.home.video.f fVar2 = ((in.swiggy.android.mxn.feature.home.a) hVar.R.get(hVar.M)).A;
                        if (fVar2 != null) {
                            fVar2.j();
                            in.swiggy.android.widget.commons.helpers.a aVar2 = fVar2.A;
                            if (aVar2 != null) {
                                aVar2.f69579a.stop();
                            }
                            in.swiggy.android.discovery.b.x(fVar2.p1, false);
                        }
                        hVar.B.dispose();
                        hVar.e(false);
                        hVar.L = 1;
                        hVar.M = 0;
                        hVar.N = 0;
                        return Unit.f87273a;
                    default:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String str4 = hVar.p;
                        String str5 = hVar.f59610f;
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str4, str5);
                }
            }
        });
    }

    public final void b() {
        h hVar = this;
        in.swiggy.android.mvvm.e eVar = hVar.f59614j;
        in.swiggy.swiggy.mxn_kit.common.d dVar = hVar.I;
        eVar.g(dVar);
        ArrayList arrayList = new ArrayList();
        GridCollectionDiscoveryCardSection gridCollectionDiscoveryCardSection = hVar.f59609e;
        int i2 = 0;
        for (Object obj : gridCollectionDiscoveryCardSection.getInfo()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            int iE = dVar.e();
            int iD = dVar.d();
            Map map = (Map) hVar.S.getF87262a();
            String collectionListText = gridCollectionDiscoveryCardSection.getCollectionListText();
            GridCollectionDiscoveryCardSectionViewModel$initData$1$1 gridCollectionDiscoveryCardSectionViewModel$initData$1$1 = new GridCollectionDiscoveryCardSectionViewModel$initData$1$1(0, hVar, h.class, "getScrollDirection", "getScrollDirection()Ljava/lang/String;", 0);
            hVar = this;
            in.swiggy.android.mxn.feature.home.a aVar = new in.swiggy.android.mxn.feature.home.a((CollectionDiscoveryCard) obj, iE, iD, hVar.o, hVar.f59612h, i3, hVar.f59616l, hVar.f59615k, hVar.P, map, hVar.f59617m, hVar.K, hVar.f59613i, hVar.f59610f, hVar.q, hVar.n, collectionListText, hVar.s, gridCollectionDiscoveryCardSectionViewModel$initData$1$1, hVar.t, hVar.Q, new GridCollectionDiscoveryCardSectionViewModel$initData$1$2(1, hVar, h.class, "playOrStopBasedOnViewPort", "playOrStopBasedOnViewPort(Z)V", 0), gridCollectionDiscoveryCardSection.getCardCornerRadius(), new GridCollectionDiscoveryCardSectionViewModel$initData$1$3(0, hVar, h.class, "resetVariables", "resetVariables()V", 0), new GridCollectionDiscoveryCardSectionViewModel$initData$1$4(0, hVar, h.class, "fetchCurrentIndex", "fetchCurrentIndex()I", 0), hVar.r, (in.swiggy.android.mxn.feature.home.video.b) hVar.H.getF87262a());
            hVar.T = aVar;
            dagger.b bVar = hVar.z;
            if (bVar == null) {
                Intrinsics.l("collectionCardViewModelInjector");
                throw null;
            }
            bVar.injectMembers(aVar);
            in.swiggy.android.mxn.feature.home.a aVar2 = hVar.T;
            if (aVar2 != null) {
                arrayList.add(aVar2);
            }
            i2 = i3;
        }
        GridImageItem viewMoreCard = gridCollectionDiscoveryCardSection.getViewMoreCard();
        if (viewMoreCard != null) {
            int size = arrayList.size() + 1;
            int iE2 = dVar.e();
            int iD2 = dVar.d();
            GridLayout gridLayout = hVar.f59611g;
            k kVar = new k(viewMoreCard, hVar.f59610f, 0, size, iE2, iD2, gridLayout.getRows(), gridLayout.getColumns(), hVar.f59615k, hVar.f59616l, ((Number) dVar.f85380h.getF87262a()).intValue(), hVar.f59617m, hVar.v, hVar.f59613i, coil3.svg.internal.a.A(new in.swiggy.android.listingkit.utils.d(viewMoreCard.getEntityType(), viewMoreCard.getFrequencyCappingEnabled(), viewMoreCard.getId(), hVar.f59613i, hVar.f59610f)), hVar.r, null, false, false, hVar.p, null, null, gridLayout.getItemOrdering(), null, null, null, hVar.w, hVar.x, hVar.y, null, null, null, null, -474546176, 1);
            eVar.d(kVar);
            arrayList.add(kVar);
        }
        ArrayList arrayListA = hVar.a(arrayList, dVar.d(), dVar.e());
        ArrayList arrayList2 = hVar.E;
        arrayList2.addAll(arrayListA);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (obj2 instanceof in.swiggy.android.mxn.feature.home.a) {
                arrayList3.add(obj2);
            }
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        io.reactivex.processors.b bVar2 = hVar.A;
        if (bVar2 == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        io.reactivex.disposables.b bVarK = bVar2.k(new f(2, new e(hVar, 1)));
        io.reactivex.disposables.a aVar3 = hVar.B;
        aVar3.b(bVarK);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (obj3 instanceof in.swiggy.android.mxn.feature.home.a) {
                arrayList4.add(obj3);
            }
        }
        hVar.R = arrayList4;
        io.reactivex.subjects.b bVar3 = in.swiggy.android.mxn.utils.g.f60107a;
        aVar3.b(bVar3.subscribeOn(hVar.D).observeOn(hVar.C).subscribe(new f(0, new e(hVar, 0)), new f(1, new in.swiggy.android.mxn.feature.reels.analytics.a(6))));
        bVar3.onNext(0);
    }

    public final void c() {
        int size = this.L % this.R.size();
        this.M = size;
        int i2 = this.N;
        this.F = size > i2 ? "RIGHT" : "LEFT";
        if (this.J) {
            in.swiggy.android.mxn.feature.home.video.f fVar = ((in.swiggy.android.mxn.feature.home.a) this.R.get(i2)).A;
            if (fVar != null) {
                fVar.l();
            }
            ((in.swiggy.android.mxn.feature.home.a) this.R.get(this.N)).K0();
            ((in.swiggy.android.mxn.feature.home.a) this.R.get(this.M)).K.f(((in.swiggy.android.mxn.feature.home.a) this.R.get(this.M)).f58936a.getRestaurantList().get(0).c());
            in.swiggy.android.mxn.feature.home.video.f fVar2 = ((in.swiggy.android.mxn.feature.home.a) this.R.get(this.M)).A;
            if (fVar2 != null) {
                fVar2.i();
            }
        }
        this.N = this.M;
        this.L++;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final boolean d() {
        return this.f59611g.getRows() == 1;
    }

    public final void e(boolean z) {
        GridImageItem viewMoreCard = this.f59609e.getViewMoreCard();
        String imageId = viewMoreCard != null ? viewMoreCard.getImageId() : null;
        if (imageId == null || StringsKt.T(imageId)) {
            return;
        }
        this.O = z;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return this.I.e();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.I.d();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.E;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return this.f59611g.getRows() * this.I.d();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final void onRelease() {
        this.B.dispose();
        Iterator it = this.R.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.mxn.feature.home.a) it.next()).onRelease();
        }
    }
}
