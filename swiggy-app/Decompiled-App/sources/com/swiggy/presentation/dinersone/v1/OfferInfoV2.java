package com.swiggy.presentation.dinersone.v1;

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

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BM\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/OfferInfoV2;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "one_exclusive", "Lcom/swiggy/presentation/dinersone/v1/OfferPresentation;", "vendor_offer", "extra_offer", "customer_offer", "Lcom/swiggy/presentation/dinersone/v1/OffersWrapper;", "other_offers", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/dinersone/v1/LogoCtx;Lcom/swiggy/presentation/dinersone/v1/OfferPresentation;Lcom/swiggy/presentation/dinersone/v1/OfferPresentation;Lcom/swiggy/presentation/dinersone/v1/OfferPresentation;Lcom/swiggy/presentation/dinersone/v1/OffersWrapper;Lokio/ByteString;)V", "Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "getOne_exclusive", "()Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "Lcom/swiggy/presentation/dinersone/v1/OfferPresentation;", "getVendor_offer", "()Lcom/swiggy/presentation/dinersone/v1/OfferPresentation;", "getExtra_offer", "getCustomer_offer", "Lcom/swiggy/presentation/dinersone/v1/OffersWrapper;", "getOther_offers", "()Lcom/swiggy/presentation/dinersone/v1/OffersWrapper;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferInfoV2 extends Message {

    @NotNull
    public static final ProtoAdapter<OfferInfoV2> ADAPTER = new z1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OfferInfoV2.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.OfferInfoV2", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.OfferPresentation#ADAPTER", jsonName = "customerOffer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final OfferPresentation customer_offer;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.OfferPresentation#ADAPTER", jsonName = "extraOffer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final OfferPresentation extra_offer;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.LogoCtx#ADAPTER", jsonName = "oneExclusive", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final LogoCtx one_exclusive;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.OffersWrapper#ADAPTER", jsonName = "otherOffers", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final OffersWrapper other_offers;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.OfferPresentation#ADAPTER", jsonName = "vendorOffer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final OfferPresentation vendor_offer;

    public /* synthetic */ OfferInfoV2(LogoCtx logoCtx, OfferPresentation offerPresentation, OfferPresentation offerPresentation2, OfferPresentation offerPresentation3, OffersWrapper offersWrapper, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : logoCtx, (i2 & 2) != 0 ? null : offerPresentation, (i2 & 4) != 0 ? null : offerPresentation2, (i2 & 8) != 0 ? null : offerPresentation3, (i2 & 16) != 0 ? null : offersWrapper, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OfferInfoV2)) {
            return false;
        }
        OfferInfoV2 offerInfoV2 = (OfferInfoV2) obj;
        return Intrinsics.e(unknownFields(), offerInfoV2.unknownFields()) && Intrinsics.e(this.one_exclusive, offerInfoV2.one_exclusive) && Intrinsics.e(this.vendor_offer, offerInfoV2.vendor_offer) && Intrinsics.e(this.extra_offer, offerInfoV2.extra_offer) && Intrinsics.e(this.customer_offer, offerInfoV2.customer_offer) && Intrinsics.e(this.other_offers, offerInfoV2.other_offers);
    }

    public final OfferPresentation getCustomer_offer() {
        return this.customer_offer;
    }

    public final OfferPresentation getExtra_offer() {
        return this.extra_offer;
    }

    public final LogoCtx getOne_exclusive() {
        return this.one_exclusive;
    }

    public final OffersWrapper getOther_offers() {
        return this.other_offers;
    }

    public final OfferPresentation getVendor_offer() {
        return this.vendor_offer;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        LogoCtx logoCtx = this.one_exclusive;
        int iHashCode2 = (iHashCode + (logoCtx != null ? logoCtx.hashCode() : 0)) * 37;
        OfferPresentation offerPresentation = this.vendor_offer;
        int iHashCode3 = (iHashCode2 + (offerPresentation != null ? offerPresentation.hashCode() : 0)) * 37;
        OfferPresentation offerPresentation2 = this.extra_offer;
        int iHashCode4 = (iHashCode3 + (offerPresentation2 != null ? offerPresentation2.hashCode() : 0)) * 37;
        OfferPresentation offerPresentation3 = this.customer_offer;
        int iHashCode5 = (iHashCode4 + (offerPresentation3 != null ? offerPresentation3.hashCode() : 0)) * 37;
        OffersWrapper offersWrapper = this.other_offers;
        int iHashCode6 = iHashCode5 + (offersWrapper != null ? offersWrapper.hashCode() : 0);
        this.hashCode = iHashCode6;
        return iHashCode6;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        LogoCtx logoCtx = this.one_exclusive;
        if (logoCtx != null) {
            arrayList.add("one_exclusive=" + logoCtx);
        }
        OfferPresentation offerPresentation = this.vendor_offer;
        if (offerPresentation != null) {
            arrayList.add("vendor_offer=" + offerPresentation);
        }
        OfferPresentation offerPresentation2 = this.extra_offer;
        if (offerPresentation2 != null) {
            arrayList.add("extra_offer=" + offerPresentation2);
        }
        OfferPresentation offerPresentation3 = this.customer_offer;
        if (offerPresentation3 != null) {
            arrayList.add("customer_offer=" + offerPresentation3);
        }
        OffersWrapper offersWrapper = this.other_offers;
        if (offersWrapper != null) {
            arrayList.add("other_offers=" + offersWrapper);
        }
        return CollectionsKt.b0(arrayList, ", ", "OfferInfoV2{", "}", null, 56);
    }

    public OfferInfoV2() {
        this(null, null, null, null, null, null, 63, null);
    }

    public OfferInfoV2(LogoCtx logoCtx, OfferPresentation offerPresentation, OfferPresentation offerPresentation2, OfferPresentation offerPresentation3, OffersWrapper offersWrapper, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.one_exclusive = logoCtx;
        this.vendor_offer = offerPresentation;
        this.extra_offer = offerPresentation2;
        this.customer_offer = offerPresentation3;
        this.other_offers = offersWrapper;
    }
}
