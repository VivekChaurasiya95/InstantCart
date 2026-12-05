package com.swiggy.presentation.food.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.rng.growth.offersfoodbusiness.v1.MovComputationType;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u008d\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b \u0010\u001fR\u001a\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b!\u0010\u001fR\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\"\u0010\u001aR\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b#\u0010\u001aR\u001a\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b$\u0010\u001fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u0013\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010+\u001a\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/swiggy/presentation/food/v2/ItemNudge;", "Lcom/squareup/wire/Message;", "", "", "min_value", "max_value", HexAttribute.HEX_ATTR_THREAD_PRI, "", "coupon_code", "locked_message", "unlocked_message", "min_item_count", "max_item_count", "type", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/presentation/food/v2/DiscountInfo;", "discount_info", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/MovComputationType;", "mov_computation_type", "Lokio/ByteString;", "unknownFields", "<init>", "(IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/presentation/food/v2/DiscountInfo;Lcom/swiggy/rng/growth/offersfoodbusiness/v1/MovComputationType;Lokio/ByteString;)V", "I", "getMin_value", "()I", "getMax_value", "getPriority", "Ljava/lang/String;", "getCoupon_code", "()Ljava/lang/String;", "getLocked_message", "getUnlocked_message", "getMin_item_count", "getMax_item_count", "getType", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/presentation/food/v2/DiscountInfo;", "getDiscount_info", "()Lcom/swiggy/presentation/food/v2/DiscountInfo;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/MovComputationType;", "getMov_computation_type", "()Lcom/swiggy/rng/growth/offersfoodbusiness/v1/MovComputationType;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ItemNudge extends Message {

    @NotNull
    public static final ProtoAdapter<ItemNudge> ADAPTER = new d6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ItemNudge.class), "type.googleapis.com/swiggy.presentation.food.v2.ItemNudge", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "couponCode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String coupon_code;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DiscountInfo#ADAPTER", jsonName = "discountInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final DiscountInfo discount_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lockedMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String locked_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxItemCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final int max_item_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int max_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "minItemCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final int min_item_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "minValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int min_value;

    @WireField(adapter = "com.swiggy.rng.growth.offersfoodbusiness.v1.MovComputationType#ADAPTER", jsonName = "movComputationType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final MovComputationType mov_computation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int priority;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unlockedMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String unlocked_message;

    public /* synthetic */ ItemNudge(int i2, int i3, int i4, String str, String str2, String str3, int i5, int i6, String str4, Cta cta, DiscountInfo discountInfo, MovComputationType movComputationType, ByteString byteString, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0 : i2, (i7 & 2) != 0 ? 0 : i3, (i7 & 4) != 0 ? 0 : i4, (i7 & 8) != 0 ? "" : str, (i7 & 16) != 0 ? "" : str2, (i7 & 32) != 0 ? "" : str3, (i7 & 64) != 0 ? 0 : i5, (i7 & 128) == 0 ? i6 : 0, (i7 & 256) == 0 ? str4 : "", (i7 & 512) != 0 ? null : cta, (i7 & 1024) == 0 ? discountInfo : null, (i7 & Barcode.FORMAT_PDF417) != 0 ? MovComputationType.MOV_COMPUTATION_TYPE_INVALID.INSTANCE : movComputationType, (i7 & 4096) != 0 ? ByteString.f88811d : byteString);
    }

    public static ItemNudge a(ItemNudge itemNudge, Cta cta, DiscountInfo discountInfo, ByteString byteString) {
        int i2 = itemNudge.min_value;
        int i3 = itemNudge.max_value;
        int i4 = itemNudge.priority;
        String str = itemNudge.coupon_code;
        String str2 = itemNudge.locked_message;
        String str3 = itemNudge.unlocked_message;
        int i5 = itemNudge.min_item_count;
        int i6 = itemNudge.max_item_count;
        String str4 = itemNudge.type;
        MovComputationType movComputationType = itemNudge.mov_computation_type;
        itemNudge.getClass();
        return new ItemNudge(i2, i3, i4, str, str2, str3, i5, i6, str4, cta, discountInfo, movComputationType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemNudge)) {
            return false;
        }
        ItemNudge itemNudge = (ItemNudge) obj;
        return Intrinsics.e(unknownFields(), itemNudge.unknownFields()) && this.min_value == itemNudge.min_value && this.max_value == itemNudge.max_value && this.priority == itemNudge.priority && Intrinsics.e(this.coupon_code, itemNudge.coupon_code) && Intrinsics.e(this.locked_message, itemNudge.locked_message) && Intrinsics.e(this.unlocked_message, itemNudge.unlocked_message) && this.min_item_count == itemNudge.min_item_count && this.max_item_count == itemNudge.max_item_count && Intrinsics.e(this.type, itemNudge.type) && Intrinsics.e(this.cta, itemNudge.cta) && Intrinsics.e(this.discount_info, itemNudge.discount_info) && Intrinsics.e(this.mov_computation_type, itemNudge.mov_computation_type);
    }

    @NotNull
    public final String getCoupon_code() {
        return this.coupon_code;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final DiscountInfo getDiscount_info() {
        return this.discount_info;
    }

    @NotNull
    public final String getLocked_message() {
        return this.locked_message;
    }

    public final int getMax_item_count() {
        return this.max_item_count;
    }

    public final int getMax_value() {
        return this.max_value;
    }

    public final int getMin_item_count() {
        return this.min_item_count;
    }

    public final int getMin_value() {
        return this.min_value;
    }

    @NotNull
    public final MovComputationType getMov_computation_type() {
        return this.mov_computation_type;
    }

    public final int getPriority() {
        return this.priority;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getUnlocked_message() {
        return this.unlocked_message;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.b(this.max_item_count, androidx.camera.camera2.internal.l.b(this.min_item_count, defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.priority, androidx.camera.camera2.internal.l.b(this.max_value, androidx.camera.camera2.internal.l.b(this.min_value, unknownFields().hashCode() * 37, 37), 37), 37), 37, this.coupon_code), 37, this.locked_message), 37, this.unlocked_message), 37), 37), 37, this.type);
        Cta cta = this.cta;
        int iHashCode = (iB + (cta != null ? cta.hashCode() : 0)) * 37;
        DiscountInfo discountInfo = this.discount_info;
        int iHashCode2 = this.mov_computation_type.hashCode() + ((iHashCode + (discountInfo != null ? discountInfo.hashCode() : 0)) * 37);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.appsflyer.internal.k.q(this.min_value, "min_value=", arrayList);
        com.appsflyer.internal.k.q(this.max_value, "max_value=", arrayList);
        com.appsflyer.internal.k.q(this.priority, "priority=", arrayList);
        com.google.android.gms.internal.ads.a.v("coupon_code=", Internal.sanitize(this.coupon_code), arrayList);
        com.google.android.gms.internal.ads.a.v("locked_message=", Internal.sanitize(this.locked_message), arrayList);
        com.google.android.gms.internal.ads.a.v("unlocked_message=", Internal.sanitize(this.unlocked_message), arrayList);
        com.appsflyer.internal.k.q(this.min_item_count, "min_item_count=", arrayList);
        com.appsflyer.internal.k.q(this.max_item_count, "max_item_count=", arrayList);
        com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        DiscountInfo discountInfo = this.discount_info;
        if (discountInfo != null) {
            arrayList.add("discount_info=" + discountInfo);
        }
        arrayList.add("mov_computation_type=" + this.mov_computation_type);
        return CollectionsKt.b0(arrayList, ", ", "ItemNudge{", "}", null, 56);
    }

    public ItemNudge() {
        this(0, 0, 0, null, null, null, 0, 0, null, null, null, null, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH, null);
    }

    public ItemNudge(int i2, int i3, int i4, @NotNull String str, @NotNull String str2, @NotNull String str3, int i5, int i6, @NotNull String str4, Cta cta, DiscountInfo discountInfo, @NotNull MovComputationType movComputationType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.min_value = i2;
        this.max_value = i3;
        this.priority = i4;
        this.coupon_code = str;
        this.locked_message = str2;
        this.unlocked_message = str3;
        this.min_item_count = i5;
        this.max_item_count = i6;
        this.type = str4;
        this.cta = cta;
        this.discount_info = discountInfo;
        this.mov_computation_type = movComputationType;
    }
}
