package in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection;

import androidx.compose.foundation.gestures.v;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionCardData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionStyle;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderWidgetEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.commonsui.analytics.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DineoutRestaurantCollectionEntity f46922a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BusinessLine f46923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f46924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f46925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f46926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dodineoutwidgets.factories.c f46927g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dodineoutwidgets.factories.c f46928h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AnalyticsData f46929i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.camera.camera2.internal.compat.workaround.f f46930j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f46931k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f46932l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f46933m;
    public final HeaderWidgetEntity n;
    public final b o;
    public final boolean p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final ArrayList u;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.i, java.lang.Object] */
    public i(DineoutRestaurantCollectionEntity dineoutRestaurantCollectionEntity, int i2, BusinessLine businessLine, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.listingkit.interfaces.k kVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.dodineoutwidgets.factories.c cVar2, in.swiggy.android.dodineoutwidgets.factories.c cVar3) {
        HeaderWidgetEntity header;
        DineoutRestaurantCollectionCardData dineoutRestaurantCollectionCardData;
        DineoutRestaurantCollectionCardData dineoutRestaurantCollectionCardDataCopy$default;
        dineoutRestaurantCollectionEntity.getClass();
        businessLine.getClass();
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        ?? obj = new Object();
        obj.f46922a = dineoutRestaurantCollectionEntity;
        obj.b = i2;
        obj.f46923c = businessLine;
        obj.f46924d = cVar;
        obj.f46925e = kVar;
        obj.f46926f = aVar;
        obj.f46927g = cVar2;
        obj.f46928h = cVar3;
        obj.f46929i = dineoutRestaurantCollectionEntity.getAnalyticsData();
        obj.f46930j = new androidx.camera.camera2.internal.compat.workaround.f();
        List<DineoutRestaurantCollectionCardData> listResolvedCards = dineoutRestaurantCollectionEntity.getData().resolvedCards();
        obj.f46931k = listResolvedCards;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listResolvedCards) {
            Padding padding = j.f46934a;
            if (!((DineoutRestaurantCollectionCardData) obj2).resolvedItems().isEmpty()) {
                arrayList.add(obj2);
            }
        }
        obj.f46932l = arrayList;
        boolean renderHeaderOutsideScroll = obj.f46922a.getData().getRenderHeaderOutsideScroll();
        obj.f46933m = renderHeaderOutsideScroll;
        if (!renderHeaderOutsideScroll) {
            header = null;
            break;
        }
        header = obj.f46922a.getData().getHeader();
        if (header == null) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    header = null;
                    break;
                }
                HeaderWidgetEntity header2 = ((DineoutRestaurantCollectionCardData) it.next()).getHeader();
                if (header2 != null) {
                    header = header2;
                    break;
                }
            }
        }
        obj.n = header;
        b bVar = new b(header, obj.f46923c, obj.f46924d, new DineoutRestaurantCollectionViewModel$header$1(1, obj, i.class, "onWidgetCtaClick", "onWidgetCtaClick(Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;)V", 0));
        obj.o = bVar;
        obj.p = bVar.f46898d;
        ContainerStyleV2 containerStyle = obj.f46922a.getData().getContainerStyle();
        Padding padding2 = containerStyle != null ? containerStyle.getPadding() : null;
        obj.q = padding2 != null ? j.a(padding2.getTop(), obj.f46924d) : 0;
        obj.r = padding2 != null ? j.a(padding2.getBottom(), obj.f46924d) : 0;
        obj.s = padding2 != null ? j.a(padding2.getLeft(), obj.f46924d) : 0;
        obj.t = padding2 != null ? j.a(padding2.getRight(), obj.f46924d) : 0;
        int i3 = obj.b;
        ArrayList<DineoutRestaurantCollectionCardData> arrayList2 = obj.f46932l;
        ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
        int size = i3;
        i iVar = obj;
        for (DineoutRestaurantCollectionCardData dineoutRestaurantCollectionCardData2 : arrayList2) {
            if (iVar.f46933m && Intrinsics.e(dineoutRestaurantCollectionCardData2.getHeader(), iVar.n)) {
                dineoutRestaurantCollectionCardData = dineoutRestaurantCollectionCardData2;
                dineoutRestaurantCollectionCardDataCopy$default = DineoutRestaurantCollectionCardData.copy$default(dineoutRestaurantCollectionCardData2, null, null, null, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2046, null);
            } else {
                dineoutRestaurantCollectionCardData = dineoutRestaurantCollectionCardData2;
                dineoutRestaurantCollectionCardDataCopy$default = dineoutRestaurantCollectionCardData;
            }
            DineoutRestaurantCollectionStyle style = iVar.f46922a.getData().getStyle();
            i iVar2 = this;
            a aVar2 = new a(dineoutRestaurantCollectionCardDataCopy$default, size, iVar.f46923c, iVar.f46924d, iVar.f46926f, new DineoutRestaurantCollectionViewModel$cards$1$1$1(1, iVar, i.class, "onTileClick", "onTileClick(Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantSmallFlatTileData;)V", 0), new DineoutRestaurantCollectionViewModel$cards$1$1$2(1, this, i.class, "navigateToCta", "navigateToCta(Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;)V", 0), new in.swiggy.android.dls.compose.filterchip.c(iVar2, 7), new v(iVar2, 28), style);
            size += dineoutRestaurantCollectionCardData.resolvedItems().size();
            arrayList3.add(aVar2);
            iVar = iVar2;
        }
        iVar.u = arrayList3;
    }

    public static final void a(i iVar, CTA cta) {
        if (cta == null) {
            iVar.getClass();
            return;
        }
        super.onClick();
        in.swiggy.android.listingkit.interfaces.k kVar = iVar.f46925e;
        String type = cta.getType();
        if (StringsKt.T(type)) {
            type = "deeplink";
        }
        in.swiggy.android.listingkit.interfaces.k.v(kVar, type, cta.getLink(), null, 4);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        Iterator it = this.u.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((a) it.next()).f46894i.iterator();
            while (it2.hasNext()) {
                ((f) it2.next()).init();
            }
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f46926f;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f46929i;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        androidx.camera.camera2.internal.compat.workaround.f fVar = this.f46930j;
        if (fVar.f1037a) {
            return;
        }
        fVar.f1037a = true;
        super.n();
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        Iterator it = this.u.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((a) it.next()).f46894i.iterator();
            while (it2.hasNext()) {
                ((f) it2.next()).onRelease();
            }
        }
    }
}
