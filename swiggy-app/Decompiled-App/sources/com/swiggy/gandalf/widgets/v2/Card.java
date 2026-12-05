package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Card;", "Lcom/squareup/wire/Message;", "", "Lcom/squareup/wire/AnyMessage;", "card", "Lcom/swiggy/gandalf/widgets/v2/Relevance;", "relevance", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/squareup/wire/AnyMessage;Lcom/swiggy/gandalf/widgets/v2/Relevance;Lokio/ByteString;)V", "Lcom/squareup/wire/AnyMessage;", "getCard", "()Lcom/squareup/wire/AnyMessage;", "Lcom/swiggy/gandalf/widgets/v2/Relevance;", "getRelevance", "()Lcom/swiggy/gandalf/widgets/v2/Relevance;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Card extends Message {

    @NotNull
    public static final ProtoAdapter<Card> ADAPTER = new y2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Card.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Card", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.AnyMessage#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final AnyMessage card;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Relevance#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Relevance relevance;

    public /* synthetic */ Card(AnyMessage anyMessage, Relevance relevance, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : anyMessage, (i2 & 2) != 0 ? null : relevance, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Card)) {
            return false;
        }
        Card card = (Card) obj;
        return Intrinsics.e(unknownFields(), card.unknownFields()) && Intrinsics.e(this.card, card.card) && Intrinsics.e(this.relevance, card.relevance);
    }

    public final AnyMessage getCard() {
        return this.card;
    }

    public final Relevance getRelevance() {
        return this.relevance;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        AnyMessage anyMessage = this.card;
        int iHashCode2 = (iHashCode + (anyMessage != null ? anyMessage.hashCode() : 0)) * 37;
        Relevance relevance = this.relevance;
        int iHashCode3 = iHashCode2 + (relevance != null ? relevance.hashCode() : 0);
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
        AnyMessage anyMessage = this.card;
        if (anyMessage != null) {
            arrayList.add("card=" + anyMessage);
        }
        Relevance relevance = this.relevance;
        if (relevance != null) {
            arrayList.add("relevance=" + relevance);
        }
        return CollectionsKt.b0(arrayList, ", ", "Card{", "}", null, 56);
    }

    public Card() {
        this(null, null, null, 7, null);
    }

    public Card(AnyMessage anyMessage, Relevance relevance, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.card = anyMessage;
        this.relevance = relevance;
    }
}
