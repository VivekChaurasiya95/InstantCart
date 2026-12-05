package in.swiggy.android.docombinedinventory.ui;

import android.view.View;
import androidx.compose.foundation.lazy.staggeredgrid.j;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dovoucher.models.VoucherItemKt;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DealCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.Instructions;
import in.swiggy.android.swiggylynx.plugin.dinersCart.g;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartItem;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartItemMeta;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.Slot;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.Subtitle;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.Ticket;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.android.tejas.feature.restaurant.model.ActionType;
import in.swiggy.dls.common_component_kit.model.e;
import in.swiggy.dls.common_component_kit.model.l;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.h;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45724a;
    public final /* synthetic */ CombinedInventoryFragment b;

    public /* synthetic */ a(CombinedInventoryFragment combinedInventoryFragment, int i2) {
        this.f45724a = i2;
        this.b = combinedInventoryFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        Integer num;
        String str2;
        String str3;
        String str4;
        Object obj2;
        String str5;
        String str6;
        in.swiggy.android.tejas.feature.listing.cta.model.a aVar;
        in.swiggy.android.tejas.feature.restaurant.model.a aVarA;
        int i2 = this.f45724a;
        CombinedInventoryFragment combinedInventoryFragment = this.b;
        switch (i2) {
            case 0:
                String str7 = (String) obj;
                int i3 = CombinedInventoryFragment.e1;
                View view = combinedInventoryFragment.getView();
                str7.getClass();
                new j(view, new l(16.0f, b.DEFAULT_ASPECT_RATIO, 16.0f, 200.0f), -1).P(str7);
                return Unit.f87273a;
            default:
                int i4 = CombinedInventoryFragment.e1;
                if (!((Boolean) obj).booleanValue()) {
                    return Unit.f87273a;
                }
                in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.l lVar = (in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.l) ((in.swiggy.android.docombinedinventory.viewmodels.a) combinedInventoryFragment.u1()).X.b;
                String str8 = "";
                if (((lVar == null || (aVar = lVar.f45817d) == null || (aVarA = aVar.a()) == null) ? null : aVarA.e()) != ActionType.ACTION_TYPE_LOGIN) {
                    in.swiggy.android.discovery.services.b bVar = combinedInventoryFragment.c0;
                    if (bVar == null) {
                        Intrinsics.l("clickNavigatorService");
                        throw null;
                    }
                    String str9 = ((in.swiggy.android.docombinedinventory.viewmodels.a) combinedInventoryFragment.u1()).F;
                    in.swiggy.android.docombinedinventory.viewmodels.a aVar2 = (in.swiggy.android.docombinedinventory.viewmodels.a) combinedInventoryFragment.u1();
                    dagger.a aVar3 = aVar2.f45744e;
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar4 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                    int iF = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f();
                    c cVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82586c;
                    String str10 = cVar != null ? cVar.f82532c : null;
                    String str11 = cVar != null ? cVar.f82533d : null;
                    Integer numValueOf = cVar != null ? Integer.valueOf(cVar.f82534e) : null;
                    e eVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82587d;
                    String str12 = eVar != null ? eVar.f79631j : null;
                    if (eVar == null || (str = eVar.f79623a) == null) {
                        str = "";
                    }
                    h hVarE = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.e(str);
                    Integer numValueOf2 = hVarE != null ? Integer.valueOf(hVarE.f82559a) : null;
                    String str13 = hVarE != null ? hVarE.f82560c : null;
                    String str14 = "";
                    String str15 = cVar != null ? cVar.b : null;
                    if (!StringsKt.T(str) && hVarE == null) {
                        in.swiggy.android.analytics.newrelic.b bVarU3 = aVar2.U3();
                        String str16 = aVar2.u;
                        str16.getClass();
                        bVarU3.a("dineout_deal_cart_rx_deal_mismatch", p0.i(new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, str16), new Pair("offerId", str), new Pair("itemId", str16 + "-" + str), new Pair("mismatchReason", "OFFER_NOT_IN_CURRENT_SLOT"), new Pair("source", "combined_inventory_proceed")));
                        ((in.swiggy.android.docart.persistance.a) ((g) aVar3.get())).a("TABLE_RESERVATION_CART");
                    }
                    try {
                        if (StringsKt.T(str) || hVarE == null) {
                            num = numValueOf2;
                            str2 = str13;
                            str3 = str12;
                            str4 = str10;
                            obj2 = "source";
                            str5 = str;
                        } else {
                            Long lValueOf = str11 != null ? Long.valueOf(Long.parseLong(str11)) : null;
                            String str17 = hVarE.f82564g;
                            String str18 = hVarE.f82560c;
                            Float f2 = hVarE.f82563f;
                            Integer numValueOf3 = f2 != null ? Integer.valueOf((int) f2.floatValue()) : null;
                            try {
                                Integer num2 = numValueOf;
                                str2 = str13;
                                num = numValueOf2;
                                try {
                                    numValueOf2 = num;
                                    try {
                                        Long l2 = lValueOf;
                                        str3 = str12;
                                        str4 = str10;
                                        obj2 = "source";
                                        str5 = str;
                                        try {
                                            Slot slot = new Slot(numValueOf2, l2, str4, o0.b(new Pair(str, new Ticket(num, num2, str18, (Integer) null, numValueOf3, str17, (Subtitle) null, 72, (DefaultConstructorMarker) null))), num2, str15);
                                            num = numValueOf2;
                                            try {
                                                CartItemMeta cartItemMeta = new CartItemMeta((Integer) null, slot, (String) null, (Integer) null, (String) null, 29, (DefaultConstructorMarker) null);
                                                String str19 = aVar2.u;
                                                if (str3 != null) {
                                                    str14 = str3;
                                                }
                                                DealCartData dealCartData = new DealCartData(str19, (String) null, str14, (String) null, z.c(new CartItem((String) null, str19 + "-" + str5, cartItemMeta, Integer.valueOf(iF), (Integer) null, (Integer) null, (Boolean) null, VoucherItemKt.DINEOUT, (String) null, (String) null, (List) null, (List) null, (Instructions) null, (String) null, (Integer) null, (Double) null, (String) null, 130929, (DefaultConstructorMarker) null)), (String) null, aVar2.w, aVar2.v, 42, (DefaultConstructorMarker) null);
                                                in.swiggy.android.docart.persistance.a aVar5 = (in.swiggy.android.docart.persistance.a) ((g) aVar3.get());
                                                aVar5.getClass();
                                                aVar5.d("TABLE_RESERVATION_CART", dealCartData);
                                            } catch (Exception unused) {
                                                aVar2.U3().a("combined_inventory_local_cart_exception", aVar2.T3());
                                            }
                                        } catch (Exception unused2) {
                                            num = numValueOf2;
                                        }
                                    } catch (Exception unused3) {
                                        num = numValueOf2;
                                        str3 = str12;
                                        str4 = str10;
                                        obj2 = "source";
                                        str5 = str;
                                        aVar2.U3().a("combined_inventory_local_cart_exception", aVar2.T3());
                                        bVar.a(str9, p0.e(new Pair("count", Integer.valueOf(iF)), new Pair("dealCategory", str3), new Pair("dealPrice", null), new Pair("groupName", str4), new Pair("id", num), new Pair("itemId", str5), new Pair("name", str2), new Pair("reservationTime", str11), new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, aVar2.u), new Pair(obj2, aVar2.s), new Pair("buyDeal", Boolean.TRUE), new Pair("state", "TABLE_RESERVATION_CART")));
                                        return Unit.f87273a;
                                    }
                                } catch (Exception unused4) {
                                    obj2 = "source";
                                    str5 = str;
                                    str3 = str12;
                                    str4 = str10;
                                }
                            } catch (Exception unused5) {
                                str2 = str13;
                            }
                        }
                    } catch (Exception unused6) {
                        num = numValueOf2;
                        str2 = str13;
                    }
                    bVar.a(str9, p0.e(new Pair("count", Integer.valueOf(iF)), new Pair("dealCategory", str3), new Pair("dealPrice", null), new Pair("groupName", str4), new Pair("id", num), new Pair("itemId", str5), new Pair("name", str2), new Pair("reservationTime", str11), new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, aVar2.u), new Pair(obj2, aVar2.s), new Pair("buyDeal", Boolean.TRUE), new Pair("state", "TABLE_RESERVATION_CART")));
                    break;
                } else {
                    in.swiggy.android.docombinedinventory.viewmodels.a aVar6 = (in.swiggy.android.docombinedinventory.viewmodels.a) combinedInventoryFragment.u1();
                    aVar6.C = true;
                    c cVar2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82586c;
                    if (cVar2 != null && (str6 = cVar2.f82533d) != null) {
                        str8 = str6;
                    }
                    aVar6.D = str8;
                    in.swiggy.android.discovery.services.b bVar2 = combinedInventoryFragment.c0;
                    if (bVar2 == null) {
                        Intrinsics.l("clickNavigatorService");
                        throw null;
                    }
                    bVar2.f42381a.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.interfaces.c.f57134a));
                }
                return Unit.f87273a;
        }
    }
}
