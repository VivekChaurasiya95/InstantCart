package com.swiggy.gandalf.widgets.v2;

import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B=\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle;", "header_styling", "subtext", "subtext_styling", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle;", "getHeader_styling", "()Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle;", "getSubtext", "getSubtext_styling", "TextStyle", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TextBoxV2 extends Message {

    @NotNull
    public static final ProtoAdapter<TextBoxV2> ADAPTER = new ro(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TextBoxV2.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TextBoxV2", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/text_box_v2.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextBoxV2$TextStyle#ADAPTER", jsonName = "headerStyling", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final TextStyle header_styling;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String subtext;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextBoxV2$TextStyle#ADAPTER", jsonName = "subtextStyling", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final TextStyle subtext_styling;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text;

    public /* synthetic */ TextBoxV2(String str, TextStyle textStyle, String str2, TextStyle textStyle2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : textStyle, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? null : textStyle2, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static TextBoxV2 a(TextBoxV2 textBoxV2, TextStyle textStyle, TextStyle textStyle2, ByteString byteString) {
        String str = textBoxV2.text;
        String str2 = textBoxV2.subtext;
        textBoxV2.getClass();
        return new TextBoxV2(str, textStyle, str2, textStyle2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TextBoxV2)) {
            return false;
        }
        TextBoxV2 textBoxV2 = (TextBoxV2) obj;
        return Intrinsics.e(unknownFields(), textBoxV2.unknownFields()) && Intrinsics.e(this.text, textBoxV2.text) && Intrinsics.e(this.header_styling, textBoxV2.header_styling) && Intrinsics.e(this.subtext, textBoxV2.subtext) && Intrinsics.e(this.subtext_styling, textBoxV2.subtext_styling);
    }

    public final TextStyle getHeader_styling() {
        return this.header_styling;
    }

    @NotNull
    public final String getSubtext() {
        return this.subtext;
    }

    public final TextStyle getSubtext_styling() {
        return this.subtext_styling;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text);
        TextStyle textStyle = this.header_styling;
        int iB2 = defpackage.w.b((iB + (textStyle != null ? textStyle.hashCode() : 0)) * 37, 37, this.subtext);
        TextStyle textStyle2 = this.subtext_styling;
        int iHashCode = iB2 + (textStyle2 != null ? textStyle2.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        TextStyle textStyle = this.header_styling;
        if (textStyle != null) {
            arrayList.add("header_styling=" + textStyle);
        }
        com.google.android.gms.internal.ads.a.v("subtext=", Internal.sanitize(this.subtext), arrayList);
        TextStyle textStyle2 = this.subtext_styling;
        if (textStyle2 != null) {
            arrayList.add("subtext_styling=" + textStyle2);
        }
        return CollectionsKt.b0(arrayList, ", ", "TextBoxV2{", "}", null, 56);
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002$%BW\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015R\u001a\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010!\u001a\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle;", "Lcom/squareup/wire/Message;", "", "", "text_size", "", "text_color", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "text_font_name", "max_lines", "text_variant", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$Alignment;", "alignment", "", "show_separator", "Lokio/ByteString;", "unknownFields", "<init>", "(ILjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;ILjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$Alignment;ZLokio/ByteString;)V", "I", "getText_size", "()I", "Ljava/lang/String;", "getText_color", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "getText_font_name", "()Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "getMax_lines", "getText_variant", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$Alignment;", "getAlignment", "()Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$Alignment;", "Z", "getShow_separator", "()Z", "FontName", "Alignment", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class TextStyle extends Message {

        @NotNull
        public static final ProtoAdapter<TextStyle> ADAPTER = new to(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TextStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TextBoxV2.TextStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/text_box_v2.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextBoxV2$TextStyle$Alignment#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        @NotNull
        private final Alignment alignment;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxLines", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final int max_lines;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showSeparator", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        private final boolean show_separator;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String text_color;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextBoxV2$TextStyle$FontName#ADAPTER", jsonName = "textFontName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final FontName text_font_name;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "textSize", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final int text_size;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textVariant", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String text_variant;

        public /* synthetic */ TextStyle(int i2, String str, FontName fontName, int i3, String str2, Alignment alignment, boolean z, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? "" : str, (i4 & 4) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i4 & 8) != 0 ? 0 : i3, (i4 & 16) != 0 ? "" : str2, (i4 & 32) != 0 ? Alignment.ALIGNMENT_INVALID.INSTANCE : alignment, (i4 & 64) != 0 ? false : z, (i4 & 128) != 0 ? ByteString.f88811d : byteString);
        }

        public static TextStyle a(TextStyle textStyle, ByteString byteString) {
            int i2 = textStyle.text_size;
            String str = textStyle.text_color;
            FontName fontName = textStyle.text_font_name;
            int i3 = textStyle.max_lines;
            String str2 = textStyle.text_variant;
            Alignment alignment = textStyle.alignment;
            boolean z = textStyle.show_separator;
            textStyle.getClass();
            return new TextStyle(i2, str, fontName, i3, str2, alignment, z, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof TextStyle)) {
                return false;
            }
            TextStyle textStyle = (TextStyle) obj;
            return Intrinsics.e(unknownFields(), textStyle.unknownFields()) && this.text_size == textStyle.text_size && Intrinsics.e(this.text_color, textStyle.text_color) && Intrinsics.e(this.text_font_name, textStyle.text_font_name) && this.max_lines == textStyle.max_lines && Intrinsics.e(this.text_variant, textStyle.text_variant) && Intrinsics.e(this.alignment, textStyle.alignment) && this.show_separator == textStyle.show_separator;
        }

        @NotNull
        public final Alignment getAlignment() {
            return this.alignment;
        }

        public final int getMax_lines() {
            return this.max_lines;
        }

        public final boolean getShow_separator() {
            return this.show_separator;
        }

        @NotNull
        public final String getText_color() {
            return this.text_color;
        }

        @NotNull
        public final FontName getText_font_name() {
            return this.text_font_name;
        }

        public final int getText_size() {
            return this.text_size;
        }

        @NotNull
        public final String getText_variant() {
            return this.text_variant;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = Boolean.hashCode(this.show_separator) + ((this.alignment.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.b(this.max_lines, (this.text_font_name.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.b(this.text_size, unknownFields().hashCode() * 37, 37), 37, this.text_color)) * 37, 37), 37, this.text_variant)) * 37);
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
            com.appsflyer.internal.k.q(this.text_size, "text_size=", arrayList);
            com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
            arrayList.add("text_font_name=" + this.text_font_name);
            com.appsflyer.internal.k.q(this.max_lines, "max_lines=", arrayList);
            com.google.android.gms.internal.ads.a.v("text_variant=", Internal.sanitize(this.text_variant), arrayList);
            arrayList.add("alignment=" + this.alignment);
            com.appsflyer.internal.k.y("show_separator=", arrayList, this.show_separator);
            return CollectionsKt.b0(arrayList, ", ", "TextStyle{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$Alignment;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ALIGNMENT_INVALID", "ALIGNMENT_LEFT", "ALIGNMENT_RIGHT", "ALIGNMENT_CENTER", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$Alignment$ALIGNMENT_CENTER;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$Alignment$ALIGNMENT_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$Alignment$ALIGNMENT_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$Alignment$ALIGNMENT_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$Alignment$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static abstract class Alignment implements WireEnum {

            @NotNull
            public static final ProtoAdapter<Alignment> ADAPTER = new so(kotlin.jvm.internal.q.a(Alignment.class), Syntax.PROTO_3, ALIGNMENT_INVALID.INSTANCE);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f26808a;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$Alignment$ALIGNMENT_CENTER;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$Alignment;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class ALIGNMENT_CENTER extends Alignment {

                @NotNull
                public static final ALIGNMENT_CENTER INSTANCE = new ALIGNMENT_CENTER();

                private ALIGNMENT_CENTER() {
                    super(3, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof ALIGNMENT_CENTER);
                }

                public final int hashCode() {
                    return 555494621;
                }

                public final String toString() {
                    return "ALIGNMENT_CENTER";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$Alignment$ALIGNMENT_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$Alignment;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class ALIGNMENT_INVALID extends Alignment {

                @NotNull
                public static final ALIGNMENT_INVALID INSTANCE = new ALIGNMENT_INVALID();

                private ALIGNMENT_INVALID() {
                    super(0, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof ALIGNMENT_INVALID);
                }

                public final int hashCode() {
                    return 1335009871;
                }

                public final String toString() {
                    return "ALIGNMENT_INVALID";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$Alignment$ALIGNMENT_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$Alignment;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class ALIGNMENT_LEFT extends Alignment {

                @NotNull
                public static final ALIGNMENT_LEFT INSTANCE = new ALIGNMENT_LEFT();

                private ALIGNMENT_LEFT() {
                    super(1, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof ALIGNMENT_LEFT);
                }

                public final int hashCode() {
                    return -1858369905;
                }

                public final String toString() {
                    return "ALIGNMENT_LEFT";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$Alignment$ALIGNMENT_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$Alignment;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class ALIGNMENT_RIGHT extends Alignment {

                @NotNull
                public static final ALIGNMENT_RIGHT INSTANCE = new ALIGNMENT_RIGHT();

                private ALIGNMENT_RIGHT() {
                    super(2, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof ALIGNMENT_RIGHT);
                }

                public final int hashCode() {
                    return -1769231244;
                }

                public final String toString() {
                    return "ALIGNMENT_RIGHT";
                }
            }

            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$Alignment$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$Alignment;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final class Companion {
                public static Alignment a(int i2) {
                    if (i2 == 0) {
                        return ALIGNMENT_INVALID.INSTANCE;
                    }
                    if (i2 == 1) {
                        return ALIGNMENT_LEFT.INSTANCE;
                    }
                    if (i2 != 2) {
                        return i2 != 3 ? new Unrecognized(i2) : ALIGNMENT_CENTER.INSTANCE;
                    }
                    return ALIGNMENT_RIGHT.INSTANCE;
                }
            }

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$Alignment$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$Alignment;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class Unrecognized extends Alignment {
                public final int b;

                public Unrecognized(int i2) {
                    super(i2, null);
                    this.b = i2;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
                }

                @Override // com.swiggy.gandalf.widgets.v2.TextBoxV2.TextStyle.Alignment, com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public final int getF26809a() {
                    return this.b;
                }

                public final int hashCode() {
                    return Integer.hashCode(this.b);
                }

                public final String toString() {
                    return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
                }
            }

            private Alignment(int i2) {
                this.f26808a = i2;
            }

            @NotNull
            public static final Alignment fromValue(int i2) {
                return Companion.a(i2);
            }

            @Override // com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public int getF26809a() {
                return this.f26808a;
            }

            public /* synthetic */ Alignment(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i2);
            }
        }

        @Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:7\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u00016=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqr¨\u0006s"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "FONT_NAME_INVALID", "FONT_NAME_BLACK", "FONT_NAME_BOLD", "FONT_NAME_CONDENSED_BOLD", "FONT_NAME_CONDENSED_REGULAR", "FONT_NAME_EXTRA_BOLD", "FONT_NAME_LIGHT", "FONT_NAME_MEDIUM", "FONT_NAME_REGULAR", "FONT_NAME_SEMI_BOLD", "FONT_NAME_HEADER_H1", "FONT_NAME_HEADER_H2", "FONT_NAME_HEADER_H3", "FONT_NAME_HEADER_H4", "FONT_NAME_HEADER_H5", "FONT_NAME_BUTTON_BT2", "FONT_NAME_HEADER_H3_REG", "FONT_NAME_HEADER_H3_MED", "FONT_NAME_SUB_HEADER_S1_REG", "FONT_NAME_SUB_HEADER_S1_BOLD", "FONT_NAME_BODY_B1_REG", "FONT_NAME_BODY_B1_MED", "FONT_NAME_BODY_B1_BOLD", "FONT_NAME_BODY_B2_REG", "FONT_NAME_BODY_B2_MED", "FONT_NAME_BODY_B2_BOLD", "FONT_NAME_BODY_B3_REG", "FONT_NAME_BODY_B3_MED", "FONT_NAME_ALL_CAPS_AC1", "FONT_NAME_BUTTON_TEXT_ACB_T1", "FONT_NAME_BUTTON_TEXT_BT3", "FONT_NAME_BUTTON_TEXT_BT4", "FONT_NAME_BUTTON_TEXT_BT5", "FONT_NAME_TAG_TEXT", "FONT_NAME_DISCOUNT_HEADER_H1", "FONT_NAME_DISCOUNT_SUB_HEADER_S1", "FONT_NAME_DISCOUNT_HEADER_H2", "FONT_NAME_DISCOUNT_HEADER_H3", "FONT_NAME_DISCOUNT_HEADER_H4", "FONT_NAME_DISCOUNT_SUB_HEADER_S2", "FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE", "FONT_NAME_DISCOUNT_INACTIVE", "FONT_NAME_DISCOUNT_BODY_B1", "FONT_NAME_DISCOUNT_MAIN", "FONT_NAME_DISCOUNT_SUBTEXT", "FONT_NAME_DISCOUNT_ONE_TITLE_LARGE", "FONT_NAME_DISCOUNT_ONE_TITLE_SMALL", "FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL", "FONT_NAME_CAPTION_TEXT", "FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD", "FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD_SPACED", "FONT_NAME_V2_OVERLINE_NEUTRAL_REGULAR", "FONT_NAME_V2_SUBHEADING1_NEUTRAL_MEDIUM", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_ALL_CAPS_AC1;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BODY_B1_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BODY_B1_MED;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BODY_B1_REG;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BODY_B2_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BODY_B2_MED;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BODY_B2_REG;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BODY_B3_MED;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BODY_B3_REG;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BUTTON_BT2;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BUTTON_TEXT_ACB_T1;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BUTTON_TEXT_BT3;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BUTTON_TEXT_BT4;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BUTTON_TEXT_BT5;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_CAPTION_TEXT;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_CONDENSED_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_CONDENSED_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_BODY_B1;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_HEADER_H1;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_HEADER_H2;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_HEADER_H3;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_HEADER_H4;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_INACTIVE;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_MAIN;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_ONE_TITLE_LARGE;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_ONE_TITLE_SMALL;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_SUBTEXT;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_SUB_HEADER_S1;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_SUB_HEADER_S2;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_EXTRA_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_HEADER_H1;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_HEADER_H2;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_HEADER_H3;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_HEADER_H3_MED;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_HEADER_H3_REG;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_HEADER_H4;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_HEADER_H5;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_LIGHT;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_SEMI_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_SUB_HEADER_S1_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_SUB_HEADER_S1_REG;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_TAG_TEXT;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD_SPACED;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_V2_OVERLINE_NEUTRAL_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_V2_SUBHEADING1_NEUTRAL_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static abstract class FontName implements WireEnum {

            @NotNull
            public static final ProtoAdapter<FontName> ADAPTER = new uo(kotlin.jvm.internal.q.a(FontName.class), Syntax.PROTO_3, FONT_NAME_INVALID.INSTANCE);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f26809a;

            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final class Companion {
                public static FontName a(int i2) {
                    switch (i2) {
                        case 0:
                            return FONT_NAME_INVALID.INSTANCE;
                        case 1:
                            return FONT_NAME_BLACK.INSTANCE;
                        case 2:
                            return FONT_NAME_BOLD.INSTANCE;
                        case 3:
                            return FONT_NAME_CONDENSED_BOLD.INSTANCE;
                        case 4:
                            return FONT_NAME_CONDENSED_REGULAR.INSTANCE;
                        case 5:
                            return FONT_NAME_EXTRA_BOLD.INSTANCE;
                        case 6:
                            return FONT_NAME_LIGHT.INSTANCE;
                        case 7:
                            return FONT_NAME_MEDIUM.INSTANCE;
                        case 8:
                            return FONT_NAME_REGULAR.INSTANCE;
                        case 9:
                            return FONT_NAME_SEMI_BOLD.INSTANCE;
                        case 10:
                            return FONT_NAME_HEADER_H1.INSTANCE;
                        case 11:
                            return FONT_NAME_HEADER_H2.INSTANCE;
                        case 12:
                            return FONT_NAME_HEADER_H3.INSTANCE;
                        case 13:
                            return FONT_NAME_HEADER_H4.INSTANCE;
                        case 14:
                            return FONT_NAME_HEADER_H5.INSTANCE;
                        case 15:
                            return FONT_NAME_BUTTON_BT2.INSTANCE;
                        case 16:
                            return FONT_NAME_HEADER_H3_REG.INSTANCE;
                        case 17:
                            return FONT_NAME_HEADER_H3_MED.INSTANCE;
                        case 18:
                            return FONT_NAME_SUB_HEADER_S1_REG.INSTANCE;
                        case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                            return FONT_NAME_SUB_HEADER_S1_BOLD.INSTANCE;
                        case 20:
                            return FONT_NAME_BODY_B1_REG.INSTANCE;
                        case 21:
                            return FONT_NAME_BODY_B1_MED.INSTANCE;
                        case 22:
                            return FONT_NAME_BODY_B1_BOLD.INSTANCE;
                        case 23:
                            return FONT_NAME_BODY_B2_REG.INSTANCE;
                        case 24:
                            return FONT_NAME_BODY_B2_MED.INSTANCE;
                        case 25:
                            return FONT_NAME_BODY_B2_BOLD.INSTANCE;
                        case 26:
                            return FONT_NAME_BODY_B3_REG.INSTANCE;
                        case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                            return FONT_NAME_BODY_B3_MED.INSTANCE;
                        case 28:
                            return FONT_NAME_ALL_CAPS_AC1.INSTANCE;
                        case 29:
                            return FONT_NAME_BUTTON_TEXT_ACB_T1.INSTANCE;
                        case 30:
                            return FONT_NAME_BUTTON_TEXT_BT3.INSTANCE;
                        case 31:
                            return FONT_NAME_BUTTON_TEXT_BT4.INSTANCE;
                        case 32:
                            return FONT_NAME_BUTTON_TEXT_BT5.INSTANCE;
                        case 33:
                            return FONT_NAME_TAG_TEXT.INSTANCE;
                        case 34:
                            return FONT_NAME_DISCOUNT_HEADER_H1.INSTANCE;
                        case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                            return FONT_NAME_DISCOUNT_SUB_HEADER_S1.INSTANCE;
                        case 36:
                            return FONT_NAME_DISCOUNT_HEADER_H2.INSTANCE;
                        case 37:
                            return FONT_NAME_DISCOUNT_HEADER_H3.INSTANCE;
                        case 38:
                            return FONT_NAME_DISCOUNT_HEADER_H4.INSTANCE;
                        case 39:
                            return FONT_NAME_DISCOUNT_SUB_HEADER_S2.INSTANCE;
                        case 40:
                            return FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE.INSTANCE;
                        case RequestError.NO_DEV_KEY /* 41 */:
                            return FONT_NAME_DISCOUNT_INACTIVE.INSTANCE;
                        case 42:
                            return FONT_NAME_DISCOUNT_BODY_B1.INSTANCE;
                        case 43:
                            return FONT_NAME_DISCOUNT_MAIN.INSTANCE;
                        case 44:
                            return FONT_NAME_DISCOUNT_SUBTEXT.INSTANCE;
                        case 45:
                            return FONT_NAME_DISCOUNT_ONE_TITLE_LARGE.INSTANCE;
                        case 46:
                            return FONT_NAME_DISCOUNT_ONE_TITLE_SMALL.INSTANCE;
                        case 47:
                            return FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL.INSTANCE;
                        case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                            return FONT_NAME_CAPTION_TEXT.INSTANCE;
                        case 49:
                            return FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD.INSTANCE;
                        case 50:
                            return FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD_SPACED.INSTANCE;
                        case 51:
                            return FONT_NAME_V2_OVERLINE_NEUTRAL_REGULAR.INSTANCE;
                        case 52:
                            return FONT_NAME_V2_SUBHEADING1_NEUTRAL_MEDIUM.INSTANCE;
                        default:
                            return new Unrecognized(i2);
                    }
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_ALL_CAPS_AC1;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_ALL_CAPS_AC1 extends FontName {

                @NotNull
                public static final FONT_NAME_ALL_CAPS_AC1 INSTANCE = new FONT_NAME_ALL_CAPS_AC1();

                private FONT_NAME_ALL_CAPS_AC1() {
                    super(28, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_ALL_CAPS_AC1);
                }

                public final int hashCode() {
                    return -56541210;
                }

                public final String toString() {
                    return "FONT_NAME_ALL_CAPS_AC1";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BLACK;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_BLACK extends FontName {

                @NotNull
                public static final FONT_NAME_BLACK INSTANCE = new FONT_NAME_BLACK();

                private FONT_NAME_BLACK() {
                    super(1, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_BLACK);
                }

                public final int hashCode() {
                    return 392825544;
                }

                public final String toString() {
                    return "FONT_NAME_BLACK";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BODY_B1_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_BODY_B1_BOLD extends FontName {

                @NotNull
                public static final FONT_NAME_BODY_B1_BOLD INSTANCE = new FONT_NAME_BODY_B1_BOLD();

                private FONT_NAME_BODY_B1_BOLD() {
                    super(22, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_BODY_B1_BOLD);
                }

                public final int hashCode() {
                    return 72868847;
                }

                public final String toString() {
                    return "FONT_NAME_BODY_B1_BOLD";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BODY_B1_MED;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_BODY_B1_MED extends FontName {

                @NotNull
                public static final FONT_NAME_BODY_B1_MED INSTANCE = new FONT_NAME_BODY_B1_MED();

                private FONT_NAME_BODY_B1_MED() {
                    super(21, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_BODY_B1_MED);
                }

                public final int hashCode() {
                    return -828923134;
                }

                public final String toString() {
                    return "FONT_NAME_BODY_B1_MED";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BODY_B1_REG;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_BODY_B1_REG extends FontName {

                @NotNull
                public static final FONT_NAME_BODY_B1_REG INSTANCE = new FONT_NAME_BODY_B1_REG();

                private FONT_NAME_BODY_B1_REG() {
                    super(20, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_BODY_B1_REG);
                }

                public final int hashCode() {
                    return -828918326;
                }

                public final String toString() {
                    return "FONT_NAME_BODY_B1_REG";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BODY_B2_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_BODY_B2_BOLD extends FontName {

                @NotNull
                public static final FONT_NAME_BODY_B2_BOLD INSTANCE = new FONT_NAME_BODY_B2_BOLD();

                private FONT_NAME_BODY_B2_BOLD() {
                    super(25, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_BODY_B2_BOLD);
                }

                public final int hashCode() {
                    return 101497998;
                }

                public final String toString() {
                    return "FONT_NAME_BODY_B2_BOLD";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BODY_B2_MED;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_BODY_B2_MED extends FontName {

                @NotNull
                public static final FONT_NAME_BODY_B2_MED INSTANCE = new FONT_NAME_BODY_B2_MED();

                private FONT_NAME_BODY_B2_MED() {
                    super(24, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_BODY_B2_MED);
                }

                public final int hashCode() {
                    return -827999613;
                }

                public final String toString() {
                    return "FONT_NAME_BODY_B2_MED";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BODY_B2_REG;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_BODY_B2_REG extends FontName {

                @NotNull
                public static final FONT_NAME_BODY_B2_REG INSTANCE = new FONT_NAME_BODY_B2_REG();

                private FONT_NAME_BODY_B2_REG() {
                    super(23, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_BODY_B2_REG);
                }

                public final int hashCode() {
                    return -827994805;
                }

                public final String toString() {
                    return "FONT_NAME_BODY_B2_REG";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BODY_B3_MED;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_BODY_B3_MED extends FontName {

                @NotNull
                public static final FONT_NAME_BODY_B3_MED INSTANCE = new FONT_NAME_BODY_B3_MED();

                private FONT_NAME_BODY_B3_MED() {
                    super(27, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_BODY_B3_MED);
                }

                public final int hashCode() {
                    return -827076092;
                }

                public final String toString() {
                    return "FONT_NAME_BODY_B3_MED";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BODY_B3_REG;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_BODY_B3_REG extends FontName {

                @NotNull
                public static final FONT_NAME_BODY_B3_REG INSTANCE = new FONT_NAME_BODY_B3_REG();

                private FONT_NAME_BODY_B3_REG() {
                    super(26, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_BODY_B3_REG);
                }

                public final int hashCode() {
                    return -827071284;
                }

                public final String toString() {
                    return "FONT_NAME_BODY_B3_REG";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_BOLD extends FontName {

                @NotNull
                public static final FONT_NAME_BOLD INSTANCE = new FONT_NAME_BOLD();

                private FONT_NAME_BOLD() {
                    super(2, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_BOLD);
                }

                public final int hashCode() {
                    return 1813790332;
                }

                public final String toString() {
                    return "FONT_NAME_BOLD";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BUTTON_BT2;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_BUTTON_BT2 extends FontName {

                @NotNull
                public static final FONT_NAME_BUTTON_BT2 INSTANCE = new FONT_NAME_BUTTON_BT2();

                private FONT_NAME_BUTTON_BT2() {
                    super(15, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_BUTTON_BT2);
                }

                public final int hashCode() {
                    return -616015286;
                }

                public final String toString() {
                    return "FONT_NAME_BUTTON_BT2";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BUTTON_TEXT_ACB_T1;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_BUTTON_TEXT_ACB_T1 extends FontName {

                @NotNull
                public static final FONT_NAME_BUTTON_TEXT_ACB_T1 INSTANCE = new FONT_NAME_BUTTON_TEXT_ACB_T1();

                private FONT_NAME_BUTTON_TEXT_ACB_T1() {
                    super(29, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_BUTTON_TEXT_ACB_T1);
                }

                public final int hashCode() {
                    return 1376987160;
                }

                public final String toString() {
                    return "FONT_NAME_BUTTON_TEXT_ACB_T1";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BUTTON_TEXT_BT3;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_BUTTON_TEXT_BT3 extends FontName {

                @NotNull
                public static final FONT_NAME_BUTTON_TEXT_BT3 INSTANCE = new FONT_NAME_BUTTON_TEXT_BT3();

                private FONT_NAME_BUTTON_TEXT_BT3() {
                    super(30, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_BUTTON_TEXT_BT3);
                }

                public final int hashCode() {
                    return 2116174373;
                }

                public final String toString() {
                    return "FONT_NAME_BUTTON_TEXT_BT3";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BUTTON_TEXT_BT4;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_BUTTON_TEXT_BT4 extends FontName {

                @NotNull
                public static final FONT_NAME_BUTTON_TEXT_BT4 INSTANCE = new FONT_NAME_BUTTON_TEXT_BT4();

                private FONT_NAME_BUTTON_TEXT_BT4() {
                    super(31, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_BUTTON_TEXT_BT4);
                }

                public final int hashCode() {
                    return 2116174374;
                }

                public final String toString() {
                    return "FONT_NAME_BUTTON_TEXT_BT4";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_BUTTON_TEXT_BT5;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_BUTTON_TEXT_BT5 extends FontName {

                @NotNull
                public static final FONT_NAME_BUTTON_TEXT_BT5 INSTANCE = new FONT_NAME_BUTTON_TEXT_BT5();

                private FONT_NAME_BUTTON_TEXT_BT5() {
                    super(32, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_BUTTON_TEXT_BT5);
                }

                public final int hashCode() {
                    return 2116174375;
                }

                public final String toString() {
                    return "FONT_NAME_BUTTON_TEXT_BT5";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_CAPTION_TEXT;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_CAPTION_TEXT extends FontName {

                @NotNull
                public static final FONT_NAME_CAPTION_TEXT INSTANCE = new FONT_NAME_CAPTION_TEXT();

                private FONT_NAME_CAPTION_TEXT() {
                    super(48, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_CAPTION_TEXT);
                }

                public final int hashCode() {
                    return 1769906429;
                }

                public final String toString() {
                    return "FONT_NAME_CAPTION_TEXT";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_CONDENSED_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_CONDENSED_BOLD extends FontName {

                @NotNull
                public static final FONT_NAME_CONDENSED_BOLD INSTANCE = new FONT_NAME_CONDENSED_BOLD();

                private FONT_NAME_CONDENSED_BOLD() {
                    super(3, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_CONDENSED_BOLD);
                }

                public final int hashCode() {
                    return -628706828;
                }

                public final String toString() {
                    return "FONT_NAME_CONDENSED_BOLD";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_CONDENSED_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_CONDENSED_REGULAR extends FontName {

                @NotNull
                public static final FONT_NAME_CONDENSED_REGULAR INSTANCE = new FONT_NAME_CONDENSED_REGULAR();

                private FONT_NAME_CONDENSED_REGULAR() {
                    super(4, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_CONDENSED_REGULAR);
                }

                public final int hashCode() {
                    return 1572094381;
                }

                public final String toString() {
                    return "FONT_NAME_CONDENSED_REGULAR";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_BODY_B1;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_DISCOUNT_BODY_B1 extends FontName {

                @NotNull
                public static final FONT_NAME_DISCOUNT_BODY_B1 INSTANCE = new FONT_NAME_DISCOUNT_BODY_B1();

                private FONT_NAME_DISCOUNT_BODY_B1() {
                    super(42, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_DISCOUNT_BODY_B1);
                }

                public final int hashCode() {
                    return -353678235;
                }

                public final String toString() {
                    return "FONT_NAME_DISCOUNT_BODY_B1";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_HEADER_H1;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_DISCOUNT_HEADER_H1 extends FontName {

                @NotNull
                public static final FONT_NAME_DISCOUNT_HEADER_H1 INSTANCE = new FONT_NAME_DISCOUNT_HEADER_H1();

                private FONT_NAME_DISCOUNT_HEADER_H1() {
                    super(34, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_DISCOUNT_HEADER_H1);
                }

                public final int hashCode() {
                    return -2077638124;
                }

                public final String toString() {
                    return "FONT_NAME_DISCOUNT_HEADER_H1";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_HEADER_H2;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_DISCOUNT_HEADER_H2 extends FontName {

                @NotNull
                public static final FONT_NAME_DISCOUNT_HEADER_H2 INSTANCE = new FONT_NAME_DISCOUNT_HEADER_H2();

                private FONT_NAME_DISCOUNT_HEADER_H2() {
                    super(36, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_DISCOUNT_HEADER_H2);
                }

                public final int hashCode() {
                    return -2077638123;
                }

                public final String toString() {
                    return "FONT_NAME_DISCOUNT_HEADER_H2";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_HEADER_H3;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_DISCOUNT_HEADER_H3 extends FontName {

                @NotNull
                public static final FONT_NAME_DISCOUNT_HEADER_H3 INSTANCE = new FONT_NAME_DISCOUNT_HEADER_H3();

                private FONT_NAME_DISCOUNT_HEADER_H3() {
                    super(37, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_DISCOUNT_HEADER_H3);
                }

                public final int hashCode() {
                    return -2077638122;
                }

                public final String toString() {
                    return "FONT_NAME_DISCOUNT_HEADER_H3";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_HEADER_H4;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_DISCOUNT_HEADER_H4 extends FontName {

                @NotNull
                public static final FONT_NAME_DISCOUNT_HEADER_H4 INSTANCE = new FONT_NAME_DISCOUNT_HEADER_H4();

                private FONT_NAME_DISCOUNT_HEADER_H4() {
                    super(38, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_DISCOUNT_HEADER_H4);
                }

                public final int hashCode() {
                    return -2077638121;
                }

                public final String toString() {
                    return "FONT_NAME_DISCOUNT_HEADER_H4";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_INACTIVE;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_DISCOUNT_INACTIVE extends FontName {

                @NotNull
                public static final FONT_NAME_DISCOUNT_INACTIVE INSTANCE = new FONT_NAME_DISCOUNT_INACTIVE();

                private FONT_NAME_DISCOUNT_INACTIVE() {
                    super(41, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_DISCOUNT_INACTIVE);
                }

                public final int hashCode() {
                    return 241618706;
                }

                public final String toString() {
                    return "FONT_NAME_DISCOUNT_INACTIVE";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_MAIN;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_DISCOUNT_MAIN extends FontName {

                @NotNull
                public static final FONT_NAME_DISCOUNT_MAIN INSTANCE = new FONT_NAME_DISCOUNT_MAIN();

                private FONT_NAME_DISCOUNT_MAIN() {
                    super(43, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_DISCOUNT_MAIN);
                }

                public final int hashCode() {
                    return 1324215264;
                }

                public final String toString() {
                    return "FONT_NAME_DISCOUNT_MAIN";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE extends FontName {

                @NotNull
                public static final FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE INSTANCE = new FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE();

                private FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE() {
                    super(40, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE);
                }

                public final int hashCode() {
                    return 498483881;
                }

                public final String toString() {
                    return "FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL extends FontName {

                @NotNull
                public static final FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL INSTANCE = new FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL();

                private FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL() {
                    super(47, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL);
                }

                public final int hashCode() {
                    return 505289845;
                }

                public final String toString() {
                    return "FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_ONE_TITLE_LARGE;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_DISCOUNT_ONE_TITLE_LARGE extends FontName {

                @NotNull
                public static final FONT_NAME_DISCOUNT_ONE_TITLE_LARGE INSTANCE = new FONT_NAME_DISCOUNT_ONE_TITLE_LARGE();

                private FONT_NAME_DISCOUNT_ONE_TITLE_LARGE() {
                    super(45, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_DISCOUNT_ONE_TITLE_LARGE);
                }

                public final int hashCode() {
                    return -1213357740;
                }

                public final String toString() {
                    return "FONT_NAME_DISCOUNT_ONE_TITLE_LARGE";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_ONE_TITLE_SMALL;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_DISCOUNT_ONE_TITLE_SMALL extends FontName {

                @NotNull
                public static final FONT_NAME_DISCOUNT_ONE_TITLE_SMALL INSTANCE = new FONT_NAME_DISCOUNT_ONE_TITLE_SMALL();

                private FONT_NAME_DISCOUNT_ONE_TITLE_SMALL() {
                    super(46, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_DISCOUNT_ONE_TITLE_SMALL);
                }

                public final int hashCode() {
                    return -1206551776;
                }

                public final String toString() {
                    return "FONT_NAME_DISCOUNT_ONE_TITLE_SMALL";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_SUBTEXT;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_DISCOUNT_SUBTEXT extends FontName {

                @NotNull
                public static final FONT_NAME_DISCOUNT_SUBTEXT INSTANCE = new FONT_NAME_DISCOUNT_SUBTEXT();

                private FONT_NAME_DISCOUNT_SUBTEXT() {
                    super(44, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_DISCOUNT_SUBTEXT);
                }

                public final int hashCode() {
                    return 2018737094;
                }

                public final String toString() {
                    return "FONT_NAME_DISCOUNT_SUBTEXT";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_SUB_HEADER_S1;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_DISCOUNT_SUB_HEADER_S1 extends FontName {

                @NotNull
                public static final FONT_NAME_DISCOUNT_SUB_HEADER_S1 INSTANCE = new FONT_NAME_DISCOUNT_SUB_HEADER_S1();

                private FONT_NAME_DISCOUNT_SUB_HEADER_S1() {
                    super(35, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_DISCOUNT_SUB_HEADER_S1);
                }

                public final int hashCode() {
                    return 1203901322;
                }

                public final String toString() {
                    return "FONT_NAME_DISCOUNT_SUB_HEADER_S1";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_DISCOUNT_SUB_HEADER_S2;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_DISCOUNT_SUB_HEADER_S2 extends FontName {

                @NotNull
                public static final FONT_NAME_DISCOUNT_SUB_HEADER_S2 INSTANCE = new FONT_NAME_DISCOUNT_SUB_HEADER_S2();

                private FONT_NAME_DISCOUNT_SUB_HEADER_S2() {
                    super(39, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_DISCOUNT_SUB_HEADER_S2);
                }

                public final int hashCode() {
                    return 1203901323;
                }

                public final String toString() {
                    return "FONT_NAME_DISCOUNT_SUB_HEADER_S2";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_EXTRA_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_EXTRA_BOLD extends FontName {

                @NotNull
                public static final FONT_NAME_EXTRA_BOLD INSTANCE = new FONT_NAME_EXTRA_BOLD();

                private FONT_NAME_EXTRA_BOLD() {
                    super(5, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_EXTRA_BOLD);
                }

                public final int hashCode() {
                    return -198951893;
                }

                public final String toString() {
                    return "FONT_NAME_EXTRA_BOLD";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_HEADER_H1;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_HEADER_H1 extends FontName {

                @NotNull
                public static final FONT_NAME_HEADER_H1 INSTANCE = new FONT_NAME_HEADER_H1();

                private FONT_NAME_HEADER_H1() {
                    super(10, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_HEADER_H1);
                }

                public final int hashCode() {
                    return -1907308988;
                }

                public final String toString() {
                    return "FONT_NAME_HEADER_H1";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_HEADER_H2;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_HEADER_H2 extends FontName {

                @NotNull
                public static final FONT_NAME_HEADER_H2 INSTANCE = new FONT_NAME_HEADER_H2();

                private FONT_NAME_HEADER_H2() {
                    super(11, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_HEADER_H2);
                }

                public final int hashCode() {
                    return -1907308987;
                }

                public final String toString() {
                    return "FONT_NAME_HEADER_H2";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_HEADER_H3;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_HEADER_H3 extends FontName {

                @NotNull
                public static final FONT_NAME_HEADER_H3 INSTANCE = new FONT_NAME_HEADER_H3();

                private FONT_NAME_HEADER_H3() {
                    super(12, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_HEADER_H3);
                }

                public final int hashCode() {
                    return -1907308986;
                }

                public final String toString() {
                    return "FONT_NAME_HEADER_H3";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_HEADER_H3_MED;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_HEADER_H3_MED extends FontName {

                @NotNull
                public static final FONT_NAME_HEADER_H3_MED INSTANCE = new FONT_NAME_HEADER_H3_MED();

                private FONT_NAME_HEADER_H3_MED() {
                    super(17, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_HEADER_H3_MED);
                }

                public final int hashCode() {
                    return -796619725;
                }

                public final String toString() {
                    return "FONT_NAME_HEADER_H3_MED";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_HEADER_H3_REG;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_HEADER_H3_REG extends FontName {

                @NotNull
                public static final FONT_NAME_HEADER_H3_REG INSTANCE = new FONT_NAME_HEADER_H3_REG();

                private FONT_NAME_HEADER_H3_REG() {
                    super(16, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_HEADER_H3_REG);
                }

                public final int hashCode() {
                    return -796614917;
                }

                public final String toString() {
                    return "FONT_NAME_HEADER_H3_REG";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_HEADER_H4;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_HEADER_H4 extends FontName {

                @NotNull
                public static final FONT_NAME_HEADER_H4 INSTANCE = new FONT_NAME_HEADER_H4();

                private FONT_NAME_HEADER_H4() {
                    super(13, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_HEADER_H4);
                }

                public final int hashCode() {
                    return -1907308985;
                }

                public final String toString() {
                    return "FONT_NAME_HEADER_H4";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_HEADER_H5;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_HEADER_H5 extends FontName {

                @NotNull
                public static final FONT_NAME_HEADER_H5 INSTANCE = new FONT_NAME_HEADER_H5();

                private FONT_NAME_HEADER_H5() {
                    super(14, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_HEADER_H5);
                }

                public final int hashCode() {
                    return -1907308984;
                }

                public final String toString() {
                    return "FONT_NAME_HEADER_H5";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_INVALID extends FontName {

                @NotNull
                public static final FONT_NAME_INVALID INSTANCE = new FONT_NAME_INVALID();

                private FONT_NAME_INVALID() {
                    super(0, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_INVALID);
                }

                public final int hashCode() {
                    return 1542380160;
                }

                public final String toString() {
                    return "FONT_NAME_INVALID";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_LIGHT;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_LIGHT extends FontName {

                @NotNull
                public static final FONT_NAME_LIGHT INSTANCE = new FONT_NAME_LIGHT();

                private FONT_NAME_LIGHT() {
                    super(6, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_LIGHT);
                }

                public final int hashCode() {
                    return 401977311;
                }

                public final String toString() {
                    return "FONT_NAME_LIGHT";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_MEDIUM extends FontName {

                @NotNull
                public static final FONT_NAME_MEDIUM INSTANCE = new FONT_NAME_MEDIUM();

                private FONT_NAME_MEDIUM() {
                    super(7, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_MEDIUM);
                }

                public final int hashCode() {
                    return -398758484;
                }

                public final String toString() {
                    return "FONT_NAME_MEDIUM";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_REGULAR extends FontName {

                @NotNull
                public static final FONT_NAME_REGULAR INSTANCE = new FONT_NAME_REGULAR();

                private FONT_NAME_REGULAR() {
                    super(8, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_REGULAR);
                }

                public final int hashCode() {
                    return 669059109;
                }

                public final String toString() {
                    return "FONT_NAME_REGULAR";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_SEMI_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_SEMI_BOLD extends FontName {

                @NotNull
                public static final FONT_NAME_SEMI_BOLD INSTANCE = new FONT_NAME_SEMI_BOLD();

                private FONT_NAME_SEMI_BOLD() {
                    super(9, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_SEMI_BOLD);
                }

                public final int hashCode() {
                    return 1912303391;
                }

                public final String toString() {
                    return "FONT_NAME_SEMI_BOLD";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_SUB_HEADER_S1_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_SUB_HEADER_S1_BOLD extends FontName {

                @NotNull
                public static final FONT_NAME_SUB_HEADER_S1_BOLD INSTANCE = new FONT_NAME_SUB_HEADER_S1_BOLD();

                private FONT_NAME_SUB_HEADER_S1_BOLD() {
                    super(19, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_SUB_HEADER_S1_BOLD);
                }

                public final int hashCode() {
                    return 61550570;
                }

                public final String toString() {
                    return "FONT_NAME_SUB_HEADER_S1_BOLD";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_SUB_HEADER_S1_REG;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_SUB_HEADER_S1_REG extends FontName {

                @NotNull
                public static final FONT_NAME_SUB_HEADER_S1_REG INSTANCE = new FONT_NAME_SUB_HEADER_S1_REG();

                private FONT_NAME_SUB_HEADER_S1_REG() {
                    super(18, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_SUB_HEADER_S1_REG);
                }

                public final int hashCode() {
                    return 2080210543;
                }

                public final String toString() {
                    return "FONT_NAME_SUB_HEADER_S1_REG";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_TAG_TEXT;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_TAG_TEXT extends FontName {

                @NotNull
                public static final FONT_NAME_TAG_TEXT INSTANCE = new FONT_NAME_TAG_TEXT();

                private FONT_NAME_TAG_TEXT() {
                    super(33, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_TAG_TEXT);
                }

                public final int hashCode() {
                    return -788920503;
                }

                public final String toString() {
                    return "FONT_NAME_TAG_TEXT";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD extends FontName {

                @NotNull
                public static final FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD INSTANCE = new FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD();

                private FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD() {
                    super(49, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD);
                }

                public final int hashCode() {
                    return -231758008;
                }

                public final String toString() {
                    return "FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD_SPACED;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD_SPACED extends FontName {

                @NotNull
                public static final FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD_SPACED INSTANCE = new FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD_SPACED();

                private FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD_SPACED() {
                    super(50, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD_SPACED);
                }

                public final int hashCode() {
                    return 1512257781;
                }

                public final String toString() {
                    return "FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD_SPACED";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_V2_OVERLINE_NEUTRAL_REGULAR;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_V2_OVERLINE_NEUTRAL_REGULAR extends FontName {

                @NotNull
                public static final FONT_NAME_V2_OVERLINE_NEUTRAL_REGULAR INSTANCE = new FONT_NAME_V2_OVERLINE_NEUTRAL_REGULAR();

                private FONT_NAME_V2_OVERLINE_NEUTRAL_REGULAR() {
                    super(51, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_V2_OVERLINE_NEUTRAL_REGULAR);
                }

                public final int hashCode() {
                    return -1265542183;
                }

                public final String toString() {
                    return "FONT_NAME_V2_OVERLINE_NEUTRAL_REGULAR";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$FONT_NAME_V2_SUBHEADING1_NEUTRAL_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class FONT_NAME_V2_SUBHEADING1_NEUTRAL_MEDIUM extends FontName {

                @NotNull
                public static final FONT_NAME_V2_SUBHEADING1_NEUTRAL_MEDIUM INSTANCE = new FONT_NAME_V2_SUBHEADING1_NEUTRAL_MEDIUM();

                private FONT_NAME_V2_SUBHEADING1_NEUTRAL_MEDIUM() {
                    super(52, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof FONT_NAME_V2_SUBHEADING1_NEUTRAL_MEDIUM);
                }

                public final int hashCode() {
                    return -1891289591;
                }

                public final String toString() {
                    return "FONT_NAME_V2_SUBHEADING1_NEUTRAL_MEDIUM";
                }
            }

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/TextBoxV2$TextStyle$FontName;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class Unrecognized extends FontName {
                public final int b;

                public Unrecognized(int i2) {
                    super(i2, null);
                    this.b = i2;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
                }

                @Override // com.swiggy.gandalf.widgets.v2.TextBoxV2.TextStyle.FontName, com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public final int getF26809a() {
                    return this.b;
                }

                public final int hashCode() {
                    return Integer.hashCode(this.b);
                }

                public final String toString() {
                    return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
                }
            }

            private FontName(int i2) {
                this.f26809a = i2;
            }

            @NotNull
            public static final FontName fromValue(int i2) {
                return Companion.a(i2);
            }

            @Override // com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public int getF26809a() {
                return this.f26809a;
            }

            public /* synthetic */ FontName(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i2);
            }
        }

        public TextStyle() {
            this(0, null, null, 0, null, null, false, null, 255, null);
        }

        public TextStyle(int i2, @NotNull String str, @NotNull FontName fontName, int i3, @NotNull String str2, @NotNull Alignment alignment, boolean z, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text_size = i2;
            this.text_color = str;
            this.text_font_name = fontName;
            this.max_lines = i3;
            this.text_variant = str2;
            this.alignment = alignment;
            this.show_separator = z;
        }
    }

    public TextBoxV2() {
        this(null, null, null, null, null, 31, null);
    }

    public TextBoxV2(@NotNull String str, TextStyle textStyle, @NotNull String str2, TextStyle textStyle2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.header_styling = textStyle;
        this.subtext = str2;
        this.subtext_styling = textStyle2;
    }
}
