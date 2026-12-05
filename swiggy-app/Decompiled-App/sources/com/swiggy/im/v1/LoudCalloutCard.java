package com.swiggy.im.v1;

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
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/im/v1/LoudCalloutCard;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/im/v1/LoudCallout;", "loud_callout", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/im/v1/LoudCallout;Lokio/ByteString;)V", "Lcom/swiggy/im/v1/LoudCallout;", "getLoud_callout", "()Lcom/swiggy/im/v1/LoudCallout;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LoudCalloutCard extends Message {

    @NotNull
    public static final ProtoAdapter<LoudCalloutCard> ADAPTER = new l2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LoudCalloutCard.class), "type.googleapis.com/swiggy.im.v1.LoudCalloutCard", Syntax.PROTO_3, null, "swiggy/im/v1/loud_callout_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.im.v1.LoudCallout#ADAPTER", jsonName = "loudCallout", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final LoudCallout loud_callout;

    public /* synthetic */ LoudCalloutCard(LoudCallout loudCallout, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : loudCallout, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LoudCalloutCard)) {
            return false;
        }
        LoudCalloutCard loudCalloutCard = (LoudCalloutCard) obj;
        return Intrinsics.e(unknownFields(), loudCalloutCard.unknownFields()) && Intrinsics.e(this.loud_callout, loudCalloutCard.loud_callout);
    }

    public final LoudCallout getLoud_callout() {
        return this.loud_callout;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        LoudCallout loudCallout = this.loud_callout;
        int iHashCode2 = iHashCode + (loudCallout != null ? loudCallout.hashCode() : 0);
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
        LoudCallout loudCallout = this.loud_callout;
        if (loudCallout != null) {
            arrayList.add("loud_callout=" + loudCallout);
        }
        return CollectionsKt.b0(arrayList, ", ", "LoudCalloutCard{", "}", null, 56);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LoudCalloutCard() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public LoudCalloutCard(LoudCallout loudCallout, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.loud_callout = loudCallout;
    }
}
