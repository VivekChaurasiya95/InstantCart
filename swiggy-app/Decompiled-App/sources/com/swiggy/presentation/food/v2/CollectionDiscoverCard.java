package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B9\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/swiggy/presentation/food/v2/CollectionDiscoverCard;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/CollectionDiscoverCard$CollectionCardInfo;", "cards", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ImageCardInfo;", "view_more", "Lcom/swiggy/presentation/food/v2/DiscoverCardLayout;", "layout", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ImageCardInfo;Lcom/swiggy/presentation/food/v2/DiscoverCardLayout;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ImageCardInfo;", "getView_more", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ImageCardInfo;", "Lcom/swiggy/presentation/food/v2/DiscoverCardLayout;", "getLayout", "()Lcom/swiggy/presentation/food/v2/DiscoverCardLayout;", "Ljava/util/List;", "getCards", "()Ljava/util/List;", "CollectionCardInfo", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CollectionDiscoverCard extends Message {

    @NotNull
    public static final ProtoAdapter<CollectionDiscoverCard> ADAPTER = new b1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CollectionDiscoverCard.class), "type.googleapis.com/swiggy.presentation.food.v2.CollectionDiscoverCard", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/discover_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.CollectionDiscoverCard$CollectionCardInfo#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<CollectionCardInfo> cards;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DiscoverCardLayout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final DiscoverCardLayout layout;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ImageCardInfo#ADAPTER", jsonName = "viewMore", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final ImageInfoLayoutCard.ImageCardInfo view_more;

    public CollectionDiscoverCard(List list, ImageInfoLayoutCard.ImageCardInfo imageCardInfo, DiscoverCardLayout discoverCardLayout, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : imageCardInfo, (i2 & 4) != 0 ? null : discoverCardLayout, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CollectionDiscoverCard)) {
            return false;
        }
        CollectionDiscoverCard collectionDiscoverCard = (CollectionDiscoverCard) obj;
        return Intrinsics.e(unknownFields(), collectionDiscoverCard.unknownFields()) && Intrinsics.e(this.cards, collectionDiscoverCard.cards) && Intrinsics.e(this.view_more, collectionDiscoverCard.view_more) && Intrinsics.e(this.layout, collectionDiscoverCard.layout);
    }

    @NotNull
    public final List<CollectionCardInfo> getCards() {
        return this.cards;
    }

    public final DiscoverCardLayout getLayout() {
        return this.layout;
    }

    public final ImageInfoLayoutCard.ImageCardInfo getView_more() {
        return this.view_more;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.cards);
        ImageInfoLayoutCard.ImageCardInfo imageCardInfo = this.view_more;
        int iHashCode = (iD + (imageCardInfo != null ? imageCardInfo.hashCode() : 0)) * 37;
        DiscoverCardLayout discoverCardLayout = this.layout;
        int iHashCode2 = iHashCode + (discoverCardLayout != null ? discoverCardLayout.hashCode() : 0);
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
        ImageInfoLayoutCard.ImageCardInfo imageCardInfo = this.view_more;
        if (imageCardInfo != null) {
            arrayList.add("view_more=" + imageCardInfo);
        }
        DiscoverCardLayout discoverCardLayout = this.layout;
        if (discoverCardLayout != null) {
            arrayList.add("layout=" + discoverCardLayout);
        }
        return CollectionsKt.b0(arrayList, ", ", "CollectionDiscoverCard{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B7\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/swiggy/presentation/food/v2/CollectionDiscoverCard$CollectionCardInfo;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/DiscoverCardEntity;", "entities", "Lcom/swiggy/presentation/food/v2/CollectionThumbnail;", "thumbnail", "", "collection_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/presentation/food/v2/CollectionThumbnail;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/CollectionThumbnail;", "getThumbnail", "()Lcom/swiggy/presentation/food/v2/CollectionThumbnail;", "Ljava/lang/String;", "getCollection_id", "()Ljava/lang/String;", "Ljava/util/List;", "getEntities", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class CollectionCardInfo extends Message {

        @NotNull
        public static final ProtoAdapter<CollectionCardInfo> ADAPTER = new a1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CollectionCardInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.CollectionDiscoverCard.CollectionCardInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/discover_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "collectionId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String collection_id;

        @WireField(adapter = "com.swiggy.presentation.food.v2.DiscoverCardEntity#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
        @NotNull
        private final List<DiscoverCardEntity> entities;

        @WireField(adapter = "com.swiggy.presentation.food.v2.CollectionThumbnail#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final CollectionThumbnail thumbnail;

        public CollectionCardInfo(List list, CollectionThumbnail collectionThumbnail, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : collectionThumbnail, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static CollectionCardInfo a(CollectionCardInfo collectionCardInfo, List list, CollectionThumbnail collectionThumbnail, ByteString byteString) {
            String str = collectionCardInfo.collection_id;
            collectionCardInfo.getClass();
            return new CollectionCardInfo(list, collectionThumbnail, str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CollectionCardInfo)) {
                return false;
            }
            CollectionCardInfo collectionCardInfo = (CollectionCardInfo) obj;
            return Intrinsics.e(unknownFields(), collectionCardInfo.unknownFields()) && Intrinsics.e(this.entities, collectionCardInfo.entities) && Intrinsics.e(this.thumbnail, collectionCardInfo.thumbnail) && Intrinsics.e(this.collection_id, collectionCardInfo.collection_id);
        }

        @NotNull
        public final String getCollection_id() {
            return this.collection_id;
        }

        @NotNull
        public final List<DiscoverCardEntity> getEntities() {
            return this.entities;
        }

        public final CollectionThumbnail getThumbnail() {
            return this.thumbnail;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.entities);
            CollectionThumbnail collectionThumbnail = this.thumbnail;
            int iHashCode = this.collection_id.hashCode() + ((iD + (collectionThumbnail != null ? collectionThumbnail.hashCode() : 0)) * 37);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            if (!this.entities.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("entities=", arrayList, this.entities);
            }
            CollectionThumbnail collectionThumbnail = this.thumbnail;
            if (collectionThumbnail != null) {
                arrayList.add("thumbnail=" + collectionThumbnail);
            }
            com.google.android.gms.internal.ads.a.v("collection_id=", Internal.sanitize(this.collection_id), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "CollectionCardInfo{", "}", null, 56);
        }

        public CollectionCardInfo() {
            this(null, null, null, null, 15, null);
        }

        public CollectionCardInfo(@NotNull List<DiscoverCardEntity> list, CollectionThumbnail collectionThumbnail, @NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.thumbnail = collectionThumbnail;
            this.collection_id = str;
            this.entities = Internal.immutableCopyOf("entities", list);
        }
    }

    public CollectionDiscoverCard(@NotNull List<CollectionCardInfo> list, ImageInfoLayoutCard.ImageCardInfo imageCardInfo, DiscoverCardLayout discoverCardLayout, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.view_more = imageCardInfo;
        this.layout = discoverCardLayout;
        this.cards = Internal.immutableCopyOf("cards", list);
    }

    public CollectionDiscoverCard() {
        this(null, null, null, null, 15, null);
    }
}
