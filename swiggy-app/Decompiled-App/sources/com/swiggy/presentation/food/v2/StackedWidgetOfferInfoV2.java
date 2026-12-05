package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BM\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidgetOfferInfoV2;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/StackedWidgetLogoCtx;", "one_exclusive", "Lcom/swiggy/presentation/food/v2/StackedWidgetOfferPresentation;", "vendor_offer", "extra_offer", "customer_offer", "Lcom/swiggy/presentation/food/v2/StackedWidgetOffersWrapper;", "other_offers", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/StackedWidgetLogoCtx;Lcom/swiggy/presentation/food/v2/StackedWidgetOfferPresentation;Lcom/swiggy/presentation/food/v2/StackedWidgetOfferPresentation;Lcom/swiggy/presentation/food/v2/StackedWidgetOfferPresentation;Lcom/swiggy/presentation/food/v2/StackedWidgetOffersWrapper;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/StackedWidgetLogoCtx;", "getOne_exclusive", "()Lcom/swiggy/presentation/food/v2/StackedWidgetLogoCtx;", "Lcom/swiggy/presentation/food/v2/StackedWidgetOfferPresentation;", "getVendor_offer", "()Lcom/swiggy/presentation/food/v2/StackedWidgetOfferPresentation;", "getExtra_offer", "getCustomer_offer", "Lcom/swiggy/presentation/food/v2/StackedWidgetOffersWrapper;", "getOther_offers", "()Lcom/swiggy/presentation/food/v2/StackedWidgetOffersWrapper;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StackedWidgetOfferInfoV2 extends Message {

    @NotNull
    public static final ProtoAdapter<StackedWidgetOfferInfoV2> ADAPTER = new fc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StackedWidgetOfferInfoV2.class), "type.googleapis.com/swiggy.presentation.food.v2.StackedWidgetOfferInfoV2", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/stacked_widget_dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidgetOfferPresentation#ADAPTER", jsonName = "customerOffer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final StackedWidgetOfferPresentation customer_offer;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidgetOfferPresentation#ADAPTER", jsonName = "extraOffer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final StackedWidgetOfferPresentation extra_offer;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidgetLogoCtx#ADAPTER", jsonName = "oneExclusive", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final StackedWidgetLogoCtx one_exclusive;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidgetOffersWrapper#ADAPTER", jsonName = "otherOffers", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final StackedWidgetOffersWrapper other_offers;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidgetOfferPresentation#ADAPTER", jsonName = "vendorOffer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final StackedWidgetOfferPresentation vendor_offer;

    public /* synthetic */ StackedWidgetOfferInfoV2(StackedWidgetLogoCtx stackedWidgetLogoCtx, StackedWidgetOfferPresentation stackedWidgetOfferPresentation, StackedWidgetOfferPresentation stackedWidgetOfferPresentation2, StackedWidgetOfferPresentation stackedWidgetOfferPresentation3, StackedWidgetOffersWrapper stackedWidgetOffersWrapper, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : stackedWidgetLogoCtx, (i2 & 2) != 0 ? null : stackedWidgetOfferPresentation, (i2 & 4) != 0 ? null : stackedWidgetOfferPresentation2, (i2 & 8) != 0 ? null : stackedWidgetOfferPresentation3, (i2 & 16) != 0 ? null : stackedWidgetOffersWrapper, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StackedWidgetOfferInfoV2)) {
            return false;
        }
        StackedWidgetOfferInfoV2 stackedWidgetOfferInfoV2 = (StackedWidgetOfferInfoV2) obj;
        return Intrinsics.e(unknownFields(), stackedWidgetOfferInfoV2.unknownFields()) && Intrinsics.e(this.one_exclusive, stackedWidgetOfferInfoV2.one_exclusive) && Intrinsics.e(this.vendor_offer, stackedWidgetOfferInfoV2.vendor_offer) && Intrinsics.e(this.extra_offer, stackedWidgetOfferInfoV2.extra_offer) && Intrinsics.e(this.customer_offer, stackedWidgetOfferInfoV2.customer_offer) && Intrinsics.e(this.other_offers, stackedWidgetOfferInfoV2.other_offers);
    }

    public final StackedWidgetOfferPresentation getCustomer_offer() {
        return this.customer_offer;
    }

    public final StackedWidgetOfferPresentation getExtra_offer() {
        return this.extra_offer;
    }

    public final StackedWidgetLogoCtx getOne_exclusive() {
        return this.one_exclusive;
    }

    public final StackedWidgetOffersWrapper getOther_offers() {
        return this.other_offers;
    }

    public final StackedWidgetOfferPresentation getVendor_offer() {
        return this.vendor_offer;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        StackedWidgetLogoCtx stackedWidgetLogoCtx = this.one_exclusive;
        int iHashCode2 = (iHashCode + (stackedWidgetLogoCtx != null ? stackedWidgetLogoCtx.hashCode() : 0)) * 37;
        StackedWidgetOfferPresentation stackedWidgetOfferPresentation = this.vendor_offer;
        int iHashCode3 = (iHashCode2 + (stackedWidgetOfferPresentation != null ? stackedWidgetOfferPresentation.hashCode() : 0)) * 37;
        StackedWidgetOfferPresentation stackedWidgetOfferPresentation2 = this.extra_offer;
        int iHashCode4 = (iHashCode3 + (stackedWidgetOfferPresentation2 != null ? stackedWidgetOfferPresentation2.hashCode() : 0)) * 37;
        StackedWidgetOfferPresentation stackedWidgetOfferPresentation3 = this.customer_offer;
        int iHashCode5 = (iHashCode4 + (stackedWidgetOfferPresentation3 != null ? stackedWidgetOfferPresentation3.hashCode() : 0)) * 37;
        StackedWidgetOffersWrapper stackedWidgetOffersWrapper = this.other_offers;
        int iHashCode6 = iHashCode5 + (stackedWidgetOffersWrapper != null ? stackedWidgetOffersWrapper.hashCode() : 0);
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
        StackedWidgetLogoCtx stackedWidgetLogoCtx = this.one_exclusive;
        if (stackedWidgetLogoCtx != null) {
            arrayList.add("one_exclusive=" + stackedWidgetLogoCtx);
        }
        StackedWidgetOfferPresentation stackedWidgetOfferPresentation = this.vendor_offer;
        if (stackedWidgetOfferPresentation != null) {
            arrayList.add("vendor_offer=" + stackedWidgetOfferPresentation);
        }
        StackedWidgetOfferPresentation stackedWidgetOfferPresentation2 = this.extra_offer;
        if (stackedWidgetOfferPresentation2 != null) {
            arrayList.add("extra_offer=" + stackedWidgetOfferPresentation2);
        }
        StackedWidgetOfferPresentation stackedWidgetOfferPresentation3 = this.customer_offer;
        if (stackedWidgetOfferPresentation3 != null) {
            arrayList.add("customer_offer=" + stackedWidgetOfferPresentation3);
        }
        StackedWidgetOffersWrapper stackedWidgetOffersWrapper = this.other_offers;
        if (stackedWidgetOffersWrapper != null) {
            arrayList.add("other_offers=" + stackedWidgetOffersWrapper);
        }
        return CollectionsKt.b0(arrayList, ", ", "StackedWidgetOfferInfoV2{", "}", null, 56);
    }

    public StackedWidgetOfferInfoV2() {
        this(null, null, null, null, null, null, 63, null);
    }

    public StackedWidgetOfferInfoV2(StackedWidgetLogoCtx stackedWidgetLogoCtx, StackedWidgetOfferPresentation stackedWidgetOfferPresentation, StackedWidgetOfferPresentation stackedWidgetOfferPresentation2, StackedWidgetOfferPresentation stackedWidgetOfferPresentation3, StackedWidgetOffersWrapper stackedWidgetOffersWrapper, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.one_exclusive = stackedWidgetLogoCtx;
        this.vendor_offer = stackedWidgetOfferPresentation;
        this.extra_offer = stackedWidgetOfferPresentation2;
        this.customer_offer = stackedWidgetOfferPresentation3;
        this.other_offers = stackedWidgetOffersWrapper;
    }
}
