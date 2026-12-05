package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/swiggy/im/v1/DynamicCard;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/im/v1/DynamicCardItem;", "cards", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "item_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getItem_style", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Ljava/util/List;", "getCards", "()Ljava/util/List;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DynamicCard extends Message {

    @NotNull
    public static final ProtoAdapter<DynamicCard> ADAPTER = new h0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DynamicCard.class), "type.googleapis.com/swiggy.im.v1.DynamicCard", Syntax.PROTO_3, null, "swiggy/im/v1/dynamic_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.im.v1.DynamicCardItem#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<DynamicCardItem> cards;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", jsonName = "itemStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final ImageInfoLayoutCard.ItemStyle item_style;

    public DynamicCard(List list, Analytics analytics, ImageInfoLayoutCard.ItemStyle itemStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : analytics, (i2 & 4) != 0 ? null : itemStyle, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DynamicCard)) {
            return false;
        }
        DynamicCard dynamicCard = (DynamicCard) obj;
        return Intrinsics.e(unknownFields(), dynamicCard.unknownFields()) && Intrinsics.e(this.cards, dynamicCard.cards) && Intrinsics.e(this.analytics, dynamicCard.analytics) && Intrinsics.e(this.item_style, dynamicCard.item_style);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final List<DynamicCardItem> getCards() {
        return this.cards;
    }

    public final ImageInfoLayoutCard.ItemStyle getItem_style() {
        return this.item_style;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.cards);
        Analytics analytics = this.analytics;
        int iHashCode = (iD + (analytics != null ? analytics.hashCode() : 0)) * 37;
        ImageInfoLayoutCard.ItemStyle itemStyle = this.item_style;
        int iHashCode2 = iHashCode + (itemStyle != null ? itemStyle.hashCode() : 0);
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
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        ImageInfoLayoutCard.ItemStyle itemStyle = this.item_style;
        if (itemStyle != null) {
            com.google.android.gms.internal.ads.a.t("item_style=", itemStyle, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "DynamicCard{", "}", null, 56);
    }

    public DynamicCard(@NotNull List<DynamicCardItem> list, Analytics analytics, ImageInfoLayoutCard.ItemStyle itemStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.analytics = analytics;
        this.item_style = itemStyle;
        this.cards = Internal.immutableCopyOf("cards", list);
    }

    public DynamicCard() {
        this(null, null, null, null, 15, null);
    }
}
