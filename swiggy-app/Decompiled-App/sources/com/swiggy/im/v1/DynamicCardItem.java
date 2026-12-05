package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/im/v1/DynamicCardItem;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/im/v1/ItemCollectionCard;", "item_collection_card", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;", "media_info_layout_card", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/im/v1/ItemCollectionCard;Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;Lokio/ByteString;)V", "Lcom/swiggy/im/v1/ItemCollectionCard;", "getItem_collection_card", "()Lcom/swiggy/im/v1/ItemCollectionCard;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;", "getMedia_info_layout_card", "()Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DynamicCardItem extends Message {

    @NotNull
    public static final ProtoAdapter<DynamicCardItem> ADAPTER = new i0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DynamicCardItem.class), "type.googleapis.com/swiggy.im.v1.DynamicCardItem", Syntax.PROTO_3, null, "swiggy/im/v1/dynamic_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.im.v1.ItemCollectionCard#ADAPTER", jsonName = "itemCollectionCard", oneofName = "card", schemaIndex = 0, tag = 1)
    private final ItemCollectionCard item_collection_card;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard#ADAPTER", jsonName = "mediaInfoLayoutCard", oneofName = "card", schemaIndex = 1, tag = 2)
    private final MediaInfoLayoutCard media_info_layout_card;

    public DynamicCardItem(ItemCollectionCard itemCollectionCard, MediaInfoLayoutCard mediaInfoLayoutCard, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.item_collection_card = itemCollectionCard;
        this.media_info_layout_card = mediaInfoLayoutCard;
        if (Internal.countNonNull(itemCollectionCard, mediaInfoLayoutCard) <= 1) {
            return;
        }
        com.google.gson.internal.c.t("At most one of item_collection_card, media_info_layout_card may be non-null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DynamicCardItem)) {
            return false;
        }
        DynamicCardItem dynamicCardItem = (DynamicCardItem) obj;
        return Intrinsics.e(unknownFields(), dynamicCardItem.unknownFields()) && Intrinsics.e(this.item_collection_card, dynamicCardItem.item_collection_card) && Intrinsics.e(this.media_info_layout_card, dynamicCardItem.media_info_layout_card);
    }

    public final ItemCollectionCard getItem_collection_card() {
        return this.item_collection_card;
    }

    public final MediaInfoLayoutCard getMedia_info_layout_card() {
        return this.media_info_layout_card;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        ItemCollectionCard itemCollectionCard = this.item_collection_card;
        int iHashCode2 = (iHashCode + (itemCollectionCard != null ? itemCollectionCard.hashCode() : 0)) * 37;
        MediaInfoLayoutCard mediaInfoLayoutCard = this.media_info_layout_card;
        int iHashCode3 = iHashCode2 + (mediaInfoLayoutCard != null ? mediaInfoLayoutCard.hashCode() : 0);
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
        ItemCollectionCard itemCollectionCard = this.item_collection_card;
        if (itemCollectionCard != null) {
            arrayList.add("item_collection_card=" + itemCollectionCard);
        }
        MediaInfoLayoutCard mediaInfoLayoutCard = this.media_info_layout_card;
        if (mediaInfoLayoutCard != null) {
            arrayList.add("media_info_layout_card=" + mediaInfoLayoutCard);
        }
        return CollectionsKt.b0(arrayList, ", ", "DynamicCardItem{", "}", null, 56);
    }

    public /* synthetic */ DynamicCardItem(ItemCollectionCard itemCollectionCard, MediaInfoLayoutCard mediaInfoLayoutCard, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : itemCollectionCard, (i2 & 2) != 0 ? null : mediaInfoLayoutCard, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public DynamicCardItem() {
        this(null, null, null, 7, null);
    }
}
