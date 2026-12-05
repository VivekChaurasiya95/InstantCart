package com.swiggy.im.v1;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B_\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0018\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/swiggy/im/v1/StackedDiscoveryEntity;", "Lcom/squareup/wire/Message;", "", "", "entity_id", "entity_asset_id", "entity_title", "Lcom/swiggy/im/v1/ItemCollectionCard;", FirebaseAnalytics.Param.ITEMS, "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/im/v1/ItemDetail;", "item_details", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/im/v1/ItemCollectionCard;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/im/v1/ItemDetail;Lokio/ByteString;)V", "Ljava/lang/String;", "getEntity_id", "()Ljava/lang/String;", "getEntity_asset_id", "getEntity_title", "Lcom/swiggy/im/v1/ItemCollectionCard;", "getItems", "()Lcom/swiggy/im/v1/ItemCollectionCard;", "getItems$annotations", "()V", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/im/v1/ItemDetail;", "getItem_details", "()Lcom/swiggy/im/v1/ItemDetail;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StackedDiscoveryEntity extends Message {

    @NotNull
    public static final ProtoAdapter<StackedDiscoveryEntity> ADAPTER = new w4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StackedDiscoveryEntity.class), "type.googleapis.com/swiggy.im.v1.StackedDiscoveryEntity", Syntax.PROTO_3, null, "swiggy/im/v1/stacked_discovery_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityAssetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String entity_asset_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String entity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String entity_title;

    @WireField(adapter = "com.swiggy.im.v1.ItemDetail#ADAPTER", jsonName = "itemDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final ItemDetail item_details;

    @WireField(adapter = "com.swiggy.im.v1.ItemCollectionCard#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final ItemCollectionCard items;

    public /* synthetic */ StackedDiscoveryEntity(String str, String str2, String str3, ItemCollectionCard itemCollectionCard, Cta cta, Analytics analytics, ItemDetail itemDetail, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : itemCollectionCard, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? null : analytics, (i2 & 64) != 0 ? null : itemDetail, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static StackedDiscoveryEntity a(StackedDiscoveryEntity stackedDiscoveryEntity, ItemCollectionCard itemCollectionCard, Cta cta, Analytics analytics, ItemDetail itemDetail, ByteString byteString) {
        String str = stackedDiscoveryEntity.entity_id;
        String str2 = stackedDiscoveryEntity.entity_asset_id;
        String str3 = stackedDiscoveryEntity.entity_title;
        stackedDiscoveryEntity.getClass();
        return new StackedDiscoveryEntity(str, str2, str3, itemCollectionCard, cta, analytics, itemDetail, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getItems$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StackedDiscoveryEntity)) {
            return false;
        }
        StackedDiscoveryEntity stackedDiscoveryEntity = (StackedDiscoveryEntity) obj;
        return Intrinsics.e(unknownFields(), stackedDiscoveryEntity.unknownFields()) && Intrinsics.e(this.entity_id, stackedDiscoveryEntity.entity_id) && Intrinsics.e(this.entity_asset_id, stackedDiscoveryEntity.entity_asset_id) && Intrinsics.e(this.entity_title, stackedDiscoveryEntity.entity_title) && Intrinsics.e(this.items, stackedDiscoveryEntity.items) && Intrinsics.e(this.cta, stackedDiscoveryEntity.cta) && Intrinsics.e(this.analytics, stackedDiscoveryEntity.analytics) && Intrinsics.e(this.item_details, stackedDiscoveryEntity.item_details);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final String getEntity_asset_id() {
        return this.entity_asset_id;
    }

    @NotNull
    public final String getEntity_id() {
        return this.entity_id;
    }

    @NotNull
    public final String getEntity_title() {
        return this.entity_title;
    }

    public final ItemDetail getItem_details() {
        return this.item_details;
    }

    public final ItemCollectionCard getItems() {
        return this.items;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.entity_id), 37, this.entity_asset_id), 37, this.entity_title);
        ItemCollectionCard itemCollectionCard = this.items;
        int iHashCode = (iB + (itemCollectionCard != null ? itemCollectionCard.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode2 = (iHashCode + (cta != null ? cta.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode3 = (iHashCode2 + (analytics != null ? analytics.hashCode() : 0)) * 37;
        ItemDetail itemDetail = this.item_details;
        int iHashCode4 = iHashCode3 + (itemDetail != null ? itemDetail.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("entity_id=", Internal.sanitize(this.entity_id), arrayList);
        com.google.android.gms.internal.ads.a.v("entity_asset_id=", Internal.sanitize(this.entity_asset_id), arrayList);
        com.google.android.gms.internal.ads.a.v("entity_title=", Internal.sanitize(this.entity_title), arrayList);
        ItemCollectionCard itemCollectionCard = this.items;
        if (itemCollectionCard != null) {
            arrayList.add("items=" + itemCollectionCard);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        ItemDetail itemDetail = this.item_details;
        if (itemDetail != null) {
            arrayList.add("item_details=" + itemDetail);
        }
        return CollectionsKt.b0(arrayList, ", ", "StackedDiscoveryEntity{", "}", null, 56);
    }

    public StackedDiscoveryEntity() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public StackedDiscoveryEntity(@NotNull String str, @NotNull String str2, @NotNull String str3, ItemCollectionCard itemCollectionCard, Cta cta, Analytics analytics, ItemDetail itemDetail, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.entity_id = str;
        this.entity_asset_id = str2;
        this.entity_title = str3;
        this.items = itemCollectionCard;
        this.cta = cta;
        this.analytics = analytics;
        this.item_details = itemDetail;
    }
}
