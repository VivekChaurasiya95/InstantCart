package com.swiggy.presentation.food.v2;

import com.google.type.Money;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/swiggy/presentation/food/v2/FreebieOffer;", "Lcom/squareup/wire/Message;", "", "", "id", "Lcom/google/type/Money;", "min_cart_amount", "discount_cap", "amount", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/google/type/Money;Lcom/google/type/Money;Lcom/google/type/Money;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/google/type/Money;", "getMin_cart_amount", "()Lcom/google/type/Money;", "getDiscount_cap", "getAmount", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FreebieOffer extends Message {

    @NotNull
    public static final ProtoAdapter<FreebieOffer> ADAPTER = new p4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FreebieOffer.class), "type.googleapis.com/swiggy.presentation.food.v2.FreebieOffer", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/freebie_item.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.google.type.Money#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Money amount;

    @WireField(adapter = "com.google.type.Money#ADAPTER", jsonName = "discountCap", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Money discount_cap;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.google.type.Money#ADAPTER", jsonName = "minCartAmount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Money min_cart_amount;

    public /* synthetic */ FreebieOffer(String str, Money money, Money money2, Money money3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : money, (i2 & 4) != 0 ? null : money2, (i2 & 8) != 0 ? null : money3, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static FreebieOffer a(FreebieOffer freebieOffer, Money money, Money money2, Money money3, ByteString byteString) {
        String str = freebieOffer.id;
        freebieOffer.getClass();
        return new FreebieOffer(str, money, money2, money3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FreebieOffer)) {
            return false;
        }
        FreebieOffer freebieOffer = (FreebieOffer) obj;
        return Intrinsics.e(unknownFields(), freebieOffer.unknownFields()) && Intrinsics.e(this.id, freebieOffer.id) && Intrinsics.e(this.min_cart_amount, freebieOffer.min_cart_amount) && Intrinsics.e(this.discount_cap, freebieOffer.discount_cap) && Intrinsics.e(this.amount, freebieOffer.amount);
    }

    public final Money getAmount() {
        return this.amount;
    }

    public final Money getDiscount_cap() {
        return this.discount_cap;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final Money getMin_cart_amount() {
        return this.min_cart_amount;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id);
        Money money = this.min_cart_amount;
        int iHashCode = (iB + (money != null ? money.hashCode() : 0)) * 37;
        Money money2 = this.discount_cap;
        int iHashCode2 = (iHashCode + (money2 != null ? money2.hashCode() : 0)) * 37;
        Money money3 = this.amount;
        int iHashCode3 = iHashCode2 + (money3 != null ? money3.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        Money money = this.min_cart_amount;
        if (money != null) {
            com.google.android.gms.internal.ads.a.q("min_cart_amount=", money, arrayList);
        }
        Money money2 = this.discount_cap;
        if (money2 != null) {
            com.google.android.gms.internal.ads.a.q("discount_cap=", money2, arrayList);
        }
        Money money3 = this.amount;
        if (money3 != null) {
            com.google.android.gms.internal.ads.a.q("amount=", money3, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "FreebieOffer{", "}", null, 56);
    }

    public FreebieOffer() {
        this(null, null, null, null, null, 31, null);
    }

    public FreebieOffer(@NotNull String str, Money money, Money money2, Money money3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.min_cart_amount = money;
        this.discount_cap = money2;
        this.amount = money3;
    }
}
