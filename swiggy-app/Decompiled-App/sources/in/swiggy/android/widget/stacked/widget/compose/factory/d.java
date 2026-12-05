package in.swiggy.android.widget.stacked.widget.compose.factory;

import androidx.concurrent.futures.q;
import androidx.work.impl.model.p;
import com.facebook.appevents.j;
import defpackage.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.s;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaPresentation;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MediaItem;
import in.swiggy.android.tejas.feature.home.model.stackedwidget.CtaType;
import in.swiggy.android.tejas.feature.home.model.stackedwidget.TabType;
import in.swiggy.android.tejas.r;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.compose.kit.w0;
import in.swiggy.android.widget.stacked.widget.compose.kit.InstamartStackedItemPlaceholder;
import in.swiggy.android.widget.stacked.widget.compose.kit.StackedTabCtaStyle;
import in.swiggy.android.widget.stacked.widget.compose.kit.StackedTabLoadState;
import in.swiggy.android.widget.stacked.widget.compose.kit.StackedTabsLayout;
import in.swiggy.android.widget.stacked.widget.compose.kit.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends o {
    public final LinkedHashSet A;
    public final w1 B;
    public final q C;
    public final Lazy D;
    public final q0 E;
    public final e0 F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.stackedwidget.e f78367a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f78368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f78369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Set f78370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f78371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b2 f78372g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f78373h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.e f78374i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.b f78375j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final k f78376k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.a f78377l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.widget.stacked.widget.compose.kit.b f78378m;
    public final s n;
    public final Lazy o;
    public final in.swiggy.android.tejas.feature.home.model.stackedwidget.f p;
    public final q0 q;
    public final LinkedHashSet r;
    public final LinkedHashSet s;
    public final String t;
    public final q0 u;
    public final e0 v;
    public c w;
    public final LinkedHashMap x;
    public final Float y;
    public final LinkedHashMap z;

    /* JADX WARN: Code duplicated, block: B:41:0x01aa  */
    public d(in.swiggy.android.tejas.feature.home.model.stackedwidget.e eVar, AnalyticsData analyticsData, String str, in.swiggy.android.analytics.interfaces.a aVar, Set set, h hVar, b2 b2Var, boolean z, in.swiggy.android.instamart.repository.e eVar2, in.swiggy.android.instamart.repository.b bVar, k kVar, dagger.a aVar2, in.swiggy.android.widget.stacked.widget.compose.kit.b bVar2, s sVar) {
        in.swiggy.android.widget.stacked.widget.compose.kit.d dVar;
        float f2;
        Float fValueOf;
        Tab data;
        str.getClass();
        aVar.getClass();
        b2Var.getClass();
        eVar2.getClass();
        bVar.getClass();
        kVar.getClass();
        aVar2.getClass();
        sVar.getClass();
        this.f78367a = eVar;
        this.b = analyticsData;
        this.f78368c = str;
        this.f78369d = aVar;
        this.f78370e = set;
        this.f78371f = hVar;
        this.f78372g = b2Var;
        this.f78373h = z;
        this.f78374i = eVar2;
        this.f78375j = bVar;
        this.f78376k = kVar;
        this.f78377l = aVar2;
        this.f78378m = bVar2;
        this.n = sVar;
        final int i2 = 0;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.stacked.widget.compose.factory.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                d dVar2 = this.b;
                switch (i3) {
                    case 0:
                        if (dVar2.f78371f.f69886k == BusinessLine.Instamart) {
                            return (a) dVar2.f78377l.get();
                        }
                        return null;
                    default:
                        TabEntity tabEntity = (TabEntity) CollectionsKt.firstOrNull(dVar2.p.l());
                        Tab data2 = tabEntity != null ? tabEntity.getData() : null;
                        return Boolean.valueOf(((data2 != null ? data2.getSelectedMediaDetails() : null) == null || data2.getUnselectedMediaDetails() == null) ? false : true);
                }
            }
        });
        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVarA = eVar.a();
        this.p = fVarA;
        this.q = i.a(Boolean.TRUE);
        this.r = new LinkedHashSet();
        this.s = new LinkedHashSet();
        String strZ = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.z(eVar);
        this.t = strZ;
        q0 q0VarA = i.a(strZ);
        this.u = q0VarA;
        this.v = i.d(q0VarA);
        List listK = fVarA.k();
        ArrayList arrayList = new ArrayList();
        Iterator it = listK.iterator();
        int i3 = 0;
        while (true) {
            Float fValueOf2 = null;
            Pair pair = null;
            fValueOf2 = null;
            if (!it.hasNext()) {
                LinkedHashMap linkedHashMapS = p0.s(p0.n(arrayList));
                this.x = linkedHashMapS;
                final int i4 = 1;
                if (this.p.p() && ((dVar = (in.swiggy.android.widget.stacked.widget.compose.kit.d) linkedHashMapS.get(this.t)) != null || (dVar = (in.swiggy.android.widget.stacked.widget.compose.kit.d) CollectionsKt.V(linkedHashMapS.values())) != null)) {
                    kotlinx.collections.immutable.b bVar3 = dVar.b;
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<E> it2 = bVar3.iterator();
                    while (true) {
                        boolean zHasNext = it2.hasNext();
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        if (!zHasNext) {
                            break;
                        }
                        in.swiggy.android.widget.griddishfirst.view.di.a aVarJ = ((c2) ((h0) it2.next()).f69889a.getValue()).j();
                        e2 e2Var = aVarJ instanceof e2 ? (e2) aVarJ : null;
                        if (e2Var != null) {
                            float f3 = e2Var.b;
                            fValueOf = f3 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : Float.valueOf(f3);
                        }
                        if (fValueOf != null) {
                            arrayList2.add(fValueOf);
                        }
                    }
                    int i5 = dVar.f78434c;
                    i5 = i5 < 1 ? 1 : i5;
                    Float fF0 = CollectionsKt.f0(arrayList2);
                    float fFloatValue = (fF0 != null ? fF0.floatValue() : 196.0f) * i5;
                    int i6 = i5 - 1;
                    fValueOf2 = Float.valueOf((dVar.f78437f * (i6 >= 0 ? i6 : 0)) + fFloatValue + dVar.f78443l + dVar.n + dVar.f78439h + dVar.f78441j + (dVar.p != null ? 52.0f : f2));
                }
                this.y = fValueOf2;
                this.z = new LinkedHashMap();
                this.A = new LinkedHashSet();
                w1 w1VarD = n.d();
                this.B = w1VarD;
                this.C = n.a(g.c(w1VarD, this.n.w2()));
                this.D = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.stacked.widget.compose.factory.b
                    public final /* synthetic */ d b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i7 = i4;
                        d dVar2 = this.b;
                        switch (i7) {
                            case 0:
                                if (dVar2.f78371f.f69886k == BusinessLine.Instamart) {
                                    return (a) dVar2.f78377l.get();
                                }
                                return null;
                            default:
                                TabEntity tabEntity = (TabEntity) CollectionsKt.firstOrNull(dVar2.p.l());
                                Tab data2 = tabEntity != null ? tabEntity.getData() : null;
                                return Boolean.valueOf(((data2 != null ? data2.getSelectedMediaDetails() : null) == null || data2.getUnselectedMediaDetails() == null) ? false : true);
                        }
                    }
                });
                q0 q0VarA2 = i.a(h());
                this.E = q0VarA2;
                this.F = i.d(q0VarA2);
                return;
            }
            Object next = it.next();
            int i7 = i3 + 1;
            if (i3 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar = (in.swiggy.android.tejas.feature.home.model.stackedwidget.g) next;
            TabEntity tabEntity = (TabEntity) j.K(i3, fVarA.l());
            ArrayList arrayListI = i(gVar, (tabEntity == null || (data = tabEntity.getData()) == null) ? null : data.getTitle());
            if (!arrayListI.isEmpty()) {
                GridLayout gridLayoutE = gVar.e();
                Padding containerPadding = gridLayoutE.getContainerStyle().getContainerPadding();
                Padding widgetPadding = gridLayoutE.getWidgetPadding();
                pair = new Pair(gVar.g(), H(new in.swiggy.android.widget.stacked.widget.compose.kit.d(gVar.g(), org.slf4j.helpers.g.j0(arrayListI), gridLayoutE.getRows(), gridLayoutE.getColumns(), gridLayoutE.getItemSpacing(), gridLayoutE.getLineSpacing(), widgetPadding.getLeft(), widgetPadding.getTop(), widgetPadding.getRight(), widgetPadding.getBottom(), containerPadding.getLeft(), containerPadding.getTop(), containerPadding.getRight(), containerPadding.getBottom(), gridLayoutE.getHorizontalScrollEnabled(), x(gVar))));
            }
            if (pair != null) {
                arrayList.add(pair);
            }
            i3 = i7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    public static CTA F(in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar) {
        Object objA;
        in.swiggy.android.tejas.feature.home.model.stackedwidget.a aVarB = gVar.b();
        if (aVarB == null) {
            objA = null;
        } else {
            if (aVarB.c() != CtaType.TEXT_CTA) {
                aVarB = null;
            }
            if (aVarB != null) {
                objA = aVarB.a();
            } else {
                objA = null;
            }
        }
        if (objA instanceof CTA) {
            return (CTA) objA;
        }
        return null;
    }

    public static ArrayList G(List list) {
        List<o> list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        for (o oVar : list2) {
            arrayList.add(new h0(oVar.b(), new StackedWidgetComposeViewModel$toItemSlots$1$1(1, oVar, o.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new StackedWidgetComposeViewModel$toItemSlots$1$2(0, oVar, o.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, new StackedWidgetComposeViewModel$toItemSlots$1$4(0, oVar, o.class, "dispose", "dispose()V", 0), new StackedWidgetComposeViewModel$toItemSlots$1$3(1, oVar, o.class, "onSharedViewBoundsChanged", "onSharedViewBoundsChanged(Lin/swiggy/android/widget/compose/kit/SharedViewBounds;)V", 0), null, null, 53240));
        }
        return arrayList;
    }

    public static final in.swiggy.android.widget.stacked.widget.compose.kit.d g(d dVar, in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar, String str) {
        String str2;
        Object next;
        Tab data;
        Iterator it = dVar.p.l().iterator();
        do {
            if (!it.hasNext()) {
                str2 = str;
                next = null;
                break;
            }
            next = it.next();
            str2 = str;
        } while (!Intrinsics.e(((TabEntity) next).getData().getId(), str2));
        TabEntity tabEntity = (TabEntity) next;
        ArrayList arrayListI = dVar.i(gVar, (tabEntity == null || (data = tabEntity.getData()) == null) ? null : data.getTitle());
        if (arrayListI.isEmpty()) {
            return null;
        }
        Padding containerPadding = gVar.e().getContainerStyle().getContainerPadding();
        Padding widgetPadding = gVar.e().getWidgetPadding();
        return dVar.H(new in.swiggy.android.widget.stacked.widget.compose.kit.d(str2, org.slf4j.helpers.g.j0(arrayListI), gVar.e().getRows(), gVar.e().getColumns(), gVar.e().getItemSpacing(), gVar.e().getLineSpacing(), widgetPadding.getLeft(), widgetPadding.getTop(), widgetPadding.getRight(), widgetPadding.getBottom(), containerPadding.getLeft(), containerPadding.getTop(), containerPadding.getRight(), containerPadding.getBottom(), gVar.e().getHorizontalScrollEnabled(), x(gVar)));
    }

    public static String t(MediaItem mediaItem) {
        String assetId;
        MediaItem.ImageMediaItem imageMediaItem = mediaItem instanceof MediaItem.ImageMediaItem ? (MediaItem.ImageMediaItem) mediaItem : null;
        String string = (imageMediaItem == null || (assetId = imageMediaItem.getAssetId()) == null) ? null : StringsKt.u0(assetId).toString();
        if (string == null) {
            string = "";
        }
        if (string.length() > 0) {
            return string;
        }
        return null;
    }

    public static in.swiggy.android.widget.stacked.widget.compose.kit.e x(in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar) {
        CTA ctaF;
        String text;
        TextColor textColorQ;
        CtaMetaInfo meta;
        String ctaBgColor;
        SeparatorStyle bottom;
        SeparatorStyle top;
        CtaMetaInfo meta2;
        in.swiggy.android.tejas.feature.home.model.stackedwidget.a aVarB = gVar.b();
        if (aVarB != null) {
            if (aVarB.c() != CtaType.TEXT_CTA) {
                aVarB = null;
            }
            if (aVarB != null && (ctaF = F(gVar)) != null && (text = ctaF.getText()) != null) {
                String str = !StringsKt.T(text) ? text : null;
                if (str != null) {
                    SeparatorConfig separatorConfigB = aVarB.b();
                    if (separatorConfigB == null || !separatorConfigB.getSeparatorsVisible() || (!gVar.j() && !gVar.h() && !gVar.i())) {
                        separatorConfigB = null;
                    }
                    CTA ctaF2 = F(gVar);
                    StackedTabCtaStyle stackedTabCtaStyle = (!gVar.j() || gVar.i()) ? StackedTabCtaStyle.Food : StackedTabCtaStyle.Instamart;
                    StackedTabCtaStyle stackedTabCtaStyle2 = StackedTabCtaStyle.Instamart;
                    boolean z = stackedTabCtaStyle == stackedTabCtaStyle2;
                    if (z) {
                        textColorQ = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.Q((ctaF2 == null || (meta2 = ctaF2.getMeta()) == null) ? null : meta2.getCtaTextColor());
                    } else {
                        textColorQ = TextColor.COLOR_PRIMARY;
                    }
                    TextColor textColor = textColorQ;
                    in.swiggy.android.widget.stacked.widget.compose.kit.c cVarT = (separatorConfigB == null || (top = separatorConfigB.getTop()) == null) ? null : in.swiggy.android.widget.list.unserviceable.restaurant.di.b.T(top);
                    in.swiggy.android.widget.stacked.widget.compose.kit.c cVarT2 = (separatorConfigB == null || (bottom = separatorConfigB.getBottom()) == null) ? null : in.swiggy.android.widget.list.unserviceable.restaurant.di.b.T(bottom);
                    if (!z) {
                        stackedTabCtaStyle2 = StackedTabCtaStyle.Food;
                    }
                    StackedTabCtaStyle stackedTabCtaStyle3 = stackedTabCtaStyle2;
                    String str2 = (ctaF2 == null || (meta = ctaF2.getMeta()) == null || (ctaBgColor = meta.getCtaBgColor()) == null || !z || StringsKt.T(ctaBgColor)) ? null : ctaBgColor;
                    IconColor iconColorD0 = z ? in.swiggy.android.instamart_widgets.di.b.d0(textColor) : null;
                    boolean zI = gVar.i();
                    float bottom2 = gVar.e().getWidgetPadding().getBottom();
                    if (zI) {
                        bottom2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    return new in.swiggy.android.widget.stacked.widget.compose.kit.e(str, cVarT, cVarT2, stackedTabCtaStyle3, str2, textColor, iconColorD0, bottom2);
                }
            }
        }
        return null;
    }

    public final in.swiggy.android.tejas.commons.instamart.grid.models.a A(in.swiggy.android.tejas.commons.instamart.grid.models.a aVar) {
        if (s() == null || !this.p.p() || aVar.getStyle() != null) {
            return aVar;
        }
        DimensionType dimensionType = DimensionType.TYPE_ABSOLUTE;
        DimensionReference dimensionReference = DimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID;
        return in.swiggy.android.tejas.commons.instamart.grid.models.a.a(aVar, new ItemStyle(new Dimension(dimensionType, 101.0f, dimensionReference), new Dimension(dimensionType, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, dimensionReference), null, null, null, null, 60, null));
    }

    public final String C(String str, AnalyticsData analyticsData) {
        String strC = m.r().c(o0.b(new Pair("property_type", w.m(this.p.i(), "-->", str))));
        if (s() != null) {
            String context = analyticsData != null ? analyticsData.getContext() : null;
            return context == null ? "-" : context;
        }
        strC.getClass();
        return strC;
    }

    public final Map D(int i2) {
        AnalyticsData analyticsData;
        Map<String, String> extraData;
        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar = this.p;
        TabEntity tabEntity = (TabEntity) j.K(i2, fVar.l());
        if (tabEntity == null || (analyticsData = tabEntity.getAnalyticsData()) == null) {
            return androidx.compose.ui.unit.a.q("tab_type", fVar.m().e().name());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AnalyticsData analyticsData2 = this.b;
        if (analyticsData2 != null && (extraData = analyticsData2.getExtraData()) != null) {
            linkedHashMap.putAll(extraData);
        }
        Map<String, String> extraData2 = analyticsData.getExtraData();
        if (extraData2 != null) {
            linkedHashMap.putAll(extraData2);
        }
        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS, String.valueOf(i2 + 1));
        return linkedHashMap;
    }

    public final in.swiggy.android.widget.stacked.widget.compose.kit.d H(in.swiggy.android.widget.stacked.widget.compose.kit.d dVar) {
        if (!this.p.p()) {
            return dVar;
        }
        c cVar = this.w;
        if (cVar == null) {
            this.w = new c(dVar.f78436e, dVar.f78438g, dVar.f78439h, dVar.f78440i, dVar.f78441j, dVar.f78442k, dVar.f78443l, dVar.f78444m, dVar.n);
            return dVar;
        }
        float f2 = cVar.f78359a;
        float f3 = cVar.b;
        float f4 = cVar.f78360c;
        float f5 = cVar.f78361d;
        float f6 = cVar.f78362e;
        float f7 = cVar.f78363f;
        float f8 = cVar.f78364g;
        float f9 = cVar.f78365h;
        float f10 = cVar.f78366i;
        String str = dVar.f78433a;
        kotlinx.collections.immutable.b bVar = dVar.b;
        int i2 = dVar.f78434c;
        int i3 = dVar.f78435d;
        float f11 = dVar.f78437f;
        boolean z = dVar.o;
        in.swiggy.android.widget.stacked.widget.compose.kit.e eVar = dVar.p;
        str.getClass();
        bVar.getClass();
        return new in.swiggy.android.widget.stacked.widget.compose.kit.d(str, bVar, i2, i3, f2, f11, f3, f4, f5, f6, f7, f8, f9, f10, z, eVar);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void a() {
        this.B.e(null);
        Collection collectionValues = this.x.values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            f0.u(((in.swiggy.android.widget.stacked.widget.compose.kit.d) it.next()).b, arrayList);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((h0) it2.next()).v.invoke();
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final kotlinx.coroutines.flow.p0 b() {
        return this.F;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [in.swiggy.android.analytics.interfaces.a] */
    /* JADX WARN: Type inference failed for: r0v15, types: [in.swiggy.android.analytics.interfaces.a] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r24v4, types: [java.util.Map] */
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
    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        GridHeaderData gridHeaderDataD;
        CTA action;
        String link;
        CTA action2;
        String link2;
        AnalyticsData analytics;
        String clickObjectName;
        Map<String, String> extraData;
        int i2;
        String impressionObjectName;
        Object next;
        CTA ctaF;
        int i3;
        String impressionObjectName2;
        String clickObjectName2;
        h hVar = this.f78371f;
        Function0 function0 = hVar.f69882g;
        bVar.getClass();
        Object obj = null;
        in.swiggy.android.widget.stacked.widget.compose.kit.o oVar = bVar instanceof in.swiggy.android.widget.stacked.widget.compose.kit.o ? (in.swiggy.android.widget.stacked.widget.compose.kit.o) bVar : null;
        if (oVar == null) {
            return;
        }
        boolean z = oVar instanceof l;
        int i4 = 0;
        in.swiggy.android.analytics.interfaces.a aVar = this.f78369d;
        String screenName = this.f78368c;
        AnalyticsData analyticsData = this.b;
        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar = this.p;
        if (z) {
            q0 q0Var = this.u;
            Object value = q0Var.getValue();
            String str = ((l) oVar).f78480a;
            if (Intrinsics.e(value, str)) {
                return;
            }
            q0Var.k(str);
            Iterator it = fVar.l().iterator();
            while (true) {
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                } else {
                    if (Intrinsics.e(((TabEntity) it.next()).getData().getId(), str)) {
                        i3 = i4;
                        break;
                    }
                    i4++;
                }
            }
            TabEntity tabEntity = (TabEntity) j.K(i3, fVar.l());
            if (tabEntity != null) {
                String title = tabEntity.getData().getTitle();
                String subTitle = tabEntity.getData().getSubTitle();
                if (subTitle == null) {
                    subTitle = "";
                }
                String string = StringsKt.u0(title + subTitle).toString();
                String strC = C(tabEntity.getData().getId(), tabEntity.getAnalyticsData());
                if (StringsKt.T(screenName)) {
                    screenName = analyticsData != null ? analyticsData.getScreenName() : null;
                }
                String str2 = screenName == null ? "" : screenName;
                AnalyticsData analyticsData2 = tabEntity.getAnalyticsData();
                if (analyticsData2 == null || (impressionObjectName2 = analyticsData2.getImpressionObjectName()) == null) {
                    impressionObjectName2 = String.format("impression%s-tab", Arrays.copyOf(new Object[]{"-stacked-widgets"}, 1));
                }
                String str3 = impressionObjectName2;
                AnalyticsData analyticsData3 = tabEntity.getAnalyticsData();
                if (analyticsData3 == null || (clickObjectName2 = analyticsData3.getClickObjectName()) == null) {
                    clickObjectName2 = String.format("click%s-tab", Arrays.copyOf(new Object[]{"-stacked-widgets"}, 1));
                }
                AnalyticsData analyticsData4 = new AnalyticsData(str2, string, strC, str3, clickObjectName2, Integer.valueOf(i3 + 1), null, analyticsData != null ? analyticsData.getExtraData() : null, 64, null);
                String screenName2 = analyticsData4.getScreenName();
                String clickObjectName3 = analyticsData4.getClickObjectName();
                String value2 = analyticsData4.getValue();
                Integer position = analyticsData4.getPosition();
                aVar.d(this.f78369d.s(screenName2, clickObjectName3, value2, position != null ? position.intValue() : 9999, analyticsData4.getContext(), D(i3)));
            }
            z(str);
            w(str);
            return;
        }
        if (oVar instanceof in.swiggy.android.widget.stacked.widget.compose.kit.j) {
            String str4 = ((in.swiggy.android.widget.stacked.widget.compose.kit.j) oVar).f78478a;
            this.z.remove(str4);
            this.A.remove(str4);
            w(str4);
            return;
        }
        boolean z2 = oVar instanceof in.swiggy.android.widget.stacked.widget.compose.kit.h;
        b2 b2Var = this.f78372g;
        if (z2) {
            String str5 = ((in.swiggy.android.widget.stacked.widget.compose.kit.h) oVar).f78476a;
            Iterator it2 = fVar.k().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.e(((in.swiggy.android.tejas.feature.home.model.stackedwidget.g) next).g(), str5));
            in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar = (in.swiggy.android.tejas.feature.home.model.stackedwidget.g) next;
            if (gVar == null || (ctaF = F(gVar)) == null) {
                return;
            }
            String screenName3 = StringsKt.T(screenName) ? analyticsData != null ? analyticsData.getScreenName() : null : screenName;
            String strP = p(gVar);
            Map<String, String> extraData2 = analyticsData != null ? analyticsData.getExtraData() : null;
            in.swiggy.android.analytics.interfaces.a aVar2 = this.f78369d;
            aVar2.d(aVar2.s(screenName3, "click-stacked-widgets-see-more", "-", 9999, strP, extraData2));
            if (StringsKt.T(screenName)) {
                screenName = analyticsData != null ? analyticsData.getScreenName() : null;
            }
            String str6 = screenName != null ? screenName : "";
            String strP2 = p(gVar);
            GridWidgetItem gridWidgetItemC = gVar.c();
            in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar2 = gridWidgetItemC instanceof in.swiggy.android.tejas.feature.home.grid.model.favourite.b ? (in.swiggy.android.tejas.feature.home.grid.model.favourite.b) gridWidgetItemC : null;
            String collectionId = bVar2 != null ? bVar2.getCollectionId() : null;
            aVar2.getClass();
            in.swiggy.android.blpathways.analytics.a aVar3 = new in.swiggy.android.blpathways.analytics.a();
            aVar3.f30520a = aVar2;
            aVar3.b = str6;
            aVar3.f30521c = strP2;
            aVar3.f30522d = collectionId;
            in.swiggy.android.listingkit.interfaces.c.d0(aVar3, w.m(fVar.i(), "-->", gVar.g()), null, null, 14);
            b2Var.f69854a.a(new h1(ctaF.getType(), ctaF.getLink(), null, (ArrayList) function0.invoke(), hVar.f69881f, null, null, null, 224));
            return;
        }
        if (oVar instanceof in.swiggy.android.widget.stacked.widget.compose.kit.m) {
            String str7 = ((in.swiggy.android.widget.stacked.widget.compose.kit.m) oVar).f78481a;
            if (fVar.l().isEmpty()) {
                return;
            }
            Iterator it3 = fVar.l().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    i2 = -1;
                    break;
                } else {
                    if (Intrinsics.e(((TabEntity) it3.next()).getData().getId(), str7)) {
                        i2 = i4;
                        break;
                    }
                    i4++;
                }
            }
            TabEntity tabEntity2 = (TabEntity) j.K(i2, fVar.l());
            if (tabEntity2 != null && this.s.add(str7)) {
                String title2 = tabEntity2.getData().getTitle();
                String subTitle2 = tabEntity2.getData().getSubTitle();
                String string2 = StringsKt.u0(title2 + (subTitle2 != null ? subTitle2 : "")).toString();
                String strC2 = C(tabEntity2.getData().getId(), tabEntity2.getAnalyticsData());
                ?? screenName4 = StringsKt.T(screenName) ? analyticsData != null ? analyticsData.getScreenName() : null : screenName;
                AnalyticsData analyticsData5 = tabEntity2.getAnalyticsData();
                if (analyticsData5 == null || (impressionObjectName = analyticsData5.getImpressionObjectName()) == null) {
                    impressionObjectName = String.format("impression%s-tab", Arrays.copyOf(new Object[]{"-stacked-widgets"}, 1));
                }
                aVar.a(this.f78369d.s(screenName4, impressionObjectName, string2, i2 + 1, strC2, D(i2)));
                return;
            }
            return;
        }
        if (oVar.equals(in.swiggy.android.widget.stacked.widget.compose.kit.n.f78482a)) {
            q0 q0Var2 = this.q;
            com.airbnb.lottie.compose.a.B(!((Boolean) q0Var2.getValue()).booleanValue(), q0Var2, null);
            in.swiggy.android.widget.stacked.widget.compose.kit.q qVarH = h();
            q0 q0Var3 = this.E;
            q0Var3.getClass();
            q0Var3.l(null, qVarH);
            return;
        }
        if (!oVar.equals(in.swiggy.android.widget.stacked.widget.compose.kit.i.f78477a)) {
            if (!(oVar instanceof in.swiggy.android.widget.stacked.widget.compose.kit.k)) {
                p.j();
                return;
            }
            String str8 = ((in.swiggy.android.widget.stacked.widget.compose.kit.k) oVar).f78479a;
            for (Object obj2 : fVar.k()) {
                if (Intrinsics.e(((in.swiggy.android.tejas.feature.home.model.stackedwidget.g) obj2).g(), str8)) {
                    obj = obj2;
                    break;
                }
            }
            in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar2 = (in.swiggy.android.tejas.feature.home.model.stackedwidget.g) obj;
            if (gVar2 == null || (gridHeaderDataD = gVar2.d()) == null || (action = gridHeaderDataD.getAction()) == null || (link = action.getLink()) == null) {
                return;
            }
            b2Var.f69854a.a(new h1(action.getType(), link, null, (ArrayList) function0.invoke(), hVar.f69881f, null, null, null, 224));
            return;
        }
        GridHeaderData gridHeaderDataH = fVar.h();
        if (gridHeaderDataH == null || (action2 = gridHeaderDataH.getAction()) == null || (link2 = action2.getLink()) == null) {
            return;
        }
        if (fVar.p() && this.f78378m != null && (analytics = action2.getAnalytics()) != null && (clickObjectName = analytics.getClickObjectName()) != null && !StringsKt.T(clickObjectName)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
                linkedHashMap.putAll(extraData);
            }
            Map<String, String> extraData3 = analytics.getExtraData();
            if (extraData3 != null) {
                linkedHashMap.putAll(extraData3);
            }
            String screenName5 = analytics.getScreenName();
            obj = StringsKt.T(screenName5) ? null : screenName5;
            ?? r20 = obj == null ? screenName : obj;
            String value3 = analytics.getValue();
            String str9 = value3 == null ? "-" : value3;
            Integer position2 = analytics.getPosition();
            int iIntValue = position2 != null ? position2.intValue() : 9999;
            String context = analytics.getContext();
            aVar.d(this.f78369d.s(r20, clickObjectName, str9, iIntValue, context == null ? "-" : context, linkedHashMap));
        }
        b2Var.f69854a.a(new h1(action2.getType(), link2, p0.e(new Pair("screen_name", screenName)), (ArrayList) function0.invoke(), hVar.f69881f, null, null, null, 224));
    }

    /* JADX WARN: Code duplicated, block: B:121:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:229:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:362:0x0621  */
    public final in.swiggy.android.widget.stacked.widget.compose.kit.q h() {
        in.swiggy.android.widget.stacked.widget.compose.kit.p pVar;
        String backgroundColor;
        ThemeColorMode themeColorMode;
        kotlinx.collections.immutable.e eVarK0;
        String title;
        in.swiggy.android.widget.stacked.widget.compose.kit.f fVar;
        Integer subtitleTopPadding;
        String text;
        ThemeInfo defaultMode;
        in.swiggy.android.widget.stacked.widget.compose.kit.g gVar;
        TextStyleV2 textStyleV2L0;
        TextStyleV2 textStyleV2L1;
        DlsFontV2 dlsFontV2B0;
        DlsFontV2 dlsFontV2B1;
        DlsFontV2 dlsFontV2B2;
        TextStyleV2 textStyleV2L2;
        DlsFontV2 dlsFontV2B3;
        TextStyleV2 textStyleV2L3;
        String title2;
        LabelFont titleTypography;
        LabelFont subtitleTypography;
        LabelFont ctaTextFont;
        CtaMetaInfo meta;
        CtaMetaInfo meta2;
        Integer subtitleTopPadding2;
        String text2;
        CtaMetaInfo meta3;
        ThemeInfo defaultMode2;
        a aVarS = s();
        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar2 = this.p;
        ContainerStyle containerStyleD = fVar2.d();
        Padding containerPadding = containerStyleD != null ? containerStyleD.getContainerPadding() : null;
        ContainerStyle containerStyleD2 = fVar2.d();
        CornerRadius containerCornerRadius = containerStyleD2 != null ? containerStyleD2.getContainerCornerRadius() : null;
        float topLeft = containerCornerRadius != null ? containerCornerRadius.getTopLeft() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float topRight = containerCornerRadius != null ? containerCornerRadius.getTopRight() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float bottomLeft = containerCornerRadius != null ? containerCornerRadius.getBottomLeft() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float bottomRight = containerCornerRadius != null ? containerCornerRadius.getBottomRight() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fC = kotlin.comparisons.b.c(new float[]{topRight, bottomLeft, bottomRight}, topLeft);
        WidgetTheme widgetThemeO = fVar2.o();
        ThemeType themeType = (widgetThemeO == null || (defaultMode2 = widgetThemeO.getDefaultMode()) == null) ? null : defaultMode2.getThemeType();
        GridHeaderData gridHeaderDataH = fVar2.h();
        if (gridHeaderDataH == null || (title2 = gridHeaderDataH.getTitle()) == null) {
            pVar = null;
        } else {
            String str = !StringsKt.T(title2) ? title2 : null;
            if (str == null) {
                pVar = null;
            } else {
                HeaderStyling headerStyling = gridHeaderDataH.getHeaderStyling();
                Padding padding = headerStyling != null ? headerStyling.getPadding() : null;
                if (headerStyling == null || (titleTypography = headerStyling.getTitleTypography()) == null) {
                    titleTypography = LabelFont.DlsHeader5;
                }
                TextStyleV2 textStyleV2S = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.S(titleTypography, TextStyleV2.HEADER2_NEUTRAL_BLACK);
                if (headerStyling == null || (subtitleTypography = headerStyling.getSubtitleTypography()) == null) {
                    subtitleTypography = LabelFont.DlsBody1Regular;
                }
                TextStyleV2 textStyleV2S2 = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.S(subtitleTypography, TextStyleV2.BODY1_NEUTRAL_REGULAR);
                CTA action = gridHeaderDataH.getAction();
                if (action == null || (meta3 = action.getMeta()) == null || (ctaTextFont = meta3.getCtaTextFont()) == null) {
                    ctaTextFont = LabelFont.DlsButtonBT4;
                }
                CTA action2 = gridHeaderDataH.getAction();
                String str2 = (action2 == null || (text2 = action2.getText()) == null || StringsKt.T(text2)) ? null : text2;
                float left = padding != null ? padding.getLeft() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                float top = padding != null ? padding.getTop() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                float right = padding != null ? padding.getRight() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                float bottom = padding != null ? padding.getBottom() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                TextColor textColorC = in.swiggy.android.dlsutils.e.c(headerStyling != null ? headerStyling.getTitleColor() : null, "text_color_highest_emphasis");
                String subtitle = gridHeaderDataH.getSubtitle();
                String str3 = (subtitle == null || StringsKt.T(subtitle)) ? null : subtitle;
                TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(headerStyling != null ? headerStyling.getSubtitleColor() : null, "text_color_med_emphasis");
                float fIntValue = (headerStyling == null || (subtitleTopPadding2 = headerStyling.getSubtitleTopPadding()) == null) ? 4.0f : subtitleTopPadding2.intValue();
                String imageId = gridHeaderDataH.getImageId();
                String str4 = (imageId == null || StringsKt.T(imageId)) ? null : imageId;
                TextStyleV2 textStyleV2S3 = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.S(ctaTextFont, TextStyleV2.BODY2_NEUTRAL_BOLD);
                CTA action3 = gridHeaderDataH.getAction();
                TextColor textColorQ = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.Q((action3 == null || (meta2 = action3.getMeta()) == null) ? null : meta2.getCtaTextColor());
                CTA action4 = gridHeaderDataH.getAction();
                IconColor iconColorD0 = in.swiggy.android.instamart_widgets.di.b.d0(in.swiggy.android.widget.list.unserviceable.restaurant.di.b.Q((action4 == null || (meta = action4.getMeta()) == null) ? null : meta.getCtaTextColor()));
                if (iconColorD0 == null) {
                    iconColorD0 = IconColor.SPECIAL_BUTTON_TEXT;
                }
                pVar = new in.swiggy.android.widget.stacked.widget.compose.kit.p(str, str2, left, top, right, bottom, textStyleV2S, textColorC, str3, textStyleV2S2, textColorC2, fIntValue, str4, textStyleV2S3, textColorQ, iconColorD0);
            }
        }
        boolean z = true;
        String strI = fVar2.i();
        List listL = fVar2.l();
        ArrayList arrayList = new ArrayList(b0.q(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            Tab data = ((TabEntity) it.next()).getData();
            boolean z2 = z;
            if (in.swiggy.android.widget.list.unserviceable.restaurant.di.b.K(fVar2) == StackedTabsLayout.ImageAdjacentSquare) {
                String selectedBgColor = data.getSelectedBgColor();
                String unselectedBgColor = data.getUnselectedBgColor();
                String id = data.getId();
                String title3 = data.getTitle();
                TextColor textColorP = in.swiggy.android.instamart_widgets.di.a.P(data.getSelectedTextColor(), TextColor.COLOR_PRIMARY);
                TextColor textColorP2 = in.swiggy.android.instamart_widgets.di.a.P(data.getUnselectedTextColor(), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                String imageUrl = data.getImageUrl();
                String str5 = !StringsKt.T(imageUrl) ? imageUrl : null;
                TextColor textColor = TextColor.COLOR_BACKGROUND_PRIMARY;
                gVar = new in.swiggy.android.widget.stacked.widget.compose.kit.g(id, title3, null, textColorP, textColorP2, textStyleV2, textStyleV2, null, null, false, null, null, in.swiggy.android.instamart_widgets.di.a.P(selectedBgColor, textColor), in.swiggy.android.instamart_widgets.di.a.P(unselectedBgColor, textColor), str5, data.getParentBackgroundColor(), 3460);
            } else {
                String selectedBgColor2 = data.getSelectedBgColor();
                String unselectedBgColor2 = data.getUnselectedBgColor();
                boolean zBooleanValue = ((Boolean) this.D.getF87262a()).booleanValue();
                DlsFontV2 dlsFontV2 = zBooleanValue ? DlsFontV2.V2CaptionNeutralBold : DlsFontV2.V2Body3NeutralBold;
                DlsFontV2 dlsFontV3 = zBooleanValue ? DlsFontV2.V2CaptionNeutralBold : DlsFontV2.V2Body3NeutralMedium;
                TextStyleV2 textStyleV3 = zBooleanValue ? TextStyleV2.CAPTION_NEUTRAL_BOLD : TextStyleV2.BODY3_NEUTRAL_BOLD;
                TextStyleV2 textStyleV4 = zBooleanValue ? TextStyleV2.CAPTION_NEUTRAL_BOLD : TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                String id2 = data.getId();
                String title4 = data.getTitle();
                String subTitle = data.getSubTitle();
                TextColor textColorP3 = in.swiggy.android.instamart_widgets.di.a.P(data.getSelectedTextColor(), TextColor.COLOR_PRIMARY);
                TextColor textColorP4 = in.swiggy.android.instamart_widgets.di.a.P(data.getUnselectedTextColor(), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                LabelFont titleSelectedFont = data.getTitleSelectedFont();
                TextStyleV2 textStyleV5 = (titleSelectedFont == null || (dlsFontV2B3 = in.swiggy.android.instamart_widgets.di.b.b0(titleSelectedFont, dlsFontV2)) == null || (textStyleV2L3 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B3)) == null) ? textStyleV3 : textStyleV2L3;
                LabelFont titleUnselectedFont = data.getTitleUnselectedFont();
                TextStyleV2 textStyleV6 = (titleUnselectedFont == null || (dlsFontV2B2 = in.swiggy.android.instamart_widgets.di.b.b0(titleUnselectedFont, dlsFontV3)) == null || (textStyleV2L2 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B2)) == null) ? textStyleV4 : textStyleV2L2;
                LabelFont subTitleSelectedFont = data.getSubTitleSelectedFont();
                if (subTitleSelectedFont == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(subTitleSelectedFont, DlsFontV2.V2OverlineNeutralBlack)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1)) == null) {
                    textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_BLACK;
                }
                TextStyleV2 textStyleV7 = textStyleV2L0;
                LabelFont subTitleUnselectedFont = data.getSubTitleUnselectedFont();
                if (subTitleUnselectedFont == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(subTitleUnselectedFont, DlsFontV2.V2OverlineNeutralBlack)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                    textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_BLACK;
                }
                TextStyleV2 textStyleV8 = textStyleV2L1;
                String strT = t(data.getSelectedMediaDetails());
                String strT2 = t(data.getUnselectedMediaDetails());
                TextColor textColor2 = TextColor.COLOR_BACKGROUND_PRIMARY;
                gVar = new in.swiggy.android.widget.stacked.widget.compose.kit.g(id2, title4, subTitle, textColorP3, textColorP4, textStyleV5, textStyleV6, textStyleV7, textStyleV8, zBooleanValue, strT, strT2, in.swiggy.android.instamart_widgets.di.a.P(selectedBgColor2, textColor2), in.swiggy.android.instamart_widgets.di.a.P(unselectedBgColor2, textColor2), null, data.getParentBackgroundColor(), 262144);
            }
            arrayList.add(gVar);
            z = z2;
            aVarS = aVarS;
            fVar2 = fVar2;
        }
        a aVar = aVarS;
        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar3 = fVar2;
        boolean z3 = z;
        kotlinx.collections.immutable.b bVarJ0 = org.slf4j.helpers.g.j0(arrayList);
        StackedTabsLayout stackedTabsLayoutK = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.K(fVar3);
        boolean z4 = !fVar3.l().isEmpty();
        kotlinx.collections.immutable.e eVarK1 = org.slf4j.helpers.g.k0(this.x);
        String strC = fVar3.m().c();
        strC.getClass();
        TextColor textColorP5 = StringsKt.T(strC) ? TextColor.COLOR_BACKGROUND_SECONDARY : in.swiggy.android.instamart_widgets.di.a.P(strC, TextColor.COLOR_BACKGROUND_SECONDARY);
        WidgetTheme widgetThemeO2 = fVar3.o();
        if (widgetThemeO2 == null || (defaultMode = widgetThemeO2.getDefaultMode()) == null || (backgroundColor = defaultMode.getBackgroundColor()) == null || StringsKt.T(backgroundColor)) {
            backgroundColor = null;
        }
        boolean z5 = aVar != null ? !fVar3.p() : z3;
        float left2 = containerPadding != null ? containerPadding.getLeft() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float top2 = containerPadding != null ? containerPadding.getTop() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float right2 = containerPadding != null ? containerPadding.getRight() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float bottom2 = containerPadding != null ? containerPadding.getBottom() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        SeparatorConfig separatorConfigN = fVar3.n();
        in.swiggy.android.widget.stacked.widget.compose.kit.c cVarT = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.T(separatorConfigN != null ? separatorConfigN.getTop() : null);
        SeparatorConfig separatorConfigN2 = fVar3.n();
        in.swiggy.android.widget.stacked.widget.compose.kit.c cVarT2 = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.T(separatorConfigN2 != null ? separatorConfigN2.getBottom() : null);
        String strB = fVar3.b();
        if (strB == null || StringsKt.T(strB)) {
            strB = null;
        }
        List<in.swiggy.android.tejas.feature.home.model.stackedwidget.g> listK = fVar3.k();
        ArrayList arrayList2 = new ArrayList();
        for (in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar2 : listK) {
            GridHeaderData gridHeaderDataD = gVar2.d();
            if (gridHeaderDataD == null || (title = gridHeaderDataD.getTitle()) == null) {
                z4 = z4;
                fVar = null;
            } else {
                String str6 = !StringsKt.T(title) ? title : null;
                if (str6 == null) {
                    z4 = z4;
                    fVar = null;
                } else {
                    HeaderStyling headerStyling2 = gridHeaderDataD.getHeaderStyling();
                    Padding padding2 = headerStyling2 != null ? headerStyling2.getPadding() : null;
                    String subtitle2 = gridHeaderDataD.getSubtitle();
                    if (subtitle2 == null) {
                        subtitle2 = "";
                    }
                    String str7 = subtitle2;
                    String subtitlePrefixIcon = gridHeaderDataD.getSubtitlePrefixIcon();
                    String str8 = (subtitlePrefixIcon == null || StringsKt.T(subtitlePrefixIcon)) ? null : subtitlePrefixIcon;
                    CTA action5 = gridHeaderDataD.getAction();
                    fVar = new in.swiggy.android.widget.stacked.widget.compose.kit.f(str6, str7, str8, (action5 == null || (text = action5.getText()) == null || StringsKt.T(text)) ? null : text, padding2 != null ? padding2.getLeft() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, padding2 != null ? padding2.getTop() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, padding2 != null ? padding2.getRight() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, padding2 != null ? padding2.getBottom() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.dlsutils.e.c(headerStyling2 != null ? headerStyling2.getTitleColor() : null, "text_color_highest_emphasis"), in.swiggy.android.dlsutils.e.c(headerStyling2 != null ? headerStyling2.getSubtitleColor() : null, "text_color_med_emphasis"), in.swiggy.android.widget.list.unserviceable.restaurant.di.b.S(headerStyling2 != null ? headerStyling2.getTitleTypography() : null, TextStyleV2.BODY1_NEUTRAL_BOLD), in.swiggy.android.widget.list.unserviceable.restaurant.di.b.S(headerStyling2 != null ? headerStyling2.getSubtitleTypography() : null, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM), (headerStyling2 == null || (subtitleTopPadding = headerStyling2.getSubtitleTopPadding()) == null) ? 2.0f : subtitleTopPadding.intValue(), headerStyling2 != null ? headerStyling2.getShowSeparator() : false);
                }
            }
            Pair pair = fVar != null ? new Pair(gVar2.g(), fVar) : null;
            if (pair != null) {
                arrayList2.add(pair);
            }
            backgroundColor = backgroundColor;
            z4 = z4;
            bottom2 = bottom2;
        }
        boolean z6 = z4;
        float f2 = bottom2;
        String str9 = backgroundColor;
        kotlinx.collections.immutable.e eVarK2 = org.slf4j.helpers.g.k0(p0.n(arrayList2));
        if (aVar == null || (themeColorMode = ThemeColorMode.InstamartLight) == null) {
            themeColorMode = themeType == ThemeType.THEME_TYPE_DARK ? ThemeColorMode.Dark : ThemeColorMode.Light;
        }
        ThemeColorMode themeColorMode2 = themeColorMode;
        kotlinx.collections.immutable.e eVarK3 = org.slf4j.helpers.g.k0(this.z);
        if (aVar != null) {
            List listK2 = fVar3.k();
            StackedTabsLayout stackedTabsLayoutK2 = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.K(fVar3);
            boolean z7 = this.f78378m != null ? z3 : false;
            listK2.getClass();
            stackedTabsLayoutK2.getClass();
            InstamartStackedItemPlaceholder instamartStackedItemPlaceholder = (z7 || stackedTabsLayoutK2 == StackedTabsLayout.ImageAdjacentSquare) ? InstamartStackedItemPlaceholder.StackedWidgetCollection : InstamartStackedItemPlaceholder.ItemCollection;
            ArrayList<in.swiggy.android.tejas.feature.home.model.stackedwidget.g> arrayList3 = new ArrayList();
            for (Object obj : listK2) {
                in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar3 = (in.swiggy.android.tejas.feature.home.model.stackedwidget.g) obj;
                gVar3.getClass();
                if (!(gVar3.c() instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a)) {
                    GridWidgetItem gridWidgetItemC = gVar3.c();
                    in.swiggy.android.tejas.im.dynamicItemCard.a aVar2 = gridWidgetItemC instanceof in.swiggy.android.tejas.im.dynamicItemCard.a ? (in.swiggy.android.tejas.im.dynamicItemCard.a) gridWidgetItemC : null;
                    if (aVar2 != null) {
                        List items = aVar2.getItems();
                        if (!(items instanceof Collection) || !items.isEmpty()) {
                            Iterator it2 = items.iterator();
                            while (it2.hasNext()) {
                                if (((in.swiggy.android.tejas.im.dynamicItemCard.e) it2.next()) instanceof in.swiggy.android.tejas.im.dynamicItemCard.b) {
                                }
                            }
                        }
                    }
                }
                arrayList3.add(obj);
            }
            int iA = o0.a(b0.q(arrayList3, 10));
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            for (in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar4 : arrayList3) {
                Padding containerPadding2 = gVar4.e().getContainerStyle().getContainerPadding();
                linkedHashMap.put(gVar4.g(), new in.swiggy.android.widget.stacked.widget.compose.kit.a(gVar4.e().getRows(), gVar4.e().getItemSpacing(), gVar4.e().getLineSpacing(), containerPadding2.getLeft(), containerPadding2.getTop(), containerPadding2.getRight(), containerPadding2.getBottom(), instamartStackedItemPlaceholder));
            }
            eVarK0 = org.slf4j.helpers.g.k0(linkedHashMap);
            if (eVarK0 == null) {
                eVarK0 = kotlinx.collections.immutable.implementations.persistentOrderedMap.b.f87658g;
                eVarK0.getClass();
            }
        } else {
            eVarK0 = kotlinx.collections.immutable.implementations.persistentOrderedMap.b.f87658g;
            eVarK0.getClass();
        }
        return new in.swiggy.android.widget.stacked.widget.compose.kit.q(strI, bVarJ0, stackedTabsLayoutK, z6, this.v, eVarK1, textColorP5, str9, z5, left2, top2, right2, f2, fC, topLeft, topRight, bottomRight, bottomLeft, cVarT, cVarT2, strB, eVarK2, themeColorMode2, this.f78373h, this.y, eVarK3, eVarK0, aVar != null ? z3 : false, pVar, pVar == null ? z3 : false, fVar3.p());
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0109  */
    public final ArrayList i(in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar, String str) {
        Float fValueOf;
        List listO;
        GridWidgetItem gridWidgetItemC = gVar.c();
        in.swiggy.android.tejas.im.dynamicItemCard.a aVar = gridWidgetItemC instanceof in.swiggy.android.tejas.im.dynamicItemCard.a ? (in.swiggy.android.tejas.im.dynamicItemCard.a) gridWidgetItemC : null;
        if (aVar == null) {
            GridWidgetItem gridWidgetItemC2 = gVar.c();
            in.swiggy.android.tejas.commons.instamart.grid.models.a aVar2 = gridWidgetItemC2 instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a ? (in.swiggy.android.tejas.commons.instamart.grid.models.a) gridWidgetItemC2 : null;
            return G(o(aVar2 != null ? A(aVar2) : gVar.c(), gVar, str));
        }
        List<in.swiggy.android.tejas.im.dynamicItemCard.e> items = aVar.getItems();
        ArrayList arrayList = new ArrayList();
        for (in.swiggy.android.tejas.im.dynamicItemCard.e eVar : items) {
            if (eVar instanceof in.swiggy.android.tejas.im.dynamicItemCard.b) {
                in.swiggy.android.tejas.im.dynamicItemCard.b bVar = (in.swiggy.android.tejas.im.dynamicItemCard.b) eVar;
                in.swiggy.android.tejas.commons.instamart.grid.models.a aVarA = bVar.a();
                ItemStyle style = bVar.a().getStyle();
                if (style == null) {
                    style = aVar.getItemStyle();
                }
                listO = o(A(in.swiggy.android.tejas.commons.instamart.grid.models.a.a(aVarA, style)), gVar, str);
            } else if (eVar instanceof in.swiggy.android.tejas.im.dynamicItemCard.d) {
                GridMediaSection gridMediaSectionA = ((in.swiggy.android.tejas.im.dynamicItemCard.d) eVar).a();
                List<Object> info = gridMediaSectionA.getInfo();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : info) {
                    if (obj instanceof DynamicCreativeConfig) {
                        arrayList2.add(obj);
                    }
                }
                if (arrayList2.isEmpty()) {
                    gridMediaSectionA = null;
                } else if (arrayList2.size() != gridMediaSectionA.getInfo().size()) {
                    gridMediaSectionA = GridMediaSection.copy$default(gridMediaSectionA, arrayList2, null, 2, null);
                }
                listO = gridMediaSectionA == null ? EmptyList.f87280a : o(gridMediaSectionA, gVar, str);
            } else {
                listO = EmptyList.f87280a;
            }
            f0.u(listO, arrayList);
        }
        if (s() != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList) {
                o oVar = (o) obj2;
                oVar.getClass();
                if (!(oVar instanceof in.swiggy.android.widget.dynamic.widget.compose.factory.f)) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                in.swiggy.android.widget.griddishfirst.view.di.a aVarJ = ((c2) ((o) it.next()).b().getValue()).j();
                e2 e2Var = aVarJ instanceof e2 ? (e2) aVarJ : null;
                if (e2Var != null) {
                    float f2 = e2Var.b;
                    fValueOf = Float.valueOf(f2);
                    if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        fValueOf = null;
                    }
                } else {
                    fValueOf = null;
                }
                if (fValueOf != null) {
                    arrayList4.add(fValueOf);
                }
            }
            Float fF0 = CollectionsKt.f0(arrayList4);
            if (fF0 != null) {
                e2 e2Var2 = new e2(fF0.floatValue());
                ArrayList arrayList5 = new ArrayList();
                for (Object obj3 : arrayList) {
                    o oVar2 = (o) obj3;
                    oVar2.getClass();
                    if (oVar2 instanceof in.swiggy.android.widget.dynamic.widget.compose.factory.f) {
                        arrayList5.add(obj3);
                    }
                }
                Iterator it2 = arrayList5.iterator();
                while (it2.hasNext()) {
                    ((o) it2.next()).f(e2Var2);
                }
            }
        }
        return G(arrayList);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        if (this.p.p()) {
            q0 q0Var = this.u;
            String str = (String) q0Var.getValue();
            LinkedHashMap linkedHashMap = this.x;
            if (linkedHashMap.containsKey(str)) {
                return;
            }
            if (y(str)) {
                w(str);
                return;
            }
            if (linkedHashMap.isEmpty()) {
                return;
            }
            q0Var.k(CollectionsKt.T(linkedHashMap.keySet()));
            in.swiggy.android.widget.stacked.widget.compose.kit.q qVarH = h();
            q0 q0Var2 = this.E;
            q0Var2.getClass();
            q0Var2.l(null, qVarH);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0021  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b0 A[PHI: r7
  0x00b0: PHI (r7v5 java.lang.String) = (r7v3 java.lang.String), (r7v6 java.lang.String) binds: [B:55:0x00ba, B:49:0x00ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x00e2  */
    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        f fVar;
        Object next;
        String strP;
        String str;
        String impressionObjectName;
        Integer position;
        String impressionObjectName2;
        String value;
        String context;
        Integer position2;
        a aVarS = s();
        int iIntValue = 9999;
        AnalyticsData analyticsData = this.b;
        if (aVarS != null) {
            if (analyticsData == null || (impressionObjectName2 = analyticsData.getImpressionObjectName()) == null) {
                impressionObjectName2 = "-";
            } else {
                if (StringsKt.T(impressionObjectName2)) {
                    impressionObjectName2 = null;
                }
                if (impressionObjectName2 == null) {
                    impressionObjectName2 = "-";
                }
            }
            if (analyticsData == null || (value = analyticsData.getValue()) == null) {
                value = "-";
            }
            int iIntValue2 = (analyticsData == null || (position2 = analyticsData.getPosition()) == null) ? 9999 : position2.intValue();
            if (analyticsData == null || (context = analyticsData.getContext()) == null) {
                context = "-";
            }
            fVar = new f(iIntValue2, impressionObjectName2, value, context);
        } else {
            fVar = null;
        }
        q0 q0Var = this.u;
        String screenName = this.f78368c;
        if (fVar != null) {
            if (StringsKt.T(screenName)) {
                screenName = analyticsData != null ? analyticsData.getScreenName() : null;
            }
            String str2 = screenName;
            String str3 = fVar.f78388a;
            String str4 = fVar.b;
            int i2 = fVar.f78389c;
            String str5 = fVar.f78390d;
            Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
            in.swiggy.android.analytics.interfaces.a aVar = this.f78369d;
            aVar.a(aVar.s(str2, str3, str4, i2, str5, extraData));
        } else {
            String str6 = (String) q0Var.getValue();
            Iterator it = this.p.k().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((in.swiggy.android.tejas.feature.home.model.stackedwidget.g) next).g(), str6));
            in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar = (in.swiggy.android.tejas.feature.home.model.stackedwidget.g) next;
            if (analyticsData == null || (strP = analyticsData.getContext()) == null) {
                strP = gVar != null ? p(gVar) : null;
                if (strP == null) {
                    str = "-";
                } else {
                    str = strP;
                }
            } else {
                str = strP;
            }
            if (StringsKt.T(screenName)) {
                screenName = analyticsData != null ? analyticsData.getScreenName() : null;
            }
            String str7 = screenName;
            if (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
                impressionObjectName = "impression-stacked-widgets";
            } else {
                if (StringsKt.T(impressionObjectName)) {
                    impressionObjectName = null;
                }
                if (impressionObjectName == null) {
                    impressionObjectName = "impression-stacked-widgets";
                }
            }
            String str8 = impressionObjectName;
            if (analyticsData != null && (position = analyticsData.getPosition()) != null) {
                iIntValue = position.intValue();
            }
            this.f78369d.a(this.f78369d.s(str7, str8, str, iIntValue, "-", analyticsData != null ? analyticsData.getExtraData() : null));
        }
        z((String) q0Var.getValue());
    }

    public final List o(GridWidgetItem gridWidgetItem, in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar, String str) {
        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar = this.p;
        String strI = fVar.i();
        GridEntity gridEntity = new GridEntity(new CardGrid(gVar.d(), gVar.e(), gridWidgetItem, w.m(strI, "_", gVar.g()), null, null, false, null, null, false, false, null, null, null, 16368, null), strI, null, null, null, false, null, null, null, 508, null);
        in.swiggy.android.tejas.feature.home.model.stackedwidget.e eVar = this.f78367a;
        gridEntity.setContextMetadata(eVar.getContextMetadata());
        Relevance relevanceF = gVar.f();
        if (relevanceF == null) {
            relevanceF = eVar.getRelevance();
        }
        gridEntity.setRelevance(relevanceF);
        AnalyticsData analyticsData = this.b;
        List list = null;
        Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
        if (extraData == null) {
            extraData = p0.c();
        }
        Map<String, String> map = extraData;
        String str2 = this.f78368c;
        if (StringsKt.T(str2)) {
            String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
            if (screenName == null) {
                screenName = "";
            }
            str2 = screenName;
        }
        String str3 = str2;
        h hVar = this.f78371f;
        in.swiggy.android.widget.compose.kit.m mVar = new in.swiggy.android.widget.compose.kit.m(h.a(hVar, 0, 0, str3, false, null, null, null, null, null, null, null, null, 33554427), gridEntity, map, hVar.t, null, new w0(fVar.i(), gVar.g(), str), gridWidgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.favourite.b, r.ERROR_CODE_BAD_REQUEST);
        Set set = this.f78370e;
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (((in.swiggy.android.widget.compose.kit.p) obj).a().contains(kotlin.jvm.internal.q.a(gridWidgetItem.getClass()))) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            List listB = ((in.swiggy.android.widget.compose.kit.p) it.next()).b(gridWidgetItem, gVar.e(), mVar);
            if (listB != null) {
                list = listB;
                break;
            }
        }
        if (list == null) {
            list = EmptyList.f87280a;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((o) it2.next()).init();
        }
        return list;
    }

    public final String p(in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar) {
        Pair pair = new Pair("property_type", w.m(this.p.i(), "-->", gVar.g()));
        GridWidgetItem gridWidgetItemC = gVar.c();
        in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar = gridWidgetItemC instanceof in.swiggy.android.tejas.feature.home.grid.model.favourite.b ? (in.swiggy.android.tejas.feature.home.grid.model.favourite.b) gridWidgetItemC : null;
        return m.r().c(p0.g(pair, new Pair("collection_id", bVar != null ? bVar.getCollectionId() : null)));
    }

    public final a s() {
        return (a) this.o.getF87262a();
    }

    public final String v(String str) {
        Object next;
        String link;
        Object next2;
        String link2;
        Tab data;
        CTA cta;
        str.getClass();
        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar = this.p;
        Iterator it = fVar.l().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((TabEntity) next).getData().getId(), str));
        TabEntity tabEntity = (TabEntity) next;
        if (tabEntity == null || (data = tabEntity.getData()) == null || (cta = data.getCta()) == null || (link = cta.getLink()) == null || StringsKt.T(link)) {
            link = null;
        }
        if (link != null) {
            return link;
        }
        Iterator it2 = fVar.k().iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!Intrinsics.e(((in.swiggy.android.tejas.feature.home.model.stackedwidget.g) next2).g(), str));
        in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar = (in.swiggy.android.tejas.feature.home.model.stackedwidget.g) next2;
        if (gVar == null) {
            return null;
        }
        in.swiggy.android.tejas.feature.home.model.stackedwidget.a aVarB = gVar.b();
        Object objA = aVarB != null ? aVarB.a() : null;
        CTA cta2 = objA instanceof CTA ? (CTA) objA : null;
        if (cta2 == null || (link2 = cta2.getLink()) == null || StringsKt.T(link2)) {
            return null;
        }
        return link2;
    }

    public final void w(String str) {
        Object next;
        if (!this.x.containsKey(str) && y(str)) {
            LinkedHashSet linkedHashSet = this.A;
            if (linkedHashSet.add(str)) {
                Iterator it = this.p.k().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.e(((in.swiggy.android.tejas.feature.home.model.stackedwidget.g) next).g(), str));
                in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar = (in.swiggy.android.tejas.feature.home.model.stackedwidget.g) next;
                if (gVar == null) {
                    linkedHashSet.remove(str);
                    return;
                }
                String strV = v(str);
                if (strV == null) {
                    linkedHashSet.remove(str);
                    return;
                }
                this.z.put(str, StackedTabLoadState.LOADING);
                in.swiggy.android.widget.stacked.widget.compose.kit.q qVarH = h();
                q0 q0Var = this.E;
                q0Var.getClass();
                q0Var.l(null, qVarH);
                n.w(this.C, null, null, new StackedWidgetComposeViewModel$loadTabIfRequired$1(this, gVar, str, strV, null), 3);
            }
        }
    }

    public final boolean y(String str) {
        Object next;
        str.getClass();
        Iterator it = this.p.k().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((in.swiggy.android.tejas.feature.home.model.stackedwidget.g) next).g(), str));
        in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar = (in.swiggy.android.tejas.feature.home.model.stackedwidget.g) next;
        if (gVar == null || gVar.c().getItemsCount() > 0) {
            return false;
        }
        String strV = v(str);
        return !(strV == null || StringsKt.T(strV));
    }

    public final void z(String str) {
        Object next;
        CTA ctaF;
        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar = this.p;
        Iterator it = fVar.k().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((in.swiggy.android.tejas.feature.home.model.stackedwidget.g) next).g(), str));
        in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar = (in.swiggy.android.tejas.feature.home.model.stackedwidget.g) next;
        if (gVar == null) {
            return;
        }
        CTA ctaF2 = F(gVar);
        String text = ctaF2 != null ? ctaF2.getText() : null;
        if (text == null || StringsKt.T(text) || s() != null) {
            return;
        }
        if (this.f78371f.f69886k == BusinessLine.Dineout && fVar.m().e() == TabType.TAB_TYPE_CUSTOM_SIZE_IMAGE_WITH_TEXT_BELOW && (ctaF = F(gVar)) != null) {
            CtaMetaInfo meta = ctaF.getMeta();
            if ((meta != null ? meta.getCtaPresentation() : null) == CtaPresentation.INLINE_TEXT) {
                return;
            }
        }
        if (this.r.add(str)) {
            String screenName = this.f78368c;
            boolean zT = StringsKt.T(screenName);
            AnalyticsData analyticsData = this.b;
            if (zT) {
                screenName = analyticsData != null ? analyticsData.getScreenName() : null;
            }
            this.f78369d.a(this.f78369d.s(screenName, "impression-stacked-widgets-see-more", "-", 9999, p(gVar), analyticsData != null ? analyticsData.getExtraData() : null));
        }
    }
}
