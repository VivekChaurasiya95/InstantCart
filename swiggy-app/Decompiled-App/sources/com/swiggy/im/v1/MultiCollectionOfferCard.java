package com.swiggy.im.v1;

import com.google.firebase.analytics.FirebaseAnalytics;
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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/swiggy/im/v1/MultiCollectionOfferCard;", "Lcom/squareup/wire/Message;", "", "", "surge_icon_id", "background_image_id", "", "Lcom/swiggy/im/v1/Item;", FirebaseAnalytics.Param.ITEMS, "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "item_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Lokio/ByteString;)V", "Ljava/lang/String;", "getSurge_icon_id", "()Ljava/lang/String;", "getBackground_image_id", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getItem_style", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MultiCollectionOfferCard extends Message {

    @NotNull
    public static final ProtoAdapter<MultiCollectionOfferCard> ADAPTER = new a3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MultiCollectionOfferCard.class), "type.googleapis.com/swiggy.im.v1.MultiCollectionOfferCard", Syntax.PROTO_3, null, "swiggy/im/v1/multi_collection_offer_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String background_image_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", jsonName = "itemStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final ImageInfoLayoutCard.ItemStyle item_style;

    @WireField(adapter = "com.swiggy.im.v1.Item#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<Item> items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "surgeIconId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String surge_icon_id;

    public MultiCollectionOfferCard(String str, String str2, List list, ImageInfoLayoutCard.ItemStyle itemStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? null : itemStyle, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static MultiCollectionOfferCard a(MultiCollectionOfferCard multiCollectionOfferCard, List list, ImageInfoLayoutCard.ItemStyle itemStyle, ByteString byteString) {
        String str = multiCollectionOfferCard.surge_icon_id;
        String str2 = multiCollectionOfferCard.background_image_id;
        multiCollectionOfferCard.getClass();
        return new MultiCollectionOfferCard(str, str2, list, itemStyle, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MultiCollectionOfferCard)) {
            return false;
        }
        MultiCollectionOfferCard multiCollectionOfferCard = (MultiCollectionOfferCard) obj;
        return Intrinsics.e(unknownFields(), multiCollectionOfferCard.unknownFields()) && Intrinsics.e(this.surge_icon_id, multiCollectionOfferCard.surge_icon_id) && Intrinsics.e(this.background_image_id, multiCollectionOfferCard.background_image_id) && Intrinsics.e(this.items, multiCollectionOfferCard.items) && Intrinsics.e(this.item_style, multiCollectionOfferCard.item_style);
    }

    @NotNull
    public final String getBackground_image_id() {
        return this.background_image_id;
    }

    public final ImageInfoLayoutCard.ItemStyle getItem_style() {
        return this.item_style;
    }

    @NotNull
    public final List<Item> getItems() {
        return this.items;
    }

    @NotNull
    public final String getSurge_icon_id() {
        return this.surge_icon_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.surge_icon_id), 37, this.background_image_id), 37, this.items);
        ImageInfoLayoutCard.ItemStyle itemStyle = this.item_style;
        int iHashCode = iD + (itemStyle != null ? itemStyle.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("surge_icon_id=", Internal.sanitize(this.surge_icon_id), arrayList);
        com.google.android.gms.internal.ads.a.v("background_image_id=", Internal.sanitize(this.background_image_id), arrayList);
        if (!this.items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("items=", arrayList, this.items);
        }
        ImageInfoLayoutCard.ItemStyle itemStyle = this.item_style;
        if (itemStyle != null) {
            com.google.android.gms.internal.ads.a.t("item_style=", itemStyle, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "MultiCollectionOfferCard{", "}", null, 56);
    }

    public MultiCollectionOfferCard() {
        this(null, null, null, null, null, 31, null);
    }

    public MultiCollectionOfferCard(@NotNull String str, @NotNull String str2, @NotNull List<Item> list, ImageInfoLayoutCard.ItemStyle itemStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.surge_icon_id = str;
        this.background_image_id = str2;
        this.item_style = itemStyle;
        this.items = Internal.immutableCopyOf(FirebaseAnalytics.Param.ITEMS, list);
    }
}
