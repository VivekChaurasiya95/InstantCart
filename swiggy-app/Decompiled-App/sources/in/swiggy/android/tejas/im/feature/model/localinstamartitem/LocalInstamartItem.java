package in.swiggy.android.tejas.im.feature.model.localinstamartitem;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\b\u0087\b\u0018\u0000 J2\u00020\u0001:\u0002KJBu\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0014B\u008b\u0001\b\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0013\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001aJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001aJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001aJ\u0010\u0010!\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b'\u0010&J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001aJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u001aJ\u0090\u0001\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b,\u0010\u001aJ\u0010\u0010-\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b-\u0010\u001cJ\u001a\u0010/\u001a\u00020\u000e2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b/\u00100J'\u00109\u001a\u0002062\u0006\u00101\u001a\u00020\u00002\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u000204H\u0001¢\u0006\u0004\b7\u00108R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010:\u001a\u0004\b;\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010<\u001a\u0004\b=\u0010\u001cR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010:\u001a\u0004\b>\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010:\u001a\u0004\b?\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010:\u001a\u0004\b@\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010:\u001a\u0004\bA\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010B\u001a\u0004\bC\u0010\"R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010D\u001a\u0004\bE\u0010$R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010F\u001a\u0004\bG\u0010&R\u001a\u0010\u0010\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010F\u001a\u0004\b\u0010\u0010&R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010:\u001a\u0004\bH\u0010\u001aR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010:\u001a\u0004\bI\u0010\u001a¨\u0006L"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartItem;", "", "", "type", "", "quantity", "itemId", "productId", "spin", "storeId", "", "price", "Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartVariation;", "variation", "", "freebie", "isGiftBag", "itemType", "adTrackingId", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartVariation;ZZLjava/lang/String;Ljava/lang/String;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartVariation;ZZLjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "component5", "component6", "component7", "()D", "component8", "()Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartVariation;", "component9", "()Z", "component10", "component11", "component12", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartVariation;ZZLjava/lang/String;Ljava/lang/String;)Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartItem;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartItem;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getType", "I", "getQuantity", "getItemId", "getProductId", "getSpin", "getStoreId", "D", "getPrice", "Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartVariation;", "getVariation", "Z", "getFreebie", "getItemType", "getAdTrackingId", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class LocalInstamartItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("adTrackingId")
    private final String adTrackingId;

    @SerializedName("freebie")
    private final boolean freebie;

    @SerializedName("isGiftBag")
    private final boolean isGiftBag;

    @SerializedName("itemId")
    @NotNull
    private final String itemId;

    @SerializedName("itemType")
    private final String itemType;

    @SerializedName("price")
    private final double price;

    @SerializedName("productId")
    @NotNull
    private final String productId;

    @SerializedName("quantity")
    private final int quantity;

    @SerializedName("spin")
    private final String spin;

    @SerializedName("storeId")
    private final String storeId;

    @SerializedName("type")
    @NotNull
    private final String type;

    @SerializedName("variation")
    @NotNull
    private final LocalInstamartVariation variation;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartItem;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return LocalInstamartItem$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ LocalInstamartItem(int i2, String str, int i3, String str2, String str3, String str4, String str5, double d2, LocalInstamartVariation localInstamartVariation, boolean z, boolean z2, String str6, String str7, u1 u1Var) {
        if (1007 != (i2 & 1007)) {
            a2.b(i2, 1007, LocalInstamartItem$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.type = str;
        this.quantity = i3;
        this.itemId = str2;
        this.productId = str3;
        if ((i2 & 16) == 0) {
            this.spin = null;
        } else {
            this.spin = str4;
        }
        this.storeId = str5;
        this.price = d2;
        this.variation = localInstamartVariation;
        this.freebie = z;
        this.isGiftBag = z2;
        if ((i2 & 1024) == 0) {
            this.itemType = null;
        } else {
            this.itemType = str6;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.adTrackingId = null;
        } else {
            this.adTrackingId = str7;
        }
    }

    public static /* synthetic */ LocalInstamartItem copy$default(LocalInstamartItem localInstamartItem, String str, int i2, String str2, String str3, String str4, String str5, double d2, LocalInstamartVariation localInstamartVariation, boolean z, boolean z2, String str6, String str7, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = localInstamartItem.type;
        }
        return localInstamartItem.copy(str, (i3 & 2) != 0 ? localInstamartItem.quantity : i2, (i3 & 4) != 0 ? localInstamartItem.itemId : str2, (i3 & 8) != 0 ? localInstamartItem.productId : str3, (i3 & 16) != 0 ? localInstamartItem.spin : str4, (i3 & 32) != 0 ? localInstamartItem.storeId : str5, (i3 & 64) != 0 ? localInstamartItem.price : d2, (i3 & 128) != 0 ? localInstamartItem.variation : localInstamartVariation, (i3 & 256) != 0 ? localInstamartItem.freebie : z, (i3 & 512) != 0 ? localInstamartItem.isGiftBag : z2, (i3 & 1024) != 0 ? localInstamartItem.itemType : str6, (i3 & Barcode.FORMAT_PDF417) != 0 ? localInstamartItem.adTrackingId : str7);
    }

    public static final /* synthetic */ void write$Self$tejas(LocalInstamartItem self, b output, SerialDescriptor serialDesc) {
        output.z(serialDesc, 0, self.type);
        output.u(1, self.quantity, serialDesc);
        output.z(serialDesc, 2, self.itemId);
        output.z(serialDesc, 3, self.productId);
        if (output.o(serialDesc) || self.spin != null) {
            output.i(serialDesc, 4, z1.f88597a, self.spin);
        }
        z1 z1Var = z1.f88597a;
        output.i(serialDesc, 5, z1Var, self.storeId);
        output.E(serialDesc, 6, self.price);
        output.C(serialDesc, 7, LocalInstamartVariation$$serializer.INSTANCE, self.variation);
        output.y(serialDesc, 8, self.freebie);
        output.y(serialDesc, 9, self.isGiftBag);
        if (output.o(serialDesc) || self.itemType != null) {
            output.i(serialDesc, 10, z1Var, self.itemType);
        }
        if (!output.o(serialDesc) && self.adTrackingId == null) {
            return;
        }
        output.i(serialDesc, 11, z1Var, self.adTrackingId);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsGiftBag() {
        return this.isGiftBag;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getItemType() {
        return this.itemType;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getAdTrackingId() {
        return this.adTrackingId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSpin() {
        return this.spin;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStoreId() {
        return this.storeId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getPrice() {
        return this.price;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final LocalInstamartVariation getVariation() {
        return this.variation;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getFreebie() {
        return this.freebie;
    }

    @NotNull
    public final LocalInstamartItem copy(@NotNull String type, int quantity, @NotNull String itemId, @NotNull String productId, String spin, String storeId, double price, @NotNull LocalInstamartVariation variation, boolean freebie, boolean isGiftBag, String itemType, String adTrackingId) {
        type.getClass();
        itemId.getClass();
        productId.getClass();
        variation.getClass();
        return new LocalInstamartItem(type, quantity, itemId, productId, spin, storeId, price, variation, freebie, isGiftBag, itemType, adTrackingId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalInstamartItem)) {
            return false;
        }
        LocalInstamartItem localInstamartItem = (LocalInstamartItem) other;
        return Intrinsics.e(this.type, localInstamartItem.type) && this.quantity == localInstamartItem.quantity && Intrinsics.e(this.itemId, localInstamartItem.itemId) && Intrinsics.e(this.productId, localInstamartItem.productId) && Intrinsics.e(this.spin, localInstamartItem.spin) && Intrinsics.e(this.storeId, localInstamartItem.storeId) && Double.compare(this.price, localInstamartItem.price) == 0 && Intrinsics.e(this.variation, localInstamartItem.variation) && this.freebie == localInstamartItem.freebie && this.isGiftBag == localInstamartItem.isGiftBag && Intrinsics.e(this.itemType, localInstamartItem.itemType) && Intrinsics.e(this.adTrackingId, localInstamartItem.adTrackingId);
    }

    public final String getAdTrackingId() {
        return this.adTrackingId;
    }

    public final boolean getFreebie() {
        return this.freebie;
    }

    @NotNull
    public final String getItemId() {
        return this.itemId;
    }

    public final String getItemType() {
        return this.itemType;
    }

    public final double getPrice() {
        return this.price;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final String getSpin() {
        return this.spin;
    }

    public final String getStoreId() {
        return this.storeId;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final LocalInstamartVariation getVariation() {
        return this.variation;
    }

    public int hashCode() {
        int iB = w.b(w.b(l.b(this.quantity, this.type.hashCode() * 31, 31), 31, this.itemId), 31, this.productId);
        String str = this.spin;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.storeId;
        int iC = w.c(w.c((this.variation.hashCode() + a1.b(this.price, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31)) * 31, 31, this.freebie), 31, this.isGiftBag);
        String str3 = this.itemType;
        int iHashCode2 = (iC + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.adTrackingId;
        return iHashCode2 + (str4 != null ? str4.hashCode() : 0);
    }

    public final boolean isGiftBag() {
        return this.isGiftBag;
    }

    @NotNull
    public String toString() {
        String str = this.type;
        int i2 = this.quantity;
        String str2 = this.itemId;
        String str3 = this.productId;
        String str4 = this.spin;
        String str5 = this.storeId;
        double d2 = this.price;
        LocalInstamartVariation localInstamartVariation = this.variation;
        boolean z = this.freebie;
        boolean z2 = this.isGiftBag;
        String str6 = this.itemType;
        String str7 = this.adTrackingId;
        StringBuilder sbR = androidx.activity.a.r(i2, "LocalInstamartItem(type=", str, ", quantity=", ", itemId=");
        androidx.compose.ui.unit.a.z(sbR, str2, ", productId=", str3, ", spin=");
        androidx.compose.ui.unit.a.z(sbR, str4, ", storeId=", str5, ", price=");
        sbR.append(d2);
        sbR.append(", variation=");
        sbR.append(localInstamartVariation);
        sbR.append(", freebie=");
        sbR.append(z);
        sbR.append(", isGiftBag=");
        sbR.append(z2);
        androidx.compose.ui.unit.a.z(sbR, ", itemType=", str6, ", adTrackingId=", str7);
        sbR.append(")");
        return sbR.toString();
    }

    public LocalInstamartItem(@NotNull String str, int i2, @NotNull String str2, @NotNull String str3, String str4, String str5, double d2, @NotNull LocalInstamartVariation localInstamartVariation, boolean z, boolean z2, String str6, String str7) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        localInstamartVariation.getClass();
        this.type = str;
        this.quantity = i2;
        this.itemId = str2;
        this.productId = str3;
        this.spin = str4;
        this.storeId = str5;
        this.price = d2;
        this.variation = localInstamartVariation;
        this.freebie = z;
        this.isGiftBag = z2;
        this.itemType = str6;
        this.adTrackingId = str7;
    }

    public /* synthetic */ LocalInstamartItem(String str, int i2, String str2, String str3, String str4, String str5, double d2, LocalInstamartVariation localInstamartVariation, boolean z, boolean z2, String str6, String str7, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, str3, (i3 & 16) != 0 ? null : str4, str5, d2, localInstamartVariation, z, z2, (i3 & 1024) != 0 ? null : str6, (i3 & Barcode.FORMAT_PDF417) != 0 ? null : str7);
    }
}
