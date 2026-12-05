package com.swiggy.gandalf.widgets.v2;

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
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CardList;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/Card;", "cards", "Lcom/swiggy/gandalf/widgets/v2/CardListType;", "card_list_type", "Lcom/swiggy/gandalf/widgets/v2/CardListViewType;", "card_list_view_type", "Lcom/swiggy/gandalf/widgets/v2/CardListStyle;", "card_list_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/CardListType;Lcom/swiggy/gandalf/widgets/v2/CardListViewType;Lcom/swiggy/gandalf/widgets/v2/CardListStyle;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/CardListType;", "getCard_list_type", "()Lcom/swiggy/gandalf/widgets/v2/CardListType;", "Lcom/swiggy/gandalf/widgets/v2/CardListViewType;", "getCard_list_view_type", "()Lcom/swiggy/gandalf/widgets/v2/CardListViewType;", "Lcom/swiggy/gandalf/widgets/v2/CardListStyle;", "getCard_list_style", "()Lcom/swiggy/gandalf/widgets/v2/CardListStyle;", "Ljava/util/List;", "getCards", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CardList extends Message {

    @NotNull
    public static final ProtoAdapter<CardList> ADAPTER = new a3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CardList.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CardList", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CardListStyle#ADAPTER", jsonName = "cardListStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final CardListStyle card_list_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CardListType#ADAPTER", jsonName = "cardListType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final CardListType card_list_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CardListViewType#ADAPTER", jsonName = "cardListViewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final CardListViewType card_list_view_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Card#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<Card> cards;

    public CardList(List list, CardListType cardListType, CardListViewType cardListViewType, CardListStyle cardListStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? CardListType.CARD_LIST_TYPE_INVALID.INSTANCE : cardListType, (i2 & 4) != 0 ? CardListViewType.CARD_LIST_VIEW_TYPE_INVALID.INSTANCE : cardListViewType, (i2 & 8) != 0 ? null : cardListStyle, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static CardList a(CardList cardList, List list, CardListStyle cardListStyle, ByteString byteString) {
        CardListType cardListType = cardList.card_list_type;
        CardListViewType cardListViewType = cardList.card_list_view_type;
        cardList.getClass();
        return new CardList(list, cardListType, cardListViewType, cardListStyle, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CardList)) {
            return false;
        }
        CardList cardList = (CardList) obj;
        return Intrinsics.e(unknownFields(), cardList.unknownFields()) && Intrinsics.e(this.cards, cardList.cards) && Intrinsics.e(this.card_list_type, cardList.card_list_type) && Intrinsics.e(this.card_list_view_type, cardList.card_list_view_type) && Intrinsics.e(this.card_list_style, cardList.card_list_style);
    }

    public final CardListStyle getCard_list_style() {
        return this.card_list_style;
    }

    @NotNull
    public final CardListType getCard_list_type() {
        return this.card_list_type;
    }

    @NotNull
    public final CardListViewType getCard_list_view_type() {
        return this.card_list_view_type;
    }

    @NotNull
    public final List<Card> getCards() {
        return this.cards;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.card_list_view_type.hashCode() + ((this.card_list_type.hashCode() + androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.cards)) * 37)) * 37;
        CardListStyle cardListStyle = this.card_list_style;
        int iHashCode2 = iHashCode + (cardListStyle != null ? cardListStyle.hashCode() : 0);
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
        if (!this.cards.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("cards=", arrayList, this.cards);
        }
        arrayList.add("card_list_type=" + this.card_list_type);
        arrayList.add("card_list_view_type=" + this.card_list_view_type);
        CardListStyle cardListStyle = this.card_list_style;
        if (cardListStyle != null) {
            arrayList.add("card_list_style=" + cardListStyle);
        }
        return CollectionsKt.b0(arrayList, ", ", "CardList{", "}", null, 56);
    }

    public CardList(@NotNull List<Card> list, @NotNull CardListType cardListType, @NotNull CardListViewType cardListViewType, CardListStyle cardListStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.card_list_type = cardListType;
        this.card_list_view_type = cardListViewType;
        this.card_list_style = cardListStyle;
        this.cards = Internal.immutableCopyOf("cards", list);
    }

    public CardList() {
        this(null, null, null, null, null, 31, null);
    }
}
