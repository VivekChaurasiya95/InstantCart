package com.swiggy.im.v1;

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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B-\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/swiggy/im/v1/MarkerCard;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "item_style", "", "Lcom/swiggy/im/v1/Marker;", "markers", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getItem_style", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Ljava/util/List;", "getMarkers", "()Ljava/util/List;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MarkerCard extends Message {

    @NotNull
    public static final ProtoAdapter<MarkerCard> ADAPTER = new q2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MarkerCard.class), "type.googleapis.com/swiggy.im.v1.MarkerCard", Syntax.PROTO_3, null, "swiggy/im/v1/marker_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", jsonName = "itemStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final ImageInfoLayoutCard.ItemStyle item_style;

    @WireField(adapter = "com.swiggy.im.v1.Marker#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<Marker> markers;

    public MarkerCard(ImageInfoLayoutCard.ItemStyle itemStyle, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : itemStyle, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MarkerCard)) {
            return false;
        }
        MarkerCard markerCard = (MarkerCard) obj;
        return Intrinsics.e(unknownFields(), markerCard.unknownFields()) && Intrinsics.e(this.item_style, markerCard.item_style) && Intrinsics.e(this.markers, markerCard.markers);
    }

    public final ImageInfoLayoutCard.ItemStyle getItem_style() {
        return this.item_style;
    }

    @NotNull
    public final List<Marker> getMarkers() {
        return this.markers;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        ImageInfoLayoutCard.ItemStyle itemStyle = this.item_style;
        int iHashCode2 = this.markers.hashCode() + ((iHashCode + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37);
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
        ImageInfoLayoutCard.ItemStyle itemStyle = this.item_style;
        if (itemStyle != null) {
            com.google.android.gms.internal.ads.a.t("item_style=", itemStyle, arrayList);
        }
        if (!this.markers.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("markers=", arrayList, this.markers);
        }
        return CollectionsKt.b0(arrayList, ", ", "MarkerCard{", "}", null, 56);
    }

    public MarkerCard(ImageInfoLayoutCard.ItemStyle itemStyle, @NotNull List<Marker> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.item_style = itemStyle;
        this.markers = Internal.immutableCopyOf("markers", list);
    }

    public MarkerCard() {
        this(null, null, null, 7, null);
    }
}
