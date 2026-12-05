package in.swiggy.android.tejas.feature.home.model;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.DealTransformer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u0000 -2\u00020\u0001:\u0001.R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006R\u001a\u0010\u0014\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001a\u0010\u0016\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006R\u001a\u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u001a\u0010 \u001a\u00020\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u001a\u0010&\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u0004\u001a\u0004\b'\u0010\u0006R\u001a\u0010)\u001a\u00020(8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lin/swiggy/android/tejas/feature/home/model/k;", "", "", "skuId", "Ljava/lang/String;", "getSkuId", "()Ljava/lang/String;", "name", "getName", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "getDescription", "imageId", "getImageId", "", "showOutOfStock", "Z", "getShowOutOfStock", "()Z", "maxQuantityMessage", "getMaxQuantityMessage", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "getRestaurantId", EntityTileTextContainer.RX_NAME, "getRestaurantName", "", "price", "F", "getPrice", "()F", DealTransformer.BASE_PRICE, "getBasePrice", "", "maxQuantityAllowed", "I", "getMaxQuantityAllowed", "()I", "type", "getType", "serviceability", "getServiceability", "Lin/swiggy/android/tejas/feature/home/model/a;", "availability", "Lin/swiggy/android/tejas/feature/home/model/a;", "getAvailability", "()Lin/swiggy/android/tejas/feature/home/model/a;", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class k {
    public static final int EGG = 3;
    public static final int NON_VEG = 2;

    @NotNull
    public static final String OTHER = "OTHER";

    @NotNull
    public static final String SERVICEABLE = "SERVICEABLE";
    public static final int UNRECOGNIZED = 4;

    @NotNull
    public static final String UNSERVICEABLE = "UNSERVICEABLE";
    public static final int VEG = 1;

    @SerializedName("availability")
    @NotNull
    private final a availability;

    @SerializedName(DealTransformer.BASE_PRICE)
    private final float basePrice;

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    @NotNull
    private final String description;

    @SerializedName("imageId")
    @NotNull
    private final String imageId;

    @SerializedName("maxQuantityAllowed")
    private final int maxQuantityAllowed;

    @SerializedName("maxQuantityMessage")
    @NotNull
    private final String maxQuantityMessage;

    @SerializedName("name")
    @NotNull
    private final String name;

    @SerializedName("price")
    private final float price;

    @SerializedName(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID)
    @NotNull
    private final String restaurantId;

    @SerializedName(EntityTileTextContainer.RX_NAME)
    @NotNull
    private final String restaurantName;

    @SerializedName("serviceability")
    @NotNull
    private final String serviceability;

    @SerializedName("showOutOfStock")
    private final boolean showOutOfStock;

    @SerializedName("skuId")
    @NotNull
    private final String skuId;

    @SerializedName("type")
    private final int type;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.skuId, kVar.skuId) && Intrinsics.e(this.name, kVar.name) && Intrinsics.e(this.description, kVar.description) && Intrinsics.e(this.imageId, kVar.imageId) && this.showOutOfStock == kVar.showOutOfStock && Intrinsics.e(this.maxQuantityMessage, kVar.maxQuantityMessage) && Intrinsics.e(this.restaurantId, kVar.restaurantId) && Intrinsics.e(this.restaurantName, kVar.restaurantName) && Float.compare(this.price, kVar.price) == 0 && Float.compare(this.basePrice, kVar.basePrice) == 0 && this.maxQuantityAllowed == kVar.maxQuantityAllowed && this.type == kVar.type && Intrinsics.e(this.serviceability, kVar.serviceability) && Intrinsics.e(this.availability, kVar.availability);
    }

    public final int hashCode() {
        return this.availability.hashCode() + w.b(androidx.camera.camera2.internal.l.b(this.type, androidx.camera.camera2.internal.l.b(this.maxQuantityAllowed, a1.c(this.basePrice, a1.c(this.price, w.b(w.b(w.b(w.c(w.b(w.b(w.b(this.skuId.hashCode() * 31, 31, this.name), 31, this.description), 31, this.imageId), 31, this.showOutOfStock), 31, this.maxQuantityMessage), 31, this.restaurantId), 31, this.restaurantName), 31), 31), 31), 31), 31, this.serviceability);
    }

    public final String toString() {
        String str = this.skuId;
        String str2 = this.name;
        String str3 = this.description;
        String str4 = this.imageId;
        boolean z = this.showOutOfStock;
        String str5 = this.maxQuantityMessage;
        String str6 = this.restaurantId;
        String str7 = this.restaurantName;
        float f2 = this.price;
        float f3 = this.basePrice;
        int i2 = this.maxQuantityAllowed;
        int i3 = this.type;
        String str8 = this.serviceability;
        a aVar = this.availability;
        StringBuilder sbW = w.w("ItemPop(skuId=", str, ", name=", str2, ", description=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", imageId=", str4, ", showOutOfStock=");
        androidx.compose.ui.unit.a.B(sbW, z, ", maxQuantityMessage=", str5, ", restaurantId=");
        androidx.compose.ui.unit.a.z(sbW, str6, ", restaurantName=", str7, ", price=");
        com.google.android.gms.internal.ads.a.x(sbW, f2, ", basePrice=", f3, ", maxQuantityAllowed=");
        androidx.camera.camera2.internal.l.B(i2, i3, ", type=", ", serviceability=", sbW);
        sbW.append(str8);
        sbW.append(", availability=");
        sbW.append(aVar);
        sbW.append(")");
        return sbW.toString();
    }
}
