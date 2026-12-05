package com.swiggy.rng.growth.offersfoodbusiness.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/AggregatedDiscountInfoV4;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/AggregatedDiscountInfoV3;", "discount_infos", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/OfferComm;", "offer_comms", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Ljava/util/List;Lokio/ByteString;)V", "Ljava/util/List;", "getDiscount_infos", "()Ljava/util/List;", "getOffer_comms", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AggregatedDiscountInfoV4 extends Message {

    @NotNull
    public static final ProtoAdapter<AggregatedDiscountInfoV4> ADAPTER = new b(FieldEncoding.LENGTH_DELIMITED, q.a(AggregatedDiscountInfoV4.class), "type.googleapis.com/swiggy.rng.growth.offersfoodbusiness.v1.AggregatedDiscountInfoV4", Syntax.PROTO_3, null, "swiggy/rng/growth/offersfoodbusiness/v1/offers_food_business.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.rng.growth.offersfoodbusiness.v1.AggregatedDiscountInfoV3#ADAPTER", jsonName = "discountInfos", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<AggregatedDiscountInfoV3> discount_infos;

    @WireField(adapter = "com.swiggy.rng.growth.offersfoodbusiness.v1.OfferComm#ADAPTER", jsonName = "offerComms", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<OfferComm> offer_comms;

    public AggregatedDiscountInfoV4(@NotNull List<AggregatedDiscountInfoV3> list, @NotNull List<OfferComm> list2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.discount_infos = Internal.immutableCopyOf("discount_infos", list);
        this.offer_comms = Internal.immutableCopyOf("offer_comms", list2);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AggregatedDiscountInfoV4)) {
            return false;
        }
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV4 = (AggregatedDiscountInfoV4) obj;
        return Intrinsics.e(unknownFields(), aggregatedDiscountInfoV4.unknownFields()) && Intrinsics.e(this.discount_infos, aggregatedDiscountInfoV4.discount_infos) && Intrinsics.e(this.offer_comms, aggregatedDiscountInfoV4.offer_comms);
    }

    @NotNull
    public final List<AggregatedDiscountInfoV3> getDiscount_infos() {
        return this.discount_infos;
    }

    @NotNull
    public final List<OfferComm> getOffer_comms() {
        return this.offer_comms;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.offer_comms.hashCode() + androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.discount_infos);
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
        if (!this.discount_infos.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("discount_infos=", arrayList, this.discount_infos);
        }
        if (!this.offer_comms.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("offer_comms=", arrayList, this.offer_comms);
        }
        return CollectionsKt.b0(arrayList, ", ", "AggregatedDiscountInfoV4{", "}", null, 56);
    }

    public AggregatedDiscountInfoV4() {
        this(null, null, null, 7, null);
    }

    public AggregatedDiscountInfoV4(List list, List list2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? EmptyList.f87280a : list2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }
}
