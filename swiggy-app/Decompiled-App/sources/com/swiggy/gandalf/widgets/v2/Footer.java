package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.AnyMessage;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 BK\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Footer;", "Lcom/squareup/wire/Message;", "", "Lcom/squareup/wire/AnyMessage;", "label_wrapper", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/gandalf/widgets/v2/Footer$FooterStyle;", "footer_styling", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "animation_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/squareup/wire/AnyMessage;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Footer$FooterStyle;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;Lokio/ByteString;)V", "Lcom/squareup/wire/AnyMessage;", "getLabel_wrapper", "()Lcom/squareup/wire/AnyMessage;", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Footer$FooterStyle;", "getFooter_styling", "()Lcom/swiggy/gandalf/widgets/v2/Footer$FooterStyle;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "getAnimation_config", "()Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "FooterStyle", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Footer extends Message {

    @NotNull
    public static final ProtoAdapter<Footer> ADAPTER = new g8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Footer.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Footer", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AnimationConfig#ADAPTER", jsonName = "animationConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final AnimationConfig animation_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Footer$FooterStyle#ADAPTER", jsonName = "footerStyling", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final FooterStyle footer_styling;

    @WireField(adapter = "com.squareup.wire.AnyMessage#ADAPTER", jsonName = "labelWrapper", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final AnyMessage label_wrapper;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String text;

    public /* synthetic */ Footer(AnyMessage anyMessage, String str, FooterStyle footerStyle, Cta cta, AnimationConfig animationConfig, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : anyMessage, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : footerStyle, (i2 & 8) != 0 ? null : cta, (i2 & 16) != 0 ? null : animationConfig, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static Footer a(Footer footer, AnyMessage anyMessage, FooterStyle footerStyle, Cta cta, AnimationConfig animationConfig, ByteString byteString) {
        String str = footer.text;
        footer.getClass();
        return new Footer(anyMessage, str, footerStyle, cta, animationConfig, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Footer)) {
            return false;
        }
        Footer footer = (Footer) obj;
        return Intrinsics.e(unknownFields(), footer.unknownFields()) && Intrinsics.e(this.label_wrapper, footer.label_wrapper) && Intrinsics.e(this.text, footer.text) && Intrinsics.e(this.footer_styling, footer.footer_styling) && Intrinsics.e(this.cta, footer.cta) && Intrinsics.e(this.animation_config, footer.animation_config);
    }

    public final AnimationConfig getAnimation_config() {
        return this.animation_config;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final FooterStyle getFooter_styling() {
        return this.footer_styling;
    }

    public final AnyMessage getLabel_wrapper() {
        return this.label_wrapper;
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
        int iHashCode = unknownFields().hashCode() * 37;
        AnyMessage anyMessage = this.label_wrapper;
        int iB = defpackage.w.b((iHashCode + (anyMessage != null ? anyMessage.hashCode() : 0)) * 37, 37, this.text);
        FooterStyle footerStyle = this.footer_styling;
        int iHashCode2 = (iB + (footerStyle != null ? footerStyle.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode3 = (iHashCode2 + (cta != null ? cta.hashCode() : 0)) * 37;
        AnimationConfig animationConfig = this.animation_config;
        int iHashCode4 = iHashCode3 + (animationConfig != null ? animationConfig.hashCode() : 0);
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
        AnyMessage anyMessage = this.label_wrapper;
        if (anyMessage != null) {
            arrayList.add("label_wrapper=" + anyMessage);
        }
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        FooterStyle footerStyle = this.footer_styling;
        if (footerStyle != null) {
            arrayList.add("footer_styling=" + footerStyle);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        AnimationConfig animationConfig = this.animation_config;
        if (animationConfig != null) {
            arrayList.add("animation_config=" + animationConfig);
        }
        return CollectionsKt.b0(arrayList, ", ", "Footer{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Footer$FooterStyle;", "Lcom/squareup/wire/Message;", "", "", "text_color", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "padding", "background_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "text_font", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Padding;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FontName;Lokio/ByteString;)V", "Ljava/lang/String;", "getText_color", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getPadding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "getBackground_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getText_font", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class FooterStyle extends Message {

        @NotNull
        public static final ProtoAdapter<FooterStyle> ADAPTER = new h8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FooterStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Footer.FooterStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String background_color;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final Padding padding;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String text_color;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "textFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final FontName text_font;

        public /* synthetic */ FooterStyle(String str, Padding padding, String str2, FontName fontName, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : padding, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static FooterStyle a(FooterStyle footerStyle, Padding padding, ByteString byteString) {
            String str = footerStyle.text_color;
            String str2 = footerStyle.background_color;
            FontName fontName = footerStyle.text_font;
            footerStyle.getClass();
            return new FooterStyle(str, padding, str2, fontName, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FooterStyle)) {
                return false;
            }
            FooterStyle footerStyle = (FooterStyle) obj;
            return Intrinsics.e(unknownFields(), footerStyle.unknownFields()) && Intrinsics.e(this.text_color, footerStyle.text_color) && Intrinsics.e(this.padding, footerStyle.padding) && Intrinsics.e(this.background_color, footerStyle.background_color) && Intrinsics.e(this.text_font, footerStyle.text_font);
        }

        @NotNull
        public final String getBackground_color() {
            return this.background_color;
        }

        public final Padding getPadding() {
            return this.padding;
        }

        @NotNull
        public final String getText_color() {
            return this.text_color;
        }

        @NotNull
        public final FontName getText_font() {
            return this.text_font;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text_color);
            Padding padding = this.padding;
            int iHashCode = this.text_font.hashCode() + defpackage.w.b((iB + (padding != null ? padding.hashCode() : 0)) * 37, 37, this.background_color);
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
            com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
            Padding padding = this.padding;
            if (padding != null) {
                com.swiggy.assure.v1.x0.z("padding=", padding, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
            com.google.android.gms.internal.ads.a.s("text_font=", this.text_font, arrayList);
            return CollectionsKt.b0(arrayList, ", ", "FooterStyle{", "}", null, 56);
        }

        public FooterStyle() {
            this(null, null, null, null, null, 31, null);
        }

        public FooterStyle(@NotNull String str, Padding padding, @NotNull String str2, @NotNull FontName fontName, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text_color = str;
            this.padding = padding;
            this.background_color = str2;
            this.text_font = fontName;
        }
    }

    public Footer() {
        this(null, null, null, null, null, null, 63, null);
    }

    public Footer(AnyMessage anyMessage, @NotNull String str, FooterStyle footerStyle, Cta cta, AnimationConfig animationConfig, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.label_wrapper = anyMessage;
        this.text = str;
        this.footer_styling = footerStyle;
        this.cta = cta;
        this.animation_config = animationConfig;
    }
}
