package in.swiggy.android.widget.im.cross.sell.compose.factory;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.im.crossitems.data.CrossSellItemsEntity;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.k0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.ranges.IntRange;
import kotlin.ranges.r;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CrossSellItemsEntity f73467a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f73468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f73469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f73470e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h0 f73471f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f73472g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f73473h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.g f73474i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final q0 f73475j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f73476k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f73477l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q0 f73478m;
    public final e0 n;
    public boolean o;
    public boolean p;
    public boolean q;

    public c(CrossSellItemsEntity crossSellItemsEntity, AnalyticsData analyticsData, Function0 function0, HashMap map, Map map2, h0 h0Var, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.instamart.repository.g gVar, in.swiggy.android.commonsui.utils.dls.j jVar) {
        boolean z;
        map2.getClass();
        aVar.getClass();
        kVar.getClass();
        gVar.getClass();
        jVar.getClass();
        this.f73467a = crossSellItemsEntity;
        this.b = analyticsData;
        this.f73468c = function0;
        this.f73469d = map;
        this.f73470e = map2;
        this.f73471f = h0Var;
        this.f73472g = aVar;
        this.f73473h = kVar;
        this.f73474i = gVar;
        this.f73475j = kotlinx.coroutines.flow.i.a(Boolean.TRUE);
        boolean z2 = true;
        if (Intrinsics.e(map2.get(q.a(c.class)), "VARIANT_PDP")) {
            z = true;
        } else {
            Collection collectionValues = map2.values();
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator it = collectionValues.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.e((String) it.next(), "VARIANT_PDP")) {
                            z = true;
                        }
                    }
                }
            }
            z = false;
        }
        this.f73476k = z;
        Collection collectionValues2 = this.f73470e.values();
        if ((collectionValues2 instanceof Collection) && collectionValues2.isEmpty()) {
            z2 = false;
        } else {
            Iterator it2 = collectionValues2.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.e((String) it2.next(), "VARIANT_INSTAMART_SEARCH")) {
                }
            }
            z2 = false;
        }
        this.f73477l = z2;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(g());
        this.f73478m = q0VarA;
        this.n = kotlinx.coroutines.flow.i.d(q0VarA);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.n;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        String clickObjectName;
        bVar.getClass();
        if (bVar.equals(in.swiggy.android.widget.im.cross.sell.compose.kit.a.f73515a)) {
            q0 q0Var = this.f73475j;
            if (((Boolean) q0Var.getValue()).booleanValue()) {
                AnalyticsData analyticsData = this.b;
                if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
                    clickObjectName = "";
                }
                in.swiggy.android.analytics.gtm.c cVarH = h(clickObjectName);
                if (cVarH != null) {
                    this.f73472g.d(cVarH);
                }
            }
            com.airbnb.lottie.compose.a.B(!((Boolean) q0Var.getValue()).booleanValue(), q0Var, null);
            in.swiggy.android.widget.im.cross.sell.compose.kit.d dVarG = g();
            q0 q0Var2 = this.f73478m;
            q0Var2.getClass();
            q0Var2.l(null, dVarG);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:28:0x0086  */
    /* JADX WARN: Code duplicated, block: B:29:0x0088  */
    /* JADX WARN: Code duplicated, block: B:32:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0093  */
    /* JADX WARN: Code duplicated, block: B:36:0x0097  */
    /* JADX WARN: Code duplicated, block: B:37:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x009c  */
    /* JADX WARN: Code duplicated, block: B:86:0x008a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:? A[LOOP:2: B:22:0x006e->B:88:?, LOOP_END, SYNTHETIC] */
    public final in.swiggy.android.widget.im.cross.sell.compose.kit.d g() {
        in.swiggy.android.tejas.im.crossitems.data.a aVar;
        Collection collectionValues;
        Iterator it;
        boolean z;
        CrossSellItemsEntity crossSellItemsEntity = this.f73467a;
        String strK = w.k("im_cross_sell_", crossSellItemsEntity.getWidgetId());
        String title = crossSellItemsEntity.getData().getTitle();
        if (title == null) {
            title = "";
        }
        Map map = this.f73470e;
        Collection collectionValues2 = map.values();
        float f2 = 0.85f;
        if ((collectionValues2 instanceof Collection) && collectionValues2.isEmpty()) {
            collectionValues = map.values();
            if (collectionValues instanceof Collection) {
                it = collectionValues.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = this.o;
                        if (this.f73477l) {
                            if (z) {
                                f2 = 0.15f;
                            } else if (this.p) {
                                f2 = 0.5f;
                            }
                        } else if (z) {
                            f2 = 0.2f;
                        } else {
                            f2 = 0.75f;
                        }
                    } else if (Intrinsics.e((String) it.next(), "VARIANT_SPLIT_CARD_ITEM")) {
                        if (this.o) {
                            f2 = 0.15f;
                        } else {
                            f2 = 0.75f;
                        }
                    }
                }
            } else {
                it = collectionValues.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = this.o;
                        if (this.f73477l) {
                            if (z) {
                                f2 = 0.15f;
                            } else if (this.p) {
                                f2 = 0.5f;
                            }
                        } else if (z) {
                            f2 = 0.2f;
                        } else {
                            f2 = 0.75f;
                        }
                    } else if (Intrinsics.e((String) it.next(), "VARIANT_SPLIT_CARD_ITEM")) {
                        if (this.o) {
                            f2 = 0.15f;
                        } else {
                            f2 = 0.75f;
                        }
                    }
                }
            }
        } else {
            Iterator it2 = collectionValues2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    collectionValues = map.values();
                    if ((collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                        it = collectionValues.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z = this.o;
                                if (this.f73477l) {
                                    if (z) {
                                        f2 = 0.15f;
                                    } else if (this.p) {
                                        f2 = 0.5f;
                                    }
                                } else if (z) {
                                    f2 = 0.2f;
                                } else {
                                    f2 = 0.75f;
                                }
                            } else if (Intrinsics.e((String) it.next(), "VARIANT_SPLIT_CARD_ITEM")) {
                                if (this.o) {
                                    f2 = 0.15f;
                                } else {
                                    f2 = 0.75f;
                                }
                            }
                        }
                    } else {
                        z = this.o;
                        if (this.f73477l) {
                            if (z) {
                                f2 = 0.15f;
                            } else if (this.p) {
                                f2 = 0.5f;
                            }
                        } else if (z) {
                            f2 = 0.2f;
                        } else {
                            f2 = 0.75f;
                        }
                    }
                } else if (Intrinsics.e((String) it2.next(), "VARIANT_PDP")) {
                }
            }
        }
        boolean z2 = true;
        boolean z3 = !this.f73476k;
        StringBuilder sb = new StringBuilder();
        List categories = crossSellItemsEntity.getData().getCategories();
        if (categories != null) {
            int size = categories.size();
            int i2 = 0;
            while (i2 < size && i2 <= 2) {
                boolean z4 = z2;
                sb.append(((in.swiggy.android.tejas.im.crossitems.data.a) categories.get(i2)).getCategory());
                if (i2 == 2 || i2 == categories.size() - 1) {
                    sb.append(" items");
                } else {
                    sb.append(", ");
                }
                i2++;
                z2 = z4;
            }
        }
        boolean z5 = z2;
        String string = sb.toString();
        List categories2 = crossSellItemsEntity.getData().getCategories();
        int size2 = categories2 != null ? categories2.size() : 0;
        String strD = size2 > 3 ? this.f73473h.d(n.cross_sell_more_text, Integer.valueOf(size2 - 3)) : null;
        IntRange intRangeK = r.k(0, 3);
        String str = null;
        ArrayList arrayList = new ArrayList(b0.q(intRangeK, 10));
        Iterator it3 = intRangeK.iterator();
        while (((kotlin.ranges.j) it3).f87490c) {
            int iNextInt = ((k0) it3).nextInt();
            List categories3 = crossSellItemsEntity.getData().getCategories();
            String imageId = (categories3 == null || (aVar = (in.swiggy.android.tejas.im.crossitems.data.a) CollectionsKt.W(iNextInt, categories3)) == null) ? str : aVar.getImageId();
            if (imageId == null) {
                imageId = "";
            }
            arrayList.add(new in.swiggy.android.widget.im.cross.sell.compose.kit.b(imageId, imageId.length() > 0 ? z5 : false));
            str = null;
        }
        return new in.swiggy.android.widget.im.cross.sell.compose.kit.d(strK, new in.swiggy.android.widget.im.cross.sell.compose.kit.c(title, f2, z3, this.f73477l, string, strD, arrayList, kotlinx.coroutines.flow.i.d(this.f73475j)), this.f73471f);
    }

    public final in.swiggy.android.analytics.gtm.c h(String str) {
        Map mapC;
        String strM;
        String context;
        Integer position;
        String screenName;
        String str2;
        Map<String, String> extraData;
        ArrayList arrayList;
        AnalyticsData analyticsData = this.b;
        if (analyticsData == null || (extraData = analyticsData.getExtraData()) == null) {
            mapC = null;
        } else {
            mapC = new LinkedHashMap(extraData);
            String collectionId = this.f73467a.getData().getCollectionId();
            if (collectionId == null) {
                collectionId = "-";
            }
            mapC.put("collectionId", collectionId);
            HashMap map = this.f73469d;
            if (map != null) {
                mapC.putAll(map);
            }
            Function0 function0 = this.f73468c;
            if (function0 != null && (arrayList = (ArrayList) function0.invoke()) != null) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                mapC.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList));
            }
        }
        if (mapC == null || (str2 = (String) mapC.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY)) == null || (strM = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.m(str2)) == null) {
            strM = "-";
        }
        String str3 = (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) ? "-" : screenName;
        String str4 = this.f73474i.a().f53999a;
        String str5 = str4 == null ? strM : str4;
        int iIntValue = (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 9999 : position.intValue();
        String str6 = (analyticsData == null || (context = analyticsData.getContext()) == null) ? "-" : context;
        if (mapC == null) {
            mapC = kotlin.collections.p0.c();
        }
        return this.f73472g.s(str3, str, str5, iIntValue, str6, mapC);
    }

    public final void i() {
        String impressionObjectName;
        if (this.q) {
            return;
        }
        this.q = true;
        AnalyticsData analyticsData = this.b;
        if (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
            impressionObjectName = "";
        }
        in.swiggy.android.analytics.gtm.c cVarH = h(impressionObjectName);
        if (cVarH != null) {
            this.f73472g.a(cVarH);
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        i();
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        i();
    }
}
