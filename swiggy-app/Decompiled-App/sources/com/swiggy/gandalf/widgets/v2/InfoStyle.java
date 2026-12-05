package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u001b\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InfoStyle;", "Lcom/squareup/wire/Message;", "", "", "text_colour", "bg_colour", "Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "gradient_style", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "font_name", "icon", "background_shadow", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/GradientStyle;Lcom/swiggy/gandalf/widgets/v2/FontName;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText_colour", "()Ljava/lang/String;", "getBg_colour", "Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "getGradient_style", "()Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getFont_name", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "getIcon", "getBackground_shadow", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InfoStyle extends Message {

    @NotNull
    public static final ProtoAdapter<InfoStyle> ADAPTER = new kb(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(InfoStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.InfoStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/infostyle.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundShadow", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String background_shadow;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bgColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String bg_colour;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "fontName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final FontName font_name;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GradientStyle#ADAPTER", jsonName = "gradientStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final GradientStyle gradient_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text_colour;

    public /* synthetic */ InfoStyle(String str, String str2, GradientStyle gradientStyle, FontName fontName, String str3, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : gradientStyle, (i2 & 8) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static InfoStyle a(InfoStyle infoStyle, GradientStyle gradientStyle, ByteString byteString) {
        String str = infoStyle.text_colour;
        String str2 = infoStyle.bg_colour;
        FontName fontName = infoStyle.font_name;
        String str3 = infoStyle.icon;
        String str4 = infoStyle.background_shadow;
        infoStyle.getClass();
        return new InfoStyle(str, str2, gradientStyle, fontName, str3, str4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InfoStyle)) {
            return false;
        }
        InfoStyle infoStyle = (InfoStyle) obj;
        return Intrinsics.e(unknownFields(), infoStyle.unknownFields()) && Intrinsics.e(this.text_colour, infoStyle.text_colour) && Intrinsics.e(this.bg_colour, infoStyle.bg_colour) && Intrinsics.e(this.gradient_style, infoStyle.gradient_style) && Intrinsics.e(this.font_name, infoStyle.font_name) && Intrinsics.e(this.icon, infoStyle.icon) && Intrinsics.e(this.background_shadow, infoStyle.background_shadow);
    }

    @NotNull
    public final String getBackground_shadow() {
        return this.background_shadow;
    }

    @NotNull
    public final String getBg_colour() {
        return this.bg_colour;
    }

    @NotNull
    public final FontName getFont_name() {
        return this.font_name;
    }

    public final GradientStyle getGradient_style() {
        return this.gradient_style;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getText_colour() {
        return this.text_colour;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text_colour), 37, this.bg_colour);
        GradientStyle gradientStyle = this.gradient_style;
        int iHashCode = this.background_shadow.hashCode() + defpackage.w.b(com.swiggy.assure.v1.x0.a(this.font_name, (iB + (gradientStyle != null ? gradientStyle.hashCode() : 0)) * 37, 37), 37, this.icon);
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
        com.google.android.gms.internal.ads.a.v("text_colour=", Internal.sanitize(this.text_colour), arrayList);
        com.google.android.gms.internal.ads.a.v("bg_colour=", Internal.sanitize(this.bg_colour), arrayList);
        GradientStyle gradientStyle = this.gradient_style;
        if (gradientStyle != null) {
            arrayList.add("gradient_style=" + gradientStyle);
        }
        com.google.android.gms.internal.ads.a.s("font_name=", this.font_name, arrayList);
        com.google.android.gms.internal.ads.a.v("icon=", Internal.sanitize(this.icon), arrayList);
        com.google.android.gms.internal.ads.a.v("background_shadow=", Internal.sanitize(this.background_shadow), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "InfoStyle{", "}", null, 56);
    }

    public InfoStyle() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public InfoStyle(@NotNull String str, @NotNull String str2, GradientStyle gradientStyle, @NotNull FontName fontName, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text_colour = str;
        this.bg_colour = str2;
        this.gradient_style = gradientStyle;
        this.font_name = fontName;
        this.icon = str3;
        this.background_shadow = str4;
    }
}
