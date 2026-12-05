package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0085\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b$\u0010\u0018R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0016\u001a\u0004\b%\u0010\u0018R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Ribbon;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "text_color", "image_id", "top_background_color", "bottom_background_color", "type", "Lcom/swiggy/gandalf/widgets/v2/InfoStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "outer_radius", "stroke_color", "stroke_width", "Lcom/swiggy/gandalf/widgets/v2/TooltipV2;", "ribbon_tooltip", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/InfoStyle;Lcom/swiggy/gandalf/widgets/v2/CornerRadius;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TooltipV2;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getText_color", "getImage_id", "getTop_background_color", "getBottom_background_color", "getType", "Lcom/swiggy/gandalf/widgets/v2/InfoStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/InfoStyle;", "Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "getOuter_radius", "()Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "getStroke_color", "getStroke_width", "Lcom/swiggy/gandalf/widgets/v2/TooltipV2;", "getRibbon_tooltip", "()Lcom/swiggy/gandalf/widgets/v2/TooltipV2;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Ribbon extends Message {

    @NotNull
    public static final ProtoAdapter<Ribbon> ADAPTER = new pk(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Ribbon.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Ribbon", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/ribbon.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bottomBackgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String bottom_background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CornerRadius#ADAPTER", jsonName = "outerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final CornerRadius outer_radius;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TooltipV2#ADAPTER", jsonName = "ribbonTooltip", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final TooltipV2 ribbon_tooltip;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "strokeColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String stroke_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "strokeWidth", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String stroke_width;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.InfoStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final InfoStyle style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "topBackgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String top_background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String type;

    public /* synthetic */ Ribbon(String str, String str2, String str3, String str4, String str5, String str6, InfoStyle infoStyle, CornerRadius cornerRadius, String str7, String str8, TooltipV2 tooltipV2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? null : infoStyle, (i2 & 128) != 0 ? null : cornerRadius, (i2 & 256) != 0 ? "" : str7, (i2 & 512) == 0 ? str8 : "", (i2 & 1024) == 0 ? tooltipV2 : null, (i2 & Barcode.FORMAT_PDF417) != 0 ? ByteString.f88811d : byteString);
    }

    public static Ribbon a(Ribbon ribbon, InfoStyle infoStyle, CornerRadius cornerRadius, TooltipV2 tooltipV2, ByteString byteString) {
        String str = ribbon.text;
        String str2 = ribbon.text_color;
        String str3 = ribbon.image_id;
        String str4 = ribbon.top_background_color;
        String str5 = ribbon.bottom_background_color;
        String str6 = ribbon.type;
        String str7 = ribbon.stroke_color;
        String str8 = ribbon.stroke_width;
        ribbon.getClass();
        return new Ribbon(str, str2, str3, str4, str5, str6, infoStyle, cornerRadius, str7, str8, tooltipV2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Ribbon)) {
            return false;
        }
        Ribbon ribbon = (Ribbon) obj;
        return Intrinsics.e(unknownFields(), ribbon.unknownFields()) && Intrinsics.e(this.text, ribbon.text) && Intrinsics.e(this.text_color, ribbon.text_color) && Intrinsics.e(this.image_id, ribbon.image_id) && Intrinsics.e(this.top_background_color, ribbon.top_background_color) && Intrinsics.e(this.bottom_background_color, ribbon.bottom_background_color) && Intrinsics.e(this.type, ribbon.type) && Intrinsics.e(this.style, ribbon.style) && Intrinsics.e(this.outer_radius, ribbon.outer_radius) && Intrinsics.e(this.stroke_color, ribbon.stroke_color) && Intrinsics.e(this.stroke_width, ribbon.stroke_width) && Intrinsics.e(this.ribbon_tooltip, ribbon.ribbon_tooltip);
    }

    @NotNull
    public final String getBottom_background_color() {
        return this.bottom_background_color;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    public final CornerRadius getOuter_radius() {
        return this.outer_radius;
    }

    public final TooltipV2 getRibbon_tooltip() {
        return this.ribbon_tooltip;
    }

    @NotNull
    public final String getStroke_color() {
        return this.stroke_color;
    }

    @NotNull
    public final String getStroke_width() {
        return this.stroke_width;
    }

    public final InfoStyle getStyle() {
        return this.style;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getText_color() {
        return this.text_color;
    }

    @NotNull
    public final String getTop_background_color() {
        return this.top_background_color;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text), 37, this.text_color), 37, this.image_id), 37, this.top_background_color), 37, this.bottom_background_color), 37, this.type);
        InfoStyle infoStyle = this.style;
        int iHashCode = (iB + (infoStyle != null ? infoStyle.hashCode() : 0)) * 37;
        CornerRadius cornerRadius = this.outer_radius;
        int iB2 = defpackage.w.b(defpackage.w.b((iHashCode + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 37, 37, this.stroke_color), 37, this.stroke_width);
        TooltipV2 tooltipV2 = this.ribbon_tooltip;
        int iHashCode2 = iB2 + (tooltipV2 != null ? tooltipV2.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("top_background_color=", Internal.sanitize(this.top_background_color), arrayList);
        com.google.android.gms.internal.ads.a.v("bottom_background_color=", Internal.sanitize(this.bottom_background_color), arrayList);
        com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
        InfoStyle infoStyle = this.style;
        if (infoStyle != null) {
            arrayList.add("style=" + infoStyle);
        }
        CornerRadius cornerRadius = this.outer_radius;
        if (cornerRadius != null) {
            arrayList.add("outer_radius=" + cornerRadius);
        }
        com.google.android.gms.internal.ads.a.v("stroke_color=", Internal.sanitize(this.stroke_color), arrayList);
        com.google.android.gms.internal.ads.a.v("stroke_width=", Internal.sanitize(this.stroke_width), arrayList);
        TooltipV2 tooltipV2 = this.ribbon_tooltip;
        if (tooltipV2 != null) {
            arrayList.add("ribbon_tooltip=" + tooltipV2);
        }
        return CollectionsKt.b0(arrayList, ", ", "Ribbon{", "}", null, 56);
    }

    public Ribbon() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public Ribbon(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, InfoStyle infoStyle, CornerRadius cornerRadius, @NotNull String str7, @NotNull String str8, TooltipV2 tooltipV2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.text_color = str2;
        this.image_id = str3;
        this.top_background_color = str4;
        this.bottom_background_color = str5;
        this.type = str6;
        this.style = infoStyle;
        this.outer_radius = cornerRadius;
        this.stroke_color = str7;
        this.stroke_width = str8;
        this.ribbon_tooltip = tooltipV2;
    }
}
