package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Layout;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/DiscoverCardLayout;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "card_style", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "card_corner_radius", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getCard_style", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "getCard_corner_radius", "()Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DiscoverCardLayout extends Message {

    @NotNull
    public static final ProtoAdapter<DiscoverCardLayout> ADAPTER = new u2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DiscoverCardLayout.class), "type.googleapis.com/swiggy.presentation.food.v2.DiscoverCardLayout", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/discover_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$CornerRadius#ADAPTER", jsonName = "cardCornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Layout.CornerRadius card_corner_radius;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", jsonName = "cardStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final ImageInfoLayoutCard.ItemStyle card_style;

    public /* synthetic */ DiscoverCardLayout(ImageInfoLayoutCard.ItemStyle itemStyle, Layout.CornerRadius cornerRadius, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : itemStyle, (i2 & 2) != 0 ? null : cornerRadius, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DiscoverCardLayout)) {
            return false;
        }
        DiscoverCardLayout discoverCardLayout = (DiscoverCardLayout) obj;
        return Intrinsics.e(unknownFields(), discoverCardLayout.unknownFields()) && Intrinsics.e(this.card_style, discoverCardLayout.card_style) && Intrinsics.e(this.card_corner_radius, discoverCardLayout.card_corner_radius);
    }

    public final Layout.CornerRadius getCard_corner_radius() {
        return this.card_corner_radius;
    }

    public final ImageInfoLayoutCard.ItemStyle getCard_style() {
        return this.card_style;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        ImageInfoLayoutCard.ItemStyle itemStyle = this.card_style;
        int iHashCode2 = (iHashCode + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37;
        Layout.CornerRadius cornerRadius = this.card_corner_radius;
        int iHashCode3 = iHashCode2 + (cornerRadius != null ? cornerRadius.hashCode() : 0);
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
        ImageInfoLayoutCard.ItemStyle itemStyle = this.card_style;
        if (itemStyle != null) {
            com.google.android.gms.internal.ads.a.t("card_style=", itemStyle, arrayList);
        }
        Layout.CornerRadius cornerRadius = this.card_corner_radius;
        if (cornerRadius != null) {
            arrayList.add("card_corner_radius=" + cornerRadius);
        }
        return CollectionsKt.b0(arrayList, ", ", "DiscoverCardLayout{", "}", null, 56);
    }

    public DiscoverCardLayout() {
        this(null, null, null, 7, null);
    }

    public DiscoverCardLayout(ImageInfoLayoutCard.ItemStyle itemStyle, Layout.CornerRadius cornerRadius, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.card_style = itemStyle;
        this.card_corner_radius = cornerRadius;
    }
}
