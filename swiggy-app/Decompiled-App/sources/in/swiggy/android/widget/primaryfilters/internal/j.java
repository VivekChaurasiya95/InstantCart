package in.swiggy.android.widget.primaryfilters.internal;

import androidx.work.impl.model.p;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MediaItem;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetBehaviour;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetSelectionBehaviour;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.ViewType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AnalyticsData f76442a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f76443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f76444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Padding f76445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.listingkit.handlers.c f76446f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ViewType f76447g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f76448h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f76449i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f76450j;

    public j(AnalyticsData analyticsData, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, Padding padding, in.swiggy.android.listingkit.handlers.c cVar2, ViewType viewType, boolean z, in.swiggy.android.commons.utils.a aVar2, int i2) {
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        padding.getClass();
        viewType.getClass();
        aVar2.getClass();
        this.f76442a = analyticsData;
        this.b = cVar;
        this.f76443c = kVar;
        this.f76444d = aVar;
        this.f76445e = padding;
        this.f76446f = cVar2;
        this.f76447g = viewType;
        this.f76448h = z;
        this.f76449i = aVar2;
        this.f76450j = i2;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0297  */
    /* JADX WARN: Code duplicated, block: B:83:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:85:0x02b5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r22v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r22v8 */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r26v2, types: [in.swiggy.android.tejas.commons.listing.grid.model.Dimension] */
    /* JADX WARN: Type inference failed for: r26v6 */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v2, types: [in.swiggy.android.tejas.commons.listing.grid.model.Dimension] */
    /* JADX WARN: Type inference failed for: r27v6 */
    /* JADX WARN: Type inference failed for: r31v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r32v0 */
    /* JADX WARN: Type inference failed for: r32v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r32v2 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26, types: [in.swiggy.android.tejas.feature.home.model.primaryfilter.c] */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r4v6 */
    public final ArrayList a(in.swiggy.android.tejas.feature.home.model.primaryfilter.d dVar, boolean z) {
        in.swiggy.android.tejas.feature.home.model.primaryfilter.h hVarJ;
        ?? r4;
        ?? r32;
        e fVar;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.g gVarH;
        ?? A;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.c cVarA;
        ItemStyle size;
        ItemStyle size2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        in.swiggy.android.tejas.feature.home.model.primaryfilter.h hVarJ2 = dVar.a().j();
        ArrayList arrayList3 = null;
        String id = hVarJ2 != null ? hVarJ2.getId() : null;
        int i2 = 1;
        int i3 = ((id == null || id.length() == 0) ? 1 : 0) ^ 1;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.g gVarH2 = dVar.a().h();
        ArrayList arrayList4 = new ArrayList();
        int iE = dVar.a().e();
        if (dVar.a().c().size() <= iE || iE <= 0 || gVarH2 == null || !z) {
            arrayList4.addAll(dVar.a().c());
        } else {
            arrayList4.addAll(CollectionsKt.k0(new in.swiggy.android.tejas.feature.home.model.primaryfilter.e(gVarH2.b(), gVarH2.c(), gVarH2.d(), FacetBehaviour.FACET_BEHAVIOUR_HALF_CARD, FacetSelectionBehaviour.FACET_SELECTION_BEHAVIOUR_DESELECTIONS_DISABLED_ON_SELECTED_FACET, gVarH2.f(), gVarH2.e(), gVarH2.g()), CollectionsKt.w0(dVar.a().c(), iE)));
        }
        Iterator it = arrayList4.iterator();
        int i4 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            AnalyticsData analyticsData = this.f76442a;
            if (!zHasNext) {
                ArrayList arrayList5 = arrayList3;
                if (!arrayList.isEmpty() && (hVarJ = dVar.a().j()) != null) {
                    q0 q0Var = in.swiggy.android.vegmode.e.f68133a;
                    in.swiggy.android.vegmode.e.c(hVarJ.d());
                    String screenName = analyticsData.getScreenName();
                    Map<String, String> extraData = analyticsData.getExtraData();
                    if (extraData != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(extraData);
                        linkedHashMap.put("banner_type", "Veg Toggle");
                        r4 = linkedHashMap;
                    } else {
                        r4 = arrayList5;
                    }
                    AnalyticsData analyticsDataZ = in.swiggy.android.nux.fragments.b.z(screenName, r4, hVarJ, 0);
                    Object obj = arrayList.get(0);
                    obj.getClass();
                    arrayList2.add(new n(hVarJ, this.f76443c, ((e) obj).f76430e, this.b, this.f76444d, this.f76446f, analyticsDataZ, dVar.a().f(), hVarJ.getId()));
                }
                arrayList2.addAll(arrayList);
                return arrayList2;
            }
            Object next = it.next();
            int i5 = i4 + 1;
            if (i4 < 0) {
                ?? r31 = arrayList3;
                a0.p();
                throw r31;
            }
            in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar = (in.swiggy.android.tejas.feature.home.model.primaryfilter.e) next;
            String screenName2 = analyticsData.getScreenName();
            String strG = eVar.g();
            int i6 = i4 + i3;
            String strN = eVar.n();
            Map<String, String> extraData2 = analyticsData.getExtraData();
            if (extraData2 != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(extraData2);
                linkedHashMap2.put("visible_on", "inline");
                r32 = linkedHashMap2;
            } else {
                r32 = arrayList3;
            }
            AnalyticsData analyticsData2 = new AnalyticsData(screenName2, strG, strN, "impression-primary-filter-item", "click-primary-filter-item", Integer.valueOf(i6), null, r32, 64, null);
            if (eVar.h() != null) {
                MediaItem mediaItemH = eVar.h();
                ?? width = (mediaItemH == null || (size2 = mediaItemH.getSize()) == null) ? arrayList3 : size2.getWidth();
                MediaItem mediaItemH2 = eVar.h();
                in.swiggy.android.listingkit.utils.c cVar = new in.swiggy.android.listingkit.utils.c(this.b, (Dimension) width, (Dimension) ((mediaItemH2 == null || (size = mediaItemH2.getSize()) == null) ? arrayList3 : size.getHeight()), this.f76445e, dVar.a().g(), true, 64);
                int[] iArr = i.f76441a;
                ViewType viewType = this.f76447g;
                int i7 = iArr[viewType.ordinal()];
                if (i7 == i2 || i7 == 2) {
                    fVar = new f(eVar, this.b, this.f76443c, this.f76444d, (int) (cVar.d() * 1.3f), (int) (cVar.c() * 1.3f), this.f76446f, analyticsData2, dVar.a().n(), this.f76448h, eVar.d() == FacetBehaviour.FACET_BEHAVIOUR_HALF_CARD, i5, dVar.a().f(), eVar.g(), this.f76449i, this.f76450j, dVar.a().m(), viewType == ViewType.VIEW_TYPE_SQUARE_WITH_CHECKED, Barcode.FORMAT_PDF417);
                } else {
                    if (i7 == 3) {
                        fVar = new c(eVar, this.b, this.f76443c, this.f76444d, (int) (cVar.d() * 1.3f), (int) (cVar.c() * 1.3f), this.f76446f, analyticsData2, dVar.a().n(), this.f76448h, eVar.d() == FacetBehaviour.FACET_BEHAVIOUR_HALF_CARD, i5, dVar.a().f(), eVar.g(), this.f76449i, this.f76450j, dVar.a().m(), 264192);
                    } else {
                        if (i7 != 4 && i7 != 5) {
                            p.j();
                            return arrayList3;
                        }
                        int iD = (int) (cVar.d() * 1.3f);
                        BusinessLine.Food.getClass();
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = this.b;
                        cVar2.getClass();
                        arrayList3 = arrayList3;
                        fVar = new e(eVar, this.b, this.f76443c, this.f76444d, com.facebook.appevents.c.c(iD, cVar2), com.facebook.appevents.c.c((int) (cVar.c() * 1.3f), cVar2), this.f76446f, analyticsData2, dVar.a().n(), this.f76448h, eVar.d() == FacetBehaviour.FACET_BEHAVIOUR_HALF_CARD ? i2 : 0, i5, dVar.a().f(), eVar.g(), this.f76449i, this.f76450j, dVar.a().m(), 264192);
                        i3 = i3;
                    }
                    if (eVar.d() != FacetBehaviour.FACET_BEHAVIOUR_HALF_CARD) {
                        gVarH = dVar.a().h();
                        if (gVarH != null || (cVarA = gVarH.a()) == null) {
                            A = arrayList3;
                        } else {
                            A = in.swiggy.android.tejas.feature.home.model.primaryfilter.c.a(cVarA, dVar, analyticsData2, viewType);
                        }
                        fVar.u = A;
                    }
                    arrayList.add(fVar);
                }
                if (eVar.d() != FacetBehaviour.FACET_BEHAVIOUR_HALF_CARD) {
                    gVarH = dVar.a().h();
                    if (gVarH != null) {
                        A = arrayList3;
                    } else {
                        A = arrayList3;
                    }
                    fVar.u = A;
                }
                arrayList.add(fVar);
            } else {
                i3 = i3;
                arrayList3 = arrayList3;
            }
            i4 = i5;
            arrayList3 = arrayList3;
            i3 = i3;
            i2 = 1;
        }
    }
}
