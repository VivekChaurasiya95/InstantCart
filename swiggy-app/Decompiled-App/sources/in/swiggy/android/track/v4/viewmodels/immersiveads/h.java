package in.swiggy.android.track.v4.viewmodels.immersiveads;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.ads.nativead.NativeAd;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.mndutils.n;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.trackImmersiveAds.TrackMediaInfoWidgetType;
import in.swiggy.android.tejas.feature.listing.v;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.w;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements in.swiggy.android.mvvm.base.a {
    public final MutableLiveData A;
    public final ObservableBoolean B;
    public float C;
    public int D;
    public u1 E;
    public boolean F;
    public final ObservableField G;
    public final ObservableField H;
    public final ObservableField I;
    public final ObservableField J;
    public int K;
    public int L;
    public i M;
    public MutableLiveData N;
    public in.swiggy.android.track.v4.viewmodels.l O;
    public in.swiggy.android.track.v4.viewmodels.immersiveads.player.a P;
    public final ObservableField Q;
    public d0 R;
    public final n S;
    public final Lazy T;
    public final Lazy U;
    public final Lazy V;
    public final g W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.trackImmersiveAds.f f67549a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.track.v4.navigation.a f67550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f67551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f67552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f67553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f67554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f67555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f67556i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f67557j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final IFeatureFlags f67558k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.mxn_common.helpers.d f67559l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.track.v4.repository.e f67560m;
    public SharedPreferences n;
    public in.swiggy.android.exoplayer.b o;
    public dagger.a p;
    public dagger.a q;
    public dagger.a r;
    public dagger.a s;
    public dagger.a t;
    public dagger.a u;
    public dagger.a v;
    public dagger.a w;
    public dagger.a x;
    public final ObservableBoolean y;
    public final ObservableArrayList z;

    public h(in.swiggy.android.tejas.feature.listing.trackImmersiveAds.f fVar, String str, in.swiggy.android.track.v4.navigation.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, int i2, String str2, in.swiggy.android.analytics.newrelic.b bVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.commonsui.utils.dls.i iVar, IFeatureFlags iFeatureFlags, BusinessLine businessLine) {
        fVar.getClass();
        str.getClass();
        aVar.getClass();
        cVar.getClass();
        kVar.getClass();
        bVar.getClass();
        aVar2.getClass();
        iVar.getClass();
        iFeatureFlags.getClass();
        businessLine.getClass();
        this.f67549a = fVar;
        this.b = str;
        this.f67550c = aVar;
        this.f67551d = cVar;
        this.f67552e = kVar;
        this.f67553f = i2;
        this.f67554g = str2;
        this.f67555h = bVar;
        this.f67556i = aVar2;
        this.f67557j = iVar;
        this.f67558k = iFeatureFlags;
        final int i3 = 0;
        this.y = new ObservableBoolean(false);
        this.z = new ObservableArrayList();
        this.A = new MutableLiveData(8);
        this.B = new ObservableBoolean(false);
        this.D = -1;
        int size = fVar.getInfo().size();
        int iB = fVar.b();
        int iB2 = (iB < 0 || iB >= size) ? 0 : fVar.b();
        this.G = new ObservableField(Integer.valueOf(iB2));
        this.H = new ObservableField(Integer.valueOf(iB2));
        this.I = new ObservableField(Integer.valueOf(iB2));
        this.J = new ObservableField(Float.valueOf(16.0f));
        this.Q = new ObservableField();
        this.S = new n(aVar2, businessLine);
        this.T = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.track.v4.viewmodels.immersiveads.f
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
                        String value = hVar.f67558k.getValue("track_immersive_revamp_ads_cta_max_width");
                        if (value == null) {
                            value = "180";
                        }
                        return Integer.valueOf(com.facebook.appevents.j.S(180, value));
                    case 1:
                        String value2 = hVar.f67558k.getValue("enable_track_immersive_ads_exoplayer_pool");
                        if (value2 == null) {
                            value2 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value2, false));
                    default:
                        String value3 = hVar.f67558k.getValue("enable_track_video_ads_clipped_overflow_layout_removal");
                        if (value3 == null) {
                            value3 = "true";
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value3, false));
                }
            }
        });
        final int i4 = 1;
        this.U = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.track.v4.viewmodels.immersiveads.f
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
                        String value = hVar.f67558k.getValue("track_immersive_revamp_ads_cta_max_width");
                        if (value == null) {
                            value = "180";
                        }
                        return Integer.valueOf(com.facebook.appevents.j.S(180, value));
                    case 1:
                        String value2 = hVar.f67558k.getValue("enable_track_immersive_ads_exoplayer_pool");
                        if (value2 == null) {
                            value2 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value2, false));
                    default:
                        String value3 = hVar.f67558k.getValue("enable_track_video_ads_clipped_overflow_layout_removal");
                        if (value3 == null) {
                            value3 = "true";
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value3, false));
                }
            }
        });
        final int i5 = 2;
        this.V = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.track.v4.viewmodels.immersiveads.f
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
                        String value = hVar.f67558k.getValue("track_immersive_revamp_ads_cta_max_width");
                        if (value == null) {
                            value = "180";
                        }
                        return Integer.valueOf(com.facebook.appevents.j.S(180, value));
                    case 1:
                        String value2 = hVar.f67558k.getValue("enable_track_immersive_ads_exoplayer_pool");
                        if (value2 == null) {
                            value2 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value2, false));
                    default:
                        String value3 = hVar.f67558k.getValue("enable_track_video_ads_clipped_overflow_layout_removal");
                        if (value3 == null) {
                            value3 = "true";
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value3, false));
                }
            }
        });
        this.W = new g(this);
    }

    public final int a(int i2) {
        Integer numA;
        MutableLiveData mutableLiveData = this.N;
        if (mutableLiveData != null ? Intrinsics.e(mutableLiveData.getValue(), Boolean.TRUE) : false) {
            u1 u1Var = this.E;
            if (u1Var == null) {
                return Integer.MAX_VALUE;
            }
            p.c(u1Var);
            return Integer.MAX_VALUE;
        }
        e eVar = (e) CollectionsKt.W(i2, this.z);
        if (eVar == null || (numA = eVar.a()) == null) {
            return 3000;
        }
        return numA.intValue();
    }

    public final in.swiggy.android.track.v4.repository.e b() {
        in.swiggy.android.track.v4.repository.e eVar = this.f67560m;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.l("trackOrderIdRepository");
        throw null;
    }

    public final void c() {
        h();
        Integer num = (Integer) this.H.b;
        e(num != null ? num.intValue() : -1);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    public final void d(int i2) {
        int i3 = 0;
        for (Object obj : this.z) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                a0.p();
                throw null;
            }
            e eVar = (e) obj;
            if (eVar instanceof k) {
                if (i3 != i2) {
                    ((k) eVar).w.f(Boolean.FALSE);
                } else {
                    MutableLiveData mutableLiveData = this.N;
                    if (mutableLiveData != null ? Intrinsics.e(mutableLiveData.getValue(), Boolean.FALSE) : false) {
                        k kVar = (k) eVar;
                        boolean z = kVar.y;
                        if (!z) {
                            if (!z) {
                                kVar.x.f(kVar.o.h());
                                kVar.w.f(Boolean.TRUE);
                                kVar.y = false;
                            }
                            kVar.y = true;
                        }
                    } else {
                        ((k) eVar).w.f(Boolean.FALSE);
                    }
                }
            }
            i3 = i4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    public final void e(int i2) {
        boolean zBooleanValue = ((Boolean) this.U.getF87262a()).booleanValue();
        ObservableArrayList observableArrayList = this.z;
        if (!zBooleanValue) {
            int i3 = 0;
            for (Object obj : observableArrayList) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    a0.p();
                    throw null;
                }
                e eVar = (e) obj;
                if (eVar instanceof m) {
                    if (i3 != i2) {
                        ((m) eVar).k();
                    } else {
                        MutableLiveData mutableLiveData = this.N;
                        if (mutableLiveData != null ? Intrinsics.e(mutableLiveData.getValue(), Boolean.FALSE) : false) {
                            m mVar = (m) eVar;
                            mVar.m(true);
                            mVar.D.f(LifeCycleVideoViewConstants.ON_APPEARED);
                        } else {
                            ((m) eVar).k();
                        }
                    }
                }
                i3 = i4;
            }
            return;
        }
        Object objW = CollectionsKt.W(i2, observableArrayList);
        m mVar2 = objW instanceof m ? (m) objW : null;
        int i5 = 0;
        for (Object obj2 : observableArrayList) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                a0.p();
                throw null;
            }
            e eVar2 = (e) obj2;
            if ((eVar2 instanceof m) && i5 != i2) {
                ((m) eVar2).k();
            }
            i5 = i6;
        }
        if (mVar2 != null) {
            MutableLiveData mutableLiveData2 = this.N;
            if (mutableLiveData2 != null ? Intrinsics.e(mutableLiveData2.getValue(), Boolean.FALSE) : false) {
                mVar2.m(true);
                mVar2.D.f(LifeCycleVideoViewConstants.ON_APPEARED);
                return;
            }
        }
        if (mVar2 != null) {
            mVar2.k();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f() {
        String strN;
        String context;
        ObservableField observableField = this.H;
        Integer num = (Integer) observableField.b;
        e eVar = (e) CollectionsKt.W(num != null ? num.intValue() : -1, this.z);
        Integer num2 = (Integer) observableField.b;
        int iIntValue = num2 != null ? num2.intValue() : -1;
        MutableLiveData mutableLiveData = this.N;
        n nVar = this.S;
        nVar.getClass();
        AnalyticsData analyticsDataI = n.i(eVar);
        if (analyticsDataI == null || (context = analyticsDataI.getContext()) == null) {
            strN = null;
        } else {
            strN = n.n(context, Intrinsics.e(mutableLiveData != null ? (Boolean) mutableLiveData.getValue() : null, Boolean.TRUE));
        }
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) nVar.b;
        aVar.a(aVar.s(analyticsDataI != null ? analyticsDataI.getScreenName() : null, "impression-explore-button", analyticsDataI != null ? analyticsDataI.getValue() : null, iIntValue, strN, nVar.q(this.f67554g, this.f67553f, n.h(eVar), analyticsDataI != null ? analyticsDataI.getExtraData() : null)));
    }

    public final void g(d0 d0Var) {
        d0Var.getClass();
        this.R = d0Var;
        ArrayList<a> arrayList = new ArrayList();
        for (Object obj : this.z) {
            if (obj instanceof a) {
                arrayList.add(obj);
            }
        }
        for (a aVar : arrayList) {
            String str = aVar.p;
            Object obj2 = aVar.q.get();
            obj2.getClass();
            in.swiggy.android.mxn.ads.c cVar = (in.swiggy.android.mxn.ads.c) obj2;
            if (!aVar.x && !StringsKt.T(str) && ((Boolean) cVar.f58273j.getF87262a()).booleanValue()) {
                aVar.x = true;
                WeakReference weakReference = (WeakReference) cVar.f58269f.get(str);
                NativeAd nativeAd = weakReference != null ? (NativeAd) weakReference.get() : null;
                if (nativeAd != null) {
                    aVar.k(nativeAd);
                } else {
                    aVar.v = kotlinx.coroutines.n.w(d0Var, null, null, new TrackAdPlaceholderWrapperViewModel$startGoogleAdLoading$2$1(cVar, aVar, null), 3);
                }
                aVar.w = kotlinx.coroutines.n.w(d0Var, null, null, new TrackAdPlaceholderWrapperViewModel$startGoogleAdLoading$3(cVar, aVar, null), 3);
            }
        }
    }

    public final void h() {
        u1 u1Var = this.E;
        if (u1Var != null) {
            p.c(u1Var);
        }
        d0 d0Var = this.R;
        u1 u1VarW = null;
        if (d0Var != null) {
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            u1VarW = kotlinx.coroutines.n.w(d0Var, kotlinx.coroutines.scheduling.d.f88225a, null, new TrackImmersiveAdsContainerViewModel$startTimer$1(this, null), 2);
        }
        this.E = u1VarW;
    }

    public final void i(String str, in.swiggy.android.track.v4.repository.f fVar) {
        b().f66965c = fVar;
        d0 d0Var = this.R;
        if (d0Var != null) {
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.n.w(d0Var, kotlinx.coroutines.scheduling.d.f88225a, null, new TrackImmersiveAdsContainerViewModel$updateOrderState$1(this, str, fVar, null), 2);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        int i2;
        String value = this.f67558k.getValue("enable_immersive_revamp_low_end_disable");
        if (value == null) {
            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        int i3 = 0;
        boolean zO = com.facebook.appevents.j.O(value, false);
        in.swiggy.android.tejas.feature.listing.trackImmersiveAds.f fVar = this.f67549a;
        ObservableBoolean observableBoolean = this.y;
        if (zO) {
            in.swiggy.android.perfkit.perfprofiling.a aVar = in.swiggy.android.perfkit.perfprofiling.a.f61960a;
            boolean z = in.swiggy.android.perfkit.perfprofiling.a.b(1) == PerformanceLevel.LOW;
            TrackMediaInfoWidgetType trackMediaInfoWidgetTypeC = fVar.c();
            trackMediaInfoWidgetTypeC.getClass();
            observableBoolean.f(trackMediaInfoWidgetTypeC == TrackMediaInfoWidgetType.MEDIA_INFO_WIDGET_TYPE_IMMERSIVE_TRACK_REVAMPED && !z);
        } else {
            TrackMediaInfoWidgetType trackMediaInfoWidgetTypeC2 = fVar.c();
            trackMediaInfoWidgetTypeC2.getClass();
            observableBoolean.f(trackMediaInfoWidgetTypeC2 == TrackMediaInfoWidgetType.MEDIA_INFO_WIDGET_TYPE_IMMERSIVE_TRACK_REVAMPED);
        }
        ObservableArrayList observableArrayList = this.z;
        observableArrayList.clear();
        for (Object obj : fVar.getInfo()) {
            boolean z2 = obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.b;
            Lazy lazy = this.T;
            String str = this.f67554g;
            in.swiggy.android.track.v4.viewmodels.immersiveads.player.a aVar2 = null;
            if (z2) {
                in.swiggy.android.tejas.feature.listing.trackImmersiveAds.b bVar = (in.swiggy.android.tejas.feature.listing.trackImmersiveAds.b) obj;
                int size = observableArrayList.size();
                in.swiggy.android.mxn_common.helpers.d dVar = this.f67559l;
                if (dVar == null) {
                    Intrinsics.l("thirdPartyAdsTrackerManager");
                    throw null;
                }
                i2 = i3;
                d dVar2 = new d(bVar, size, this.f67550c, this.f67551d, this.f67552e, this.f67553f, str, dVar, this.S, this.N, this.f67558k, observableBoolean.b, ((Number) lazy.getF87262a()).intValue());
                Object aVar3 = dVar2;
                if (bVar.l()) {
                    String strB = bVar.b();
                    if (strB == null) {
                        strB = "";
                    }
                    dagger.a aVar4 = this.x;
                    if (aVar4 == null) {
                        Intrinsics.l("googleAdsManager");
                        throw null;
                    }
                    aVar3 = new a(dVar2, strB, aVar4, this.J);
                }
                observableArrayList.add(aVar3);
            } else {
                i2 = i3;
                if (obj instanceof VideoCard) {
                    VideoCard videoCard = (VideoCard) obj;
                    int size2 = observableArrayList.size();
                    in.swiggy.android.mxn_common.helpers.d dVar3 = this.f67559l;
                    if (dVar3 == null) {
                        Intrinsics.l("thirdPartyAdsTrackerManager");
                        throw null;
                    }
                    MutableLiveData mutableLiveData = this.N;
                    in.swiggy.android.exoplayer.b bVar2 = this.o;
                    if (bVar2 == null) {
                        Intrinsics.l("errorLogger");
                        throw null;
                    }
                    boolean z3 = observableBoolean.b;
                    int iIntValue = ((Number) lazy.getF87262a()).intValue();
                    if (((Boolean) this.U.getF87262a()).booleanValue()) {
                        in.swiggy.android.track.v4.viewmodels.immersiveads.player.a aVar5 = this.P;
                        if (aVar5 == null) {
                            dagger.a aVar6 = this.w;
                            if (aVar6 == null) {
                                Intrinsics.l("pooledExoPlayerProviderFactory");
                                throw null;
                            }
                            in.swiggy.android.track.v4.viewmodels.immersiveads.player.b bVar3 = (in.swiggy.android.track.v4.viewmodels.immersiveads.player.b) aVar6.get();
                            bVar3.getClass();
                            Context applicationContext = bVar3.f67569a.getApplicationContext();
                            applicationContext.getClass();
                            in.swiggy.android.track.v4.viewmodels.immersiveads.player.a aVar7 = new in.swiggy.android.track.v4.viewmodels.immersiveads.player.a(new in.swiggy.android.commonsui.exoplayerpool.e(applicationContext, 1, new in.swiggy.android.perfkit.perfprofiling.network.a(22)));
                            this.P = aVar7;
                            aVar2 = aVar7;
                        } else {
                            aVar2 = aVar5;
                        }
                    }
                    observableArrayList.add(new m(videoCard, size2, this.f67550c, this.f67551d, this.f67552e, this.f67553f, str, dVar3, this.S, mutableLiveData, bVar2, z3, iIntValue, aVar2, ((Boolean) this.V.getF87262a()).booleanValue()));
                } else if (obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.c) {
                    in.swiggy.android.tejas.feature.listing.trackImmersiveAds.c cVar = (in.swiggy.android.tejas.feature.listing.trackImmersiveAds.c) obj;
                    int size3 = observableArrayList.size();
                    in.swiggy.android.mxn_common.helpers.d dVar4 = this.f67559l;
                    if (dVar4 == null) {
                        Intrinsics.l("thirdPartyAdsTrackerManager");
                        throw null;
                    }
                    observableArrayList.add(new k(cVar, size3, this.f67550c, this.f67551d, this.f67552e, this.f67553f, str, dVar4, this.S, this.N, observableBoolean.b, ((Number) lazy.getF87262a()).intValue()));
                } else if (obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.a) {
                    in.swiggy.android.tejas.feature.listing.trackImmersiveAds.a aVar8 = (in.swiggy.android.tejas.feature.listing.trackImmersiveAds.a) obj;
                    int size4 = observableArrayList.size();
                    in.swiggy.android.mxn_common.helpers.d dVar5 = this.f67559l;
                    if (dVar5 == null) {
                        Intrinsics.l("thirdPartyAdsTrackerManager");
                        throw null;
                    }
                    MutableLiveData mutableLiveData2 = this.N;
                    dagger.a aVar9 = this.p;
                    if (aVar9 == null) {
                        Intrinsics.l("dwImageUrlBuilder");
                        throw null;
                    }
                    Object obj2 = aVar9.get();
                    obj2.getClass();
                    in.swiggy.android.dynamicwidget.common.d dVar6 = (in.swiggy.android.dynamicwidget.common.d) obj2;
                    dagger.a aVar10 = this.q;
                    if (aVar10 == null) {
                        Intrinsics.l("dwVideoUrlBuilder");
                        throw null;
                    }
                    Object obj3 = aVar10.get();
                    obj3.getClass();
                    in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar4 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) obj3;
                    dagger.a aVar11 = this.r;
                    if (aVar11 == null) {
                        Intrinsics.l("dwRelativeImageUrlBuilder");
                        throw null;
                    }
                    Object obj4 = aVar11.get();
                    obj4.getClass();
                    in.swiggy.android.dynamicwidget.common.b bVar5 = (in.swiggy.android.dynamicwidget.common.b) obj4;
                    dagger.a aVar12 = this.s;
                    if (aVar12 == null) {
                        Intrinsics.l("dynamicWidgetRepository");
                        throw null;
                    }
                    Object obj5 = aVar12.get();
                    obj5.getClass();
                    in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar13 = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) obj5;
                    dagger.a aVar14 = this.t;
                    if (aVar14 == null) {
                        Intrinsics.l("dwVideoRequirementsProvider");
                        throw null;
                    }
                    Object obj6 = aVar14.get();
                    obj6.getClass();
                    in.swiggy.android.mxn.feature.dynamicwidget.h hVar = (in.swiggy.android.mxn.feature.dynamicwidget.h) obj6;
                    dagger.a aVar15 = this.u;
                    if (aVar15 == null) {
                        Intrinsics.l("lottiePlaceholderLoader");
                        throw null;
                    }
                    Object obj7 = aVar15.get();
                    obj7.getClass();
                    in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar2 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) obj7;
                    dagger.a aVar16 = this.v;
                    if (aVar16 == null) {
                        Intrinsics.l("analyticsDelegator");
                        throw null;
                    }
                    Object obj8 = aVar16.get();
                    obj8.getClass();
                    observableArrayList.add(new c(aVar8, this.b, size4, this.f67550c, this.f67551d, this.f67552e, this.f67553f, str, dVar5, this.S, this.f67557j, mutableLiveData2, this.f67556i, this.f67555h, this.f67558k, dVar6, bVar4, bVar5, aVar13, hVar, cVar2, (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) obj8, observableBoolean.b, ((Number) lazy.getF87262a()).intValue()));
                } else {
                    continue;
                }
            }
            i3 = i2;
        }
        int i4 = i3;
        int size5 = observableArrayList.size();
        int i5 = in.swiggy.android.commonsui.ui.f.white;
        in.swiggy.android.mvvm.services.k kVar = this.f67552e;
        this.Q.f(new in.swiggy.dls.common_component_kit.view.dotIndicator.model.f(size5, 3, 4.0f, Boolean.FALSE, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, new in.swiggy.dls.common_component_kit.view.dotIndicator.model.e(kVar.a(i5), 6.0f, 1.0f, 56), new in.swiggy.dls.common_component_kit.view.dotIndicator.model.e(kVar.a(in.swiggy.android.commonsui.ui.f.white), 4.0f, 0.6f, 56), new in.swiggy.dls.common_component_kit.view.dotIndicator.model.e(kVar.a(in.swiggy.android.commonsui.ui.f.white), 4.0f, 0.4f, 56), false, 2192));
        this.A.setValue(observableArrayList.isEmpty() ? 8 : Integer.valueOf(i4));
        if (observableBoolean.b) {
            this.B.f(!Intrinsics.e(b().f66965c.f66968c, "TRACK_DISPLAY_STATE_IMMERSIVE_ADS"));
        }
    }

    public final void j(int i2) {
        this.L = i2;
        boolean z = this.y.b;
        in.swiggy.android.mvvm.services.k kVar = this.f67552e;
        this.J.f(Float.valueOf((z ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_10dp) : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_82dp)) + i2));
        for (e eVar : this.z) {
            eVar.i(i2);
            Float fG = w.g(this.f67549a.a());
            eVar.h(fG != null ? fG.floatValue() : 1.6f, i2);
        }
    }

    public final void k(int i2) {
        if (this.y.b) {
            e eVar = (e) CollectionsKt.W(i2, this.z);
            boolean z = false;
            if (eVar != null ? eVar.d() : false) {
                MutableLiveData mutableLiveData = this.N;
                if (mutableLiveData != null ? Intrinsics.e(mutableLiveData.getValue(), Boolean.FALSE) : false) {
                    z = true;
                }
            }
            in.swiggy.android.track.v4.viewmodels.l lVar = this.O;
            if (lVar != null) {
                lVar.invoke(Boolean.valueOf(z));
            }
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        u1 u1Var = this.E;
        if (u1Var != null) {
            p.c(u1Var);
        }
        Iterator<T> it = this.z.iterator();
        while (it.hasNext()) {
            ((e) it.next()).onRelease();
        }
        in.swiggy.android.track.v4.viewmodels.immersiveads.player.a aVar = this.P;
        if (aVar != null && aVar.f67568c.compareAndSet(false, true)) {
            aVar.b.a();
            in.swiggy.android.commonsui.exoplayerpool.e eVar = aVar.f67567a;
            eVar.a();
            eVar.f32255c.unregisterComponentCallbacks(eVar);
        }
        this.P = null;
    }
}
