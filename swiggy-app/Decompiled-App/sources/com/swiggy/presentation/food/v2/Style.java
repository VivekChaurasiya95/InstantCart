package com.swiggy.presentation.food.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Padding;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B_\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/swiggy/presentation/food/v2/Style;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "Lcom/swiggy/presentation/food/v2/LayoutAlignment;", "layout_alignment", "", "adaptive", "", "background_color", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "corner_radius", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "padding", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Dimension;Lcom/swiggy/gandalf/widgets/v2/Dimension;Lcom/swiggy/presentation/food/v2/LayoutAlignment;ZLjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;Lcom/swiggy/gandalf/widgets/v2/Padding;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getWidth", "()Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getHeight", "Lcom/swiggy/presentation/food/v2/LayoutAlignment;", "getLayout_alignment", "()Lcom/swiggy/presentation/food/v2/LayoutAlignment;", "Z", "getAdaptive", "()Z", "Ljava/lang/String;", "getBackground_color", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "getCorner_radius", "()Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getPadding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Style extends Message {

    @NotNull
    public static final ProtoAdapter<Style> ADAPTER = new vc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Style.class), "type.googleapis.com/swiggy.presentation.food.v2.Style", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean adaptive;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$CornerRadius#ADAPTER", jsonName = "cornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Layout.CornerRadius corner_radius;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Dimension height;

    @WireField(adapter = "com.swiggy.presentation.food.v2.LayoutAlignment#ADAPTER", jsonName = "layoutAlignment", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final LayoutAlignment layout_alignment;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Padding padding;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Dimension width;

    public /* synthetic */ Style(Dimension dimension, Dimension dimension2, LayoutAlignment layoutAlignment, boolean z, String str, Layout.CornerRadius cornerRadius, Padding padding, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : dimension, (i2 & 2) != 0 ? null : dimension2, (i2 & 4) != 0 ? LayoutAlignment.LAYOUT_ALIGNMENT_INVALID.INSTANCE : layoutAlignment, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? "" : str, (i2 & 32) != 0 ? null : cornerRadius, (i2 & 64) != 0 ? null : padding, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static Style a(Style style, Dimension dimension, Dimension dimension2, Layout.CornerRadius cornerRadius, Padding padding, ByteString byteString) {
        LayoutAlignment layoutAlignment = style.layout_alignment;
        boolean z = style.adaptive;
        String str = style.background_color;
        style.getClass();
        return new Style(dimension, dimension2, layoutAlignment, z, str, cornerRadius, padding, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Style)) {
            return false;
        }
        Style style = (Style) obj;
        return Intrinsics.e(unknownFields(), style.unknownFields()) && Intrinsics.e(this.width, style.width) && Intrinsics.e(this.height, style.height) && Intrinsics.e(this.layout_alignment, style.layout_alignment) && this.adaptive == style.adaptive && Intrinsics.e(this.background_color, style.background_color) && Intrinsics.e(this.corner_radius, style.corner_radius) && Intrinsics.e(this.padding, style.padding);
    }

    public final boolean getAdaptive() {
        return this.adaptive;
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    public final Layout.CornerRadius getCorner_radius() {
        return this.corner_radius;
    }

    public final Dimension getHeight() {
        return this.height;
    }

    @NotNull
    public final LayoutAlignment getLayout_alignment() {
        return this.layout_alignment;
    }

    public final Padding getPadding() {
        return this.padding;
    }

    public final Dimension getWidth() {
        return this.width;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Dimension dimension = this.width;
        int iHashCode2 = (iHashCode + (dimension != null ? dimension.hashCode() : 0)) * 37;
        Dimension dimension2 = this.height;
        int iB = defpackage.w.b(defpackage.w.c((this.layout_alignment.hashCode() + ((iHashCode2 + (dimension2 != null ? dimension2.hashCode() : 0)) * 37)) * 37, 37, this.adaptive), 37, this.background_color);
        Layout.CornerRadius cornerRadius = this.corner_radius;
        int iHashCode3 = (iB + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 37;
        Padding padding = this.padding;
        int iHashCode4 = iHashCode3 + (padding != null ? padding.hashCode() : 0);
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
        Dimension dimension = this.width;
        if (dimension != null) {
            com.swiggy.assure.v1.x0.y("width=", dimension, arrayList);
        }
        Dimension dimension2 = this.height;
        if (dimension2 != null) {
            com.swiggy.assure.v1.x0.y("height=", dimension2, arrayList);
        }
        arrayList.add("layout_alignment=" + this.layout_alignment);
        com.appsflyer.internal.k.y("adaptive=", arrayList, this.adaptive);
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        Layout.CornerRadius cornerRadius = this.corner_radius;
        if (cornerRadius != null) {
            arrayList.add("corner_radius=" + cornerRadius);
        }
        Padding padding = this.padding;
        if (padding != null) {
            com.swiggy.assure.v1.x0.z("padding=", padding, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "Style{", "}", null, 56);
    }

    public Style() {
        this(null, null, null, false, null, null, null, null, 255, null);
    }

    public Style(Dimension dimension, Dimension dimension2, @NotNull LayoutAlignment layoutAlignment, boolean z, @NotNull String str, Layout.CornerRadius cornerRadius, Padding padding, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.width = dimension;
        this.height = dimension2;
        this.layout_alignment = layoutAlignment;
        this.adaptive = z;
        this.background_color = str;
        this.corner_radius = cornerRadius;
        this.padding = padding;
    }
}
