package in.swiggy.android.mxn.grid.nativemxn;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import com.newrelic.agent.android.logging.MessageValidator;
import com.swiggy.presentation.food.v2.PageType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridType;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public class o extends in.swiggy.android.mxn.grid.basevm.d implements in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.g {
    public final AnalyticsData f3;
    public final boolean g3;
    public final ObservableInt h3;
    public boolean i3;
    public final Lazy j3;
    public int k3;
    public in.swiggy.android.widget.commons.relevance.b l3;
    public in.swiggy.android.apputils.relevance.interfaces.b m3;
    public PageType n3;
    public dagger.b o3;
    public final boolean p3;
    public final Lazy q3;
    public final m r3;
    public final ObservableBoolean s3;
    public final n t3;
    public final in.swiggy.android.dash.timeline.list.viewModel.l u3;
    public final ObservableBoolean v3;
    public final n w3;
    public final n x3;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r1v4, types: [in.swiggy.android.mxn.grid.nativemxn.n] */
    /* JADX WARN: Type inference failed for: r1v7, types: [in.swiggy.android.mxn.grid.nativemxn.n] */
    /* JADX WARN: Type inference failed for: r1v8, types: [in.swiggy.android.mxn.grid.nativemxn.n] */
    public o(final GridEntity gridEntity, in.swiggy.android.mvvm.e eVar, AnalyticsData analyticsData, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commonsui.view.fonts.d dVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, IFeatureFlags iFeatureFlags, in.swiggy.android.differentialapps.b bVar, dagger.b bVar2, dagger.b bVar3, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.mndutils.interfaces.p pVar, io.reactivex.internal.disposables.a aVar2, WidgetVariant widgetVariant, BusinessLine businessLine, Function0 function0, HashMap map, in.swiggy.android.viewmodelfactoryutils.b bVar4, ThemeCategories themeCategories, int i2) {
        WidgetVariant widgetVariant2 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : widgetVariant;
        ThemeCategories themeCategories2 = (i2 & 1048576) != 0 ? ThemeCategories.THEME_DEFAULT : themeCategories;
        gridEntity.getClass();
        eVar.getClass();
        analyticsData.getClass();
        kVar.getClass();
        dVar.getClass();
        aVar.getClass();
        cVar.getClass();
        iFeatureFlags.getClass();
        bVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        kVar2.getClass();
        pVar.getClass();
        aVar2.getClass();
        businessLine.getClass();
        bVar4.getClass();
        themeCategories2.getClass();
        Integer position = analyticsData.getPosition();
        int iIntValue = position != null ? position.intValue() : 9999;
        String screenName = analyticsData.getScreenName();
        super(gridEntity, eVar, kVar, dVar, aVar, bVar, iFeatureFlags, bVar2, bVar3, iIntValue, cVar, kVar2, pVar, screenName == null ? "" : screenName, aVar2, widgetVariant2, null, businessLine, null, null, function0, map, null, bVar4, analyticsData, themeCategories2, 10092544);
        this.f3 = analyticsData;
        this.g3 = this.u2.q;
        this.h3 = new ObservableInt(-1);
        final int i3 = 0;
        this.j3 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.nativemxn.l
            public final /* synthetic */ o b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                GridEntity gridEntity2 = gridEntity;
                o oVar = this.b;
                switch (i4) {
                    case 0:
                        return new in.swiggy.android.mxn.analytics.c(oVar.n).a(oVar.f59359j, gridEntity2);
                    default:
                        AnalyticsData analyticsData2 = oVar.f3;
                        Map<String, String> extraData = analyticsData2.getExtraData();
                        if (extraData != null && !extraData.isEmpty()) {
                            Map<String, String> extraData2 = analyticsData2.getExtraData();
                            return extraData2 == null ? p0.c() : extraData2;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = gridEntity2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = gridEntity2.getWidgetId();
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                }
            }
        });
        this.k3 = (int) kVar.s(in.swiggy.android.commonsui.ui.g.dimen_130dp);
        this.p3 = gridEntity.getData().getWidgetItem() instanceof GridSimilarRestaurantSection;
        final int i4 = 1;
        this.q3 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.nativemxn.l
            public final /* synthetic */ o b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                GridEntity gridEntity2 = gridEntity;
                o oVar = this.b;
                switch (i5) {
                    case 0:
                        return new in.swiggy.android.mxn.analytics.c(oVar.n).a(oVar.f59359j, gridEntity2);
                    default:
                        AnalyticsData analyticsData2 = oVar.f3;
                        Map<String, String> extraData = analyticsData2.getExtraData();
                        if (extraData != null && !extraData.isEmpty()) {
                            Map<String, String> extraData2 = analyticsData2.getExtraData();
                            return extraData2 == null ? p0.c() : extraData2;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = gridEntity2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = gridEntity2.getWidgetId();
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                }
            }
        });
        this.r3 = new m(this, i3);
        this.s3 = new ObservableBoolean();
        this.t3 = new Function0(this) { // from class: in.swiggy.android.mxn.grid.nativemxn.n
            public final /* synthetic */ o b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i3;
                o oVar = this.b;
                switch (i5) {
                    case 0:
                        ObservableBoolean observableBoolean = oVar.s3;
                        observableBoolean.f(true);
                        observableBoolean.b();
                        return Unit.f87273a;
                    case 1:
                        ObservableBoolean observableBoolean2 = oVar.v3;
                        observableBoolean2.f(true);
                        observableBoolean2.b();
                        return Unit.f87273a;
                    default:
                        in.swiggy.android.mxn.grid.helpers.a aVar3 = oVar.X2;
                        if (aVar3 != null) {
                            aVar3.c();
                        }
                        if (oVar.p3) {
                            in.swiggy.android.widget.commons.relevance.b bVar5 = oVar.l3;
                            if (bVar5 == null) {
                                Intrinsics.l("similarRestaurantsDriver");
                                throw null;
                            }
                            bVar5.a();
                        } else if (oVar.J2) {
                            in.swiggy.android.widget.commons.relevance.b bVar6 = oVar.l3;
                            if (bVar6 == null) {
                                Intrinsics.l("similarRestaurantsDriver");
                                throw null;
                            }
                            bVar6.f69626f.clear();
                            bVar6.f69624d = 0;
                        }
                        return Boolean.FALSE;
                }
            }
        };
        this.u3 = new in.swiggy.android.dash.timeline.list.viewModel.l(this, 6);
        this.v3 = new ObservableBoolean();
        this.w3 = new Function0(this) { // from class: in.swiggy.android.mxn.grid.nativemxn.n
            public final /* synthetic */ o b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                o oVar = this.b;
                switch (i5) {
                    case 0:
                        ObservableBoolean observableBoolean = oVar.s3;
                        observableBoolean.f(true);
                        observableBoolean.b();
                        return Unit.f87273a;
                    case 1:
                        ObservableBoolean observableBoolean2 = oVar.v3;
                        observableBoolean2.f(true);
                        observableBoolean2.b();
                        return Unit.f87273a;
                    default:
                        in.swiggy.android.mxn.grid.helpers.a aVar3 = oVar.X2;
                        if (aVar3 != null) {
                            aVar3.c();
                        }
                        if (oVar.p3) {
                            in.swiggy.android.widget.commons.relevance.b bVar5 = oVar.l3;
                            if (bVar5 == null) {
                                Intrinsics.l("similarRestaurantsDriver");
                                throw null;
                            }
                            bVar5.a();
                        } else if (oVar.J2) {
                            in.swiggy.android.widget.commons.relevance.b bVar6 = oVar.l3;
                            if (bVar6 == null) {
                                Intrinsics.l("similarRestaurantsDriver");
                                throw null;
                            }
                            bVar6.f69626f.clear();
                            bVar6.f69624d = 0;
                        }
                        return Boolean.FALSE;
                }
            }
        };
        final int i5 = 2;
        this.x3 = new Function0(this) { // from class: in.swiggy.android.mxn.grid.nativemxn.n
            public final /* synthetic */ o b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                o oVar = this.b;
                switch (i6) {
                    case 0:
                        ObservableBoolean observableBoolean = oVar.s3;
                        observableBoolean.f(true);
                        observableBoolean.b();
                        return Unit.f87273a;
                    case 1:
                        ObservableBoolean observableBoolean2 = oVar.v3;
                        observableBoolean2.f(true);
                        observableBoolean2.b();
                        return Unit.f87273a;
                    default:
                        in.swiggy.android.mxn.grid.helpers.a aVar3 = oVar.X2;
                        if (aVar3 != null) {
                            aVar3.c();
                        }
                        if (oVar.p3) {
                            in.swiggy.android.widget.commons.relevance.b bVar5 = oVar.l3;
                            if (bVar5 == null) {
                                Intrinsics.l("similarRestaurantsDriver");
                                throw null;
                            }
                            bVar5.a();
                        } else if (oVar.J2) {
                            in.swiggy.android.widget.commons.relevance.b bVar6 = oVar.l3;
                            if (bVar6 == null) {
                                Intrinsics.l("similarRestaurantsDriver");
                                throw null;
                            }
                            bVar6.f69626f.clear();
                            bVar6.f69624d = 0;
                        }
                        return Boolean.FALSE;
                }
            }
        };
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.gtm.c G1(in.swiggy.android.analytics.gtm.c cVar) {
        cVar.getClass();
        AnalyticsData analyticsData = (AnalyticsData) this.j3.getF87262a();
        cVar.f30022h = analyticsData != null ? analyticsData.getValue() : null;
        return cVar;
    }

    @Override // in.swiggy.android.mxn.grid.basevm.d
    public final Function0 K0() {
        return this.w3;
    }

    @Override // in.swiggy.android.mxn.grid.basevm.d
    public final int M0() {
        return this.k3;
    }

    @Override // in.swiggy.android.mxn.grid.basevm.d
    public final Function0 T0() {
        return this.t3;
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
        in.swiggy.android.mxn.grid.helpers.a aVar = this.X2;
        if (aVar != null) {
            aVar.d(100.0f);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.I) {
            if (obj instanceof in.swiggy.android.listingkit.interfaces.g) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.listingkit.interfaces.g) it.next()).e(100);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
        this.v3.f(false);
        in.swiggy.android.mxn.grid.helpers.a aVar = this.X2;
        if (aVar != null) {
            aVar.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.I) {
            if (obj instanceof in.swiggy.android.listingkit.interfaces.g) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.listingkit.interfaces.g) it.next()).e(i2);
        }
    }

    @Override // in.swiggy.android.mxn.grid.basevm.d
    public final void i1(int i2) {
        this.k3 = i2;
    }

    @Override // in.swiggy.android.mxn.grid.basevm.d, in.swiggy.android.landingkit.viewmodels.a, in.swiggy.android.mvvm.base.a
    public void init() {
        in.swiggy.android.apputils.relevance.interfaces.b bVar;
        super.init();
        if (this.i3 || (bVar = this.m3) == null) {
            return;
        }
        this.i3 = true;
        if (this.t2 == GridLayoutOrientation.LINEAR) {
            q1(bVar);
        } else {
            p1(bVar);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f3;
    }

    public in.swiggy.android.mvvm.recyclerview.adapter.d l1() {
        return this.r3;
    }

    public Function0 m1() {
        return this.x3;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        GridType type = this.f59351a.getData().getType();
        if (type instanceof GridType.Unmodified) {
            super.n();
        } else if (type instanceof GridType.ExplodedFirst) {
            super.n();
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        CTA cta;
        CTA action;
        CardGrid cardGrid = this.G;
        GridHeaderData header = cardGrid.getHeader();
        String type = null;
        String type2 = (header == null || (action = header.getAction()) == null) ? null : action.getType();
        boolean z = true;
        boolean z2 = type2 == null || StringsKt.T(type2);
        FooterEntity footer = cardGrid.getFooter();
        if (footer != null && (cta = footer.getCta()) != null) {
            type = cta.getType();
        }
        if (type != null && !StringsKt.T(type)) {
            z = false;
        }
        if (!z2 || !z) {
            super.onClick();
        }
        F0();
    }

    public final void p1(in.swiggy.android.apputils.relevance.interfaces.b bVar) {
        o oVar;
        in.swiggy.android.apputils.relevance.interfaces.b bVar2;
        bVar.getClass();
        for (in.swiggy.android.mvvm.base.a aVar : this.I) {
            if (aVar instanceof in.swiggy.android.widget.commons.d) {
                oVar = this;
                bVar2 = bVar;
                in.swiggy.android.mxn.relevance.d dVar = new in.swiggy.android.mxn.relevance.d(this.f59351a.getRelevance(), oVar, bVar2, this.n3, null);
                dagger.b bVar3 = oVar.o3;
                if (bVar3 != null) {
                    bVar3.injectMembers(dVar);
                }
                ((in.swiggy.android.widget.commons.d) aVar).setOrchestratorProvider(dVar);
            } else {
                oVar = this;
                bVar2 = bVar;
            }
            this = oVar;
            bVar = bVar2;
        }
    }

    public final void q1(in.swiggy.android.apputils.relevance.interfaces.b bVar) {
        bVar.getClass();
        in.swiggy.android.mxn.feature.landing.b bVar2 = new in.swiggy.android.mxn.feature.landing.b(bVar, this, this.h3, this.f59360k, this.f59352c);
        for (in.swiggy.android.mvvm.base.a aVar : this.I) {
            if (aVar instanceof in.swiggy.android.widget.commons.d) {
                in.swiggy.android.mxn.feature.landing.b bVar3 = bVar2;
                in.swiggy.android.mxn.relevance.d dVar = new in.swiggy.android.mxn.relevance.d(this.f59351a.getRelevance(), aVar, bVar3, this.n3, null);
                bVar2 = bVar3;
                dagger.b bVar4 = this.o3;
                if (bVar4 != null) {
                    bVar4.injectMembers(dVar);
                }
                ((in.swiggy.android.widget.commons.d) aVar).setOrchestratorProvider(dVar);
            }
        }
    }
}
