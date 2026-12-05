package in.swiggy.android.widget.background.layout.compose.factory;

import androidx.concurrent.futures.q;
import androidx.work.impl.model.p;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remoterive.RiveEventAction;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.CardListStyle;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.CardListType;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.CardListViewType;
import in.swiggy.android.view.filtergroup.s;
import in.swiggy.android.widget.background.layout.compose.kit.BackgroundLayoutChildAlignment;
import in.swiggy.android.widget.background.layout.compose.kit.BackgroundLayoutGradientOrientation;
import in.swiggy.android.widget.background.layout.compose.kit.BackgroundLayoutLoadingState;
import in.swiggy.android.widget.background.layout.compose.kit.j;
import in.swiggy.android.widget.background.layout.compose.kit.k;
import in.swiggy.android.widget.background.layout.compose.kit.l;
import in.swiggy.android.widget.background.layout.compose.kit.m;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.i2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import in.swiggy.android.widget.compose.kit.o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends o {
    public final e0 A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b f68986a;
    public final kotlinx.collections.immutable.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.collections.immutable.b f68987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.kit.h f68988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f68989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f68990f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.grid.service.a f68991g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b2 f68992h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f68993i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.b f68994j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f68995k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f68996l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f68997m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final q r;
    public final in.swiggy.android.searchresults.guidedsearch.d s;
    public final AtomicBoolean t;
    public boolean u;
    public final in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.e v;
    public final boolean w;
    public final Lazy x;
    public boolean y;
    public final q0 z;

    /* JADX WARN: Code duplicated, block: B:104:0x0275  */
    /* JADX WARN: Code duplicated, block: B:114:0x0295  */
    /* JADX WARN: Code duplicated, block: B:124:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:134:0x02d7  */
    public d(in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar, kotlinx.collections.immutable.b bVar2, kotlinx.collections.immutable.b bVar3, in.swiggy.android.widget.compose.kit.h hVar, a aVar, c cVar, in.swiggy.android.tejas.feature.home.grid.service.a aVar2, b2 b2Var, in.swiggy.android.analytics.interfaces.a aVar3, in.swiggy.android.cappingsdk.b bVar4, in.swiggy.android.analytics.newrelic.b bVar5, String str, boolean z) {
        in.swiggy.android.widget.background.layout.compose.kit.g gVarA;
        BackgroundLayoutGradientOrientation backgroundLayoutGradientOrientation;
        float start;
        float top;
        float end;
        float bottom;
        k kVar;
        bVar2.getClass();
        bVar3.getClass();
        aVar2.getClass();
        b2Var.getClass();
        aVar3.getClass();
        bVar4.getClass();
        bVar5.getClass();
        str.getClass();
        this.f68986a = bVar;
        this.b = bVar2;
        this.f68987c = bVar3;
        this.f68988d = hVar;
        this.f68989e = aVar;
        this.f68990f = cVar;
        this.f68991g = aVar2;
        this.f68992h = b2Var;
        this.f68993i = aVar3;
        this.f68994j = bVar4;
        this.f68995k = bVar5;
        this.f68996l = str;
        this.f68997m = z;
        CardListType cardListTypeI = bVar.a().i();
        CardListType cardListType = CardListType.MASTHEAD;
        boolean z2 = cardListTypeI == cardListType || cardListTypeI == CardListType.STORIES;
        this.n = z2;
        CardListType cardListTypeI2 = bVar.a().i();
        boolean zP = bVar.a().p();
        cardListTypeI2.getClass();
        boolean z3 = cardListTypeI2 == cardListType || cardListTypeI2 == CardListType.STORIES || zP;
        this.o = z3;
        this.p = bVar.a().j() == CardListViewType.CARD_LIST_VIEW_TYPE_THEMED_CLUSTER && !bVar3.isEmpty();
        this.q = (!z2 || bVar.a().p() || bVar.a().w() || bVar2.isEmpty()) ? false : true;
        BackgroundLayoutLoadingState backgroundLayoutLoadingState = z3 ? BackgroundLayoutLoadingState.Loading : BackgroundLayoutLoadingState.Ready;
        this.r = n.a(kotlin.coroutines.g.c(n.d(), in.swiggy.android.commons.utils.f.b().R0()).plus(in.swiggy.android.commons.utils.f.b().L1()));
        BackgroundLayoutComposeViewModel$impressionGate$1 backgroundLayoutComposeViewModel$impressionGate$1 = new BackgroundLayoutComposeViewModel$impressionGate$1(0, this, d.class, "sendImpression", "sendImpression()V", 0);
        in.swiggy.android.searchresults.guidedsearch.d dVar = new in.swiggy.android.searchresults.guidedsearch.d();
        dVar.f64029a = backgroundLayoutComposeViewModel$impressionGate$1;
        dVar.b = new AtomicBoolean(false);
        dVar.f64030c = new AtomicBoolean(false);
        this.s = dVar;
        this.t = new AtomicBoolean(false);
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVarE = bVar.a().e();
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.e eVar = bVarE instanceof in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.e ? (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.e) bVarE : null;
        this.v = eVar;
        this.w = eVar != null && f.a(new in.swiggy.android.widget.background.layout.compose.kit.e(16382, eVar.e(), null), eVar).f69020f;
        this.x = LazyKt.lazy(new s(this, 6));
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.d dVarA = bVar.a();
        CardListStyle cardListStyleH = dVarA.h();
        Padding padding = cardListStyleH != null ? cardListStyleH.getPadding() : null;
        WidgetMargin widgetMarginU = dVarA.u();
        float fC = dVarA.c();
        CardListStyle cardListStyleH2 = dVarA.h();
        CornerRadius cornerRadius = cardListStyleH2 != null ? cardListStyleH2.getCornerRadius() : null;
        String strT = dVarA.t();
        RequestContextMetadata contextMetadata = bVar.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        String strM = w.m(strT, "-", requestId == null ? "" : requestId);
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVarE2 = dVarA.e();
        if (bVarE2 instanceof in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.c) {
            gVarA = new in.swiggy.android.widget.background.layout.compose.kit.a(((in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.c) bVarE2).b());
        } else if (bVarE2 instanceof in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a) {
            gVarA = new in.swiggy.android.widget.background.layout.compose.kit.f(((in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a) bVarE2).b());
        } else if (bVarE2 instanceof in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) {
            in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) bVarE2;
            List listV = x.v(new String[]{c0105b.e(), c0105b.c(), c0105b.b()});
            ArrayList arrayList = new ArrayList();
            for (Object obj : listV) {
                if (!StringsKt.T((String) obj)) {
                    arrayList.add(obj);
                }
            }
            switch (e.f68998a[c0105b.d().ordinal()]) {
                case 1:
                    backgroundLayoutGradientOrientation = BackgroundLayoutGradientOrientation.LeftToRight;
                    break;
                case 2:
                    backgroundLayoutGradientOrientation = BackgroundLayoutGradientOrientation.BottomToTop;
                    break;
                case 3:
                    backgroundLayoutGradientOrientation = BackgroundLayoutGradientOrientation.RightToLeft;
                    break;
                case 4:
                    backgroundLayoutGradientOrientation = BackgroundLayoutGradientOrientation.BottomLeftToTopRight;
                    break;
                case 5:
                    backgroundLayoutGradientOrientation = BackgroundLayoutGradientOrientation.TopRightToBottomLeft;
                    break;
                case 6:
                    backgroundLayoutGradientOrientation = BackgroundLayoutGradientOrientation.TopLeftToBottomRight;
                    break;
                case 7:
                    backgroundLayoutGradientOrientation = BackgroundLayoutGradientOrientation.BottomRightToTopLeft;
                    break;
                default:
                    backgroundLayoutGradientOrientation = BackgroundLayoutGradientOrientation.TopToBottom;
                    break;
            }
            gVarA = new in.swiggy.android.widget.background.layout.compose.kit.b(arrayList, backgroundLayoutGradientOrientation);
        } else if (bVarE2 instanceof in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.d) {
            gVarA = new in.swiggy.android.widget.background.layout.compose.kit.c(((in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.d) bVarE2).b());
        } else if (bVarE2 instanceof in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.e) {
            in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.e eVar2 = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.e) bVarE2;
            gVarA = f.a(new in.swiggy.android.widget.background.layout.compose.kit.e(16382, eVar2.e(), null), eVar2);
        } else {
            if (bVarE2 != null) {
                p.j();
                throw null;
            }
            gVarA = in.swiggy.android.widget.background.layout.compose.kit.d.f69015a;
        }
        Padding padding2 = padding;
        String strD = dVarA.d();
        if (padding2 != null) {
            float left = padding2.getLeft();
            Float fValueOf = left == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : Float.valueOf(left);
            if (fValueOf != null) {
                start = fValueOf.floatValue();
            } else {
                start = widgetMarginU.getStart();
            }
        } else {
            start = widgetMarginU.getStart();
        }
        start = start < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : start;
        if (padding2 != null) {
            float top2 = padding2.getTop();
            Float fValueOf2 = top2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : Float.valueOf(top2);
            if (fValueOf2 != null) {
                top = fValueOf2.floatValue();
            } else {
                top = widgetMarginU.getTop();
            }
        } else {
            top = widgetMarginU.getTop();
        }
        top = top < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : top;
        if (padding2 != null) {
            float right = padding2.getRight();
            Float fValueOf3 = right == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : Float.valueOf(right);
            if (fValueOf3 != null) {
                end = fValueOf3.floatValue();
            } else {
                end = widgetMarginU.getEnd();
            }
        } else {
            end = widgetMarginU.getEnd();
        }
        end = end < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : end;
        if (padding2 != null) {
            float bottom2 = padding2.getBottom();
            Float fValueOf4 = bottom2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : Float.valueOf(bottom2);
            if (fValueOf4 != null) {
                bottom = fValueOf4.floatValue();
            } else {
                bottom = widgetMarginU.getBottom();
            }
        } else {
            bottom = widgetMarginU.getBottom();
        }
        l lVar = new l(start, top, end, bottom < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : bottom);
        float topLeft = cornerRadius != null ? cornerRadius.getTopLeft() : 0.0f;
        float topRight = cornerRadius != null ? cornerRadius.getTopRight() : 0.0f;
        float bottomLeft = cornerRadius != null ? cornerRadius.getBottomLeft() : 0.0f;
        float bottomRight = cornerRadius != null ? cornerRadius.getBottomRight() : 0.0f;
        boolean zO = dVarA.o();
        topLeft = topLeft < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : topLeft;
        topRight = topRight < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : topRight;
        bottomLeft = bottomLeft < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : bottomLeft;
        bottomRight = bottomRight < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : bottomRight;
        if (topLeft > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || topRight > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || bottomLeft > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || bottomRight > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            kVar = new k(topLeft, topRight, bottomLeft, bottomRight);
        } else {
            float f2 = zO ? 28.0f : 0.0f;
            kVar = new k(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, f2);
        }
        q0 q0VarA = kotlinx.coroutines.flow.i.a(new m(strM, bVar2, gVarA, strD, backgroundLayoutLoadingState, lVar, kVar, dVarA.k() == 48 ? BackgroundLayoutChildAlignment.Top : BackgroundLayoutChildAlignment.Bottom, dVarA.p(), this.q, new k2(1.0f), fC > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? new i2(fC) : l2.b));
        this.z = q0VarA;
        this.A = kotlinx.coroutines.flow.i.d(q0VarA);
        boolean z4 = this.o;
        q qVar = this.r;
        if (z4) {
            n.w(qVar, null, null, new BackgroundLayoutComposeViewModel$preloadAssetsBeforeRendering$1(this, null), 3);
        } else {
            n.w(qVar, null, null, new BackgroundLayoutComposeViewModel$prefetchThemedClusterAssets$1(this, null), 3);
        }
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.e eVar3 = this.v;
        if (eVar3 != null && !StringsKt.T(eVar3.e())) {
            n.w(this.r, null, null, new BackgroundLayoutComposeViewModel$loadRiveIfRequired$1(this, eVar3, null), 3);
        }
        if (this.p) {
            n.w(this.r, null, null, new BackgroundLayoutComposeViewModel$observeThemeChanges$1(this, null), 3);
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void a() {
        if (this.t.compareAndSet(false, true)) {
            n.h(this.r, null);
            Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
            for (h0 h0Var : CollectionsKt.j0(this.f68987c, this.b)) {
                if (setNewSetFromMap.add(h0Var)) {
                    h0Var.v.invoke();
                }
            }
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.A;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00fa A[PHI: r8
  0x00fa: PHI (r8v15 java.lang.String) = (r8v7 java.lang.String), (r8v16 java.lang.String) binds: [B:67:0x0104, B:61:0x00f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x012d A[PHI: r2
  0x012d: PHI (r2v12 java.lang.Integer) = (r2v7 java.lang.Integer), (r2v14 java.lang.Integer) binds: [B:87:0x013b, B:81:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:94:0x014a A[PHI: r1
  0x014a: PHI (r1v11 java.lang.String) = (r1v5 java.lang.String), (r1v12 java.lang.String) binds: [B:98:0x0154, B:92:0x0147] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        Object next;
        Map<String, String> extraData;
        String screenName;
        String clickObjectName;
        String str;
        String value;
        Integer position;
        int iIntValue;
        String context;
        String str2;
        String type;
        String type2;
        bVar.getClass();
        in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar2 = this.f68986a;
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVarE = bVar2.a().e();
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.e eVar = bVarE instanceof in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.e ? (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.e) bVarE : null;
        if (eVar == null) {
            return;
        }
        boolean zEquals = bVar.equals(j.f69031a);
        b2 b2Var = this.f68992h;
        if (zEquals) {
            i(eVar.b(), kotlin.collections.p0.c());
            CTA ctaC = eVar.c();
            if (ctaC == null || (type2 = ctaC.getType()) == null) {
                return;
            }
            String str3 = !StringsKt.T(type2) ? type2 : null;
            if (str3 != null) {
                CTA ctaC2 = eVar.c();
                b2Var.f69854a.a(new h1(str3, ctaC2 != null ? ctaC2.getLink() : null, new HashMap(), null, g(), null, null, null, 232));
                return;
            }
            return;
        }
        if (!(bVar instanceof in.swiggy.android.widget.background.layout.compose.kit.h)) {
            if (bVar.equals(in.swiggy.android.widget.background.layout.compose.kit.i.f69030a)) {
                i(eVar.b(), kotlin.collections.p0.k(androidx.compose.ui.unit.a.q("rive_tap", "true"), this.y ? androidx.compose.ui.unit.a.q("motionSensorEnabled", "true") : kotlin.collections.p0.c()));
                return;
            }
            return;
        }
        Iterator it = eVar.d().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((RiveEventAction) next).getKey(), ((in.swiggy.android.widget.background.layout.compose.kit.h) bVar).f69029a));
        RiveEventAction riveEventAction = (RiveEventAction) next;
        if (riveEventAction == null) {
            return;
        }
        AnalyticsData analytics = riveEventAction.getAnalytics();
        AnalyticsData analyticsDataB = eVar.b();
        Map mapQ = this.y ? androidx.compose.ui.unit.a.q("motionSensorEnabled", "true") : kotlin.collections.p0.c();
        HashMap mapH = h(analyticsDataB);
        if (analytics == null || (extraData = analytics.getExtraData()) == null) {
            extraData = analyticsDataB != null ? analyticsDataB.getExtraData() : null;
            if (extraData == null) {
                extraData = kotlin.collections.p0.c();
            }
        }
        mapH.putAll(extraData);
        mapH.putAll(mapQ);
        if (analytics == null || (screenName = analytics.getScreenName()) == null) {
            screenName = analyticsDataB != null ? analyticsDataB.getScreenName() : this.f68996l;
        }
        String str4 = screenName;
        if (analytics == null || (clickObjectName = analytics.getClickObjectName()) == null) {
            clickObjectName = analyticsDataB != null ? analyticsDataB.getClickObjectName() : null;
            if (clickObjectName == null) {
                str = "-";
            } else {
                str = clickObjectName;
            }
        } else {
            str = clickObjectName;
        }
        if (analytics == null || (value = analytics.getValue()) == null) {
            value = analyticsDataB != null ? analyticsDataB.getValue() : null;
            if (value == null) {
                value = bVar2.a().t();
            }
        }
        String str5 = value;
        if (analytics == null || (position = analytics.getPosition()) == null) {
            position = analyticsDataB != null ? analyticsDataB.getPosition() : null;
            if (position != null) {
                iIntValue = position.intValue();
            } else {
                iIntValue = 9999;
            }
        } else {
            iIntValue = position.intValue();
        }
        int i2 = iIntValue;
        if (analytics == null || (context = analytics.getContext()) == null) {
            context = analyticsDataB != null ? analyticsDataB.getContext() : null;
            if (context == null) {
                str2 = "-";
            } else {
                str2 = context;
            }
        } else {
            str2 = context;
        }
        in.swiggy.android.analytics.interfaces.a aVar = this.f68993i;
        aVar.d(aVar.s(str4, str, str5, i2, str2, mapH));
        CTA action = riveEventAction.getAction();
        if (action == null || (type = action.getType()) == null) {
            return;
        }
        String str6 = !StringsKt.T(type) ? type : null;
        if (str6 != null) {
            CTA action2 = riveEventAction.getAction();
            b2Var.f69854a.a(new h1(str6, action2 != null ? action2.getLink() : null, new HashMap(), null, g(), null, null, null, 232));
        }
    }

    public final HashMap g() {
        in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar = this.f68986a;
        Pair pair = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, bVar.a().t());
        RequestContextMetadata contextMetadata = bVar.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        if (requestId == null) {
            requestId = "";
        }
        return kotlin.collections.p0.e(pair, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId));
    }

    public final HashMap h(AnalyticsData analyticsData) {
        in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar = this.f68986a;
        Pair pair = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, bVar.a().t());
        RequestContextMetadata contextMetadata = bVar.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        if (requestId == null) {
            requestId = "";
        }
        HashMap mapE = kotlin.collections.p0.e(pair, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId));
        Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
        if (extraData == null) {
            extraData = kotlin.collections.p0.c();
        }
        mapE.putAll(extraData);
        return mapE;
    }

    public final void i(AnalyticsData analyticsData, Map map) {
        in.swiggy.android.analytics.gtm.c cVarS;
        HashMap mapH = h(analyticsData);
        mapH.putAll(map);
        in.swiggy.android.analytics.interfaces.a aVar = this.f68993i;
        if (analyticsData != null) {
            String screenName = analyticsData.getScreenName();
            String clickObjectName = analyticsData.getClickObjectName();
            if (clickObjectName == null) {
                clickObjectName = "-";
            }
            String value = analyticsData.getValue();
            if (value == null) {
                value = "-";
            }
            Integer position = analyticsData.getPosition();
            cVarS = aVar.s(screenName, clickObjectName, value, position != null ? position.intValue() : 9999, analyticsData.getContext(), mapH);
        } else {
            cVarS = aVar.s(this.f68996l, "-", this.f68986a.a().t(), this.f68988d.f69877a, "-", mapH);
        }
        this.f68993i.d(cVarS);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        Object value = this.z.getValue();
        value.getClass();
        boolean z = ((m) value).f69042g == BackgroundLayoutLoadingState.Ready;
        in.swiggy.android.searchresults.guidedsearch.d dVar = this.s;
        Function0 function0 = (Function0) dVar.f64029a;
        AtomicBoolean atomicBoolean = (AtomicBoolean) dVar.f64030c;
        AtomicBoolean atomicBoolean2 = (AtomicBoolean) dVar.b;
        if (z || atomicBoolean2.get()) {
            ((BackgroundLayoutComposeViewModel$impressionGate$1) function0).invoke();
            return;
        }
        atomicBoolean.set(true);
        if (atomicBoolean2.get() && atomicBoolean.compareAndSet(true, false)) {
            ((BackgroundLayoutComposeViewModel$impressionGate$1) function0).invoke();
        }
    }
}
