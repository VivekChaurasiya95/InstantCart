package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.CornerRadius;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/swiggy/im/v1/ThemeSelector;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/im/v1/ItemStyle;", "item_style", "Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "corner_radius", "", "Lcom/swiggy/im/v1/GiftCardTheme;", "themes", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/im/v1/ItemStyle;Lcom/swiggy/gandalf/widgets/v2/CornerRadius;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/im/v1/ItemStyle;", "getItem_style", "()Lcom/swiggy/im/v1/ItemStyle;", "Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "getCorner_radius", "()Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "Ljava/util/List;", "getThemes", "()Ljava/util/List;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ThemeSelector extends Message {

    @NotNull
    public static final ProtoAdapter<ThemeSelector> ADAPTER = new p5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ThemeSelector.class), "type.googleapis.com/swiggy.im.v1.ThemeSelector", Syntax.PROTO_3, null, "swiggy/im/v1/customize_item_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CornerRadius#ADAPTER", jsonName = "cornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final CornerRadius corner_radius;

    @WireField(adapter = "com.swiggy.im.v1.ItemStyle#ADAPTER", jsonName = "itemStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final ItemStyle item_style;

    @WireField(adapter = "com.swiggy.im.v1.GiftCardTheme#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<GiftCardTheme> themes;

    public ThemeSelector(ItemStyle itemStyle, CornerRadius cornerRadius, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : itemStyle, (i2 & 2) != 0 ? null : cornerRadius, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ThemeSelector)) {
            return false;
        }
        ThemeSelector themeSelector = (ThemeSelector) obj;
        return Intrinsics.e(unknownFields(), themeSelector.unknownFields()) && Intrinsics.e(this.item_style, themeSelector.item_style) && Intrinsics.e(this.corner_radius, themeSelector.corner_radius) && Intrinsics.e(this.themes, themeSelector.themes);
    }

    public final CornerRadius getCorner_radius() {
        return this.corner_radius;
    }

    public final ItemStyle getItem_style() {
        return this.item_style;
    }

    @NotNull
    public final List<GiftCardTheme> getThemes() {
        return this.themes;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        ItemStyle itemStyle = this.item_style;
        int iHashCode2 = (iHashCode + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37;
        CornerRadius cornerRadius = this.corner_radius;
        int iHashCode3 = this.themes.hashCode() + ((iHashCode2 + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 37);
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
        ItemStyle itemStyle = this.item_style;
        if (itemStyle != null) {
            arrayList.add("item_style=" + itemStyle);
        }
        CornerRadius cornerRadius = this.corner_radius;
        if (cornerRadius != null) {
            arrayList.add("corner_radius=" + cornerRadius);
        }
        if (!this.themes.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("themes=", arrayList, this.themes);
        }
        return CollectionsKt.b0(arrayList, ", ", "ThemeSelector{", "}", null, 56);
    }

    public ThemeSelector(ItemStyle itemStyle, CornerRadius cornerRadius, @NotNull List<GiftCardTheme> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.item_style = itemStyle;
        this.corner_radius = cornerRadius;
        this.themes = Internal.immutableCopyOf("themes", list);
    }

    public ThemeSelector() {
        this(null, null, null, null, 15, null);
    }
}
