package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B7\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/swiggy/presentation/food/v2/StoryDiscoverCard;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/StoryDiscoverCard$StoryCardInfo;", "cards", "Lcom/swiggy/presentation/food/v2/DiscoverCardLayout;", "layout", "", "collection_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/presentation/food/v2/DiscoverCardLayout;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/DiscoverCardLayout;", "getLayout", "()Lcom/swiggy/presentation/food/v2/DiscoverCardLayout;", "Ljava/lang/String;", "getCollection_id", "()Ljava/lang/String;", "Ljava/util/List;", "getCards", "()Ljava/util/List;", "StoryCardInfo", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StoryDiscoverCard extends Message {

    @NotNull
    public static final ProtoAdapter<StoryDiscoverCard> ADAPTER = new tc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StoryDiscoverCard.class), "type.googleapis.com/swiggy.presentation.food.v2.StoryDiscoverCard", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/discover_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StoryDiscoverCard$StoryCardInfo#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<StoryCardInfo> cards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "collectionId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String collection_id;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DiscoverCardLayout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final DiscoverCardLayout layout;

    public StoryDiscoverCard(List list, DiscoverCardLayout discoverCardLayout, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : discoverCardLayout, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static StoryDiscoverCard a(StoryDiscoverCard storyDiscoverCard, List list, DiscoverCardLayout discoverCardLayout, ByteString byteString) {
        String str = storyDiscoverCard.collection_id;
        storyDiscoverCard.getClass();
        return new StoryDiscoverCard(list, discoverCardLayout, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StoryDiscoverCard)) {
            return false;
        }
        StoryDiscoverCard storyDiscoverCard = (StoryDiscoverCard) obj;
        return Intrinsics.e(unknownFields(), storyDiscoverCard.unknownFields()) && Intrinsics.e(this.cards, storyDiscoverCard.cards) && Intrinsics.e(this.layout, storyDiscoverCard.layout) && Intrinsics.e(this.collection_id, storyDiscoverCard.collection_id);
    }

    @NotNull
    public final List<StoryCardInfo> getCards() {
        return this.cards;
    }

    @NotNull
    public final String getCollection_id() {
        return this.collection_id;
    }

    public final DiscoverCardLayout getLayout() {
        return this.layout;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.cards);
        DiscoverCardLayout discoverCardLayout = this.layout;
        int iHashCode = this.collection_id.hashCode() + ((iD + (discoverCardLayout != null ? discoverCardLayout.hashCode() : 0)) * 37);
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
        if (!this.cards.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("cards=", arrayList, this.cards);
        }
        DiscoverCardLayout discoverCardLayout = this.layout;
        if (discoverCardLayout != null) {
            arrayList.add("layout=" + discoverCardLayout);
        }
        com.google.android.gms.internal.ads.a.v("collection_id=", Internal.sanitize(this.collection_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "StoryDiscoverCard{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/presentation/food/v2/StoryDiscoverCard$StoryCardInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/DiscoverCardEntity;", "entity", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/DiscoverCardEntity;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/DiscoverCardEntity;", "getEntity", "()Lcom/swiggy/presentation/food/v2/DiscoverCardEntity;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class StoryCardInfo extends Message {

        @NotNull
        public static final ProtoAdapter<StoryCardInfo> ADAPTER = new uc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StoryCardInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.StoryDiscoverCard.StoryCardInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/discover_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.presentation.food.v2.DiscoverCardEntity#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final DiscoverCardEntity entity;

        public /* synthetic */ StoryCardInfo(DiscoverCardEntity discoverCardEntity, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : discoverCardEntity, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof StoryCardInfo)) {
                return false;
            }
            StoryCardInfo storyCardInfo = (StoryCardInfo) obj;
            return Intrinsics.e(unknownFields(), storyCardInfo.unknownFields()) && Intrinsics.e(this.entity, storyCardInfo.entity);
        }

        public final DiscoverCardEntity getEntity() {
            return this.entity;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            DiscoverCardEntity discoverCardEntity = this.entity;
            int iHashCode2 = iHashCode + (discoverCardEntity != null ? discoverCardEntity.hashCode() : 0);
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
            DiscoverCardEntity discoverCardEntity = this.entity;
            if (discoverCardEntity != null) {
                arrayList.add("entity=" + discoverCardEntity);
            }
            return CollectionsKt.b0(arrayList, ", ", "StoryCardInfo{", "}", null, 56);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public StoryCardInfo() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public StoryCardInfo(DiscoverCardEntity discoverCardEntity, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.entity = discoverCardEntity;
        }
    }

    public StoryDiscoverCard(@NotNull List<StoryCardInfo> list, DiscoverCardLayout discoverCardLayout, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.layout = discoverCardLayout;
        this.collection_id = str;
        this.cards = Internal.immutableCopyOf("cards", list);
    }

    public StoryDiscoverCard() {
        this(null, null, null, null, 15, null);
    }
}
