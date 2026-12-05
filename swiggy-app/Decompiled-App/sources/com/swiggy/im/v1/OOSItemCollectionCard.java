package com.swiggy.im.v1;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B[\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/swiggy/im/v1/OOSItemCollectionCard;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "action_text", "background_image", "Lcom/swiggy/im/v1/ItemCollectionCard;", FirebaseAnalytics.Param.ITEMS, "", "scrollable_item_count", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "view_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/im/v1/ItemCollectionCard;ILcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getAction_text", "getBackground_image", "Lcom/swiggy/im/v1/ItemCollectionCard;", "getItems", "()Lcom/swiggy/im/v1/ItemCollectionCard;", "I", "getScrollable_item_count", "()I", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "getView_type", "()Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OOSItemCollectionCard extends Message {

    @NotNull
    public static final ProtoAdapter<OOSItemCollectionCard> ADAPTER = new h3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OOSItemCollectionCard.class), "type.googleapis.com/swiggy.im.v1.OOSItemCollectionCard", Syntax.PROTO_3, null, "swiggy/im/v1/oos_item_collection_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "actionText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String action_text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String background_image;

    @WireField(adapter = "com.swiggy.im.v1.ItemCollectionCard#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final ItemCollectionCard items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "scrollableItemCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final int scrollable_item_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.im.v1.ItemCollectionCard$ViewType#ADAPTER", jsonName = "viewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final ItemCollectionCard.ViewType view_type;

    public /* synthetic */ OOSItemCollectionCard(String str, String str2, String str3, ItemCollectionCard itemCollectionCard, int i2, Analytics analytics, ItemCollectionCard.ViewType viewType, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? null : itemCollectionCard, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) != 0 ? null : analytics, (i3 & 64) != 0 ? ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE : viewType, (i3 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static OOSItemCollectionCard a(OOSItemCollectionCard oOSItemCollectionCard, ItemCollectionCard itemCollectionCard, Analytics analytics, ByteString byteString) {
        String str = oOSItemCollectionCard.title;
        String str2 = oOSItemCollectionCard.action_text;
        String str3 = oOSItemCollectionCard.background_image;
        int i2 = oOSItemCollectionCard.scrollable_item_count;
        ItemCollectionCard.ViewType viewType = oOSItemCollectionCard.view_type;
        oOSItemCollectionCard.getClass();
        return new OOSItemCollectionCard(str, str2, str3, itemCollectionCard, i2, analytics, viewType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OOSItemCollectionCard)) {
            return false;
        }
        OOSItemCollectionCard oOSItemCollectionCard = (OOSItemCollectionCard) obj;
        return Intrinsics.e(unknownFields(), oOSItemCollectionCard.unknownFields()) && Intrinsics.e(this.title, oOSItemCollectionCard.title) && Intrinsics.e(this.action_text, oOSItemCollectionCard.action_text) && Intrinsics.e(this.background_image, oOSItemCollectionCard.background_image) && Intrinsics.e(this.items, oOSItemCollectionCard.items) && this.scrollable_item_count == oOSItemCollectionCard.scrollable_item_count && Intrinsics.e(this.analytics, oOSItemCollectionCard.analytics) && Intrinsics.e(this.view_type, oOSItemCollectionCard.view_type);
    }

    @NotNull
    public final String getAction_text() {
        return this.action_text;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getBackground_image() {
        return this.background_image;
    }

    public final ItemCollectionCard getItems() {
        return this.items;
    }

    public final int getScrollable_item_count() {
        return this.scrollable_item_count;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final ItemCollectionCard.ViewType getView_type() {
        return this.view_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.action_text), 37, this.background_image);
        ItemCollectionCard itemCollectionCard = this.items;
        int iB2 = androidx.camera.camera2.internal.l.b(this.scrollable_item_count, (iB + (itemCollectionCard != null ? itemCollectionCard.hashCode() : 0)) * 37, 37);
        Analytics analytics = this.analytics;
        int iHashCode = this.view_type.hashCode() + ((iB2 + (analytics != null ? analytics.hashCode() : 0)) * 37);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("action_text=", Internal.sanitize(this.action_text), arrayList);
        com.google.android.gms.internal.ads.a.v("background_image=", Internal.sanitize(this.background_image), arrayList);
        ItemCollectionCard itemCollectionCard = this.items;
        if (itemCollectionCard != null) {
            arrayList.add("items=" + itemCollectionCard);
        }
        com.appsflyer.internal.k.q(this.scrollable_item_count, "scrollable_item_count=", arrayList);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        arrayList.add("view_type=" + this.view_type);
        return CollectionsKt.b0(arrayList, ", ", "OOSItemCollectionCard{", "}", null, 56);
    }

    public OOSItemCollectionCard() {
        this(null, null, null, null, 0, null, null, null, 255, null);
    }

    public OOSItemCollectionCard(@NotNull String str, @NotNull String str2, @NotNull String str3, ItemCollectionCard itemCollectionCard, int i2, Analytics analytics, @NotNull ItemCollectionCard.ViewType viewType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.action_text = str2;
        this.background_image = str3;
        this.items = itemCollectionCard;
        this.scrollable_item_count = i2;
        this.analytics = analytics;
        this.view_type = viewType;
    }
}
