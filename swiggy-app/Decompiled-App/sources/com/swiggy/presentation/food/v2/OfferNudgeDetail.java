package com.swiggy.presentation.food.v2;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.swiggy.rng.growth.offersfoodbusiness.v1.OfferInfoV2;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/presentation/food/v2/OfferNudgeDetail;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/OfferInfoV2;", "offers_info", "Lcom/swiggy/presentation/food/v2/NudgeDiscountValue;", "discount_value", "", "deficit_mov_amount", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/rng/growth/offersfoodbusiness/v1/OfferInfoV2;Lcom/swiggy/presentation/food/v2/NudgeDiscountValue;DLokio/ByteString;)V", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/OfferInfoV2;", "getOffers_info", "()Lcom/swiggy/rng/growth/offersfoodbusiness/v1/OfferInfoV2;", "Lcom/swiggy/presentation/food/v2/NudgeDiscountValue;", "getDiscount_value", "()Lcom/swiggy/presentation/food/v2/NudgeDiscountValue;", "D", "getDeficit_mov_amount", "()D", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferNudgeDetail extends Message {

    @NotNull
    public static final ProtoAdapter<OfferNudgeDetail> ADAPTER = new b8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OfferNudgeDetail.class), "type.googleapis.com/swiggy.presentation.food.v2.OfferNudgeDetail", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/offers_menu_progressbar_nudge.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", jsonName = "deficitMovAmount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final double deficit_mov_amount;

    @WireField(adapter = "com.swiggy.presentation.food.v2.NudgeDiscountValue#ADAPTER", jsonName = "discountValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final NudgeDiscountValue discount_value;

    @WireField(adapter = "com.swiggy.rng.growth.offersfoodbusiness.v1.OfferInfoV2#ADAPTER", jsonName = "offersInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final OfferInfoV2 offers_info;

    public /* synthetic */ OfferNudgeDetail(OfferInfoV2 offerInfoV2, NudgeDiscountValue nudgeDiscountValue, double d2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : offerInfoV2, (i2 & 2) != 0 ? null : nudgeDiscountValue, (i2 & 4) != 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d2, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static OfferNudgeDetail a(OfferNudgeDetail offerNudgeDetail, OfferInfoV2 offerInfoV2, NudgeDiscountValue nudgeDiscountValue, ByteString byteString) {
        double d2 = offerNudgeDetail.deficit_mov_amount;
        offerNudgeDetail.getClass();
        return new OfferNudgeDetail(offerInfoV2, nudgeDiscountValue, d2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OfferNudgeDetail)) {
            return false;
        }
        OfferNudgeDetail offerNudgeDetail = (OfferNudgeDetail) obj;
        return Intrinsics.e(unknownFields(), offerNudgeDetail.unknownFields()) && Intrinsics.e(this.offers_info, offerNudgeDetail.offers_info) && Intrinsics.e(this.discount_value, offerNudgeDetail.discount_value) && this.deficit_mov_amount == offerNudgeDetail.deficit_mov_amount;
    }

    public final double getDeficit_mov_amount() {
        return this.deficit_mov_amount;
    }

    public final NudgeDiscountValue getDiscount_value() {
        return this.discount_value;
    }

    public final OfferInfoV2 getOffers_info() {
        return this.offers_info;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        OfferInfoV2 offerInfoV2 = this.offers_info;
        int iHashCode2 = (iHashCode + (offerInfoV2 != null ? offerInfoV2.hashCode() : 0)) * 37;
        NudgeDiscountValue nudgeDiscountValue = this.discount_value;
        int iHashCode3 = Double.hashCode(this.deficit_mov_amount) + ((iHashCode2 + (nudgeDiscountValue != null ? nudgeDiscountValue.hashCode() : 0)) * 37);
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
        OfferInfoV2 offerInfoV2 = this.offers_info;
        if (offerInfoV2 != null) {
            arrayList.add("offers_info=" + offerInfoV2);
        }
        NudgeDiscountValue nudgeDiscountValue = this.discount_value;
        if (nudgeDiscountValue != null) {
            arrayList.add("discount_value=" + nudgeDiscountValue);
        }
        com.appsflyer.internal.k.t("deficit_mov_amount=", this.deficit_mov_amount, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "OfferNudgeDetail{", "}", null, 56);
    }

    public OfferNudgeDetail() {
        this(null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, 15, null);
    }

    public OfferNudgeDetail(OfferInfoV2 offerInfoV2, NudgeDiscountValue nudgeDiscountValue, double d2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.offers_info = offerInfoV2;
        this.discount_value = nudgeDiscountValue;
        this.deficit_mov_amount = d2;
    }
}
