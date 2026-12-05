package in.swiggy.android.widget.lottie.compose;

import androidx.work.impl.model.p;
import com.facebook.appevents.iap.t;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.listingkit.interfaces.r;
import in.swiggy.android.rive.q;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieRepeatMode;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicValue;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.EndAction;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.TimerInfo;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.j0;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.compose.kit.r1;
import in.swiggy.android.widget.instamart.item.component.l0;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends o implements r, in.swiggy.android.listingkit.interfaces.c {
    public boolean A;
    public boolean B;
    public int C;
    public final Lazy D;
    public final boolean E;
    public final q0 F;
    public final e0 G;
    public final Lazy H;
    public q I;
    public final Lazy J;
    public final String K;
    public final String L;
    public final String M;
    public final String N;
    public final String O;
    public final String P;
    public final Integer Q;
    public final String R;
    public boolean S;
    public final String T;
    public final String U;
    public final String V;
    public boolean W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RemoteLottieEntity f74789a;
    public final in.swiggy.android.widget.griddishfirst.view.di.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f74790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b2 f74791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f74792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f74793f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f74794g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f74795h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f74796i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f74797j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f74798k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final GridItemOrdering f74799l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Map f74800m;
    public final in.swiggy.android.cappingsdk.b n;
    public final BusinessLine o;
    public final Function0 p;
    public final Map q;
    public final j0 r;
    public final io.reactivex.d s;
    public final Function0 t;
    public final in.swiggy.android.tejas.feature.home.grid.service.a u;
    public final boolean v;
    public final AnalyticsData w;
    public final ArrayList x;
    public final LinkedHashSet y;
    public LambdaSubscriber z;

    public m(RemoteLottieEntity remoteLottieEntity, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, b2 b2Var, String str, in.swiggy.android.analytics.interfaces.a aVar3, String str2, String str3, int i2, int i3, int i4, GridItemOrdering gridItemOrdering, Map map, in.swiggy.android.cappingsdk.b bVar, BusinessLine businessLine, Function0 function0, boolean z, Float f2, Map map2, j0 j0Var, io.reactivex.d dVar, Function0 function1, in.swiggy.android.tejas.feature.home.grid.service.a aVar4, boolean z2) {
        DynamicInfoV2 dynamicInfoV2Previous;
        Float fValueOf;
        String altText;
        Object nVar;
        String clickObjectName;
        String context;
        String value;
        String impressionObjectName;
        String value2;
        Boolean boolQ0;
        remoteLottieEntity.getClass();
        b2Var.getClass();
        aVar3.getClass();
        map.getClass();
        bVar.getClass();
        businessLine.getClass();
        function0.getClass();
        j0Var.getClass();
        function1.getClass();
        this.f74789a = remoteLottieEntity;
        this.b = aVar;
        this.f74790c = aVar2;
        this.f74791d = b2Var;
        this.f74792e = str;
        this.f74793f = aVar3;
        this.f74794g = str2;
        this.f74795h = str3;
        this.f74796i = i2;
        this.f74797j = i3;
        this.f74798k = i4;
        this.f74799l = gridItemOrdering;
        this.f74800m = map;
        this.n = bVar;
        this.o = businessLine;
        this.p = function0;
        this.q = map2;
        this.r = j0Var;
        this.s = dVar;
        this.t = function1;
        this.u = aVar4;
        this.v = z2;
        AnalyticsData analytics = remoteLottieEntity.getData().getAnalytics();
        this.w = analytics == null ? remoteLottieEntity.getAnalyticsData() : analytics;
        this.x = new ArrayList();
        this.y = new LinkedHashSet();
        boolean zBooleanValue = false;
        zBooleanValue = false;
        this.D = LazyKt.lazy(new j(this, zBooleanValue ? 1 : 0));
        boolean zD = in.swiggy.android.rive.o.d(remoteLottieEntity.getData().getLottieUrl());
        this.E = zD;
        int i5 = 1;
        if (zD) {
            in.swiggy.android.rive.k kVarC = in.swiggy.android.rive.o.c(remoteLottieEntity.getData().getLottieUrl());
            String str4 = remoteLottieEntity.getData().getId() + map.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
            String str5 = kVarC.f62930f;
            String str6 = kVarC.b;
            String str7 = kVarC.f62926a;
            String str8 = kVarC.f62927c;
            String str9 = kVarC.f62929e;
            if (str9 != null && (boolQ0 = StringsKt.q0(str9)) != null) {
                zBooleanValue = boolQ0.booleanValue();
            }
            String str10 = kVarC.f62928d;
            String thumbnail = !remoteLottieEntity.getData().getShouldShowThumbnail() ? null : remoteLottieEntity.getData().getThumbnail();
            AccessibilityData accessibility = remoteLottieEntity.getData().getAccessibility();
            altText = accessibility != null ? accessibility.getAltText() : null;
            nVar = new a(str4, str5, null, null, null, str6, str7, str8, zBooleanValue, str10, thumbnail, altText != null ? altText : "", aVar, aVar2);
        } else {
            String str11 = remoteLottieEntity.getData().getId() + map.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
            String lottieUrl = remoteLottieEntity.getData().getLottieUrl();
            String thumbnail2 = !remoteLottieEntity.getData().getShouldShowThumbnail() ? null : remoteLottieEntity.getData().getThumbnail();
            String fallbackImage = remoteLottieEntity.getData().getFallbackImage();
            MapBuilder mapBuilder = new MapBuilder();
            for (DynamicInfoV2 dynamicInfoV2 : remoteLottieEntity.getData().getDynamicInfoV2()) {
                DynamicValue dynamicValue = dynamicInfoV2.getDynamicValue();
                if (dynamicValue instanceof DynamicValue.Value) {
                    mapBuilder.put(dynamicInfoV2.getKey(), ((DynamicValue.Value) dynamicValue).getValue());
                } else if (dynamicValue instanceof DynamicValue.Progress) {
                    DynamicValue.Progress progress = (DynamicValue.Progress) dynamicValue;
                    mapBuilder.put("progress_current", String.valueOf((int) progress.getProgressBar().getCurrentCount()));
                    mapBuilder.put("progress_total", String.valueOf((int) progress.getProgressBar().getTotalCount()));
                }
            }
            MapBuilder mapBuilderB = mapBuilder.b();
            MapBuilder mapBuilder2 = new MapBuilder();
            for (DynamicInfoV2 dynamicInfoV3 : remoteLottieEntity.getData().getDynamicInfoV2()) {
                DynamicValue dynamicValue2 = dynamicInfoV3.getDynamicValue();
                DynamicValue.ImageInfo imageInfo = dynamicValue2 instanceof DynamicValue.ImageInfo ? (DynamicValue.ImageInfo) dynamicValue2 : null;
                if (imageInfo != null) {
                    mapBuilder2.put(dynamicInfoV3.getKey(), new g(imageInfo.getImageId(), imageInfo.getCornerRadius()));
                }
            }
            MapBuilder mapBuilderB2 = mapBuilder2.b();
            List<DynamicInfoV2> dynamicInfoV4 = remoteLottieEntity.getData().getDynamicInfoV2();
            ListIterator<DynamicInfoV2> listIterator = dynamicInfoV4.listIterator(dynamicInfoV4.size());
            do {
                if (!listIterator.hasPrevious()) {
                    dynamicInfoV2Previous = null;
                    break;
                }
                dynamicInfoV2Previous = listIterator.previous();
            } while (!(dynamicInfoV2Previous.getDynamicValue() instanceof DynamicValue.Progress));
            DynamicInfoV2 dynamicInfoV5 = dynamicInfoV2Previous;
            if (dynamicInfoV5 != null) {
                DynamicValue dynamicValue3 = dynamicInfoV5.getDynamicValue();
                dynamicValue3.getClass();
                fValueOf = Float.valueOf(((DynamicValue.Progress) dynamicValue3).getProgressBar().getFraction());
            } else {
                fValueOf = null;
            }
            BusinessLine businessLine2 = this.o;
            AccessibilityData accessibility2 = remoteLottieEntity.getData().getAccessibility();
            altText = accessibility2 != null ? accessibility2.getAltText() : null;
            nVar = new n(str11, lottieUrl, thumbnail2, altText != null ? altText : "", remoteLottieEntity.getData().getRemoteLottieProperties().getRepeatCount(), remoteLottieEntity.getData().getRemoteLottieProperties().getRepeatMode() == RemoteLottieRepeatMode.LOTTE_REPEAT_MODE_REVERSE, z, fallbackImage, f2, mapBuilderB, mapBuilderB2, fValueOf, businessLine2, this.b, this.f74790c);
        }
        q0 q0VarA = kotlinx.coroutines.flow.i.a(nVar);
        this.F = q0VarA;
        this.G = kotlinx.coroutines.flow.i.d(q0VarA);
        this.H = LazyKt.lazy(new l0(9));
        this.J = LazyKt.lazy(new j(this, i5));
        this.K = this.f74792e;
        if (this.o == BusinessLine.Instamart) {
            AnalyticsData analyticsData = this.w;
            if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
                clickObjectName = "click-banner";
            }
        } else {
            clickObjectName = "click-image-card-item";
        }
        this.L = clickObjectName;
        AnalyticsData analyticsData2 = this.w;
        this.M = (analyticsData2 == null || (value2 = analyticsData2.getValue()) == null) ? this.f74789a.getData().getId() : value2;
        this.N = this.f74794g;
        this.O = "image_card";
        this.P = this.f74789a.getData().getId();
        this.Q = Integer.valueOf(this.f74796i);
        this.R = "collection";
        AnalyticsData analyticsData3 = this.w;
        this.T = (analyticsData3 == null || (impressionObjectName = analyticsData3.getImpressionObjectName()) == null) ? "impression-image-card-item" : impressionObjectName;
        AnalyticsData analyticsData4 = this.w;
        this.U = (analyticsData4 == null || (value = analyticsData4.getValue()) == null) ? this.f74789a.getData().getId() : value;
        AnalyticsData analyticsData5 = this.w;
        this.V = (analyticsData5 == null || (context = analyticsData5.getContext()) == null) ? this.f74794g : context;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String B() {
        return this.V;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.O;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String G0() {
        return this.L;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String H0() {
        return this.M;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final boolean K() {
        return this.S;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String L() {
        return this.U;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String S() {
        return this.T;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return this.R;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return this.Q;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void a() {
        if (this.B) {
            return;
        }
        this.B = true;
        LambdaSubscriber lambdaSubscriber = this.z;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
        this.z = null;
        t();
        q qVar = this.I;
        if (qVar != null) {
            qVar.release();
        }
        this.I = null;
        if (this.E) {
            kotlinx.coroutines.n.h((d0) this.H.getF87262a(), null);
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.G;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        bVar.getClass();
        if (h()) {
            d dVar = bVar instanceof d ? (d) bVar : null;
            if (dVar == null) {
                return;
            }
            if (dVar instanceof d) {
                o(this.f74789a.getData().getCtaAction(), new LottieGridComposeViewModel$executeClick$1(0, this, m.class, "canAct", "canAct()Z", 0));
            } else {
                p.j();
            }
        }
    }

    public final LinkedHashMap g() {
        AnalyticsData analyticsDataCopyWithExtraParams;
        Map<String, String> extraData;
        Lazy lazy = this.J;
        AnalyticsData analyticsData = this.w;
        LinkedHashMap linkedHashMapS = (analyticsData == null || (analyticsDataCopyWithExtraParams = analyticsData.copyWithExtraParams((Map) lazy.getF87262a())) == null || (extraData = analyticsDataCopyWithExtraParams.getExtraData()) == null) ? kotlin.collections.p0.s((Map) lazy.getF87262a()) : new LinkedHashMap(extraData);
        int i2 = this.f74798k;
        int i3 = i2 < 1 ? 1 : i2;
        int i4 = this.f74797j;
        int i5 = i4 < 1 ? 1 : i4;
        GridItemOrdering gridItemOrdering = this.f74799l;
        if (gridItemOrdering == null) {
            gridItemOrdering = GridItemOrdering.COLUMN_WISE;
        }
        GridItemOrdering gridItemOrdering2 = gridItemOrdering;
        BusinessLine businessLine = this.o;
        businessLine.getClass();
        gridItemOrdering2.getClass();
        in.swiggy.android.dovoucher.di.a.C(linkedHashMapS, null, businessLine, this.f74796i, i3, i5, gridItemOrdering2, null);
        linkedHashMapS.putAll((Map) this.D.getF87262a());
        return linkedHashMapS;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void g0(boolean z) {
        this.W = z;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return Integer.valueOf(this.f74796i);
    }

    public final boolean h() {
        return !this.B && ((Boolean) this.p.invoke()).booleanValue();
    }

    public final boolean i() {
        return !this.B && ((Boolean) this.t.invoke()).booleanValue();
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        in.swiggy.android.tejas.feature.home.grid.service.a aVar;
        if (this.B) {
            return;
        }
        LambdaSubscriber lambdaSubscriber = this.z;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
        t();
        this.y.clear();
        if (this.E && (aVar = this.u) != null) {
            Object value = this.F.getValue();
            a aVar2 = value instanceof a ? (a) value : null;
            if (aVar2 != null && aVar2.f74744e == null) {
                kotlinx.coroutines.n.w((d0) this.H.getF87262a(), null, null, new LottieGridComposeViewModel$downloadRiveBytes$1(aVar, aVar2, this, null), 3);
            }
        }
        io.reactivex.d dVar = this.s;
        if (dVar == null) {
            s(true);
        } else {
            final LottieGridComposeViewModel$init$1 lottieGridComposeViewModel$init$1 = new LottieGridComposeViewModel$init$1(1, this, m.class, "onForegroundChanged", "onForegroundChanged(Z)V", 0);
            this.z = (LambdaSubscriber) dVar.k(new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.lottie.compose.k
                @Override // io.reactivex.functions.b
                public final void accept(Object obj) {
                    ((LottieGridComposeViewModel$init$1) lottieGridComposeViewModel$init$1).invoke(obj);
                }
            });
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.K;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void j0() {
        this.S = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f74793f;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void m(Map map) {
        String str;
        if ((!this.S || this.W) && (str = this.T) != null && (!StringsKt.T(str))) {
            LinkedHashMap linkedHashMapG = g();
            String str2 = this.U;
            String str3 = str2 == null ? "-" : str2;
            int i2 = this.f74796i + 1;
            String str4 = this.V;
            this.f74793f.a(this.f74793f.s(this.K, str, str3, i2, str4 == null ? "-" : str4, linkedHashMapG));
            this.S = true;
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        if (h()) {
            if (!this.S && this.f74789a.getData().getFrequencyCapping() != null) {
                this.n.c(CappingMode.VIEW, p());
            }
            m(null);
        }
    }

    public final void o(CTA cta, Function0 function0) {
        String strN;
        if (((Boolean) function0.invoke()).booleanValue()) {
            LinkedHashMap linkedHashMapG = g();
            Z0(linkedHashMapG);
            String str = this.f74795h;
            p3(str, null, null, linkedHashMapG);
            boolean zEquals = this.f74792e.equals("explore");
            RemoteLottieEntity remoteLottieEntity = this.f74789a;
            CTA ctaAction = zEquals ? remoteLottieEntity.getData().getCtaAction() : cta;
            if (ctaAction == null || (strN = ctaAction.getLink()) == null) {
                strN = "";
            }
            if (StringsKt.K(strN, "SWIGGY_ONE", false)) {
                strN = com.airbnb.lottie.compose.a.n(strN.concat(StringsKt.K(strN, "?", false) ? "&" : "?"), "source_widget_type=", str, "&source_banner_id=", remoteLottieEntity.getData().getId());
            }
            String str2 = strN;
            if (StringsKt.T(str2)) {
                this.n.c(CappingMode.CLICK, p());
                return;
            }
            String type = cta != null ? cta.getType() : null;
            String str3 = type == null ? "" : type;
            HashMap map = new HashMap();
            String type2 = cta != null ? cta.getType() : null;
            t.p(type2 != null ? type2 : "", map, this.q);
            this.f74791d.f69854a.a(new h1(str3, str2, map, null, null, null, new LottieGridComposeViewModel$executeClick$3(0, this, m.class, "trackClick", "trackClick()V", 0), function0, 56));
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String o2() {
        return this.N;
    }

    public final in.swiggy.android.cappingsdk.a p() {
        RemoteLottieEntity remoteLottieEntity = this.f74789a;
        String id = remoteLottieEntity.getData().getId();
        String entityType = remoteLottieEntity.getData().getEntityType();
        if (entityType == null) {
            entityType = "";
        }
        return new in.swiggy.android.cappingsdk.a(id, entityType, remoteLottieEntity.getData().getFrequencyCapping(), false);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    public final void s(boolean z) {
        final m mVar;
        final TimerInfo timerInfo;
        boolean z2 = z && i();
        if (this.A == z2) {
            return;
        }
        this.A = z2;
        if (!z2) {
            t();
            return;
        }
        final int i2 = this.C;
        for (final DynamicInfoV2 dynamicInfoV2 : this.f74789a.getData().getDynamicInfoV2()) {
            if (this.B || this.y.contains(dynamicInfoV2.getKey())) {
                mVar = this;
            } else {
                DynamicValue dynamicValue = dynamicInfoV2.getDynamicValue();
                DynamicValue.Timer timer = dynamicValue instanceof DynamicValue.Timer ? (DynamicValue.Timer) dynamicValue : null;
                if (timer == null || (timerInfo = timer.getTimerInfo()) == null) {
                    mVar = this;
                } else {
                    final in.swiggy.android.commons.timer.a aVar = new in.swiggy.android.commons.timer.a();
                    this.x.add(aVar);
                    mVar = this;
                    aVar.b(timerInfo.getEndTime(), new Function1() { // from class: in.swiggy.android.widget.lottie.compose.l
                        /* JADX WARN: Code duplicated, block: B:118:0x00fb A[EDGE_INSN: B:118:0x00fb->B:29:0x00fb BREAK  A[LOOP:0: B:17:0x005f->B:27:0x00ed], SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:27:0x00ed A[LOOP:0: B:17:0x005f->B:27:0x00ed, LOOP_END] */
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            long j2;
                            long j3;
                            String strT;
                            List<String> listPathSegments;
                            String host;
                            String strN;
                            in.swiggy.android.commons.timer.b bVar = (in.swiggy.android.commons.timer.b) obj;
                            bVar.getClass();
                            long j4 = bVar.f31933d;
                            long j5 = bVar.f31932c;
                            long j6 = bVar.b;
                            long j7 = bVar.f31931a;
                            m mVar2 = mVar;
                            if (i2 != mVar2.C) {
                                return Unit.f87273a;
                            }
                            boolean z3 = mVar2.B;
                            DynamicInfoV2 dynamicInfoV3 = dynamicInfoV2;
                            long j8 = 0;
                            if (z3) {
                                j2 = j4;
                                j3 = j5;
                                j8 = 0;
                            } else {
                                String key = dynamicInfoV3.getKey();
                                if (j7 <= 0) {
                                    strN = com.airbnb.lottie.compose.a.n(f.c(j6), ":", f.c(j5), ":", f.c(j4));
                                } else if (j7 == 1) {
                                    strN = "1 day";
                                } else {
                                    strN = j7 + " days";
                                }
                                q0 q0Var = mVar2.F;
                                while (true) {
                                    Object value = q0Var.getValue();
                                    c2 nVar = (c2) value;
                                    j2 = j4;
                                    if (nVar instanceof n) {
                                        n nVar2 = (n) nVar;
                                        Map map = nVar2.f74810l;
                                        j3 = j5;
                                        if (!Intrinsics.e(map.get(key), strN)) {
                                            Map mapL = kotlin.collections.p0.l(map, new Pair(key, strN));
                                            String str = nVar2.f74801c;
                                            String str2 = nVar2.f74802d;
                                            String str3 = nVar2.f74803e;
                                            String str4 = nVar2.f74804f;
                                            int i3 = nVar2.f74805g;
                                            boolean z4 = nVar2.f74806h;
                                            boolean z5 = nVar2.f74807i;
                                            String str5 = nVar2.f74808j;
                                            Float f2 = nVar2.f74809k;
                                            Map map2 = nVar2.f74811m;
                                            Float f3 = nVar2.n;
                                            BusinessLine businessLine = nVar2.o;
                                            in.swiggy.android.widget.griddishfirst.view.di.a aVar2 = nVar2.p;
                                            in.swiggy.android.widget.griddishfirst.view.di.a aVar3 = nVar2.q;
                                            str.getClass();
                                            str2.getClass();
                                            str4.getClass();
                                            mapL.getClass();
                                            map2.getClass();
                                            businessLine.getClass();
                                            aVar2.getClass();
                                            aVar3.getClass();
                                            nVar = new n(str, str2, str3, str4, i3, z4, z5, str5, f2, mapL, map2, f3, businessLine, aVar2, aVar3);
                                        }
                                        if (q0Var.j(value, nVar)) {
                                            break;
                                        }
                                        key = key;
                                        j4 = j2;
                                        j5 = j3;
                                    } else {
                                        j3 = j5;
                                    }
                                    if (q0Var.j(value, nVar)) {
                                        break;
                                        break;
                                    }
                                    key = key;
                                    j4 = j2;
                                    j5 = j3;
                                }
                            }
                            if (mVar2.i() && j7 <= j8 && j6 <= j8 && j3 <= j8 && j2 <= j8 && mVar2.y.add(dynamicInfoV3.getKey())) {
                                EndAction endAction = timerInfo.getEndAction();
                                if (mVar2.f74792e.equals("explore")) {
                                    if (endAction instanceof EndAction.Navigation) {
                                        EndAction.Navigation navigation = (EndAction.Navigation) endAction;
                                        String link = navigation.getCta().getLink();
                                        String strSubstring = "";
                                        if (link == null) {
                                            link = "";
                                        }
                                        if (x.x(link, "swiggy://", false)) {
                                            strT = x.t(link, "swiggy://", "https://www.swiggy.com/", false);
                                        } else if (x.x(link, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                                            strT = x.t(link, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                                        } else if (x.x(link, "toing://", false)) {
                                            strT = x.t(link, "toing://", "https://www.swiggy.com/", false);
                                        } else {
                                            strT = x.x(link, "instamart://", false) ? x.t(link, "instamart://", "https://www.swiggy.com/", false) : link;
                                        }
                                        HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
                                        if (x.x(link, "swiggy://", false) || x.x(link, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(link, "instamart://", false) || x.x(link, "swiggydiners://", false) || x.x(link, "toing://", false)) {
                                            try {
                                                int length = link.length();
                                                int iQ = StringsKt.Q(link, ':', 0, 6);
                                                int i4 = iQ + 2;
                                                if (length > i4 && link.charAt(iQ + 1) == '/' && link.charAt(i4) == '/') {
                                                    int i5 = iQ + 3;
                                                    int i6 = i5;
                                                    while (i6 < length) {
                                                        char cCharAt = link.charAt(i6);
                                                        if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                                            break;
                                                        }
                                                        i6++;
                                                    }
                                                    strSubstring = link.substring(i5, i6);
                                                }
                                            } catch (Exception unused) {
                                            }
                                        } else if (httpUrlV != null && (host = httpUrlV.getHost()) != null) {
                                            strSubstring = host;
                                        }
                                        if (httpUrlV != null) {
                                            httpUrlV.query();
                                        }
                                        if (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) {
                                            a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                                        } else {
                                            new ArrayList(listPathSegments);
                                        }
                                        if (httpUrlV != null) {
                                            httpUrlV.encodedPath();
                                        }
                                        if (!strSubstring.equals("pageRefresh")) {
                                            mVar2.o(navigation.getCta(), new LottieGridComposeViewModel$handleTimerEndAction$1(0, mVar2, m.class, "canHandleTimer", "canHandleTimer()Z", 0));
                                        }
                                    } else if (Intrinsics.e(endAction, EndAction.RemoveWidget.INSTANCE)) {
                                        mVar2.r.c(false);
                                    }
                                } else if (endAction instanceof EndAction.PopUp) {
                                    mVar2.f74791d.f69854a.a(new r1(((EndAction.PopUp) endAction).getPopInfo()));
                                }
                                aVar.a();
                            }
                            return Unit.f87273a;
                        }
                    });
                }
            }
            this = mVar;
        }
    }

    public final void t() {
        this.C++;
        this.A = false;
        ArrayList arrayList = this.x;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.commons.timer.a) it.next()).a();
        }
        arrayList.clear();
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.P;
    }
}
