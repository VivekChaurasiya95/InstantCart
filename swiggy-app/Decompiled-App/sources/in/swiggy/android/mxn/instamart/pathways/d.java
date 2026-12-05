package in.swiggy.android.mxn.instamart.pathways;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieRepeatMode;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import in.swiggy.android.tejas.feature.home.model.m;
import in.swiggy.android.tejas.feature.home.model.pageconfig.l;
import in.swiggy.android.tejas.feature.instamart.pathways.model.PathwayAsset;
import in.swiggy.android.tejas.feature.instamart.pathways.model.PathwayItemColor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.a {
    public final boolean A;
    public final ObservableBoolean B;
    public final ObservableBoolean C;
    public final ObservableBoolean D;
    public final ObservableBoolean E;
    public f F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;
    public final ObservableInt J;
    public final ObservableInt K;
    public final ObservableInt L;
    public final ObservableInt M;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.instamart.pathways.model.a f59898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f59899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f59900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AnalyticsData f59901g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BusinessLine f59902h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.mxn.instamart.model.a f59903i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public k f59904j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f59905k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public j f59906l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public i f59907m;
    public io.reactivex.d n;
    public final String o;
    public final ObservableBoolean p;
    public final ObservableInt q;
    public final ObservableInt r;
    public final boolean s;
    public final boolean t;
    public final ObservableBoolean u;
    public final ObservableField v;
    public final ObservableField w;
    public final ObservableField x;
    public final ObservableField y;
    public final boolean z;

    public d(in.swiggy.android.tejas.feature.instamart.pathways.model.a aVar, int i2, int i3, ObservableInt observableInt, AnalyticsData analyticsData, BusinessLine businessLine, in.swiggy.android.mxn.instamart.model.a aVar2) {
        observableInt.getClass();
        businessLine.getClass();
        this.f59898d = aVar;
        this.f59899e = i2;
        this.f59900f = observableInt;
        this.f59901g = analyticsData;
        this.f59902h = businessLine;
        this.f59903i = aVar2;
        this.o = aVar.a().getTitle();
        final int i4 = 1;
        final int i5 = 0;
        this.p = new ObservableBoolean(observableInt.b == i2);
        this.q = new ObservableInt();
        this.r = new ObservableInt(0);
        this.s = i2 == 0;
        this.t = i2 == i3 - 1;
        this.u = new ObservableBoolean(false);
        this.v = new ObservableField();
        this.w = new ObservableField();
        this.x = new ObservableField();
        this.y = new ObservableField();
        this.z = aVar2.f59886c;
        this.A = aVar2.f59885a;
        this.B = new ObservableBoolean(false);
        this.C = new ObservableBoolean(false);
        this.D = new ObservableBoolean(false);
        this.E = new ObservableBoolean(false);
        this.F = new f(new m(true, (String) null, 0, (in.swiggy.android.tejas.feature.listing.pagination.model.a) null, (String) null, 60), EmptyList.f87280a);
        this.G = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.instamart.pathways.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                d dVar = this.b;
                switch (i6) {
                    case 0:
                        k kVar = dVar.f59904j;
                        if (kVar != null) {
                            return Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_40dp));
                        }
                        Intrinsics.l("resourcesService");
                        throw null;
                    case 1:
                        j jVar = dVar.f59906l;
                        if (jVar != null) {
                            return j.a(jVar, dVar.f59902h, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    default:
                        i iVar = dVar.f59907m;
                        if (iVar != null) {
                            return i.c(iVar, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                }
            }
        });
        this.H = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.instamart.pathways.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i4;
                d dVar = this.b;
                switch (i6) {
                    case 0:
                        k kVar = dVar.f59904j;
                        if (kVar != null) {
                            return Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_40dp));
                        }
                        Intrinsics.l("resourcesService");
                        throw null;
                    case 1:
                        j jVar = dVar.f59906l;
                        if (jVar != null) {
                            return j.a(jVar, dVar.f59902h, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    default:
                        i iVar = dVar.f59907m;
                        if (iVar != null) {
                            return i.c(iVar, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                }
            }
        });
        final int i6 = 2;
        this.I = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.instamart.pathways.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                d dVar = this.b;
                switch (i7) {
                    case 0:
                        k kVar = dVar.f59904j;
                        if (kVar != null) {
                            return Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_40dp));
                        }
                        Intrinsics.l("resourcesService");
                        throw null;
                    case 1:
                        j jVar = dVar.f59906l;
                        if (jVar != null) {
                            return j.a(jVar, dVar.f59902h, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    default:
                        i iVar = dVar.f59907m;
                        if (iVar != null) {
                            return i.c(iVar, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                }
            }
        });
        this.J = new ObservableInt(-1);
        this.K = new ObservableInt(1);
        this.L = new ObservableInt(-1);
        this.M = new ObservableInt(1);
    }

    public final void R3() {
        ObservableInt observableInt = this.f59900f;
        int i2 = observableInt.b;
        int i3 = this.f59899e;
        if (i2 != i3) {
            observableInt.f(i3);
            this.p.f(true);
            this.u.f(true);
            onClick();
            this.C.f(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final CreativeType S3() {
        CreativeType assetMediaType;
        int i2 = this.f59900f.b;
        int i3 = this.f59899e;
        in.swiggy.android.tejas.feature.instamart.pathways.model.a aVar = this.f59898d;
        if (i2 == i3) {
            PathwayAsset selectedAsset = aVar.a().getSelectedAsset();
            if (selectedAsset != null) {
                assetMediaType = selectedAsset.getAssetMediaType();
            } else {
                assetMediaType = null;
            }
        } else {
            PathwayAsset unselectedAsset = aVar.a().getUnselectedAsset();
            if (unselectedAsset != null) {
                assetMediaType = unselectedAsset.getAssetMediaType();
            } else {
                assetMediaType = null;
            }
        }
        if (assetMediaType != null) {
            CreativeType creativeType = assetMediaType != CreativeType.INVALID ? assetMediaType : null;
            if (creativeType != null) {
                return creativeType;
            }
        }
        return aVar.a().getAssetMediaType();
    }

    public final PathwayItemColor T3() {
        return this.f59898d.a().getColorAttributes();
    }

    public final l U3() {
        return this.f59898d.a().getThemeDrop();
    }

    public final void V3(String str, String str2) {
        str.getClass();
        str2.getClass();
        int i2 = this.f59900f.b;
        ObservableInt observableInt = this.r;
        int i3 = this.f59899e;
        ObservableInt observableInt2 = this.q;
        if (i2 == i3) {
            observableInt2.f(in.swiggy.android.foodcartcommons.services.c.N(str, 0));
            if (S3() == CreativeType.ICON) {
                observableInt.f(in.swiggy.android.foodcartcommons.services.c.N(str, 0));
                return;
            }
            return;
        }
        observableInt2.f(in.swiggy.android.foodcartcommons.services.c.N(str2, 0));
        if (S3() == CreativeType.ICON) {
            observableInt.f(in.swiggy.android.foodcartcommons.services.c.N(str2, 0));
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c8  */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        CreativeType assetMediaType;
        String selectedAssetId;
        LottieStyle lottieStyle;
        LottieRepeatMode repeatMode;
        LottieStyle lottieStyle2;
        CreativeType assetMediaType2;
        String unSelectedAssetId;
        LottieStyle lottieStyle3;
        LottieRepeatMode repeatMode2;
        LottieStyle lottieStyle4;
        n();
        in.swiggy.android.tejas.feature.instamart.pathways.model.a aVar = this.f59898d;
        PathwayAsset selectedAsset = aVar.a().getSelectedAsset();
        if (selectedAsset == null || (assetMediaType = selectedAsset.getAssetMediaType()) == null) {
            assetMediaType = aVar.a().getAssetMediaType();
        }
        PathwayAsset selectedAsset2 = aVar.a().getSelectedAsset();
        if (selectedAsset2 == null || (selectedAssetId = selectedAsset2.getAssetId()) == null) {
            selectedAssetId = aVar.a().getSelectedAssetId();
        } else {
            if (StringsKt.T(selectedAssetId)) {
                selectedAssetId = null;
            }
            if (selectedAssetId == null) {
                selectedAssetId = aVar.a().getSelectedAssetId();
            }
        }
        CreativeType creativeType = CreativeType.LOTTIE;
        int i2 = 1;
        int repeatCount = -1;
        if (assetMediaType != creativeType) {
            this.v.f(selectedAssetId);
        } else {
            this.x.f(selectedAssetId);
            PathwayAsset selectedAsset3 = aVar.a().getSelectedAsset();
            this.J.f((selectedAsset3 == null || (lottieStyle2 = selectedAsset3.getLottieStyle()) == null) ? -1 : lottieStyle2.getRepeatCount());
            PathwayAsset selectedAsset4 = aVar.a().getSelectedAsset();
            this.K.f((selectedAsset4 == null || (lottieStyle = selectedAsset4.getLottieStyle()) == null || (repeatMode = lottieStyle.getRepeatMode()) == null || c.f59897a[repeatMode.ordinal()] != 1) ? 1 : 2);
        }
        PathwayAsset unselectedAsset = aVar.a().getUnselectedAsset();
        if (unselectedAsset == null || (assetMediaType2 = unselectedAsset.getAssetMediaType()) == null) {
            assetMediaType2 = aVar.a().getAssetMediaType();
        }
        PathwayAsset unselectedAsset2 = aVar.a().getUnselectedAsset();
        if (unselectedAsset2 == null || (unSelectedAssetId = unselectedAsset2.getAssetId()) == null) {
            unSelectedAssetId = aVar.a().getUnSelectedAssetId();
        } else {
            if (StringsKt.T(unSelectedAssetId)) {
                unSelectedAssetId = null;
            }
            if (unSelectedAssetId == null) {
                unSelectedAssetId = aVar.a().getUnSelectedAssetId();
            }
        }
        if (assetMediaType2 != creativeType) {
            this.w.f(unSelectedAssetId);
        } else {
            this.y.f(unSelectedAssetId);
            PathwayAsset unselectedAsset3 = aVar.a().getUnselectedAsset();
            if (unselectedAsset3 != null && (lottieStyle4 = unselectedAsset3.getLottieStyle()) != null) {
                repeatCount = lottieStyle4.getRepeatCount();
            }
            this.L.f(repeatCount);
            PathwayAsset unselectedAsset4 = aVar.a().getUnselectedAsset();
            if (unselectedAsset4 != null && (lottieStyle3 = unselectedAsset4.getLottieStyle()) != null && (repeatMode2 = lottieStyle3.getRepeatMode()) != null) {
                i2 = c.f59897a[repeatMode2.ordinal()] != 1 ? 1 : 2;
            }
            this.M.f(i2);
        }
        io.reactivex.d dVar = this.n;
        if (dVar != null) {
            dVar.k(new in.swiggy.android.menupage.provider.c(new in.swiggy.android.menupage.service.a(this, 20), 14));
        } else {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f59905k;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f59901g;
    }
}
