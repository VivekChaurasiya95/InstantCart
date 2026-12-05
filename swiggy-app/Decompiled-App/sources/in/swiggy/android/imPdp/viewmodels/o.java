package in.swiggy.android.imPdp.viewmodels;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class o implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52927a;
    public final /* synthetic */ u b;

    public /* synthetic */ o(u uVar, int i2) {
        this.f52927a = i2;
        this.b = uVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String itemId;
        in.swiggy.android.tejas.im.feature.k kVar;
        HashMap map;
        String itemId2;
        int i2 = this.f52927a;
        String strC = null;
        String str = "";
        u uVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.tejas.im.feature.k kVar2 = (in.swiggy.android.tejas.im.feature.k) obj;
                kVar2.getClass();
                ((String) obj2).getClass();
                u.G4(uVar, kVar2);
                break;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (!((Boolean) obj2).booleanValue()) {
                    ArrayList<in.swiggy.android.mvvm.base.a> arrayList = uVar.Y2;
                    Variation variationP4 = uVar.p4();
                    if (variationP4 != null && (itemId = variationP4.getItemId()) != null) {
                        str = itemId;
                    }
                    try {
                        Pair pair = new Pair("itemId", str);
                        in.swiggy.android.instamart.repository.k kVarR4 = uVar.r4();
                        StoreType storeType = StoreType.PRIMARY;
                        String strF = kVarR4.f(storeType);
                        if (strF == null) {
                            strF = uVar.q4(storeType);
                        }
                        Pair pair2 = new Pair("storeId", strF);
                        in.swiggy.android.instamart.repository.k kVarR5 = uVar.r4();
                        StoreType storeType2 = StoreType.SECONDARY;
                        String strF2 = kVarR5.f(storeType2);
                        if (strF2 == null) {
                            strF2 = uVar.q4(storeType2);
                        }
                        strC = in.swiggy.android.tejas.commons.utils.a.a().c(p0.i(pair, pair2, new Pair("secondaryStoreId", strF2)));
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.g(e2.getMessage());
                    }
                    String str2 = strC;
                    HashMap map2 = new HashMap();
                    ArrayList arrayList2 = uVar.Y1;
                    if (arrayList2 != null) {
                        x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, arrayList2, map2, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
                    }
                    map2.put("bl", "IM");
                    map2.put("fullScreen", String.valueOf(uVar.m3));
                    in.swiggy.android.analytics.gtm.c cVarS = uVar.k().s("store-item-view-instamart", "click-view-product-details", "-", 9999, str2, map2);
                    if (cVarS != null) {
                        uVar.k().d(cVarS);
                    }
                    if (zBooleanValue) {
                        for (in.swiggy.android.mvvm.base.a aVar : arrayList) {
                            if (aVar instanceof in.swiggy.android.instamart_widgets_kit.pdp.b) {
                                ((in.swiggy.android.instamart_widgets_kit.pdp.b) aVar).M0();
                            }
                        }
                        uVar.u4().addAll(arrayList);
                    } else {
                        uVar.u4().removeAll(CollectionsKt.I0(arrayList));
                    }
                    break;
                } else if (uVar.o == null || (kVar = uVar.Q4) == null) {
                    u.F4(uVar, 7);
                } else {
                    u.G4(uVar, kVar);
                }
                break;
            default:
                String str3 = (String) obj;
                String str4 = (String) obj2;
                str3.getClass();
                str4.getClass();
                HashMap map3 = uVar.X1;
                if (map3 != null) {
                    map3.put("fullScreen", String.valueOf(uVar.m3));
                    Variation variationP5 = uVar.p4();
                    if (variationP5 != null && (itemId2 = variationP5.getItemId()) != null) {
                        str = itemId2;
                    }
                    map3.put("itemId", str);
                    map3.put(EntityTileTextContainer.TITLE, str4);
                    map = map3;
                } else {
                    map = null;
                }
                uVar.k().d(uVar.k().i("store-item-view-instamart", str3, "-", "-", "-", map));
                break;
        }
        return Unit.f87273a;
    }
}
