package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u0000 ,2\u00020\u0001:\u0001\u0010R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0004\u001a\u0004\b\u001d\u0010\u0006R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010(\u001a\u0004\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/h;", "", "", "menuItemId", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "", "quantity", "Ljava/lang/Integer;", "g", "()Ljava/lang/Integer;", "", "Lin/swiggy/android/tejas/oldapi/models/cart/f;", "addons", "Ljava/util/List;", "a", "()Ljava/util/List;", "Lin/swiggy/android/tejas/oldapi/models/cart/g;", "variants", "h", "", "disableIncreaseQty", "Z", "c", "()Z", "itemLimitReachedMenuMessage", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "itemLimitReachedMessage", "e", "Lin/swiggy/android/tejas/oldapi/models/cart/t;", "dealsMessageInfo", "Lin/swiggy/android/tejas/oldapi/models/cart/t;", "b", "()Lin/swiggy/android/tejas/oldapi/models/cart/t;", "inStock", "I", "getInStock", "()I", "Lin/swiggy/android/tejas/oldapi/models/cart/w;", "itemOrderabilityStatus", "Lin/swiggy/android/tejas/oldapi/models/cart/w;", "getItemOrderabilityStatus", "()Lin/swiggy/android/tejas/oldapi/models/cart/w;", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class h {

    @NotNull
    private static final String ORDERABLE_STATUS = "ORDERABLE";

    @SerializedName("menu_item_id")
    private final String menuItemId = null;

    @SerializedName("quantity")
    private final Integer quantity = null;

    @SerializedName("addons")
    private final List<f> addons = null;

    @SerializedName("variants")
    private final List<g> variants = null;

    @SerializedName("disable_increase_qty")
    private final boolean disableIncreaseQty = false;

    @SerializedName("item_limit_reached_menu_message")
    private final String itemLimitReachedMenuMessage = null;

    @SerializedName("item_limit_reached_message")
    private final String itemLimitReachedMessage = null;

    @SerializedName("deals_message_info")
    private final t dealsMessageInfo = null;

    @SerializedName("in_stock")
    private final int inStock = 1;

    @SerializedName("item_orderability_status")
    private final w itemOrderabilityStatus = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getAddons() {
        return this.addons;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final t getDealsMessageInfo() {
        return this.dealsMessageInfo;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getDisableIncreaseQty() {
        return this.disableIncreaseQty;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getItemLimitReachedMenuMessage() {
        return this.itemLimitReachedMenuMessage;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getItemLimitReachedMessage() {
        return this.itemLimitReachedMessage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.menuItemId, hVar.menuItemId) && Intrinsics.e(this.quantity, hVar.quantity) && Intrinsics.e(this.addons, hVar.addons) && Intrinsics.e(this.variants, hVar.variants) && this.disableIncreaseQty == hVar.disableIncreaseQty && Intrinsics.e(this.itemLimitReachedMenuMessage, hVar.itemLimitReachedMenuMessage) && Intrinsics.e(this.itemLimitReachedMessage, hVar.itemLimitReachedMessage) && Intrinsics.e(this.dealsMessageInfo, hVar.dealsMessageInfo) && this.inStock == hVar.inStock && Intrinsics.e(this.itemOrderabilityStatus, hVar.itemOrderabilityStatus);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getMenuItemId() {
        return this.menuItemId;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final List getVariants() {
        return this.variants;
    }

    public final int hashCode() {
        String str = this.menuItemId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.quantity;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<f> list = this.addons;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<g> list2 = this.variants;
        int iC = defpackage.w.c((iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31, 31, this.disableIncreaseQty);
        String str2 = this.itemLimitReachedMenuMessage;
        int iHashCode4 = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.itemLimitReachedMessage;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        t tVar = this.dealsMessageInfo;
        int iB = androidx.camera.camera2.internal.l.b(this.inStock, (iHashCode5 + (tVar == null ? 0 : tVar.hashCode())) * 31, 31);
        w wVar = this.itemOrderabilityStatus;
        return iB + (wVar != null ? wVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.menuItemId;
        Integer num = this.quantity;
        List<f> list = this.addons;
        List<g> list2 = this.variants;
        boolean z = this.disableIncreaseQty;
        String str2 = this.itemLimitReachedMenuMessage;
        String str3 = this.itemLimitReachedMessage;
        t tVar = this.dealsMessageInfo;
        int i2 = this.inStock;
        w wVar = this.itemOrderabilityStatus;
        StringBuilder sbM = com.appsflyer.internal.k.m("CartMenuItems(menuItemId=", str, ", quantity=", ", addons=", num);
        com.google.android.gms.internal.ads.a.y(sbM, list, ", variants=", list2, ", disableIncreaseQty=");
        androidx.compose.ui.unit.a.B(sbM, z, ", itemLimitReachedMenuMessage=", str2, ", itemLimitReachedMessage=");
        sbM.append(str3);
        sbM.append(", dealsMessageInfo=");
        sbM.append(tVar);
        sbM.append(", inStock=");
        sbM.append(i2);
        sbM.append(", itemOrderabilityStatus=");
        sbM.append(wVar);
        sbM.append(")");
        return sbM.toString();
    }
}
