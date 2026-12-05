package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u008f\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010,\u001a\u0004\b-\u0010.R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010/\u001a\u0004\b0\u00101R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00102\u001a\u0004\b3\u00104R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00105\u001a\u0004\b6\u00107R\u001a\u0010\u0017\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00108\u001a\u0004\b9\u0010:¨\u0006;"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "Lcom/swiggy/gandalf/widgets/v2/Padding;", "padding", "Lcom/swiggy/gandalf/widgets/v2/Margin;", "margin", "Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "corner_radius", "Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "Lcom/swiggy/gandalf/widgets/v2/Style;", "dimension", "Lcom/swiggy/gandalf/widgets/v2/Chevron;", "chevron", "Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "border_style", "Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "gradient_style", "Lcom/swiggy/gandalf/widgets/v2/JustifyContent;", "justify_content", "Lokio/ByteString;", "unknownFields", "<init>", "(IILcom/swiggy/gandalf/widgets/v2/Padding;Lcom/swiggy/gandalf/widgets/v2/Margin;Lcom/swiggy/gandalf/widgets/v2/CornerRadius;Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;Lcom/swiggy/gandalf/widgets/v2/Style;Lcom/swiggy/gandalf/widgets/v2/Chevron;Lcom/swiggy/gandalf/widgets/v2/BorderStyle;Lcom/swiggy/gandalf/widgets/v2/GradientStyle;Lcom/swiggy/gandalf/widgets/v2/JustifyContent;Lokio/ByteString;)V", "I", "getWidth", "()I", "getHeight", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getPadding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "Lcom/swiggy/gandalf/widgets/v2/Margin;", "getMargin", "()Lcom/swiggy/gandalf/widgets/v2/Margin;", "Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "getCorner_radius", "()Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "getBackground", "()Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "Lcom/swiggy/gandalf/widgets/v2/Style;", "getDimension", "()Lcom/swiggy/gandalf/widgets/v2/Style;", "Lcom/swiggy/gandalf/widgets/v2/Chevron;", "getChevron", "()Lcom/swiggy/gandalf/widgets/v2/Chevron;", "Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "getBorder_style", "()Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "getGradient_style", "()Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "Lcom/swiggy/gandalf/widgets/v2/JustifyContent;", "getJustify_content", "()Lcom/swiggy/gandalf/widgets/v2/JustifyContent;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ContainerStyle extends Message {

    @NotNull
    public static final ProtoAdapter<ContainerStyle> ADAPTER = new b4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ContainerStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ContainerStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/container_style.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BackgroundDetails#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final BackgroundDetails background;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BorderStyle#ADAPTER", jsonName = "borderStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final BorderStyle border_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Chevron#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Chevron chevron;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CornerRadius#ADAPTER", jsonName = "cornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final CornerRadius corner_radius;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Style#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Style dimension;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GradientStyle#ADAPTER", jsonName = "gradientStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final GradientStyle gradient_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int height;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.JustifyContent#ADAPTER", jsonName = "justifyContent", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final JustifyContent justify_content;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Margin#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Margin margin;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Padding padding;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int width;

    public /* synthetic */ ContainerStyle(int i2, int i3, Padding padding, Margin margin, CornerRadius cornerRadius, BackgroundDetails backgroundDetails, Style style, Chevron chevron, BorderStyle borderStyle, GradientStyle gradientStyle, JustifyContent justifyContent, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3, (i4 & 4) != 0 ? null : padding, (i4 & 8) != 0 ? null : margin, (i4 & 16) != 0 ? null : cornerRadius, (i4 & 32) != 0 ? null : backgroundDetails, (i4 & 64) != 0 ? null : style, (i4 & 128) != 0 ? null : chevron, (i4 & 256) != 0 ? null : borderStyle, (i4 & 512) != 0 ? null : gradientStyle, (i4 & 1024) != 0 ? JustifyContent.JUSTIFY_CONTENT_INVALID.INSTANCE : justifyContent, (i4 & Barcode.FORMAT_PDF417) != 0 ? ByteString.f88811d : byteString);
    }

    public static ContainerStyle a(ContainerStyle containerStyle, Padding padding, Margin margin, CornerRadius cornerRadius, BackgroundDetails backgroundDetails, Style style, Chevron chevron, BorderStyle borderStyle, GradientStyle gradientStyle, ByteString byteString) {
        int i2 = containerStyle.width;
        int i3 = containerStyle.height;
        JustifyContent justifyContent = containerStyle.justify_content;
        containerStyle.getClass();
        return new ContainerStyle(i2, i3, padding, margin, cornerRadius, backgroundDetails, style, chevron, borderStyle, gradientStyle, justifyContent, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ContainerStyle)) {
            return false;
        }
        ContainerStyle containerStyle = (ContainerStyle) obj;
        return Intrinsics.e(unknownFields(), containerStyle.unknownFields()) && this.width == containerStyle.width && this.height == containerStyle.height && Intrinsics.e(this.padding, containerStyle.padding) && Intrinsics.e(this.margin, containerStyle.margin) && Intrinsics.e(this.corner_radius, containerStyle.corner_radius) && Intrinsics.e(this.background, containerStyle.background) && Intrinsics.e(this.dimension, containerStyle.dimension) && Intrinsics.e(this.chevron, containerStyle.chevron) && Intrinsics.e(this.border_style, containerStyle.border_style) && Intrinsics.e(this.gradient_style, containerStyle.gradient_style) && Intrinsics.e(this.justify_content, containerStyle.justify_content);
    }

    public final BackgroundDetails getBackground() {
        return this.background;
    }

    public final BorderStyle getBorder_style() {
        return this.border_style;
    }

    public final Chevron getChevron() {
        return this.chevron;
    }

    public final CornerRadius getCorner_radius() {
        return this.corner_radius;
    }

    public final Style getDimension() {
        return this.dimension;
    }

    public final GradientStyle getGradient_style() {
        return this.gradient_style;
    }

    public final int getHeight() {
        return this.height;
    }

    @NotNull
    public final JustifyContent getJustify_content() {
        return this.justify_content;
    }

    public final Margin getMargin() {
        return this.margin;
    }

    public final Padding getPadding() {
        return this.padding;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.camera.camera2.internal.l.b(this.height, androidx.camera.camera2.internal.l.b(this.width, unknownFields().hashCode() * 37, 37), 37);
        Padding padding = this.padding;
        int iHashCode = (iB + (padding != null ? padding.hashCode() : 0)) * 37;
        Margin margin = this.margin;
        int iHashCode2 = (iHashCode + (margin != null ? margin.hashCode() : 0)) * 37;
        CornerRadius cornerRadius = this.corner_radius;
        int iHashCode3 = (iHashCode2 + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 37;
        BackgroundDetails backgroundDetails = this.background;
        int iHashCode4 = (iHashCode3 + (backgroundDetails != null ? backgroundDetails.hashCode() : 0)) * 37;
        Style style = this.dimension;
        int iHashCode5 = (iHashCode4 + (style != null ? style.hashCode() : 0)) * 37;
        Chevron chevron = this.chevron;
        int iHashCode6 = (iHashCode5 + (chevron != null ? chevron.hashCode() : 0)) * 37;
        BorderStyle borderStyle = this.border_style;
        int iHashCode7 = (iHashCode6 + (borderStyle != null ? borderStyle.hashCode() : 0)) * 37;
        GradientStyle gradientStyle = this.gradient_style;
        int iHashCode8 = this.justify_content.hashCode() + ((iHashCode7 + (gradientStyle != null ? gradientStyle.hashCode() : 0)) * 37);
        this.hashCode = iHashCode8;
        return iHashCode8;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.appsflyer.internal.k.q(this.width, "width=", arrayList);
        com.appsflyer.internal.k.q(this.height, "height=", arrayList);
        Padding padding = this.padding;
        if (padding != null) {
            com.swiggy.assure.v1.x0.z("padding=", padding, arrayList);
        }
        Margin margin = this.margin;
        if (margin != null) {
            arrayList.add("margin=" + margin);
        }
        CornerRadius cornerRadius = this.corner_radius;
        if (cornerRadius != null) {
            arrayList.add("corner_radius=" + cornerRadius);
        }
        BackgroundDetails backgroundDetails = this.background;
        if (backgroundDetails != null) {
            arrayList.add("background=" + backgroundDetails);
        }
        Style style = this.dimension;
        if (style != null) {
            arrayList.add("dimension=" + style);
        }
        Chevron chevron = this.chevron;
        if (chevron != null) {
            arrayList.add("chevron=" + chevron);
        }
        BorderStyle borderStyle = this.border_style;
        if (borderStyle != null) {
            arrayList.add("border_style=" + borderStyle);
        }
        GradientStyle gradientStyle = this.gradient_style;
        if (gradientStyle != null) {
            arrayList.add("gradient_style=" + gradientStyle);
        }
        arrayList.add("justify_content=" + this.justify_content);
        return CollectionsKt.b0(arrayList, ", ", "ContainerStyle{", "}", null, 56);
    }

    public ContainerStyle() {
        this(0, 0, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public ContainerStyle(int i2, int i3, Padding padding, Margin margin, CornerRadius cornerRadius, BackgroundDetails backgroundDetails, Style style, Chevron chevron, BorderStyle borderStyle, GradientStyle gradientStyle, @NotNull JustifyContent justifyContent, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.width = i2;
        this.height = i3;
        this.padding = padding;
        this.margin = margin;
        this.corner_radius = cornerRadius;
        this.background = backgroundDetails;
        this.dimension = style;
        this.chevron = chevron;
        this.border_style = borderStyle;
        this.gradient_style = gradientStyle;
        this.justify_content = justifyContent;
    }
}
