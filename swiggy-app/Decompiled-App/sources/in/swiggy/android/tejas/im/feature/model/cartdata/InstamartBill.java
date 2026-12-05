package in.swiggy.android.tejas.im.feature.model.cartdata;

import androidx.appcompat.widget.a1;
import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\"\b\u0087\b\u0018\u0000 V2\u00020\u0001:\u0002WVBq\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013B\u0085\u0001\b\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0012\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001cJ\u0010\u0010\u001f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0010\u0010 \u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001cJ\u0010\u0010!\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\u001cJ\u0010\u0010\"\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010\u001cJ\u0010\u0010#\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b#\u0010\u001cJ\u0010\u0010$\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b$\u0010\u001cJ\u0010\u0010%\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b%\u0010\u001cJ\u0018\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0090\u0001\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b*\u0010\u001aJ\u0010\u0010+\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b/\u00100J'\u00109\u001a\u0002062\u0006\u00101\u001a\u00020\u00002\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u000204H\u0001¢\u0006\u0004\b7\u00108R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010:\u0012\u0004\b<\u0010=\u001a\u0004\b;\u0010\u001aR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010>\u0012\u0004\b@\u0010=\u001a\u0004\b?\u0010\u001cR \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010>\u0012\u0004\bB\u0010=\u001a\u0004\bA\u0010\u001cR \u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010>\u0012\u0004\bD\u0010=\u001a\u0004\bC\u0010\u001cR \u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010>\u0012\u0004\bF\u0010=\u001a\u0004\bE\u0010\u001cR \u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010>\u0012\u0004\bH\u0010=\u001a\u0004\bG\u0010\u001cR \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010>\u0012\u0004\bJ\u0010=\u001a\u0004\bI\u0010\u001cR \u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010>\u0012\u0004\bL\u0010=\u001a\u0004\bK\u0010\u001cR \u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010>\u0012\u0004\bN\u0010=\u001a\u0004\bM\u0010\u001cR \u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010>\u0012\u0004\bP\u0010=\u001a\u0004\bO\u0010\u001cR \u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010>\u0012\u0004\bR\u0010=\u001a\u0004\bQ\u0010\u001cR(\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010S\u0012\u0004\bU\u0010=\u001a\u0004\bT\u0010'¨\u0006X"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartBill;", "", "", "type", "", a.ITEM_TOTAL, "storePackingCharges", "gst", "toPay", "toPayWithoutDelFee", "deliveryFeeAfterDiscount", "deliveryCharges", "totalOfferAmount", "storeBill", "convenienceFee", "", "Lin/swiggy/android/tejas/im/feature/model/cartdata/BillItem;", "billedItems", "<init>", "(Ljava/lang/String;DDDDDDDDDDLjava/util/List;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;DDDDDDDDDDLjava/util/List;Lkotlinx/serialization/internal/u1;)V", "component1", "()Ljava/lang/String;", "component2", "()D", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "()Ljava/util/List;", "copy", "(Ljava/lang/String;DDDDDDDDDDLjava/util/List;)Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartBill;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartBill;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getType", "getType$annotations", "()V", "D", "getItemTotal", "getItemTotal$annotations", "getStorePackingCharges", "getStorePackingCharges$annotations", "getGst", "getGst$annotations", "getToPay", "getToPay$annotations", "getToPayWithoutDelFee", "getToPayWithoutDelFee$annotations", "getDeliveryFeeAfterDiscount", "getDeliveryFeeAfterDiscount$annotations", "getDeliveryCharges", "getDeliveryCharges$annotations", "getTotalOfferAmount", "getTotalOfferAmount$annotations", "getStoreBill", "getStoreBill$annotations", "getConvenienceFee", "getConvenienceFee$annotations", "Ljava/util/List;", "getBilledItems", "getBilledItems$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class InstamartBill {

    @SerializedName("billedItems")
    private final List<BillItem> billedItems;

    @SerializedName("convenienceFee")
    private final double convenienceFee;

    @SerializedName("deliveryCharges")
    private final double deliveryCharges;

    @SerializedName("deliveryFeeAfterDiscount")
    private final double deliveryFeeAfterDiscount;

    @SerializedName("gst")
    private final double gst;

    @SerializedName(a.ITEM_TOTAL)
    private final double itemTotal;

    @SerializedName("storeBill")
    private final double storeBill;

    @SerializedName("storePackingCharges")
    private final double storePackingCharges;

    @SerializedName("toPay")
    private final double toPay;

    @SerializedName("toPayWithoutDelFee")
    private final double toPayWithoutDelFee;

    @SerializedName("totalOfferAmount")
    private final double totalOfferAmount;

    @SerializedName("type")
    @NotNull
    private final String type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.tejas.im.feature.listing.model.a(8))};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartBill$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartBill;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return InstamartBill$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ InstamartBill(int i2, String str, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, List list, u1 u1Var) {
        if (2047 != (i2 & 2047)) {
            a2.b(i2, 2047, InstamartBill$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.type = str;
        this.itemTotal = d2;
        this.storePackingCharges = d3;
        this.gst = d4;
        this.toPay = d5;
        this.toPayWithoutDelFee = d6;
        this.deliveryFeeAfterDiscount = d7;
        this.deliveryCharges = d8;
        this.totalOfferAmount = d9;
        this.storeBill = d10;
        this.convenienceFee = d11;
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.billedItems = null;
        } else {
            this.billedItems = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(BillItem$$serializer.INSTANCE, 0);
    }

    public static /* synthetic */ void getBilledItems$annotations() {
    }

    public static /* synthetic */ void getConvenienceFee$annotations() {
    }

    public static /* synthetic */ void getDeliveryCharges$annotations() {
    }

    public static /* synthetic */ void getDeliveryFeeAfterDiscount$annotations() {
    }

    public static /* synthetic */ void getGst$annotations() {
    }

    public static /* synthetic */ void getItemTotal$annotations() {
    }

    public static /* synthetic */ void getStoreBill$annotations() {
    }

    public static /* synthetic */ void getStorePackingCharges$annotations() {
    }

    public static /* synthetic */ void getToPay$annotations() {
    }

    public static /* synthetic */ void getToPayWithoutDelFee$annotations() {
    }

    public static /* synthetic */ void getTotalOfferAmount$annotations() {
    }

    public static /* synthetic */ void getType$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(InstamartBill self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.z(serialDesc, 0, self.type);
        output.E(serialDesc, 1, self.itemTotal);
        output.E(serialDesc, 2, self.storePackingCharges);
        output.E(serialDesc, 3, self.gst);
        output.E(serialDesc, 4, self.toPay);
        output.E(serialDesc, 5, self.toPayWithoutDelFee);
        output.E(serialDesc, 6, self.deliveryFeeAfterDiscount);
        output.E(serialDesc, 7, self.deliveryCharges);
        output.E(serialDesc, 8, self.totalOfferAmount);
        output.E(serialDesc, 9, self.storeBill);
        output.E(serialDesc, 10, self.convenienceFee);
        if (!output.o(serialDesc) && self.billedItems == null) {
            return;
        }
        output.i(serialDesc, 11, lazyArr[11].getF87262a(), self.billedItems);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final double getStoreBill() {
        return this.storeBill;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final double getConvenienceFee() {
        return this.convenienceFee;
    }

    public final List<BillItem> component12() {
        return this.billedItems;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getItemTotal() {
        return this.itemTotal;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getStorePackingCharges() {
        return this.storePackingCharges;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getGst() {
        return this.gst;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getToPay() {
        return this.toPay;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getToPayWithoutDelFee() {
        return this.toPayWithoutDelFee;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getDeliveryFeeAfterDiscount() {
        return this.deliveryFeeAfterDiscount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getDeliveryCharges() {
        return this.deliveryCharges;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final double getTotalOfferAmount() {
        return this.totalOfferAmount;
    }

    @NotNull
    public final InstamartBill copy(@NotNull String type, double itemTotal, double storePackingCharges, double gst, double toPay, double toPayWithoutDelFee, double deliveryFeeAfterDiscount, double deliveryCharges, double totalOfferAmount, double storeBill, double convenienceFee, List<BillItem> billedItems) {
        type.getClass();
        return new InstamartBill(type, itemTotal, storePackingCharges, gst, toPay, toPayWithoutDelFee, deliveryFeeAfterDiscount, deliveryCharges, totalOfferAmount, storeBill, convenienceFee, billedItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstamartBill)) {
            return false;
        }
        InstamartBill instamartBill = (InstamartBill) other;
        return Intrinsics.e(this.type, instamartBill.type) && Double.compare(this.itemTotal, instamartBill.itemTotal) == 0 && Double.compare(this.storePackingCharges, instamartBill.storePackingCharges) == 0 && Double.compare(this.gst, instamartBill.gst) == 0 && Double.compare(this.toPay, instamartBill.toPay) == 0 && Double.compare(this.toPayWithoutDelFee, instamartBill.toPayWithoutDelFee) == 0 && Double.compare(this.deliveryFeeAfterDiscount, instamartBill.deliveryFeeAfterDiscount) == 0 && Double.compare(this.deliveryCharges, instamartBill.deliveryCharges) == 0 && Double.compare(this.totalOfferAmount, instamartBill.totalOfferAmount) == 0 && Double.compare(this.storeBill, instamartBill.storeBill) == 0 && Double.compare(this.convenienceFee, instamartBill.convenienceFee) == 0 && Intrinsics.e(this.billedItems, instamartBill.billedItems);
    }

    public final List<BillItem> getBilledItems() {
        return this.billedItems;
    }

    public final double getConvenienceFee() {
        return this.convenienceFee;
    }

    public final double getDeliveryCharges() {
        return this.deliveryCharges;
    }

    public final double getDeliveryFeeAfterDiscount() {
        return this.deliveryFeeAfterDiscount;
    }

    public final double getGst() {
        return this.gst;
    }

    public final double getItemTotal() {
        return this.itemTotal;
    }

    public final double getStoreBill() {
        return this.storeBill;
    }

    public final double getStorePackingCharges() {
        return this.storePackingCharges;
    }

    public final double getToPay() {
        return this.toPay;
    }

    public final double getToPayWithoutDelFee() {
        return this.toPayWithoutDelFee;
    }

    public final double getTotalOfferAmount() {
        return this.totalOfferAmount;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iB = a1.b(this.convenienceFee, a1.b(this.storeBill, a1.b(this.totalOfferAmount, a1.b(this.deliveryCharges, a1.b(this.deliveryFeeAfterDiscount, a1.b(this.toPayWithoutDelFee, a1.b(this.toPay, a1.b(this.gst, a1.b(this.storePackingCharges, a1.b(this.itemTotal, this.type.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        List<BillItem> list = this.billedItems;
        return iB + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.type;
        double d2 = this.itemTotal;
        double d3 = this.storePackingCharges;
        double d4 = this.gst;
        double d5 = this.toPay;
        double d6 = this.toPayWithoutDelFee;
        double d7 = this.deliveryFeeAfterDiscount;
        double d8 = this.deliveryCharges;
        double d9 = this.totalOfferAmount;
        double d10 = this.storeBill;
        double d11 = this.convenienceFee;
        List<BillItem> list = this.billedItems;
        StringBuilder sbL = k.l("InstamartBill(type=", str, d2, ", itemTotal=");
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbL, ", storePackingCharges=", d3, ", gst=");
        sbL.append(d4);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbL, ", toPay=", d5, ", toPayWithoutDelFee=");
        sbL.append(d6);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbL, ", deliveryFeeAfterDiscount=", d7, ", deliveryCharges=");
        sbL.append(d8);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbL, ", totalOfferAmount=", d9, ", storeBill=");
        sbL.append(d10);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbL, ", convenienceFee=", d11, ", billedItems=");
        return a1.m(sbL, list, ")");
    }

    public InstamartBill(@NotNull String str, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, List<BillItem> list) {
        str.getClass();
        this.type = str;
        this.itemTotal = d2;
        this.storePackingCharges = d3;
        this.gst = d4;
        this.toPay = d5;
        this.toPayWithoutDelFee = d6;
        this.deliveryFeeAfterDiscount = d7;
        this.deliveryCharges = d8;
        this.totalOfferAmount = d9;
        this.storeBill = d10;
        this.convenienceFee = d11;
        this.billedItems = list;
    }

    public /* synthetic */ InstamartBill(String str, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, d2, d3, d4, d5, d6, d7, d8, d9, d10, d11, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : list);
    }
}
