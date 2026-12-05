package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.content.SharedPreferences;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c2 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74173a = 0;
    public final /* synthetic */ h2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f74174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f74175d;

    public /* synthetic */ c2(StealDealItemV3ViewModel$ReXPreselectTooltipKind stealDealItemV3ViewModel$ReXPreselectTooltipKind, h2 h2Var, String str) {
        this.f74175d = stealDealItemV3ViewModel$ReXPreselectTooltipKind;
        this.b = h2Var;
        this.f74174c = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String itemId;
        String strValueOf;
        String str;
        String str2;
        String context;
        String str3;
        Map<String, String> extraData;
        Price price;
        Price price2;
        String value;
        int i2 = this.f74173a;
        String str4 = this.f74174c;
        Object obj2 = this.f74175d;
        h2 h2Var = this.b;
        switch (i2) {
            case 0:
                StealDealItemV3ViewModel$ReXPreselectTooltipKind stealDealItemV3ViewModel$ReXPreselectTooltipKind = (StealDealItemV3ViewModel$ReXPreselectTooltipKind) obj2;
                ToolTipTargetData toolTipTargetData = (ToolTipTargetData) obj;
                toolTipTargetData.getClass();
                if (stealDealItemV3ViewModel$ReXPreselectTooltipKind == StealDealItemV3ViewModel$ReXPreselectTooltipKind.AWARENESS) {
                    h2Var.u2 = true;
                }
                SharedPreferences.Editor editorEdit = h2Var.i2.f74131i.edit();
                editorEdit.putBoolean(str4, true);
                editorEdit.apply();
                Function1 function1 = h2Var.P;
                if (function1 != null) {
                    function1.invoke(new in.swiggy.android.widget.instamart.item.kit.e(toolTipTargetData));
                }
                break;
            default:
                Set set = (Set) obj2;
                if (((Boolean) obj).booleanValue() && h2Var.G2()) {
                    boolean zContains = set.contains(str4);
                    int size = set.contains(str4) ? set.size() - 1 : set.size() + 1;
                    AnalyticsData analyticsData = h2Var.f2;
                    String str5 = !zContains ? "click-item-select" : "click-item-deselect";
                    String str6 = h2Var.H;
                    String str7 = (analyticsData == null || (value = analyticsData.getValue()) == null) ? "-" : value;
                    String strValueOf2 = String.valueOf(h2Var.f74183i.f74366c);
                    Variation variation = (Variation) CollectionsKt.firstOrNull(h2Var.d2.getVariations());
                    if (variation == null || (itemId = variation.getItemId()) == null) {
                        itemId = "-";
                    }
                    double discounted = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                    double actual = (variation == null || (price2 = variation.getPrice()) == null) ? 0.0d : price2.getActual();
                    if (variation != null && (price = variation.getPrice()) != null) {
                        discounted = price.getDiscounted();
                    }
                    in.swiggy.android.imCart.e0 cart = h2Var.f74179e.getCart();
                    if (cart instanceof in.swiggy.android.imCart.c0) {
                        Iterator it = ((in.swiggy.android.imCart.c0) cart).f52017a.b.iterator();
                        int i3 = 0;
                        while (it.hasNext()) {
                            i3 += ((in.swiggy.android.imCart.data.l) it.next()).f52280i;
                        }
                        strValueOf = String.valueOf(i3);
                    } else {
                        strValueOf = "0";
                    }
                    if (analyticsData == null || (extraData = analyticsData.getExtraData()) == null || (str2 = extraData.get("sla")) == null) {
                        str = "-";
                        str2 = str;
                    } else {
                        str = "-";
                    }
                    LinkedHashMap linkedHashMapI = kotlin.collections.p0.i(new Pair("campaignName", "RS_X_DEAL"), new Pair("itemId", itemId), new Pair("items_selected_num", String.valueOf(size)), new Pair("item_price", String.valueOf(actual)), new Pair("offer_price", String.valueOf(discounted)), new Pair("cartValue", strValueOf), new Pair("sla", str2), new Pair("bl", "IM"), new Pair("itemWidgetType", h2Var.j2.name()), new Pair("isLoggedIn", String.valueOf(((in.swiggy.android.repositories.saveablecontexts.f) h2Var.i2.C).T())));
                    Map map = h2Var.I;
                    if (map != null && (str3 = (String) map.get("pathwayTabVal")) != null) {
                        linkedHashMapI.put("pathwayTabVal", str3);
                    }
                    h2Var.G.d(h2Var.G.i(str6, str5, str7, strValueOf2, (analyticsData == null || (context = analyticsData.getContext()) == null) ? str : context, linkedHashMapI));
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ c2(h2 h2Var, Set set, String str) {
        this.b = h2Var;
        this.f74175d = set;
        this.f74174c = str;
    }
}
