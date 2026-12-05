package in.swiggy.android.mxn.grid.viewmodels;

import android.content.SharedPreferences;
import com.swiggy.android.dw.schema.model.v2.SystemTheme;
import com.swiggy.android.dw.schema.model.v2.a1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.properties.c6;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.home.model.eatapp.DynamicBannerEntity;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.tejas.commons.listing.grid.model.SlaDetails;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorder;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends in.swiggy.swiggy.mxn_kit.common.a implements in.swiggy.android.widget.commons.grid.a {
    public final in.swiggy.android.listingkit.interfaces.k A;
    public final in.swiggy.android.listingkit.handlers.c B;
    public final ThemeInfo C;
    public final in.swiggy.android.mxn.grid.helpers.h D;
    public final Lazy E;
    public in.swiggy.android.apputils.d0 F;
    public in.swiggy.android.dynamicwidget.common.theme.d G;
    public dagger.b H;
    public dagger.b I;
    public dagger.b J;
    public dagger.b K;
    public in.swiggy.android.commonsui.utils.dls.j L;
    public in.swiggy.android.mndutils.interfaces.p M;
    public in.swiggy.android.commonsui.utils.dls.i N;
    public final ArrayList O;
    public boolean[] P;
    public int Q;
    public boolean R;
    public dagger.b S;
    public boolean T;
    public final in.swiggy.swiggy.mxn_kit.common.d U;
    public final Lazy V;
    public final in.swiggy.android.mxn.grid.nativemxn.i W;
    public final int X;
    public final boolean Y;
    public final Lazy Z;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final GridMediaSection f59679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f59680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f59681g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f59682h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final GridLayout f59683i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final kotlin.jvm.functions.c f59684j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f59685k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.mvvm.e f59686l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f59687m;
    public final in.swiggy.android.mvvm.services.k n;
    public final in.swiggy.android.analytics.interfaces.a o;
    public final in.swiggy.android.analytics.newrelic.b p;
    public final SharedPreferences q;
    public final String r;
    public final in.swiggy.android.repositories.interfaces.b s;
    public final boolean t;
    public final String u;
    public final BusinessLine v;
    public final kotlin.jvm.functions.d w;
    public final Map x;
    public final Function0 y;
    public final IFeatureFlags z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(GridMediaSection gridMediaSection, String str, int i2, int i3, GridLayout gridLayout, kotlin.jvm.functions.c cVar, String str2, in.swiggy.android.mvvm.e eVar, in.swiggy.android.commons.utils.contextservice.c cVar2, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.analytics.newrelic.b bVar, SharedPreferences sharedPreferences, String str3, in.swiggy.android.repositories.interfaces.b bVar2, boolean z, String str4, int i4, BusinessLine businessLine, kotlin.jvm.functions.d dVar, Map map, Function0 function0, IFeatureFlags iFeatureFlags, in.swiggy.android.listingkit.interfaces.k kVar2, int i5, in.swiggy.android.listingkit.handlers.c cVar3, ThemeInfo themeInfo, in.swiggy.android.mxn.grid.helpers.h hVar, float f2) {
        super(gridLayout, i2, i3, cVar2);
        gridMediaSection.getClass();
        str.getClass();
        gridLayout.getClass();
        str2.getClass();
        eVar.getClass();
        cVar2.getClass();
        kVar.getClass();
        aVar.getClass();
        businessLine.getClass();
        this.f59679e = gridMediaSection;
        this.f59680f = str;
        this.f59681g = i2;
        this.f59682h = i3;
        this.f59683i = gridLayout;
        this.f59684j = cVar;
        this.f59685k = str2;
        this.f59686l = eVar;
        this.f59687m = cVar2;
        this.n = kVar;
        this.o = aVar;
        this.p = bVar;
        this.q = sharedPreferences;
        this.r = str3;
        this.s = bVar2;
        this.t = z;
        this.u = str4;
        this.v = businessLine;
        this.w = dVar;
        this.x = map;
        this.y = function0;
        this.z = iFeatureFlags;
        this.A = kVar2;
        this.B = cVar3;
        this.C = themeInfo;
        this.D = hVar;
        this.E = LazyKt.lazy(new p(this, 2));
        this.O = new ArrayList();
        this.Q = -1;
        this.R = true;
        this.U = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, gridMediaSection.getStyle().getWidth(), gridMediaSection.getStyle().getHeight(), i5, f2);
        this.V = LazyKt.lazy(new p(this, 3));
        this.W = new in.swiggy.android.mxn.grid.nativemxn.i(3);
        this.X = com.google.android.play.core.appupdate.b.Q(gridLayout.getLineSpacing(), ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a);
        AutoscrollConfig autoscrollConfig = gridLayout.getAutoscrollConfig();
        this.Y = Intrinsics.e(autoscrollConfig != null ? Boolean.valueOf(autoscrollConfig.isEnabled()) : null, Boolean.TRUE) && gridMediaSection.getInfo().size() > 1;
        this.Z = LazyKt.lazy(new p(this, 4));
    }

    public final void b() {
        boolean[] zArr = this.P;
        if (zArr == null) {
            Intrinsics.l("horizontalVisibilityBoolArray");
            throw null;
        }
        int length = zArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i2 = -1;
                break;
            } else if (zArr[i2]) {
                break;
            } else {
                i2++;
            }
        }
        this.Q = i2;
        this.T = i2 != -1;
    }

    public final void c(boolean z) {
        w wVar;
        in.swiggy.android.mxn.feature.home.video.f fVar;
        in.swiggy.android.mxn.feature.home.video.f fVar2;
        ArrayList arrayList = this.O;
        if (!z) {
            b();
            Object objW = CollectionsKt.W(this.Q, arrayList);
            wVar = objW instanceof w ? (w) objW : null;
            if (wVar == null || (fVar2 = wVar.A) == null) {
                return;
            }
            fVar2.h();
            return;
        }
        Object objW2 = CollectionsKt.W(this.Q, arrayList);
        wVar = objW2 instanceof w ? (w) objW2 : null;
        if (wVar == null || (fVar = wVar.A) == null) {
            return;
        }
        if (this.T && this.R) {
            fVar.i();
        } else {
            fVar.h();
        }
    }

    public final void e() {
        c6 c6Var;
        q qVar = this;
        in.swiggy.android.mvvm.e eVar = qVar.f59686l;
        in.swiggy.swiggy.mxn_kit.common.d dVar = qVar.U;
        eVar.g(dVar);
        ArrayList arrayList = new ArrayList();
        GridMediaSection gridMediaSection = qVar.f59679e;
        int i2 = 0;
        for (Object obj : gridMediaSection.getInfo()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            boolean z = obj instanceof GridImageItem;
            GridLayout gridLayout = qVar.f59683i;
            if (z) {
                GridImageItem gridImageItem = (GridImageItem) obj;
                if (gridImageItem.isValidGoogleAd()) {
                    String adUnitId = gridImageItem.getAdUnitId();
                    a aVar = new a(qVar.f59686l, gridImageItem, adUnitId == null ? "" : adUnitId, qVar.f59680f, 0, i2, qVar.g(), qVar.h(), qVar.f59681g, qVar.f59682h, qVar.f59687m, qVar.n, qVar.o, qVar.w, qVar.f59685k, qVar.r, qVar.u, qVar.v, qVar.x, gridLayout.getItemOrdering(), qVar.y, qVar.z, qVar.C);
                    dagger.b bVar = qVar.S;
                    if (bVar == null) {
                        Intrinsics.l("adsPlaceholderMembersInjector");
                        throw null;
                    }
                    bVar.injectMembers(aVar);
                    arrayList.add(aVar);
                } else {
                    SlaDetails slaDetails = gridImageItem.getSlaDetails();
                    String str = qVar.f59680f;
                    if (slaDetails == null) {
                        k kVar = new k(gridImageItem, str, 0, i2, qVar.g(), qVar.h(), qVar.f59681g, qVar.f59682h, qVar.f59687m, qVar.n, ((Number) dVar.f85380h.getF87262a()).intValue(), qVar.o, qVar.w, qVar.f59685k, coil3.svg.internal.a.A(new in.swiggy.android.listingkit.utils.d(gridImageItem.getEntityType(), gridImageItem.getFrequencyCappingEnabled(), gridImageItem.getId(), qVar.f59685k, qVar.f59680f)), qVar.v, null, false, false, qVar.r, qVar.u, qVar.x, gridLayout.getItemOrdering(), gridMediaSection.getStyle().getCornerRadius(), gridMediaSection.getStyle().getBorder(), in.swiggy.android.listingkit.e.F(gridMediaSection.getStyle().getWidgetBorder()), qVar.y, qVar.z, qVar.C, qVar.D, gridMediaSection.getStyle().getGridGyroConfig() != null ? gridMediaSection.getStyle().getGridGyroConfig() : gridLayout.getGridGyroConfig(), null, null, -2147024896, 1);
                        eVar.d(kVar);
                        arrayList.add(kVar);
                    } else {
                        m mVar = new m(gridImageItem, str, 0, i2, qVar.g(), qVar.h(), qVar.f59681g, qVar.f59682h, qVar.f59687m, qVar.n, qVar.X, qVar.o, qVar.w, qVar.f59685k, coil3.svg.internal.a.A(new in.swiggy.android.listingkit.utils.d(gridImageItem.getEntityType(), gridImageItem.getFrequencyCappingEnabled(), gridImageItem.getId(), qVar.f59685k, qVar.f59680f)), qVar.Y, qVar.r, qVar.u, qVar.v, gridLayout.getItemOrdering(), qVar.y, qVar.z, qVar.A, qVar.C);
                        eVar.d(mVar);
                        arrayList.add(mVar);
                    }
                }
            } else if (obj instanceof RemoteLottieEntity) {
                RemoteLottieEntity remoteLottieEntity = (RemoteLottieEntity) obj;
                if (in.swiggy.android.rive.o.d(remoteLottieEntity.getData().getLottieUrl())) {
                    in.swiggy.android.tejas.feature.home.grid.model.remoterive.a aVarB = in.swiggy.android.rive.o.b(remoteLottieEntity);
                    in.swiggy.android.rive.e eVar2 = new in.swiggy.android.rive.e(aVarB, qVar.g(), qVar.h(), qVar.w, qVar.f59680f, coil3.svg.internal.a.A(new in.swiggy.android.listingkit.utils.d(aVarB.a().getEntityType(), aVarB.a().isFrequencyCappingEnabled(), aVarB.a().getId(), qVar.f59685k, qVar.f59680f)), i2, qVar.f59685k, qVar.o, qVar.n, qVar.r, qVar.s, qVar.f59687m, qVar.v, qVar.f59682h, qVar.f59681g, qVar.x, gridLayout.getItemOrdering(), qVar.y, aVarB.getAnalyticsData());
                    dagger.b bVar2 = qVar.I;
                    if (bVar2 == null) {
                        Intrinsics.l("gridItemRemoteRiveViewModelMembersInjector");
                        throw null;
                    }
                    bVar2.injectMembers(eVar2);
                    arrayList.add(eVar2);
                } else {
                    in.swiggy.android.mxn.grid.viewmodels.remotelottie.e eVar3 = new in.swiggy.android.mxn.grid.viewmodels.remotelottie.e(remoteLottieEntity, qVar.g(), qVar.h(), qVar.w, qVar.f59680f, coil3.svg.internal.a.A(new in.swiggy.android.listingkit.utils.d(remoteLottieEntity.getData().getEntityType(), remoteLottieEntity.getData().isFrequencyCappingEnabled(), remoteLottieEntity.getData().getId(), qVar.f59685k, qVar.f59680f)), i2, qVar.f59685k, qVar.o, qVar.n, qVar.p, qVar.q, qVar.r, qVar.f59687m, qVar.u, qVar.v, qVar.f59682h, qVar.f59681g, qVar.x, gridLayout.getItemOrdering(), qVar.y, remoteLottieEntity.getAnalyticsData(), gridMediaSection.getStyle().getCornerRadius());
                    dagger.b bVar3 = qVar.H;
                    if (bVar3 == null) {
                        Intrinsics.l("gridItemRemoteLottieViewModelMembersInjector");
                        throw null;
                    }
                    bVar3.injectMembers(eVar3);
                    eVar3.init();
                    arrayList.add(eVar3);
                }
            } else if (obj instanceof VideoCard) {
                VideoCard videoCard = (VideoCard) obj;
                AnalyticsData analytics = videoCard.getAnalytics();
                AnalyticsData analyticsData = analytics == null ? new AnalyticsData("", "", "", "", "", -1, "", null, 128, null) : analytics;
                int iG = qVar.g();
                int iH = qVar.h();
                CornerRadius cornerRadius = gridMediaSection.getStyle().getCornerRadius();
                WidgetBorder border = gridMediaSection.getStyle().getBorder();
                in.swiggy.dls.componentkit.scenes.datamodel.k kVarF = in.swiggy.android.listingkit.e.F(gridMediaSection.getStyle().getWidgetBorder());
                GridMediaSectionViewModel$initData$1$gridWidgetVideoViewModel$1 gridMediaSectionViewModel$initData$1$gridWidgetVideoViewModel$1 = new GridMediaSectionViewModel$initData$1$gridWidgetVideoViewModel$1(3, qVar, q.class, "playOrStopVideoBasedOnViewPort", "playOrStopVideoBasedOnViewPort(ILjava/lang/Boolean;Ljava/lang/Boolean;)V", 0);
                qVar = this;
                w wVar = new w(videoCard, iG, iH, qVar.q, qVar.f59684j, i2, qVar.n, qVar.f59687m, qVar.W, analyticsData, qVar.o, qVar.f59685k, qVar.f59680f, qVar.v, qVar.s, qVar.p, qVar.u, cornerRadius, border, kVarF, gridMediaSectionViewModel$initData$1$gridWidgetVideoViewModel$1, new GridMediaSectionViewModel$initData$1$gridWidgetVideoViewModel$2(1, qVar, q.class, "handleVideoPlayback", "handleVideoPlayback(Z)V", 0), qVar.B, qVar.D, gridMediaSection.getStyle().getGridGyroConfig() != null ? gridMediaSection.getStyle().getGridGyroConfig() : gridLayout.getGridGyroConfig(), (in.swiggy.android.mxn.feature.home.video.b) qVar.E.getF87262a());
                dagger.b bVar4 = qVar.J;
                if (bVar4 == null) {
                    Intrinsics.l("gridWidgetVideoViewModelMembersInjector");
                    throw null;
                }
                bVar4.injectMembers(wVar);
                arrayList.add(wVar);
            } else if (obj instanceof DynamicCreativeConfig) {
                in.swiggy.android.apputils.d0 d0Var = qVar.F;
                if (d0Var == null) {
                    Intrinsics.l("themeManager");
                    throw null;
                }
                ThemeInfo defaultMode = qVar.C;
                if (defaultMode == null) {
                    WidgetTheme widgetTheme = gridLayout.getWidgetTheme();
                    defaultMode = widgetTheme != null ? widgetTheme.getDefaultMode() : null;
                }
                ThemeType themeTypeG = d0Var.g(defaultMode, qVar.v);
                in.swiggy.android.dynamicwidget.common.theme.d dVar2 = qVar.G;
                if (dVar2 == null) {
                    Intrinsics.l("dynamicWidgetThemeResolver");
                    throw null;
                }
                in.swiggy.android.dynamicwidget.common.theme.b bVarB = dVar2.b(themeTypeG);
                com.google.android.exoplayer2.util.r rVar = bVarB.f47581a;
                SystemTheme systemTheme = bVarB.b;
                DynamicCreativeConfig dynamicCreativeConfig = (DynamicCreativeConfig) obj;
                int iG2 = qVar.g();
                int iH2 = qVar.h();
                DynamicWidgetConfig dynamicWidgetConfig = dynamicCreativeConfig.getDynamicWidgetConfig();
                dynamicWidgetConfig.getClass();
                m1 m1Var = dynamicWidgetConfig.getTemplatingConfig().get("bannerEntityType");
                a1 a1Var = m1Var instanceof a1 ? (a1) m1Var : null;
                String strM = (a1Var == null || (c6Var = a1Var.f25993d) == null) ? null : in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(c6Var);
                FrequencyCapping frequencyCapping = dynamicCreativeConfig.getFrequencyCapping();
                boolean cappingEnabled = frequencyCapping != null ? frequencyCapping.getCappingEnabled() : false;
                DynamicWidgetConfig dynamicWidgetConfig2 = dynamicCreativeConfig.getDynamicWidgetConfig();
                dynamicWidgetConfig2.getClass();
                m1 m1Var2 = dynamicWidgetConfig2.getTemplatingConfig().get("bannerId");
                a1 a1Var2 = m1Var2 instanceof a1 ? (a1) m1Var2 : null;
                String strM2 = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(a1Var2 != null ? a1Var2.f25993d : null);
                in.swiggy.android.mxn.feature.dynamicwidget.e eVar4 = new in.swiggy.android.mxn.feature.dynamicwidget.e(dynamicCreativeConfig, iG2, iH2, qVar.f59680f, qVar.f59685k, qVar.o, qVar.w, coil3.svg.internal.a.A(new in.swiggy.android.listingkit.utils.d(strM, cappingEnabled, strM2 == null ? "" : strM2, qVar.f59685k, qVar.f59680f)), 0, i2, qVar.t, qVar.r, qVar.u, qVar.v, qVar.f59682h, qVar.f59681g, qVar.x, gridLayout.getItemOrdering(), qVar.y, null, null, new p(qVar, 0), new p(qVar, 1), rVar, systemTheme, 15729664);
                dagger.b bVar5 = qVar.K;
                if (bVar5 == null) {
                    Intrinsics.l("dynamicCreativeViewModelMembersInjector");
                    throw null;
                }
                bVar5.injectMembers(eVar4);
                eVar4.init();
                arrayList.add(eVar4);
            } else if (obj instanceof DynamicBannerEntity) {
                DynamicBannerEntity dynamicBannerEntity = (DynamicBannerEntity) obj;
                int iG3 = qVar.g();
                int iH3 = qVar.h();
                in.swiggy.android.commonsui.utils.dls.j jVar = qVar.L;
                if (jVar == null) {
                    Intrinsics.l("imageBuilder");
                    throw null;
                }
                in.swiggy.android.commonsui.utils.dls.i iVar = qVar.N;
                if (iVar == null) {
                    Intrinsics.l("imageLoader");
                    throw null;
                }
                in.swiggy.android.mndutils.interfaces.p pVar = qVar.M;
                if (pVar == null) {
                    Intrinsics.l("clickActionNavigationService");
                    throw null;
                }
                in.swiggy.android.mxn.grid.viewmodels.eatapp.a aVar2 = new in.swiggy.android.mxn.grid.viewmodels.eatapp.a(dynamicBannerEntity, iG3, iH3, qVar.o, jVar, iVar, pVar);
                aVar2.init();
                arrayList.add(aVar2);
            } else {
                continue;
            }
            i2 = i3;
        }
        ArrayList arrayListA = qVar.a(arrayList, qVar.h(), qVar.g());
        ArrayList arrayList2 = qVar.O;
        arrayList2.addAll(arrayListA);
        int size = arrayList2.size();
        boolean[] zArr = new boolean[size];
        for (int i4 = 0; i4 < size; i4++) {
            zArr[i4] = false;
        }
        qVar.P = zArr;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        boolean zBooleanValue = ((Boolean) this.V.getF87262a()).booleanValue();
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f59687m;
        in.swiggy.swiggy.mxn_kit.common.d dVar = this.U;
        if (zBooleanValue) {
            int iE = dVar.e();
            cVar.getClass();
            return com.facebook.appevents.c.c(iE, cVar);
        }
        int iE2 = dVar.e();
        int size = this.f59679e.getInfo().size();
        BusinessLine businessLine = this.v;
        businessLine.getClass();
        cVar.getClass();
        return (businessLine != BusinessLine.Food || size == 1) ? iE2 : com.facebook.appevents.c.c(iE2, cVar);
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        boolean zBooleanValue = ((Boolean) this.V.getF87262a()).booleanValue();
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f59687m;
        in.swiggy.swiggy.mxn_kit.common.d dVar = this.U;
        if (zBooleanValue) {
            return in.swiggy.android.commons.utils.c.V(dVar.e(), dVar.d(), g(), cVar);
        }
        int iD = dVar.d();
        int size = this.f59679e.getInfo().size();
        BusinessLine businessLine = this.v;
        businessLine.getClass();
        cVar.getClass();
        return (businessLine != BusinessLine.Food || size == 1) ? iD : com.facebook.appevents.c.c(iD, cVar);
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.O;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return this.f59683i.getRows() * h();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final void onRelease() {
        Iterator it = this.O.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.widget.commons.d) it.next()).onRelease();
        }
    }
}
