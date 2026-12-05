package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/Offer;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/OfferInfo;", "info", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/OfferInfo;Lcom/swiggy/gandalf/widgets/v2/Cta;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/OfferInfo;", "getInfo", "()Lcom/swiggy/presentation/food/v2/OfferInfo;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Offer extends Message {

    @NotNull
    public static final ProtoAdapter<Offer> ADAPTER = new u7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Offer.class), "type.googleapis.com/swiggy.presentation.food.v2.Offer", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/offer.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.presentation.food.v2.OfferInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final OfferInfo info;

    public /* synthetic */ Offer(OfferInfo offerInfo, Cta cta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : offerInfo, (i2 & 2) != 0 ? null : cta, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Offer)) {
            return false;
        }
        Offer offer = (Offer) obj;
        return Intrinsics.e(unknownFields(), offer.unknownFields()) && Intrinsics.e(this.info, offer.info) && Intrinsics.e(this.cta, offer.cta);
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final OfferInfo getInfo() {
        return this.info;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        OfferInfo offerInfo = this.info;
        int iHashCode2 = (iHashCode + (offerInfo != null ? offerInfo.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode3 = iHashCode2 + (cta != null ? cta.hashCode() : 0);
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
        OfferInfo offerInfo = this.info;
        if (offerInfo != null) {
            arrayList.add("info=" + offerInfo);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "Offer{", "}", null, 56);
    }

    public Offer() {
        this(null, null, null, 7, null);
    }

    public Offer(OfferInfo offerInfo, Cta cta, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.info = offerInfo;
        this.cta = cta;
    }
}
