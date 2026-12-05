package com.swiggy.discountgateway.discountshared.v1;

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
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/ScratchCard;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/discountgateway/discountshared/v1/Image;", "overlay_image", "Lcom/swiggy/discountgateway/discountshared/v1/Callout;", "callout", "Lcom/swiggy/discountgateway/discountshared/v1/Cta;", "cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/discountgateway/discountshared/v1/Image;Lcom/swiggy/discountgateway/discountshared/v1/Callout;Lcom/swiggy/discountgateway/discountshared/v1/Cta;Lokio/ByteString;)V", "Lcom/swiggy/discountgateway/discountshared/v1/Image;", "getOverlay_image", "()Lcom/swiggy/discountgateway/discountshared/v1/Image;", "Lcom/swiggy/discountgateway/discountshared/v1/Callout;", "getCallout", "()Lcom/swiggy/discountgateway/discountshared/v1/Callout;", "Lcom/swiggy/discountgateway/discountshared/v1/Cta;", "getCta", "()Lcom/swiggy/discountgateway/discountshared/v1/Cta;", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ScratchCard extends Message {

    @NotNull
    public static final ProtoAdapter<ScratchCard> ADAPTER = new l(FieldEncoding.LENGTH_DELIMITED, q.a(ScratchCard.class), "type.googleapis.com/com.swiggy.discountgateway.discountshared.v1.ScratchCard", Syntax.PROTO_3, null, "com/swiggy/discountgateway/discountshared/v1/presentation.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.discountgateway.discountshared.v1.Callout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Callout callout;

    @WireField(adapter = "com.swiggy.discountgateway.discountshared.v1.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.discountgateway.discountshared.v1.Image#ADAPTER", jsonName = "overlayImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Image overlay_image;

    public /* synthetic */ ScratchCard(Image image, Callout callout, Cta cta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : image, (i2 & 2) != 0 ? null : callout, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ScratchCard)) {
            return false;
        }
        ScratchCard scratchCard = (ScratchCard) obj;
        return Intrinsics.e(unknownFields(), scratchCard.unknownFields()) && Intrinsics.e(this.overlay_image, scratchCard.overlay_image) && Intrinsics.e(this.callout, scratchCard.callout) && Intrinsics.e(this.cta, scratchCard.cta);
    }

    public final Callout getCallout() {
        return this.callout;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final Image getOverlay_image() {
        return this.overlay_image;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Image image = this.overlay_image;
        int iHashCode2 = (iHashCode + (image != null ? image.hashCode() : 0)) * 37;
        Callout callout = this.callout;
        int iHashCode3 = (iHashCode2 + (callout != null ? callout.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode4 = iHashCode3 + (cta != null ? cta.hashCode() : 0);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Image image = this.overlay_image;
        if (image != null) {
            arrayList.add("overlay_image=" + image);
        }
        Callout callout = this.callout;
        if (callout != null) {
            arrayList.add("callout=" + callout);
        }
        Cta cta = this.cta;
        if (cta != null) {
            arrayList.add("cta=" + cta);
        }
        return CollectionsKt.b0(arrayList, ", ", "ScratchCard{", "}", null, 56);
    }

    public ScratchCard() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScratchCard(Image image, Callout callout, Cta cta, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        byteString.getClass();
        this.overlay_image = image;
        this.callout = callout;
        this.cta = cta;
    }
}
