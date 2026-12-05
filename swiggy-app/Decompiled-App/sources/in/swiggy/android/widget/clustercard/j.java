package in.swiggy.android.widget.clustercard;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.im.clustercard.data.ClusterCardContainerEntity;
import in.swiggy.android.tejas.im.itemscard.data.ItemsCollectionCardEntity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements in.swiggy.android.listingkit.widgets.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.b f69453a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f69454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d0 f69455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dagger.a f69456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.a f69457f;

    public j(dagger.b bVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.a aVar, d0 d0Var) {
        bVar.getClass();
        kVar.getClass();
        aVar.getClass();
        d0Var.getClass();
        this.f69453a = bVar;
        this.b = kVar;
        this.f69454c = aVar;
        this.f69455d = d0Var;
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final in.swiggy.android.listingkit.widgets.d a(int i2, String str, ListingCardEntity listingCardEntity, HashMap map, Function0 function0, HashMap map2, BusinessLine businessLine) {
        WidgetTheme widgetTheme;
        ThemeInfo defaultMode;
        in.swiggy.android.tejas.im.itemscard.data.a data;
        List listI;
        Map<String, String> metaData;
        str.getClass();
        if (!(listingCardEntity instanceof ClusterCardContainerEntity)) {
            return null;
        }
        ClusterCardContainerEntity clusterCardContainerEntity = (ClusterCardContainerEntity) listingCardEntity;
        BusinessLine businessLine2 = businessLine == null ? BusinessLine.Instamart : businessLine;
        dagger.a aVar = this.f69456e;
        if (aVar == null) {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) obj;
        dagger.a aVar2 = this.f69457f;
        if (aVar2 == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        Object obj2 = aVar2.get();
        obj2.getClass();
        in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) obj2;
        RequestContextMetadata contextMetadata = clusterCardContainerEntity.getContextMetadata();
        i iVar2 = new i(clusterCardContainerEntity, businessLine2, str, i2, function0, map, map2, this.b, this.f69454c, iVar, (contextMetadata == null || (metaData = contextMetadata.getMetaData()) == null) ? null : metaData.get("metainfo"), jVar, this.f69455d.e(businessLine == null ? BusinessLine.Instamart : businessLine, null, str));
        this.f69453a.injectMembers(iVar2);
        iVar2.O = clusterCardContainerEntity.getData().e();
        ArrayList arrayList = iVar2.J;
        arrayList.clear();
        arrayList.addAll(clusterCardContainerEntity.getData().b());
        in.swiggy.android.instamart.alerts.b bVar = iVar2.E;
        if (bVar == null) {
            Intrinsics.l("instamartMissingCtaReporter");
            throw null;
        }
        bVar.e(clusterCardContainerEntity, arrayList, str, businessLine2);
        in.swiggy.android.listingkit.utils.k kVar = iVar2.F;
        if (kVar == null) {
            Intrinsics.l("instamartWidgetColorAlertReporter");
            throw null;
        }
        if (businessLine2 == BusinessLine.Instamart) {
            try {
                kotlin.k kVar2 = Result.b;
                in.swiggy.android.listingkit.utils.j jVarB = in.swiggy.android.listingkit.utils.k.b(clusterCardContainerEntity.getWidgetId(), in.swiggy.android.listingkit.utils.k.a(clusterCardContainerEntity.getData().a()));
                GridLayout gridLayoutD = clusterCardContainerEntity.getData().d();
                List listC = kotlin.collections.z.c((gridLayoutD == null || (widgetTheme = gridLayoutD.getWidgetTheme()) == null || (defaultMode = widgetTheme.getDefaultMode()) == null) ? null : defaultMode.getBackgroundColor());
                BusinessLine businessLine3 = businessLine2;
                in.swiggy.android.listingkit.utils.k.j(kVar, businessLine3, jVarB, listC, null, null, null, null, 120);
                kVar.e(clusterCardContainerEntity, arrayList, businessLine3);
            } catch (Throwable th) {
                kotlin.k kVar3 = Result.b;
                new Result.Failure(th);
            }
        }
        Iterator it = arrayList.iterator();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (it.hasNext()) {
            in.swiggy.android.tejas.im.clustercard.data.g gVarA = ((in.swiggy.android.tejas.im.clustercard.data.h) it.next()).a();
            if (gVarA instanceof in.swiggy.android.tejas.im.clustercard.data.d) {
                i3++;
            } else if (gVarA instanceof in.swiggy.android.tejas.im.clustercard.data.b) {
                i4++;
            } else if (gVarA instanceof in.swiggy.android.tejas.im.clustercard.data.c) {
                ListingCardEntity listingCardEntityA = ((in.swiggy.android.tejas.im.clustercard.data.c) gVarA).a();
                ItemsCollectionCardEntity itemsCollectionCardEntity = listingCardEntityA instanceof ItemsCollectionCardEntity ? (ItemsCollectionCardEntity) listingCardEntityA : null;
                if (itemsCollectionCardEntity == null || (data = itemsCollectionCardEntity.getData()) == null || (listI = data.i()) == null || !(!listI.isEmpty())) {
                    i5++;
                } else {
                    i6++;
                }
            } else if (gVarA instanceof in.swiggy.android.tejas.im.clustercard.data.e) {
                i7++;
            } else {
                if (!(gVarA instanceof in.swiggy.android.tejas.im.clustercard.data.f)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                i8++;
            }
        }
        in.swiggy.android.widget.clustercard.kit.b bVar2 = iVar2.D;
        if (bVar2 == null) {
            Intrinsics.l("clusterCardLoggingUtil");
            throw null;
        }
        String widgetId = clusterCardContainerEntity.getWidgetId();
        int size = arrayList.size();
        widgetId.getClass();
        HashMap map3 = new HashMap();
        map3.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, widgetId);
        map3.put("screen_name", str);
        com.airbnb.lottie.compose.a.w(size, map3, "total_child_count", i3, "staggered_grid_count");
        com.airbnb.lottie.compose.a.w(i4, map3, "dynamic_widget_count", i5, "item_collection_count");
        com.airbnb.lottie.compose.a.w(i6, map3, "stacked_item_collection_count", i7, "top_picks_count");
        com.airbnb.lottie.compose.a.w(i8, map3, "user_pass_count", 0, "other_count");
        bVar2.f69460a.a("cluster_card_child_counts", map3);
        in.swiggy.android.dynamicwidget.common.theme.d dVar = iVar2.f69315m;
        if (dVar == null) {
            Intrinsics.l("dynamicWidgetThemeResolver");
            throw null;
        }
        in.swiggy.android.dynamicwidget.common.theme.b bVarB = dVar.b(iVar2.f69314l);
        dagger.a aVar3 = iVar2.p;
        if (aVar3 == null) {
            Intrinsics.l("widgetRegistry");
            throw null;
        }
        Object obj3 = aVar3.get();
        obj3.getClass();
        in.swiggy.android.listingkit.widgets.c cVar = (in.swiggy.android.listingkit.widgets.c) obj3;
        in.swiggy.android.commons.utils.contextservice.c cVar2 = iVar2.o;
        if (cVar2 == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        in.swiggy.android.analytics.interfaces.a aVar4 = iVar2.n;
        if (aVar4 == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        in.swiggy.android.listingkit.interfaces.k kVar4 = iVar2.q;
        if (kVar4 == null) {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
        dagger.b bVar3 = iVar2.s;
        if (bVar3 == null) {
            Intrinsics.l("dynamicCreativeViewModelMembersInjector");
            throw null;
        }
        GridLayout gridLayoutX0 = iVar2.X0();
        ItemStyle itemStyleC = clusterCardContainerEntity.getData().c();
        AnalyticsData analyticsDataQ0 = iVar2.Q0();
        String widgetId2 = clusterCardContainerEntity.getWidgetId();
        in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar5 = iVar2.t;
        if (aVar5 == null) {
            Intrinsics.l("instamartDependenciesProvider");
            throw null;
        }
        in.swiggy.android.imCart.listeners.k kVar5 = (in.swiggy.android.imCart.listeners.k) iVar2.y.getF87262a();
        in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar4 = iVar2.u;
        if (bVar4 == null) {
            Intrinsics.l("itemsCollectionWidgetFactory");
            throw null;
        }
        Set set = iVar2.v;
        if (set == null) {
            Intrinsics.l("userPassWidgetViewModelFactories");
            throw null;
        }
        q qVar = new q(bVarB, cVar, cVar2, aVar4, kVar4, bVar3, gridLayoutX0, itemStyleC, iVar2.b, iVar2.f69305c, analyticsDataQ0, iVar2.f69306d, iVar2.f69308f, widgetId2, iVar2.f69307e, iVar2.f69309g, aVar5, kVar5, bVar4, (in.swiggy.android.instamart_widgets.userpasswidget.g) CollectionsKt.V(set), new ClusterCardContainerViewModel$createSectionFactory$1(0, iVar2, i.class, "shouldShowReXTooltip", "shouldShowReXTooltip()Z", 0), iVar2.i1(), new ClusterCardContainerViewModel$createSectionFactory$2(2, iVar2, i.class, "refreshCard", "refreshCard(ILjava/lang/String;)Z", 0));
        iVar2.X = qVar;
        ObservableArrayList observableArrayList = iVar2.z;
        for (int i9 = a0.i(observableArrayList); -1 < i9; i9--) {
            if (observableArrayList.get(i9) instanceof r) {
                observableArrayList.remove(i9);
            }
        }
        iVar2.K = false;
        iVar2.p1();
        iVar2.L = false;
        observableArrayList.clear();
        observableArrayList.addAll(qVar.c(0, arrayList));
        int iT0 = iVar2.T0(0);
        iVar2.Q.f(Boolean.FALSE);
        iVar2.P.f(iT0);
        iVar2.z1(0);
        iVar2.y1(!iVar2.i1() ? new IntRange(0, 0, 1) : new IntRange(0, ((int) Math.ceil(2.5d)) - 1, 1));
        iVar2.p0 = ClusterCardContainerViewModel$AutoScrollState.IDLE;
        iVar2.f1(arrayList);
        return iVar2;
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final int b() {
        return y.cluster_card_container_layout;
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final Class c() {
        return i.class;
    }
}
