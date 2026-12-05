package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CardInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Card;", "card", "Lcom/swiggy/gandalf/widgets/v2/GroupedCard;", "grouped_card", "Lcom/swiggy/gandalf/widgets/v2/CardList;", "card_list", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Card;Lcom/swiggy/gandalf/widgets/v2/GroupedCard;Lcom/swiggy/gandalf/widgets/v2/CardList;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Card;", "getCard", "()Lcom/swiggy/gandalf/widgets/v2/Card;", "Lcom/swiggy/gandalf/widgets/v2/GroupedCard;", "getGrouped_card", "()Lcom/swiggy/gandalf/widgets/v2/GroupedCard;", "Lcom/swiggy/gandalf/widgets/v2/CardList;", "getCard_list", "()Lcom/swiggy/gandalf/widgets/v2/CardList;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CardInfo extends Message {

    @NotNull
    public static final ProtoAdapter<CardInfo> ADAPTER = new z2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CardInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CardInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Card#ADAPTER", oneofName = "info", schemaIndex = 0, tag = 1)
    private final Card card;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CardList#ADAPTER", jsonName = "cardList", oneofName = "info", schemaIndex = 2, tag = 3)
    private final CardList card_list;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GroupedCard#ADAPTER", jsonName = "groupedCard", oneofName = "info", schemaIndex = 1, tag = 2)
    private final GroupedCard grouped_card;

    public /* synthetic */ CardInfo(Card card, GroupedCard groupedCard, CardList cardList, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : card, (i2 & 2) != 0 ? null : groupedCard, (i2 & 4) != 0 ? null : cardList, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CardInfo)) {
            return false;
        }
        CardInfo cardInfo = (CardInfo) obj;
        return Intrinsics.e(unknownFields(), cardInfo.unknownFields()) && Intrinsics.e(this.card, cardInfo.card) && Intrinsics.e(this.grouped_card, cardInfo.grouped_card) && Intrinsics.e(this.card_list, cardInfo.card_list);
    }

    public final Card getCard() {
        return this.card;
    }

    public final CardList getCard_list() {
        return this.card_list;
    }

    public final GroupedCard getGrouped_card() {
        return this.grouped_card;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Card card = this.card;
        int iHashCode2 = (iHashCode + (card != null ? card.hashCode() : 0)) * 37;
        GroupedCard groupedCard = this.grouped_card;
        int iHashCode3 = (iHashCode2 + (groupedCard != null ? groupedCard.hashCode() : 0)) * 37;
        CardList cardList = this.card_list;
        int iHashCode4 = iHashCode3 + (cardList != null ? cardList.hashCode() : 0);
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
        Card card = this.card;
        if (card != null) {
            arrayList.add("card=" + card);
        }
        GroupedCard groupedCard = this.grouped_card;
        if (groupedCard != null) {
            arrayList.add("grouped_card=" + groupedCard);
        }
        CardList cardList = this.card_list;
        if (cardList != null) {
            arrayList.add("card_list=" + cardList);
        }
        return CollectionsKt.b0(arrayList, ", ", "CardInfo{", "}", null, 56);
    }

    public CardInfo() {
        this(null, null, null, null, 15, null);
    }

    public CardInfo(Card card, GroupedCard groupedCard, CardList cardList, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.card = card;
        this.grouped_card = groupedCard;
        this.card_list = cardList;
        if (Internal.countNonNull(card, groupedCard, cardList) <= 1) {
            return;
        }
        com.google.gson.internal.c.t("At most one of card, grouped_card, card_list may be non-null");
        throw null;
    }
}
