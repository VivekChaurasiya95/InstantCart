package com.swiggy.dinersone.deals.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/DiscountInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/dinersone/deals/v1/DiscountType;", "discount_type", "", "discount_value", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/dinersone/deals/v1/DiscountType;ILokio/ByteString;)V", "Lcom/swiggy/dinersone/deals/v1/DiscountType;", "getDiscount_type", "()Lcom/swiggy/dinersone/deals/v1/DiscountType;", "I", "getDiscount_value", "()I", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DiscountInfo extends Message {

    @NotNull
    public static final ProtoAdapter<DiscountInfo> ADAPTER = new i(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DiscountInfo.class), "type.googleapis.com/swiggy.dinersone.deals.v1.DiscountInfo", Syntax.PROTO_3, null, "swiggy/dinersone/deals/v1/offer_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.DiscountType#ADAPTER", jsonName = "discountType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final DiscountType discount_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "discountValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int discount_value;

    public /* synthetic */ DiscountInfo(DiscountType discountType, int i2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? DiscountType.DISCOUNT_TYPE_INVALID.INSTANCE : discountType, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static DiscountInfo a(DiscountInfo discountInfo, ByteString byteString) {
        DiscountType discountType = discountInfo.discount_type;
        int i2 = discountInfo.discount_value;
        discountInfo.getClass();
        return new DiscountInfo(discountType, i2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DiscountInfo)) {
            return false;
        }
        DiscountInfo discountInfo = (DiscountInfo) obj;
        return Intrinsics.e(unknownFields(), discountInfo.unknownFields()) && Intrinsics.e(this.discount_type, discountInfo.discount_type) && this.discount_value == discountInfo.discount_value;
    }

    @NotNull
    public final DiscountType getDiscount_type() {
        return this.discount_type;
    }

    public final int getDiscount_value() {
        return this.discount_value;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Integer.hashCode(this.discount_value) + ((this.discount_type.hashCode() + (unknownFields().hashCode() * 37)) * 37);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("discount_type=" + this.discount_type);
        com.appsflyer.internal.k.q(this.discount_value, "discount_value=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "DiscountInfo{", "}", null, 56);
    }

    public DiscountInfo() {
        this(null, 0, null, 7, null);
    }

    public DiscountInfo(@NotNull DiscountType discountType, int i2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.discount_type = discountType;
        this.discount_value = i2;
    }
}
