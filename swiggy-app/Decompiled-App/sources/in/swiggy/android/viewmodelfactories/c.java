package in.swiggy.android.viewmodelfactories;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import androidx.databinding.ObservableInt;
import com.facebook.appevents.j;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dish.dishviewmodels.c0;
import in.swiggy.android.dish.dishviewmodels.d0;
import in.swiggy.android.dish.dishviewmodels.p0;
import in.swiggy.android.dish.dishviewmodels.u;
import in.swiggy.android.dish.dishviewmodels.v;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.events.grid.model.TextLimiterInternal;
import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.SearchLabel;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.feature.listing.collection.model.d;
import in.swiggy.android.viewmodelfactoryutils.e;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.e f68353a;
    public final in.swiggy.android.listingkit.interfaces.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.b f68354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.b f68355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.b f68356e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.b f68357f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.b f68358g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f68359h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.b f68360i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.b f68361j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.b f68362k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.b f68363l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ICartServiceProvider f68364m;
    public final IFeatureFlags n;
    public final Lazy o;
    public final Lazy p;

    public c(in.swiggy.android.listingkit.interfaces.e eVar, in.swiggy.android.listingkit.interfaces.e eVar2, dagger.b bVar, dagger.b bVar2, dagger.b bVar3, dagger.b bVar4, dagger.b bVar5, io.reactivex.internal.disposables.a aVar, dagger.b bVar6, dagger.b bVar7, dagger.b bVar8, dagger.b bVar9, ICartServiceProvider iCartServiceProvider, IFeatureFlags iFeatureFlags) {
        eVar.getClass();
        eVar2.getClass();
        bVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        bVar4.getClass();
        bVar5.getClass();
        aVar.getClass();
        bVar6.getClass();
        bVar7.getClass();
        bVar8.getClass();
        bVar9.getClass();
        iCartServiceProvider.getClass();
        iFeatureFlags.getClass();
        this.f68353a = eVar;
        this.b = eVar2;
        this.f68354c = bVar;
        this.f68355d = bVar2;
        this.f68356e = bVar3;
        this.f68357f = bVar4;
        this.f68358g = bVar5;
        this.f68359h = aVar;
        this.f68360i = bVar6;
        this.f68361j = bVar7;
        this.f68362k = bVar8;
        this.f68363l = bVar9;
        this.f68364m = iCartServiceProvider;
        this.n = iFeatureFlags;
        final int i2 = 0;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.viewmodelfactories.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                c cVar = this.b;
                switch (i3) {
                    case 0:
                        d0 d0Var = new d0((v) cVar.p.getF87262a());
                        cVar.f68362k.injectMembers(d0Var);
                        return d0Var;
                    default:
                        v vVar = new v(cVar.f68364m);
                        cVar.f68363l.injectMembers(vVar);
                        return vVar;
                }
            }
        });
        final int i3 = 1;
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.viewmodelfactories.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                c cVar = this.b;
                switch (i4) {
                    case 0:
                        d0 d0Var = new d0((v) cVar.p.getF87262a());
                        cVar.f68362k.injectMembers(d0Var);
                        return d0Var;
                    default:
                        v vVar = new v(cVar.f68364m);
                        cVar.f68363l.injectMembers(vVar);
                        return vVar;
                }
            }
        });
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final Set a() {
        return x.U(new kotlin.reflect.c[]{q.a(MenuItemV2Entity.class), q.a(MenuItemEntity.class), q.a(in.swiggy.android.tejas.feature.listing.didyoumean.model.a.class), q.a(in.swiggy.android.tejas.feature.menu.crossSell.model.a.class), q.a(MenuComboEntity.class), q.a(in.swiggy.android.tejas.feature.menu.freebieItem.model.b.class), q.a(d.class)});
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0, types: [in.swiggy.android.viewmodelfactories.c] */
    /* JADX WARN: Type inference failed for: r23v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r23v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.Map] */
    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final in.swiggy.android.mvvm.base.a c(int i2, ListingCardEntity listingCardEntity, List list, HashMap map, BusinessLine businessLine, Function0 function0, HashMap map2) {
        int i3;
        SearchLabel data;
        SearchLabel data2;
        SearchLabel data3;
        String text;
        CTA cta;
        String link;
        listingCardEntity.getClass();
        list.getClass();
        businessLine.getClass();
        AnalyticsData analyticsData = (AnalyticsData) this.f68353a.a(i2, listingCardEntity);
        in.swiggy.android.analytics.attribution.b bVar = (in.swiggy.android.analytics.attribution.b) this.b.a(i2, listingCardEntity);
        boolean z = listingCardEntity instanceof MenuItemV2Entity;
        io.reactivex.internal.disposables.a aVar = this.f68359h;
        boolean z2 = false;
        if (!z) {
            if (listingCardEntity instanceof MenuItemEntity) {
                if (analyticsData != null) {
                    analyticsData.setPosition(Integer.valueOf(i2 + 1));
                }
                MenuItemEntity menuItemEntity = (MenuItemEntity) listingCardEntity;
                RequestContextMetadata contextMetadata = menuItemEntity.getContextMetadata();
                menuItemEntity.setAnalyticsData(d(analyticsData, contextMetadata != null ? contextMetadata.getRequestId() : null, menuItemEntity.getWidgetId(), map2, null));
                u uVar = new u(menuItemEntity, analyticsData, aVar, (v) this.p.getF87262a());
                this.f68356e.injectMembers(uVar);
                return uVar;
            }
            if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.didyoumean.model.a)) {
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.crossSell.model.a) {
                    in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar2 = (in.swiggy.android.tejas.feature.menu.crossSell.model.a) listingCardEntity;
                    RequestContextMetadata contextMetadata2 = aVar2.getContextMetadata();
                    in.swiggy.android.dish.crosssell.d dVar = new in.swiggy.android.dish.crosssell.d(aVar2, d(analyticsData, contextMetadata2 != null ? contextMetadata2.getRequestId() : null, aVar2.getWidgetId(), map2, null), bVar, this.f68359h, null, 0, true, 0, null, null, null, false, false, null, 32688);
                    this.f68358g.injectMembers(dVar);
                    return dVar;
                }
                if (!(listingCardEntity instanceof MenuComboEntity)) {
                    if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.freebieItem.model.b)) {
                        return null;
                    }
                    in.swiggy.android.menucommons.viewmodel.d dVar2 = new in.swiggy.android.menucommons.viewmodel.d((in.swiggy.android.tejas.feature.menu.freebieItem.model.b) listingCardEntity, analyticsData);
                    this.f68361j.injectMembers(dVar2);
                    return dVar2;
                }
                p0 p0Var = new p0((MenuComboEntity) listingCardEntity, analyticsData, aVar);
                this.f68360i.injectMembers(p0Var);
                ICartServiceProvider iCartServiceProvider = this.f68364m;
                iCartServiceProvider.getClass();
                p0Var.f43648k = iCartServiceProvider;
                return p0Var;
            }
            in.swiggy.android.tejas.feature.listing.didyoumean.model.a aVar3 = (in.swiggy.android.tejas.feature.listing.didyoumean.model.a) listingCardEntity;
            AnalyticsData analyticsData2 = aVar3.getAnalyticsData();
            if (analyticsData2 != null) {
                analyticsData2.setPosition(Integer.valueOf(i2 + 1));
            }
            AnalyticsData analyticsData3 = aVar3.getAnalyticsData();
            RequestContextMetadata contextMetadata3 = aVar3.getContextMetadata();
            String requestId = contextMetadata3 != null ? contextMetadata3.getRequestId() : null;
            String widgetId = aVar3.getWidgetId();
            AnalyticsData analyticsData4 = aVar3.getAnalyticsData();
            in.swiggy.android.searchresults.didyoumean.a aVar4 = new in.swiggy.android.searchresults.didyoumean.a(d(analyticsData3, requestId, widgetId, map2, analyticsData4 != null ? analyticsData4.getExtraData() : null), businessLine);
            if (businessLine != BusinessLine.Instamart ? !((i3 = i2 - 1) < 0 || i3 >= list.size() || !(list.get(i3) instanceof in.swiggy.android.mxn.grid.nativemxn.u)) : i2 == 0) {
                z2 = true;
            }
            aVar4.s = z2;
            this.f68357f.injectMembers(aVar4);
            aVar4.b(aVar3);
            return aVar4;
        }
        if (analyticsData != null) {
            analyticsData.setPosition(Integer.valueOf(i2 + 1));
        }
        MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) listingCardEntity;
        RequestContextMetadata contextMetadata4 = menuItemV2Entity.getContextMetadata();
        menuItemV2Entity.setAnalyticsData(d(analyticsData, contextMetadata4 != null ? contextMetadata4.getRequestId() : null, menuItemV2Entity.getWidgetId(), map2, null));
        WidgetType widgetType = menuItemV2Entity.getWidgetType();
        WidgetType widgetType2 = WidgetType.WIDGET_TYPE_DIGITAL_MENU_SPOTLIGHT;
        Lazy lazy = this.o;
        if (widgetType != widgetType2) {
            c0 c0Var = new c0(menuItemV2Entity, (d0) lazy.getF87262a(), analyticsData, bVar, this.f68359h, !menuItemV2Entity.getData().getMenuItem().B(), businessLine, 32);
            this.f68354c.injectMembers(c0Var);
            if (j.O(this.n.getValue("disable_menu_optimisations_v2"), true)) {
                c0Var.t4();
            }
            return c0Var;
        }
        menuItemV2Entity.getData().getMenuItem().B();
        in.swiggy.android.dish.dishviewmodels.d dVar3 = new in.swiggy.android.dish.dishviewmodels.d(menuItemV2Entity, analyticsData, aVar, (d0) lazy.getF87262a());
        this.f68355d.injectMembers(dVar3);
        MenuItemV2Entity menuItemV2Entity2 = dVar3.L;
        dVar3.C1.f(in.swiggy.android.mxn.utils.a.d(menuItemV2Entity2.getData().getMenuItem().nameV2));
        FooterEntity footerEntity = menuItemV2Entity2.getData().getMenuItem().nextCategory;
        CTA cta2 = footerEntity.getCta();
        ObservableInt observableInt = dVar3.c0;
        if (cta2 == null || (text = cta2.getText()) == null || text.length() <= 0 || (cta = footerEntity.getCta()) == null || (link = cta.getLink()) == null || link.length() <= 0) {
            observableInt.f(8);
        } else {
            observableInt.f(0);
        }
        CTA cta3 = footerEntity.getCta();
        dVar3.V.f(cta3 != null ? cta3.getText() : null);
        dVar3.Z.f(in.swiggy.android.dlsutils.e.c(footerEntity.getFooterTextColor(), "text_color_high_emphasis_inverse"));
        FooterEntity footerEntity2 = menuItemV2Entity2.getData().getMenuItem().nextCategory;
        d0 d0Var = dVar3.O;
        in.swiggy.android.commons.utils.contextservice.c cVarA = d0Var.f43522a.a();
        LabelEntity label = footerEntity2.getLabel();
        float fQ = com.google.android.play.core.appupdate.b.Q((label == null || (data3 = label.getData()) == null) ? 16.0f : data3.getBorderRadius(), ((in.swiggy.android.commons.utils.contextservice.b) cVarA).f31949a);
        in.swiggy.android.commons.utils.contextservice.c cVarA2 = d0Var.f43522a.a();
        LabelEntity label2 = footerEntity2.getLabel();
        int iQ = com.google.android.play.core.appupdate.b.Q((label2 == null || (data2 = label2.getData()) == null) ? 1.0f : data2.getBorderWidth(), ((in.swiggy.android.commons.utils.contextservice.b) cVarA2).f31949a);
        LabelEntity label3 = footerEntity2.getLabel();
        int color = (label3 == null || (data = label3.getData()) == null) ? Color.parseColor("#4DFFFFFF") : data.getBackgroundColor();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(fQ);
        gradientDrawable.setStroke(iQ, color);
        gradientDrawable.setColor(color);
        dVar3.U.f(gradientDrawable);
        ContainerAnimation animationConfig = footerEntity.getAnimationConfig();
        if (animationConfig != null) {
            dVar3.X.f(animationConfig);
        }
        TextLimiterInternal textLimiterInternal = menuItemV2Entity2.getData().getMenuItem().descriptionV2;
        dVar3.T1.f(textLimiterInternal != null ? g0.i(textLimiterInternal) : null);
        return dVar3;
    }

    public final AnalyticsData d(AnalyticsData analyticsData, String str, String str2, HashMap map, Map map2) {
        if (analyticsData == null) {
            return null;
        }
        if (str == null) {
            str = "null";
        }
        Pair pair = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str);
        if (str2 == null) {
            str2 = "null";
        }
        LinkedHashMap linkedHashMapI = kotlin.collections.p0.i(pair, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, str2));
        Map mapC = map;
        if (map == null) {
            mapC = kotlin.collections.p0.c();
        }
        linkedHashMapI.putAll(mapC);
        if (map2 == null) {
            map2 = kotlin.collections.p0.c();
        }
        linkedHashMapI.putAll(map2);
        return analyticsData.copyWithExtraParams(linkedHashMapI);
    }
}
