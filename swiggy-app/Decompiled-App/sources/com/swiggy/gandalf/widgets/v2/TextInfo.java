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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BM\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u001b\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lcom/squareup/wire/Message;", "", "", "info", "color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "font", "", "strike_through", "background_color", "text_align", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FontName;ZLjava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getInfo", "()Ljava/lang/String;", "getColor", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getFont", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "Z", "getStrike_through", "()Z", "getBackground_color", "getText_align", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TextInfo extends Message {

    @NotNull
    public static final ProtoAdapter<TextInfo> ADAPTER = new bp(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TextInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TextInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/text_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final FontName font;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "strikeThrough", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean strike_through;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textAlign", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String text_align;

    public /* synthetic */ TextInfo(String str, String str2, FontName fontName, boolean z, String str3, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static TextInfo a(TextInfo textInfo, ByteString byteString) {
        String str = textInfo.info;
        String str2 = textInfo.color;
        FontName fontName = textInfo.font;
        boolean z = textInfo.strike_through;
        String str3 = textInfo.background_color;
        String str4 = textInfo.text_align;
        textInfo.getClass();
        return new TextInfo(str, str2, fontName, z, str3, str4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TextInfo)) {
            return false;
        }
        TextInfo textInfo = (TextInfo) obj;
        return Intrinsics.e(unknownFields(), textInfo.unknownFields()) && Intrinsics.e(this.info, textInfo.info) && Intrinsics.e(this.color, textInfo.color) && Intrinsics.e(this.font, textInfo.font) && this.strike_through == textInfo.strike_through && Intrinsics.e(this.background_color, textInfo.background_color) && Intrinsics.e(this.text_align, textInfo.text_align);
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    @NotNull
    public final FontName getFont() {
        return this.font;
    }

    @NotNull
    public final String getInfo() {
        return this.info;
    }

    public final boolean getStrike_through() {
        return this.strike_through;
    }

    @NotNull
    public final String getText_align() {
        return this.text_align;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.text_align.hashCode() + defpackage.w.b(defpackage.w.c(com.swiggy.assure.v1.x0.a(this.font, defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.info), 37, this.color), 37), 37, this.strike_through), 37, this.background_color);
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
        com.google.android.gms.internal.ads.a.v("info=", Internal.sanitize(this.info), arrayList);
        com.google.android.gms.internal.ads.a.v("color=", Internal.sanitize(this.color), arrayList);
        com.google.android.gms.internal.ads.a.s("font=", this.font, arrayList);
        com.appsflyer.internal.k.y("strike_through=", arrayList, this.strike_through);
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        com.google.android.gms.internal.ads.a.v("text_align=", Internal.sanitize(this.text_align), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "TextInfo{", "}", null, 56);
    }

    public TextInfo() {
        this(null, null, null, false, null, null, null, 127, null);
    }

    public TextInfo(@NotNull String str, @NotNull String str2, @NotNull FontName fontName, boolean z, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.info = str;
        this.color = str2;
        this.font = fontName;
        this.strike_through = z;
        this.background_color = str3;
        this.text_align = str4;
    }
}
