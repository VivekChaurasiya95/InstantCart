package in.swiggy.android.clusterwidget;

import android.content.SharedPreferences;
import android.net.Uri;
import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.android.gms.ads.y;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.clusterwidget.datamodel.ClusterWidgetState;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.mxn.grid.viewmodels.w;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remoterive.RiveEventAction;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.CardListStyle;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.instamart.grid.models.ItemCollectionRefreshConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.feature.home.model.dynamicinfov2.StaggeredRefreshInfo;
import in.swiggy.android.tejas.feature.instamart.pathways.model.PathwayBackgroundScrollMasthead;
import in.swiggy.android.tejas.feature.instamart.pathways.model.PathwayItemColor;
import in.swiggy.android.tejas.feature.instamart.pathways.model.PathwayMasthead;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.CardListType;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.CardListViewType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends in.swiggy.android.listingkit.widgets.d implements in.swiggy.android.viewtypeinfo.a, s, in.swiggy.android.mxn.grid.helpers.g, in.swiggy.android.listingkit.interfaces.g, in.swiggy.android.imCart.listeners.b, in.swiggy.android.commonsui.analytics.a, in.swiggy.android.mxn.grid.viewmodels.remotelottie.h, in.swiggy.android.mxn.grid.helpers.k, in.swiggy.android.imCart.listeners.o, in.swiggy.android.imCart.listeners.n {
    public boolean A;
    public final h A0;
    public final g A1;
    public boolean B;
    public final CardListType C;
    public final ObservableField C0;
    public final int C1;
    public boolean D;
    public final boolean E;
    public final boolean F;
    public final boolean G;
    public final ObservableBoolean H;
    public final ObservableBoolean I;
    public final ObservableBoolean J;
    public final ObservableBoolean K;
    public final ObservableBoolean L;
    public final ObservableBoolean M;
    public final ObservableField N;
    public final ObservableBoolean O;
    public StaggeredRefreshInfo P;
    public final ObservableField Q;
    public final ObservableBoolean R;
    public in.swiggy.android.mxn.instamart.pathways.g S;
    public ClusterWidgetState T;
    public final int T1;
    public boolean U;
    public final ObservableField U1;
    public final ObservableInt V;
    public final int V1;
    public final ObservableInt W;
    public final Lazy W1;
    public final ObservableInt X;
    public final int X1;
    public final ObservableField Y;
    public final int Y1;
    public final int Z;
    public final int Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f31193a;
    public final int a2;
    public final in.swiggy.android.commonsui.utils.dls.j b;
    public final Lazy b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b f31194c;
    public final ObservableField c0;
    public final h c1;
    public final boolean c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f31195d;
    public boolean d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f31196e;
    public String e1;
    public String e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f31197f;
    public ArrayList f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f31198g;
    public final boolean g1;
    public final ArrayList g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f31199h;
    public final ArrayList h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.listingkit.handlers.c f31200i;
    public final String i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final BusinessLine f31201j;
    public final Lazy j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f31202k;
    public String k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f31203l;
    public String l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final SharedPreferences f31204m;
    public final Lazy m2;
    public final IFeatureFlags n;
    public final in.swiggy.android.widget.rxcards.viewmodels.rig.h n2;
    public final boolean o;
    public final Lazy o2;
    public d0 p;
    public final h p0;
    public final String p1;
    public final LinkedHashSet p2;
    public in.swiggy.android.cappingsdk.b q;
    public boolean q2;
    public dagger.a r;
    public final Lazy r2;
    public dagger.a s;
    public final g s2;
    public dagger.a t;
    public dagger.a u;
    public final Lazy v;
    public final ObservableField w;
    public final in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.d x;
    public final String x1;
    public final Lazy y;
    public final ObservableBoolean y1;
    public final Lazy z;

    /* JADX WARN: Multi-variable type inference failed */
    public k(in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar, in.swiggy.android.commons.utils.contextservice.c cVar, dagger.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, int i2, String str, in.swiggy.android.listingkit.handlers.c cVar2, BusinessLine businessLine, in.swiggy.android.analytics.newrelic.b bVar2, in.swiggy.android.mvvm.services.k kVar, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, boolean z) {
        CornerRadius cornerRadius;
        CornerRadius cornerRadius2;
        CornerRadius cornerRadius3;
        CornerRadius cornerRadius4;
        Padding padding;
        Padding padding2;
        Padding padding3;
        Padding padding4;
        String requestId;
        iVar.getClass();
        jVar.getClass();
        cVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        str.getClass();
        kVar.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        this.f31193a = iVar;
        this.b = jVar;
        this.f31194c = bVar;
        this.f31195d = cVar;
        this.f31196e = aVar;
        this.f31197f = aVar2;
        this.f31198g = i2;
        this.f31199h = str;
        this.f31200i = cVar2;
        this.f31201j = businessLine;
        this.f31202k = bVar2;
        this.f31203l = kVar;
        this.f31204m = sharedPreferences;
        this.n = iFeatureFlags;
        this.o = z;
        this.v = LazyKt.lazy(new g(this, 0 == true ? 1 : 0));
        this.w = new ObservableField();
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.d dVarA = bVar.a();
        this.x = dVarA;
        this.y = LazyKt.lazy(new g(this, 11));
        this.z = LazyKt.lazy(new g(this, 12));
        this.C = dVarA.i();
        boolean zP = dVarA.p();
        this.E = zP;
        int i3 = 1;
        boolean z2 = (zP || !a0.j(CardListType.STORIES, CardListType.MASTHEAD).contains(dVarA.i()) || bVar.a().w() || z) ? false : true;
        this.F = z2 && !bVar.a().g().isEmpty();
        this.G = dVarA.j() == CardListViewType.CARD_LIST_VIEW_TYPE_THEMED_CLUSTER;
        this.H = new ObservableBoolean(false);
        this.I = new ObservableBoolean(zP);
        this.J = new ObservableBoolean(false);
        this.K = new ObservableBoolean(false);
        this.L = new ObservableBoolean(false);
        this.M = new ObservableBoolean(false);
        this.N = new ObservableField();
        this.O = new ObservableBoolean(true);
        this.Q = new ObservableField();
        this.R = new ObservableBoolean(false);
        ClusterWidgetState clusterWidgetState = z2 ? ClusterWidgetState.LOADING : zP ? ClusterWidgetState.LOADING_SHOW_SHIMMER : ClusterWidgetState.LOADED;
        this.T = clusterWidgetState;
        this.U = clusterWidgetState == ClusterWidgetState.LOADED;
        this.V = new ObservableInt(d1());
        this.W = new ObservableInt(d1());
        this.X = new ObservableInt(625);
        this.Y = new ObservableField();
        int iD1 = ((a0.j(CardListType.STORIES, CardListType.MASTHEAD).contains(dVarA.i()) && z) || z2) ? d1() : 0;
        this.Z = iD1;
        this.c0 = new ObservableField(Integer.valueOf(z2 ? d1() : 0));
        int i4 = 3;
        this.p0 = new h(this, i4);
        int i5 = 4;
        this.A0 = new h(this, i5);
        this.C0 = new ObservableField(Float.valueOf(1.0f));
        this.c1 = new h(this, 5);
        RequestContextMetadata contextMetadata = bVar.getContextMetadata();
        this.e1 = (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) ? "" : requestId;
        this.g1 = dVarA.o();
        this.p1 = dVarA.b();
        this.x1 = dVarA.t();
        this.y1 = new ObservableBoolean(false);
        this.A1 = new g(this, i3);
        CardListStyle cardListStyleH = dVarA.h();
        Float fValueOf = null;
        this.C1 = l1(dVarA.u().getTop(), (cardListStyleH == null || (padding4 = cardListStyleH.getPadding()) == null) ? null : Float.valueOf(padding4.getTop()));
        CardListStyle cardListStyleH2 = dVarA.h();
        this.T1 = l1(dVarA.u().getStart(), (cardListStyleH2 == null || (padding3 = cardListStyleH2.getPadding()) == null) ? null : Float.valueOf(padding3.getLeft()));
        CardListStyle cardListStyleH3 = dVarA.h();
        this.U1 = new ObservableField(Integer.valueOf(l1(dVarA.u().getBottom(), (cardListStyleH3 == null || (padding2 = cardListStyleH3.getPadding()) == null) ? null : Float.valueOf(padding2.getBottom()))));
        CardListStyle cardListStyleH4 = dVarA.h();
        if (cardListStyleH4 != null && (padding = cardListStyleH4.getPadding()) != null) {
            fValueOf = Float.valueOf(padding.getRight());
        }
        this.V1 = l1(dVarA.u().getEnd(), fValueOf);
        this.W1 = LazyKt.lazy(new g(this, 2));
        CardListStyle cardListStyleH5 = dVarA.h();
        float bottomRight = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.X1 = com.google.android.play.core.appupdate.b.Q((cardListStyleH5 == null || (cornerRadius4 = cardListStyleH5.getCornerRadius()) == null) ? 0.0f : cornerRadius4.getTopLeft(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        CardListStyle cardListStyleH6 = dVarA.h();
        this.Y1 = com.google.android.play.core.appupdate.b.Q((cardListStyleH6 == null || (cornerRadius3 = cardListStyleH6.getCornerRadius()) == null) ? 0.0f : cornerRadius3.getTopRight(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        CardListStyle cardListStyleH7 = dVarA.h();
        this.Z1 = com.google.android.play.core.appupdate.b.Q((cardListStyleH7 == null || (cornerRadius2 = cardListStyleH7.getCornerRadius()) == null) ? 0.0f : cornerRadius2.getBottomLeft(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        CardListStyle cardListStyleH8 = dVarA.h();
        if (cardListStyleH8 != null && (cornerRadius = cardListStyleH8.getCornerRadius()) != null) {
            bottomRight = cornerRadius.getBottomRight();
        }
        this.a2 = com.google.android.play.core.appupdate.b.Q(bottomRight, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        this.b2 = LazyKt.lazy(new g(this, i4));
        this.c2 = z2;
        this.d2 = this.T != ClusterWidgetState.LOADING;
        this.e2 = "themeOne";
        this.f2 = new ArrayList();
        this.g2 = new ArrayList();
        this.h2 = new ArrayList();
        int i6 = i.f31191a[dVarA.i().ordinal()];
        this.i2 = (i6 == 1 || i6 == 2) ? in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE_MASTHEAD : in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE_CLUSTERED;
        this.j2 = LazyKt.lazy(new g(this, i5));
        this.k2 = "-";
        this.l2 = "-";
        this.m2 = LazyKt.lazy(new g(this, 7));
        this.n2 = V0(dVarA.e());
        this.o2 = LazyKt.lazy(new g(this, 8));
        this.p2 = new LinkedHashSet();
        this.q2 = true;
        this.r2 = LazyKt.lazy(new g(this, 9));
        this.s2 = new g(this, 10);
    }

    public static /* synthetic */ void I0(k kVar, in.swiggy.android.listingkit.widgets.c cVar, in.swiggy.android.viewmodelfactoryutils.l lVar, HashMap map, HashMap map2, String str, int i2) {
        if ((i2 & 16) != 0) {
            str = "";
        }
        kVar.F0(cVar, lVar, map, map2, str, "", null);
    }

    public static ThemeType k1(in.swiggy.android.mvvm.base.a aVar, ListingCardEntity listingCardEntity) {
        WidgetTheme widgetTheme;
        ThemeInfo defaultMode;
        ThemeInfo defaultMode2;
        ThemeType themeTypeR1;
        ThemeType themeType = null;
        in.swiggy.android.listingkit.interfaces.j jVar = aVar instanceof in.swiggy.android.listingkit.interfaces.j ? (in.swiggy.android.listingkit.interfaces.j) aVar : null;
        if (jVar != null && (themeTypeR1 = jVar.r1()) != null) {
            return themeTypeR1;
        }
        if (listingCardEntity instanceof GridEntity) {
            WidgetTheme widgetTheme2 = ((GridEntity) listingCardEntity).getData().getLayout().getWidgetTheme();
            if (widgetTheme2 != null && (defaultMode2 = widgetTheme2.getDefaultMode()) != null) {
                themeType = defaultMode2.getThemeType();
            }
        } else if ((listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) && (widgetTheme = ((in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) listingCardEntity).a().f().getWidgetTheme()) != null && (defaultMode = widgetTheme.getDefaultMode()) != null) {
            themeType = defaultMode.getThemeType();
        }
        return themeType == null ? ThemeType.THEME_TYPE_LIGHT : themeType;
    }

    public final void F0(in.swiggy.android.listingkit.widgets.c cVar, in.swiggy.android.viewmodelfactoryutils.l lVar, HashMap map, HashMap map2, String str, String str2, HashMap map3) {
        ArrayList arrayList;
        in.swiggy.android.mvvm.recyclerview.adapter.a aVar;
        in.swiggy.android.mvvm.recyclerview.adapter.a aVar2;
        in.swiggy.android.mvvm.recyclerview.adapter.a aVar3;
        cVar.getClass();
        lVar.getClass();
        map2.getClass();
        str.getClass();
        str2.getClass();
        this.C0.f(Float.valueOf(1.0f));
        this.J.f(false);
        this.K.f(false);
        BusinessLine businessLine = BusinessLine.Instamart;
        BusinessLine businessLine2 = this.f31201j;
        if (businessLine2 == businessLine) {
            if (!StringsKt.T(str)) {
                this.k2 = str;
            }
            if (!StringsKt.T(str2)) {
                this.l2 = str2;
            }
        }
        if (map3 != null) {
            Y0().putAll(map3);
        }
        boolean z = this.G;
        Lazy lazy = this.r2;
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.d dVar = this.x;
        if (!z) {
            int i2 = 0;
            for (ListingCardEntity listingCardEntity : dVar.g()) {
                in.swiggy.android.mvvm.base.a aVarB = in.swiggy.android.viewmodelfactoryutils.e.b(lVar, i2, listingCardEntity, EmptyList.f87280a, map, businessLine2, null, Y0(), 32);
                if (aVarB == null) {
                    BusinessLine businessLine3 = businessLine2;
                    aVarB = in.swiggy.android.listingkit.widgets.c.b(cVar, i2, listingCardEntity, Y0(), null, map, businessLine3, 8);
                    businessLine2 = businessLine3;
                }
                if (aVarB instanceof in.swiggy.android.mxn.instamart.pathways.g) {
                    in.swiggy.android.mxn.instamart.pathways.g gVar = (in.swiggy.android.mxn.instamart.pathways.g) aVarB;
                    this.S = gVar;
                    ObservableField observableField = gVar.f59920m;
                    if (observableField != null) {
                        observableField.z((j) lazy.getF87262a());
                    }
                }
                if (aVarB != null && (aVar3 = (in.swiggy.android.mvvm.recyclerview.adapter.a) map2.get(aVarB.getClass())) != null) {
                    this.f2.add(new in.swiggy.android.clusterwidget.datamodel.f(aVarB, aVar3.b, k1(aVarB, listingCardEntity)));
                    i2++;
                }
            }
            return;
        }
        Iterator it = dVar.g().iterator();
        int i3 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList = this.g2;
            if (!zHasNext) {
                break;
            }
            ListingCardEntity listingCardEntity2 = (ListingCardEntity) it.next();
            in.swiggy.android.mvvm.base.a aVarB2 = in.swiggy.android.viewmodelfactoryutils.e.b(lVar, i3, listingCardEntity2, EmptyList.f87280a, map, businessLine2, null, Y0(), 32);
            if (aVarB2 == null) {
                BusinessLine businessLine4 = businessLine2;
                aVarB2 = in.swiggy.android.listingkit.widgets.c.b(cVar, i3, listingCardEntity2, Y0(), null, map, businessLine4, 8);
                businessLine2 = businessLine4;
            }
            if (aVarB2 instanceof in.swiggy.android.mxn.instamart.pathways.g) {
                in.swiggy.android.mxn.instamart.pathways.g gVar2 = (in.swiggy.android.mxn.instamart.pathways.g) aVarB2;
                this.S = gVar2;
                ObservableField observableField2 = gVar2.f59920m;
                if (observableField2 != null) {
                    observableField2.z((j) lazy.getF87262a());
                }
            }
            if (aVarB2 != null && (aVar2 = (in.swiggy.android.mvvm.recyclerview.adapter.a) map2.get(aVarB2.getClass())) != null) {
                arrayList.add(new in.swiggy.android.clusterwidget.datamodel.f(aVarB2, aVar2.b, k1(aVarB2, listingCardEntity2)));
                i3++;
            }
        }
        List<ListingCardEntity> listS = dVar.s();
        if (listS != null) {
            int i4 = 0;
            for (ListingCardEntity listingCardEntity3 : listS) {
                in.swiggy.android.mvvm.base.a aVarB3 = in.swiggy.android.viewmodelfactoryutils.e.b(lVar, i4, listingCardEntity3, EmptyList.f87280a, map, businessLine2, null, Y0(), 32);
                if (aVarB3 == null) {
                    BusinessLine businessLine5 = businessLine2;
                    aVarB3 = in.swiggy.android.listingkit.widgets.c.b(cVar, i4, listingCardEntity3, Y0(), null, map, businessLine5, 8);
                    businessLine2 = businessLine5;
                }
                if (aVarB3 != null && (aVar = (in.swiggy.android.mvvm.recyclerview.adapter.a) map2.get(aVarB3.getClass())) != null) {
                    this.h2.add(new in.swiggy.android.clusterwidget.datamodel.f(aVarB3, aVar.b, k1(aVarB3, listingCardEntity3)));
                    i4++;
                }
            }
        }
        this.f2 = arrayList;
    }

    @Override // in.swiggy.android.mxn.grid.helpers.k
    public final void I1(View view) {
        Iterator it = this.f2.iterator();
        while (it.hasNext()) {
            in.swiggy.android.mvvm.base.a aVar = ((in.swiggy.android.clusterwidget.datamodel.f) it.next()).f31152a;
            u uVar = aVar instanceof u ? (u) aVar : null;
            if (uVar != null) {
                uVar.I1(view);
            }
        }
    }

    public final void K0(LinkedHashMap linkedHashMap) {
        if (this.f31201j == BusinessLine.Instamart) {
            linkedHashMap.put("bl", "IM");
        }
    }

    public final LinkedHashMap M0(AnalyticsData analyticsData) {
        LinkedHashMap linkedHashMapS = p0.s((Map) this.o2.getF87262a());
        Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
        if (extraData == null) {
            extraData = p0.c();
        }
        linkedHashMapS.putAll(extraData);
        K0(linkedHashMapS);
        return linkedHashMapS;
    }

    public final boolean P0(String str) {
        str.getClass();
        Iterator it = R0().iterator();
        while (it.hasNext()) {
            in.swiggy.android.mvvm.base.a aVar = ((in.swiggy.android.clusterwidget.datamodel.f) it.next()).f31152a;
            if (aVar instanceof u) {
                if (Intrinsics.e(((u) aVar).P3, str)) {
                    return true;
                }
            } else if (aVar instanceof in.swiggy.android.widget.multisizemxn.d) {
                if (Intrinsics.e(((in.swiggy.android.widget.multisizemxn.d) aVar).p0, str)) {
                    return true;
                }
            } else if (aVar instanceof in.swiggy.android.dodineoutwidgets.viewmodels.f) {
                if (Intrinsics.e(((in.swiggy.android.dodineoutwidgets.viewmodels.f) aVar).o, str)) {
                    return true;
                }
            } else if ((aVar instanceof in.swiggy.android.dodineoutwidgets.viewmodels.a) && Intrinsics.e(((in.swiggy.android.dodineoutwidgets.viewmodels.a) aVar).f46684k, str)) {
                return true;
            }
        }
        return false;
    }

    public final in.swiggy.android.web.intentChooser.b Q0(in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar) {
        in.swiggy.android.clusterwidget.datamodel.d dVar = hVar instanceof in.swiggy.android.clusterwidget.datamodel.d ? (in.swiggy.android.clusterwidget.datamodel.d) hVar : null;
        if (dVar == null || (dVar.b == null && dVar.f31149c == null && dVar.f31150d.isEmpty())) {
            return null;
        }
        return new in.swiggy.android.web.intentChooser.b(15, this, dVar);
    }

    public final ArrayList R0() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f2);
        arrayList.addAll(this.g2);
        arrayList.addAll(this.h2);
        return arrayList;
    }

    public final Integer T0() {
        int i2;
        if (this.f31201j != BusinessLine.Dineout) {
            return null;
        }
        d0 d0Var = this.p;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        in.swiggy.android.dls.theme.ThemeType themeType = d0Var.i() ? in.swiggy.android.dls.theme.ThemeType.DINEOUT_DARK : in.swiggy.android.dls.theme.ThemeType.DINEOUT_LIGHT;
        themeType.getClass();
        int i3 = in.swiggy.android.dlsutils.c.f45336a[themeType.ordinal()];
        if (i3 != 1) {
            i2 = i3 != 2 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
        } else {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
        }
        return Integer.valueOf(i2);
    }

    @Override // in.swiggy.android.imCart.listeners.o
    public final void U(Set set) {
        set.getClass();
        for (in.swiggy.android.clusterwidget.datamodel.f fVar : R0()) {
            if (fVar.f31152a instanceof u) {
                dagger.a aVar = this.r;
                if (aVar == null) {
                    Intrinsics.l("stealDealStateUpdateHandler");
                    throw null;
                }
                in.swiggy.android.imCart.listeners.p pVar = (in.swiggy.android.imCart.listeners.p) aVar.get();
                ArrayList arrayList = ((u) fVar.f31152a).I;
                pVar.getClass();
                in.swiggy.android.imCart.listeners.p.a(arrayList, set);
            }
        }
    }

    public final Integer U0() {
        int i2;
        if (this.f31201j != BusinessLine.Dineout) {
            return null;
        }
        d0 d0Var = this.p;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        in.swiggy.android.dls.theme.ThemeType themeType = d0Var.i() ? in.swiggy.android.dls.theme.ThemeType.DINEOUT_DARK : in.swiggy.android.dls.theme.ThemeType.DINEOUT_LIGHT;
        themeType.getClass();
        int i3 = in.swiggy.android.dlsutils.c.f45336a[themeType.ordinal()];
        if (i3 != 1) {
            i2 = i3 != 2 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
        } else {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
        }
        return Integer.valueOf(i2);
    }

    public final in.swiggy.android.widget.rxcards.viewmodels.rig.h V0(in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVar) {
        if (bVar instanceof in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.c) {
            return new in.swiggy.android.clusterwidget.datamodel.a(new in.swiggy.android.dls.imageloading.e(((in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.c) bVar).b(), in.swiggy.android.commonsui.utils.dls.j.b(this.b, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(this.f31193a, com.bumptech.glide.d.Q(), false, null, false, 30)));
        }
        if (bVar instanceof in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a) {
            return new in.swiggy.android.clusterwidget.datamodel.e(((in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a) bVar).b());
        }
        if (bVar instanceof in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) {
            in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) bVar;
            return new in.swiggy.android.clusterwidget.datamodel.b(c0105b.e(), c0105b.c(), c0105b.b(), c0105b.d());
        }
        if (bVar instanceof in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.d) {
            return new in.swiggy.android.clusterwidget.datamodel.c(((in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.d) bVar).b());
        }
        if (!(bVar instanceof in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.e)) {
            return null;
        }
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.e eVar = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.e) bVar;
        return new in.swiggy.android.clusterwidget.datamodel.d(eVar.e(), eVar.c(), eVar.b(), eVar.d());
    }

    @Override // in.swiggy.android.mxn.grid.helpers.k
    public final void W(View view) {
        Iterator it = this.f2.iterator();
        while (it.hasNext()) {
            in.swiggy.android.mvvm.base.a aVar = ((in.swiggy.android.clusterwidget.datamodel.f) it.next()).f31152a;
            u uVar = aVar instanceof u ? (u) aVar : null;
            if (uVar != null) {
                uVar.W(view);
            }
        }
    }

    public final u X0() {
        Iterator it = this.f2.iterator();
        u uVar = null;
        while (it.hasNext()) {
            in.swiggy.android.mvvm.base.a aVar = ((in.swiggy.android.clusterwidget.datamodel.f) it.next()).f31152a;
            u uVar2 = aVar instanceof u ? (u) aVar : null;
            if (uVar2 != null) {
                ArrayList arrayList = uVar2.I;
                if (!arrayList.isEmpty()) {
                    if (!arrayList.isEmpty()) {
                        Iterator it2 = arrayList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((in.swiggy.android.mvvm.base.a) it2.next()) instanceof w) {
                                }
                            } else if (!(CollectionsKt.firstOrNull(arrayList) instanceof in.swiggy.android.mxn.feature.home.b)) {
                            }
                            uVar = uVar2;
                        }
                    } else if (!(CollectionsKt.firstOrNull(arrayList) instanceof in.swiggy.android.mxn.feature.home.b) || (CollectionsKt.firstOrNull(arrayList) instanceof in.swiggy.android.mxn.feature.home.a)) {
                        uVar = uVar2;
                    }
                }
            }
        }
        return uVar;
    }

    public final HashMap Y0() {
        return (HashMap) this.j2.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0110 A[PHI: r4
  0x0110: PHI (r4v24 java.lang.Integer) = (r4v14 java.lang.Integer), (r4v16 java.lang.Integer) binds: [B:74:0x010e, B:79:0x011e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:90:0x0137 A[PHI: r4
  0x0137: PHI (r4v19 java.lang.String) = (r4v18 java.lang.String), (r4v22 java.lang.String) binds: [B:83:0x0126, B:87:0x0130] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
        String impressionObjectName;
        int iIntValue;
        String str;
        in.swiggy.android.analytics.gtm.c cVarS;
        Map<String, String> extraData;
        if (this.d2) {
            in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar = this.n2;
            if (hVar instanceof in.swiggy.android.clusterwidget.datamodel.d) {
                in.swiggy.android.clusterwidget.datamodel.d dVar = (in.swiggy.android.clusterwidget.datamodel.d) hVar;
                AnalyticsData analyticsData = dVar.f31149c;
                boolean z = this.B;
                in.swiggy.android.analytics.interfaces.a aVar = this.f31197f;
                if (!z) {
                    this.B = true;
                    LinkedHashMap linkedHashMap = new LinkedHashMap(M0(analyticsData));
                    if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
                        linkedHashMap.putAll(extraData);
                    }
                    if (this.A) {
                        linkedHashMap.put("motionSensorEnabled", "true");
                    }
                    in.swiggy.android.analytics.interfaces.a aVar2 = this.f31197f;
                    if (analyticsData != null) {
                        String screenName = analyticsData.getScreenName();
                        String impressionObjectName2 = analyticsData.getImpressionObjectName();
                        String str2 = impressionObjectName2 == null ? "-" : impressionObjectName2;
                        String value = analyticsData.getValue();
                        String str3 = value == null ? "-" : value;
                        Integer position = analyticsData.getPosition();
                        cVarS = aVar2.s(screenName, str2, str3, position != null ? position.intValue() : 9999, analyticsData.getContext(), linkedHashMap);
                    } else {
                        cVarS = aVar2.s(this.f31199h, "-", this.x1, this.f31198g, "-", linkedHashMap);
                    }
                    aVar.a(cVarS);
                }
                for (RiveEventAction riveEventAction : dVar.f31150d) {
                    AnalyticsData analytics = riveEventAction.getAnalytics();
                    if (analytics != null && (impressionObjectName = analytics.getImpressionObjectName()) != null && !StringsKt.T(impressionObjectName) && this.p2.add(riveEventAction.getKey())) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(M0(analyticsData));
                        Map<String, String> extraData2 = analytics.getExtraData();
                        if (extraData2 == null) {
                            extraData2 = analyticsData != null ? analyticsData.getExtraData() : null;
                            if (extraData2 == null) {
                                extraData2 = p0.c();
                            }
                        }
                        linkedHashMap2.putAll(extraData2);
                        K0(linkedHashMap2);
                        if (this.A) {
                            linkedHashMap2.put("motionSensorEnabled", "true");
                        }
                        String screenName2 = analytics.getScreenName();
                        if (screenName2 == null) {
                            screenName2 = analyticsData != null ? analyticsData.getScreenName() : null;
                            if (screenName2 == null) {
                                screenName2 = this.f31199h;
                            }
                        }
                        String str4 = screenName2;
                        String value2 = analytics.getValue();
                        if (value2 == null) {
                            value2 = analyticsData != null ? analyticsData.getValue() : null;
                            if (value2 == null) {
                                value2 = this.x1;
                            }
                        }
                        String str5 = value2;
                        Integer position2 = analytics.getPosition();
                        if (position2 == null) {
                            position2 = analyticsData != null ? analyticsData.getPosition() : null;
                            if (position2 != null) {
                                iIntValue = position2.intValue();
                            } else {
                                iIntValue = 9999;
                            }
                        } else {
                            iIntValue = position2.intValue();
                        }
                        String context = analytics.getContext();
                        if (context != null) {
                            str = context;
                        } else {
                            context = analyticsData != null ? analyticsData.getContext() : null;
                            if (context == null) {
                                str = "-";
                            } else {
                                str = context;
                            }
                        }
                        aVar.a(this.f31197f.s(str4, impressionObjectName, str5, iIntValue, str, linkedHashMap2));
                    }
                }
            }
            Iterator it = this.f2.iterator();
            while (it.hasNext()) {
                in.swiggy.android.mvvm.base.a aVar3 = ((in.swiggy.android.clusterwidget.datamodel.f) it.next()).f31152a;
                in.swiggy.android.listingkit.interfaces.g gVar = aVar3 instanceof in.swiggy.android.listingkit.interfaces.g ? (in.swiggy.android.listingkit.interfaces.g) aVar3 : null;
                if (gVar != null) {
                    gVar.a();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0082  */
    public final String a1() {
        Object failure;
        boolean zBooleanValue;
        ItemCollectionRefreshConfig itemCollectionRefreshConfigJ;
        CardGrid cardGrid;
        if (this.f2.isEmpty()) {
            return null;
        }
        Iterator it = this.f2.iterator();
        while (it.hasNext()) {
            in.swiggy.android.mvvm.base.a aVar = ((in.swiggy.android.clusterwidget.datamodel.f) it.next()).f31152a;
            u uVar = aVar instanceof u ? (u) aVar : null;
            GridWidgetItem widgetItem = (uVar == null || (cardGrid = uVar.G) == null) ? null : cardGrid.getWidgetItem();
            in.swiggy.android.tejas.commons.instamart.grid.models.a aVar2 = widgetItem instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a ? (in.swiggy.android.tejas.commons.instamart.grid.models.a) widgetItem : null;
            String strA = (aVar2 == null || (itemCollectionRefreshConfigJ = aVar2.j()) == null) ? null : itemCollectionRefreshConfigJ.getEndpoint();
            if (strA == null) {
                strA = null;
            } else {
                if (StringsKt.T(strA)) {
                    zBooleanValue = false;
                } else {
                    try {
                        kotlin.k kVar = Result.b;
                        failure = Boolean.valueOf(Intrinsics.e(Uri.parse(strA).getQueryParameter("refresh_type"), "sample_store"));
                    } catch (Throwable th) {
                        kotlin.k kVar2 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    Object obj = Boolean.FALSE;
                    if (failure instanceof Result.Failure) {
                        failure = obj;
                    }
                    zBooleanValue = ((Boolean) failure).booleanValue();
                }
                if (!zBooleanValue) {
                    strA = null;
                }
            }
            if (strA != null) {
                return strA;
            }
        }
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
        if (this.d2) {
            Iterator it = this.f2.iterator();
            while (it.hasNext()) {
                in.swiggy.android.mvvm.base.a aVar = ((in.swiggy.android.clusterwidget.datamodel.f) it.next()).f31152a;
                in.swiggy.android.listingkit.interfaces.g gVar = aVar instanceof in.swiggy.android.listingkit.interfaces.g ? (in.swiggy.android.listingkit.interfaces.g) aVar : null;
                if (gVar != null) {
                    gVar.c();
                }
            }
        }
    }

    public final int d1() {
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.d dVar = this.x;
        CardListType cardListTypeI = dVar.i();
        CardListType cardListType = CardListType.MASTHEAD;
        Lazy lazy = this.v;
        if (cardListTypeI == cardListType) {
            return ((in.swiggy.android.clusterwidget.masthead.b) lazy.getF87262a()).a();
        }
        if (dVar.i() == CardListType.STORIES && this.T == ClusterWidgetState.LOADING) {
            return ((in.swiggy.android.clusterwidget.masthead.b) lazy.getF87262a()).a();
        }
        return 0;
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        if (this.d2) {
            Iterator it = this.f2.iterator();
            while (it.hasNext()) {
                in.swiggy.android.mvvm.base.a aVar = ((in.swiggy.android.clusterwidget.datamodel.f) it.next()).f31152a;
                in.swiggy.android.listingkit.interfaces.g gVar = aVar instanceof in.swiggy.android.listingkit.interfaces.g ? (in.swiggy.android.listingkit.interfaces.g) aVar : null;
                if (gVar != null) {
                    gVar.e(i2);
                }
            }
        }
    }

    @Override // in.swiggy.android.imCart.listeners.n
    public final void f(boolean z) {
        for (in.swiggy.android.clusterwidget.datamodel.f fVar : R0()) {
            if (fVar.f31152a instanceof u) {
                dagger.a aVar = this.s;
                if (aVar == null) {
                    Intrinsics.l("maxSaverStateUpdateHandler");
                    throw null;
                }
                in.swiggy.android.imCart.listeners.l lVar = (in.swiggy.android.imCart.listeners.l) aVar.get();
                ArrayList arrayList = ((u) fVar.f31152a).I;
                lVar.getClass();
                in.swiggy.android.imCart.listeners.l.a(arrayList, z);
            }
        }
    }

    public final void f1() {
        int iD1;
        ClusterWidgetState clusterWidgetState = this.T;
        ClusterWidgetState clusterWidgetState2 = ClusterWidgetState.LOADING;
        Lazy lazy = this.z;
        BusinessLine businessLine = this.f31201j;
        Lazy lazy2 = this.b2;
        ObservableField observableField = this.w;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f31195d;
        ObservableBoolean observableBoolean = this.I;
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.d dVar = this.x;
        if (clusterWidgetState == clusterWidgetState2 || clusterWidgetState == ClusterWidgetState.LOADING_SHOW_SHIMMER) {
            observableField.f(new in.swiggy.android.clusterwidget.datamodel.i(null, false, ((Number) lazy2.getF87262a()).intValue(), -2, null, null, d1(), this.T, dVar.r(), this.c2, false, dVar.d(), null, false, businessLine, U0(), T0(), null, false, ((Boolean) lazy.getF87262a()).booleanValue(), null, null));
            if (this.T == ClusterWidgetState.LOADING_SHOW_SHIMMER) {
                observableBoolean.f(this.E);
                this.X.f(com.google.android.play.core.appupdate.b.Q(625.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a));
                return;
            }
            return;
        }
        int i2 = 0;
        observableBoolean.f(false);
        if (this.f2.isEmpty()) {
            iD1 = d1();
        } else {
            float fC = dVar.c();
            int iD = (((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d() - dVar.u().getStart()) - dVar.u().getEnd();
            iD1 = (fC <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? new in.swiggy.android.clusterwidget.datamodel.k(iD, -2) : new in.swiggy.android.clusterwidget.datamodel.k(iD, (int) (iD * fC))).b;
        }
        ObservableInt observableInt = this.V;
        observableInt.f(iD1);
        this.W.f(iD1);
        boolean z = this.d2;
        int i3 = 1;
        in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar = this.n2;
        if (!z && !(hVar instanceof in.swiggy.android.clusterwidget.datamodel.d)) {
            this.d2 = true;
            n();
            p1();
        }
        in.swiggy.android.clusterwidget.datamodel.j jVar = this.G ? new in.swiggy.android.clusterwidget.datamodel.j(this.h2, dVar.k()) : null;
        observableField.f(new in.swiggy.android.clusterwidget.datamodel.i(this.n2, this.g1, ((Number) lazy2.getF87262a()).intValue(), observableInt.b, new in.swiggy.android.clusterwidget.datamodel.j(this.f2, dVar.k()), hashCode() + "-" + this.x1 + "-" + this.e2, d1(), this.T, dVar.r(), this.c2, this.G, dVar.d(), jVar, this.S != null, businessLine, U0(), T0(), Q0(hVar), ((Boolean) this.y.getF87262a()).booleanValue(), ((Boolean) lazy.getF87262a()).booleanValue(), new h(this, i2), new h(this, i3)));
    }

    @Override // in.swiggy.android.imCart.listeners.o
    public final void h0(Map map) {
        for (in.swiggy.android.clusterwidget.datamodel.f fVar : R0()) {
            if (fVar.f31152a instanceof u) {
                dagger.a aVar = this.r;
                if (aVar == null) {
                    Intrinsics.l("stealDealStateUpdateHandler");
                    throw null;
                }
                in.swiggy.android.imCart.listeners.p pVar = (in.swiggy.android.imCart.listeners.p) aVar.get();
                ArrayList arrayList = ((u) fVar.f31152a).I;
                pVar.getClass();
                in.swiggy.android.imCart.listeners.p.b(arrayList, map);
            }
        }
    }

    public final boolean h1() {
        return a0.j(CardListType.STORIES, CardListType.MASTHEAD).contains(this.x.i());
    }

    public final void i1() {
        this.D = true;
        Iterator it = R0().iterator();
        while (it.hasNext()) {
            in.swiggy.android.mvvm.base.a aVar = ((in.swiggy.android.clusterwidget.datamodel.f) it.next()).f31152a;
            if (aVar instanceof u) {
                for (in.swiggy.android.mvvm.base.a aVar2 : ((u) aVar).I) {
                    in.swiggy.android.mxn.grid.viewmodels.remotelottie.e eVar = aVar2 instanceof in.swiggy.android.mxn.grid.viewmodels.remotelottie.e ? (in.swiggy.android.mxn.grid.viewmodels.remotelottie.e) aVar2 : null;
                    if (eVar != null) {
                        eVar.M0();
                    }
                }
            } else if (aVar instanceof in.swiggy.android.widget.multisizemxn.d) {
                for (in.swiggy.android.widget.multisizemxn.view.b bVar : ((in.swiggy.android.widget.multisizemxn.d) aVar).F0().f76002a) {
                    in.swiggy.android.widget.multisizemxn.item.r rVar = bVar instanceof in.swiggy.android.widget.multisizemxn.item.r ? (in.swiggy.android.widget.multisizemxn.item.r) bVar : null;
                    if (rVar != null) {
                        ((in.swiggy.android.widget.multisizemxn.item.d) rVar.F.getF87262a()).a();
                    }
                }
            }
        }
        in.swiggy.android.mxn.grid.viewmodels.itemcollection.b bVar2 = (in.swiggy.android.mxn.grid.viewmodels.itemcollection.b) this.Q.b;
        if (bVar2 != null) {
            bVar2.M0();
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        if (this.o) {
            this.A1.invoke();
        }
        in.swiggy.android.clusterwidget.datamodel.i iVar = (in.swiggy.android.clusterwidget.datamodel.i) this.w.b;
        if ((iVar != null ? iVar.f31164h : null) == ClusterWidgetState.LOADED) {
            return;
        }
        f1();
    }

    @Override // in.swiggy.android.viewtypeinfo.a
    public final in.swiggy.android.commonsui.rv.i k0() {
        return new in.swiggy.android.mxn.bindingadapters.interfaces.a(this.x.i() + "-" + this.x1 + "-" + hashCode());
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0013  */
    public final int l1(int i2, Float f2) {
        float fFloatValue;
        if (f2 == null) {
            fFloatValue = i2;
        } else {
            if (f2.floatValue() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f2 = null;
            }
            if (f2 != null) {
                fFloatValue = f2.floatValue();
            } else {
                fFloatValue = i2;
            }
        }
        return com.google.android.play.core.appupdate.b.Q(fFloatValue, ((in.swiggy.android.commons.utils.contextservice.b) this.f31195d).f31949a);
    }

    public final void m1(AnalyticsData analyticsData, LinkedHashMap linkedHashMap) {
        in.swiggy.android.analytics.gtm.c cVarS;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        K0(linkedHashMap2);
        in.swiggy.android.analytics.interfaces.a aVar = this.f31197f;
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
            cVarS = aVar.s(screenName, clickObjectName, value, position != null ? position.intValue() : 9999, analyticsData.getContext(), linkedHashMap2);
        } else {
            cVarS = aVar.s(this.f31199h, "-", this.x1, this.f31198g, "-", linkedHashMap2);
        }
        this.f31197f.d(cVarS);
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        if (this.d2) {
            LinkedHashMap linkedHashMapI = p0.i(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, this.x1), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, this.i2), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, this.e1));
            if (this.f31201j == BusinessLine.Instamart) {
                linkedHashMapI.put("storeId", this.k2);
                linkedHashMapI.put("layoutId", this.l2);
                linkedHashMapI.put("bl", "IM");
            }
            if (this.A) {
                linkedHashMapI.put("motion_sensor_enabled", "true");
            }
            String str = this.x1;
            int i2 = this.f31198g;
            in.swiggy.android.analytics.interfaces.a aVar = this.f31197f;
            aVar.a(aVar.v(i2, this.f31199h, "impression-compound-widget", str, linkedHashMapI));
            q1();
        }
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        in.swiggy.android.clusterwidget.datamodel.j jVar;
        List list;
        iVar.getClass();
        in.swiggy.android.clusterwidget.datamodel.i iVar2 = (in.swiggy.android.clusterwidget.datamodel.i) this.w.b;
        if (iVar2 == null || (jVar = iVar2.f31161e) == null || (list = jVar.f31170a) == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            in.swiggy.android.mvvm.base.a aVar = ((in.swiggy.android.clusterwidget.datamodel.f) it.next()).f31152a;
            if (aVar instanceof in.swiggy.android.imCart.listeners.b) {
                ((in.swiggy.android.imCart.listeners.b) aVar).n1(iVar);
            }
        }
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        super.onRelease();
        Iterator it = this.f2.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.clusterwidget.datamodel.f) it.next()).f31152a.onRelease();
        }
    }

    public final void p1() {
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.d dVar = this.x;
        if (dVar.l() != null) {
            in.swiggy.android.cappingsdk.b bVar = this.q;
            if (bVar == null) {
                Intrinsics.l("frequencyCappingHelper");
                throw null;
            }
            CappingMode cappingMode = CappingMode.VIEW;
            String strL = dVar.l();
            if (strL == null) {
                strL = "";
            }
            String strM = dVar.m();
            bVar.c(cappingMode, new in.swiggy.android.cappingsdk.a(strL, strM != null ? strM : "", dVar.n(), false));
        }
    }

    public final void q1() {
        if (this.U) {
            Iterator it = this.f2.iterator();
            while (it.hasNext()) {
                in.swiggy.android.mvvm.base.a aVar = ((in.swiggy.android.clusterwidget.datamodel.f) it.next()).f31152a;
                if (aVar instanceof u) {
                    ((u) aVar).n();
                } else if (aVar instanceof in.swiggy.android.widget.multisizemxn.d) {
                    ((in.swiggy.android.widget.multisizemxn.d) aVar).n();
                } else if (aVar instanceof in.swiggy.android.dodineoutwidgets.viewmodels.f) {
                    ((in.swiggy.android.dodineoutwidgets.viewmodels.f) aVar).n();
                } else if (aVar instanceof in.swiggy.android.dodineoutwidgets.viewmodels.a) {
                    ((in.swiggy.android.dodineoutwidgets.viewmodels.a) aVar).n();
                }
            }
        }
    }

    @Override // in.swiggy.android.mxn.grid.viewmodels.remotelottie.h
    public final void r0() {
        in.swiggy.android.clusterwidget.datamodel.j jVar;
        List list;
        in.swiggy.android.clusterwidget.datamodel.i iVar = (in.swiggy.android.clusterwidget.datamodel.i) this.w.b;
        if (iVar != null && (jVar = iVar.f31161e) != null && (list = jVar.f31170a) != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                in.swiggy.android.mvvm.base.a aVar = ((in.swiggy.android.clusterwidget.datamodel.f) it.next()).f31152a;
                in.swiggy.android.mxn.grid.viewmodels.remotelottie.h hVar = aVar instanceof in.swiggy.android.mxn.grid.viewmodels.remotelottie.h ? (in.swiggy.android.mxn.grid.viewmodels.remotelottie.h) aVar : null;
                if (hVar != null) {
                    hVar.r0();
                }
            }
        }
        in.swiggy.android.mxn.grid.viewmodels.itemcollection.b bVar = (in.swiggy.android.mxn.grid.viewmodels.itemcollection.b) this.Q.b;
        if (bVar != null) {
            bVar.r0();
        }
    }

    public final void s1() {
        StaggeredRefreshInfo staggeredRefreshInfo = this.P;
        if (staggeredRefreshInfo == null || staggeredRefreshInfo.getPath() == null) {
            return;
        }
        this.J.f(false);
        this.R.f(true);
        in.swiggy.android.listingkit.handlers.c cVar = this.f31200i;
        if (cVar != null) {
            String path = staggeredRefreshInfo.getPath();
            path.getClass();
            cVar.X0(path, new h(this, 2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0029  */
    public final void u1(boolean z) {
        String strB;
        PathwayMasthead pathwayMastheadC;
        ThemeType themeTypeD;
        in.swiggy.android.mxn.instamart.pathways.g gVar = this.S;
        if (gVar != null) {
            in.swiggy.android.mxn.instamart.pathways.d dVarS3 = gVar.S3();
            in.swiggy.android.tejas.feature.instamart.pathways.model.a aVar = dVarS3.f59898d;
            PathwayItemColor pathwayItemColorT3 = dVarS3.T3();
            PathwayBackgroundScrollMasthead pathwayBackgroundScrollMastheadD = aVar.a().getBackgroundScrollMasthead();
            if (pathwayBackgroundScrollMastheadD == null || (strB = pathwayBackgroundScrollMastheadD.getTextColor()) == null) {
                strB = pathwayItemColorT3.getSelectedTitleColor();
            } else {
                if (StringsKt.T(strB)) {
                    strB = null;
                }
                if (strB == null) {
                    strB = pathwayItemColorT3.getSelectedTitleColor();
                }
            }
            if (z || (pathwayMastheadC = gVar.S3().f59898d.a().getBackgroundMasthead()) == null || (themeTypeD = pathwayMastheadC.getThemeType()) == null) {
                themeTypeD = ThemeType.THEME_TYPE_LIGHT;
            }
            in.swiggy.android.listingkit.handlers.c cVar = this.f31200i;
            if (cVar != null) {
                cVar.s2(new in.swiggy.android.commonsui.model.b(!z ? gVar.S3().T3().getSelectedTitleColor() : strB), y.G(aVar.a()), themeTypeD);
            }
            if (cVar != null) {
                cVar.I0(z);
            }
            String strB2 = !z ? gVar.S3().T3().getSelectedTitleColor() : strB;
            if (!z) {
                strB = gVar.S3().T3().getSelectedTitleColor();
            }
            in.swiggy.android.commonsui.model.f fVar = new in.swiggy.android.commonsui.model.f(strB2, strB);
            if (cVar != null) {
                cVar.t2(fVar);
            }
        }
    }
}
