package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0004+,-.Bg\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010%\u001a\u0004\b&\u0010'R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010(\u001a\u0004\b)\u0010*¨\u0006/"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Container;", "Lcom/squareup/wire/Message;", "", "", "id", "Lcom/swiggy/gandalf/widgets/v2/Container$Header;", "header_", "Lcom/swiggy/gandalf/widgets/v2/Container$Background;", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "animation", "", "Lcom/swiggy/gandalf/widgets/v2/Card;", "cards", "Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;", "size", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Container$Header;Lcom/swiggy/gandalf/widgets/v2/Container$Background;Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Container$Header;", "getHeader_", "()Lcom/swiggy/gandalf/widgets/v2/Container$Header;", "Lcom/swiggy/gandalf/widgets/v2/Container$Background;", "getBackground", "()Lcom/swiggy/gandalf/widgets/v2/Container$Background;", "Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "getAnimation", "()Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;", "getSize", "()Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;", "Ljava/util/List;", "getCards", "()Ljava/util/List;", "Header", "Background", "ContainerSize", "TextStyle", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Container extends Message {

    @NotNull
    public static final ProtoAdapter<Container> ADAPTER = new x3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Container.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Container", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/container.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AnimationConfig#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final AnimationConfig animation;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Container$Background#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Background background;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Card#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<Card> cards;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Container$Header#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Header header_;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Container$ContainerSize#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final ContainerSize size;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$ContainerStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Layout.ContainerStyle style;

    public Container(String str, Header header, Background background, Layout.ContainerStyle containerStyle, AnimationConfig animationConfig, List list, ContainerSize containerSize, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : header, (i2 & 4) != 0 ? null : background, (i2 & 8) != 0 ? null : containerStyle, (i2 & 16) != 0 ? null : animationConfig, (i2 & 32) != 0 ? EmptyList.f87280a : list, (i2 & 64) != 0 ? null : containerSize, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static Container a(Container container, Header header, Background background, Layout.ContainerStyle containerStyle, AnimationConfig animationConfig, List list, ContainerSize containerSize, ByteString byteString) {
        String str = container.id;
        container.getClass();
        return new Container(str, header, background, containerStyle, animationConfig, list, containerSize, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Container)) {
            return false;
        }
        Container container = (Container) obj;
        return Intrinsics.e(unknownFields(), container.unknownFields()) && Intrinsics.e(this.id, container.id) && Intrinsics.e(this.header_, container.header_) && Intrinsics.e(this.background, container.background) && Intrinsics.e(this.style, container.style) && Intrinsics.e(this.animation, container.animation) && Intrinsics.e(this.cards, container.cards) && Intrinsics.e(this.size, container.size);
    }

    public final AnimationConfig getAnimation() {
        return this.animation;
    }

    public final Background getBackground() {
        return this.background;
    }

    @NotNull
    public final List<Card> getCards() {
        return this.cards;
    }

    public final Header getHeader_() {
        return this.header_;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final ContainerSize getSize() {
        return this.size;
    }

    public final Layout.ContainerStyle getStyle() {
        return this.style;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id);
        Header header = this.header_;
        int iHashCode = (iB + (header != null ? header.hashCode() : 0)) * 37;
        Background background = this.background;
        int iHashCode2 = (iHashCode + (background != null ? background.hashCode() : 0)) * 37;
        Layout.ContainerStyle containerStyle = this.style;
        int iHashCode3 = (iHashCode2 + (containerStyle != null ? containerStyle.hashCode() : 0)) * 37;
        AnimationConfig animationConfig = this.animation;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode3 + (animationConfig != null ? animationConfig.hashCode() : 0)) * 37, 37, this.cards);
        ContainerSize containerSize = this.size;
        int iHashCode4 = iD + (containerSize != null ? containerSize.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        Header header = this.header_;
        if (header != null) {
            arrayList.add("header_=" + header);
        }
        Background background = this.background;
        if (background != null) {
            arrayList.add("background=" + background);
        }
        Layout.ContainerStyle containerStyle = this.style;
        if (containerStyle != null) {
            arrayList.add("style=" + containerStyle);
        }
        AnimationConfig animationConfig = this.animation;
        if (animationConfig != null) {
            arrayList.add("animation=" + animationConfig);
        }
        if (!this.cards.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("cards=", arrayList, this.cards);
        }
        ContainerSize containerSize = this.size;
        if (containerSize != null) {
            arrayList.add("size=" + containerSize);
        }
        return CollectionsKt.b0(arrayList, ", ", "Container{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Dimension;Lcom/swiggy/gandalf/widgets/v2/Dimension;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getWidth", "()Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getHeight", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ContainerSize extends Message {

        @NotNull
        public static final ProtoAdapter<ContainerSize> ADAPTER = new y3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ContainerSize.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Container.ContainerSize", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/container.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final Dimension height;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Dimension width;

        public /* synthetic */ ContainerSize(Dimension dimension, Dimension dimension2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : dimension, (i2 & 2) != 0 ? null : dimension2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ContainerSize)) {
                return false;
            }
            ContainerSize containerSize = (ContainerSize) obj;
            return Intrinsics.e(unknownFields(), containerSize.unknownFields()) && Intrinsics.e(this.width, containerSize.width) && Intrinsics.e(this.height, containerSize.height);
        }

        public final Dimension getHeight() {
            return this.height;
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
            int iHashCode3 = iHashCode2 + (dimension2 != null ? dimension2.hashCode() : 0);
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
            Dimension dimension = this.width;
            if (dimension != null) {
                com.swiggy.assure.v1.x0.y("width=", dimension, arrayList);
            }
            Dimension dimension2 = this.height;
            if (dimension2 != null) {
                com.swiggy.assure.v1.x0.y("height=", dimension2, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "ContainerSize{", "}", null, 56);
        }

        public ContainerSize() {
            this(null, null, null, 7, null);
        }

        public ContainerSize(Dimension dimension, Dimension dimension2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.width = dimension;
            this.height = dimension2;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Container$TextStyle;", "Lcom/squareup/wire/Message;", "", "", "color", "font", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "font_name", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FontName;Lokio/ByteString;)V", "Ljava/lang/String;", "getColor", "()Ljava/lang/String;", "getFont", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getFont_name", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class TextStyle extends Message {

        @NotNull
        public static final ProtoAdapter<TextStyle> ADAPTER = new a4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TextStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Container.TextStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/container.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String font;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "fontName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final FontName font_name;

        public /* synthetic */ TextStyle(String str, String str2, FontName fontName, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static TextStyle a(TextStyle textStyle, ByteString byteString) {
            String str = textStyle.color;
            String str2 = textStyle.font;
            FontName fontName = textStyle.font_name;
            textStyle.getClass();
            return new TextStyle(str, str2, fontName, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof TextStyle)) {
                return false;
            }
            TextStyle textStyle = (TextStyle) obj;
            return Intrinsics.e(unknownFields(), textStyle.unknownFields()) && Intrinsics.e(this.color, textStyle.color) && Intrinsics.e(this.font, textStyle.font) && Intrinsics.e(this.font_name, textStyle.font_name);
        }

        @NotNull
        public final String getColor() {
            return this.color;
        }

        @NotNull
        public final String getFont() {
            return this.font;
        }

        @NotNull
        public final FontName getFont_name() {
            return this.font_name;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.font_name.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.color), 37, this.font);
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
            com.google.android.gms.internal.ads.a.v("color=", Internal.sanitize(this.color), arrayList);
            com.google.android.gms.internal.ads.a.v("font=", Internal.sanitize(this.font), arrayList);
            com.google.android.gms.internal.ads.a.s("font_name=", this.font_name, arrayList);
            return CollectionsKt.b0(arrayList, ", ", "TextStyle{", "}", null, 56);
        }

        public TextStyle() {
            this(null, null, null, null, 15, null);
        }

        public TextStyle(@NotNull String str, @NotNull String str2, @NotNull FontName fontName, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.color = str;
            this.font = str2;
            this.font_name = fontName;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Container$Background;", "Lcom/squareup/wire/Message;", "", "", "lotte_url", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "", "frequency_capping", "Lcom/swiggy/gandalf/widgets/v2/ImageTooltipInfo;", "image_tooltip", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILcom/swiggy/gandalf/widgets/v2/ImageTooltipInfo;Lokio/ByteString;)V", "Ljava/lang/String;", "getLotte_url", "()Ljava/lang/String;", "getImage", "I", "getFrequency_capping", "()I", "Lcom/swiggy/gandalf/widgets/v2/ImageTooltipInfo;", "getImage_tooltip", "()Lcom/swiggy/gandalf/widgets/v2/ImageTooltipInfo;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Background extends Message {

        @NotNull
        public static final ProtoAdapter<Background> ADAPTER = new w3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Background.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Container.Background", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/container.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "frequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final int frequency_capping;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String image;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageTooltipInfo#ADAPTER", jsonName = "imageTooltip", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final ImageTooltipInfo image_tooltip;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lotteUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String lotte_url;

        public /* synthetic */ Background(String str, String str2, int i2, ImageTooltipInfo imageTooltipInfo, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? null : imageTooltipInfo, (i3 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static Background a(Background background, ImageTooltipInfo imageTooltipInfo, ByteString byteString) {
            String str = background.lotte_url;
            String str2 = background.image;
            int i2 = background.frequency_capping;
            background.getClass();
            return new Background(str, str2, i2, imageTooltipInfo, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Background)) {
                return false;
            }
            Background background = (Background) obj;
            return Intrinsics.e(unknownFields(), background.unknownFields()) && Intrinsics.e(this.lotte_url, background.lotte_url) && Intrinsics.e(this.image, background.image) && this.frequency_capping == background.frequency_capping && Intrinsics.e(this.image_tooltip, background.image_tooltip);
        }

        public final int getFrequency_capping() {
            return this.frequency_capping;
        }

        @NotNull
        public final String getImage() {
            return this.image;
        }

        public final ImageTooltipInfo getImage_tooltip() {
            return this.image_tooltip;
        }

        @NotNull
        public final String getLotte_url() {
            return this.lotte_url;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = androidx.camera.camera2.internal.l.b(this.frequency_capping, defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.lotte_url), 37, this.image), 37);
            ImageTooltipInfo imageTooltipInfo = this.image_tooltip;
            int iHashCode = iB + (imageTooltipInfo != null ? imageTooltipInfo.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("lotte_url=", Internal.sanitize(this.lotte_url), arrayList);
            com.google.android.gms.internal.ads.a.v("image=", Internal.sanitize(this.image), arrayList);
            com.appsflyer.internal.k.q(this.frequency_capping, "frequency_capping=", arrayList);
            ImageTooltipInfo imageTooltipInfo = this.image_tooltip;
            if (imageTooltipInfo != null) {
                arrayList.add("image_tooltip=" + imageTooltipInfo);
            }
            return CollectionsKt.b0(arrayList, ", ", "Background{", "}", null, 56);
        }

        public Background() {
            this(null, null, 0, null, null, 31, null);
        }

        public Background(@NotNull String str, @NotNull String str2, int i2, ImageTooltipInfo imageTooltipInfo, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.lotte_url = str;
            this.image = str2;
            this.frequency_capping = i2;
            this.image_tooltip = imageTooltipInfo;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Container$Header;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "subtitle", "Lcom/swiggy/gandalf/widgets/v2/Container$TextStyle;", "title_style", "subtitle_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Container$TextStyle;Lcom/swiggy/gandalf/widgets/v2/Container$TextStyle;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "Lcom/swiggy/gandalf/widgets/v2/Container$TextStyle;", "getTitle_style", "()Lcom/swiggy/gandalf/widgets/v2/Container$TextStyle;", "getSubtitle_style", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Header extends Message {

        @NotNull
        public static final ProtoAdapter<Header> ADAPTER = new z3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Header.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Container.Header", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/container.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String subtitle;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Container$TextStyle#ADAPTER", jsonName = "subtitleStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final TextStyle subtitle_style;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String title;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Container$TextStyle#ADAPTER", jsonName = "titleStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final TextStyle title_style;

        public /* synthetic */ Header(String str, String str2, TextStyle textStyle, TextStyle textStyle2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : textStyle, (i2 & 8) != 0 ? null : textStyle2, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static Header a(Header header, TextStyle textStyle, TextStyle textStyle2, ByteString byteString) {
            String str = header.title;
            String str2 = header.subtitle;
            header.getClass();
            return new Header(str, str2, textStyle, textStyle2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Header)) {
                return false;
            }
            Header header = (Header) obj;
            return Intrinsics.e(unknownFields(), header.unknownFields()) && Intrinsics.e(this.title, header.title) && Intrinsics.e(this.subtitle, header.subtitle) && Intrinsics.e(this.title_style, header.title_style) && Intrinsics.e(this.subtitle_style, header.subtitle_style);
        }

        @NotNull
        public final String getSubtitle() {
            return this.subtitle;
        }

        public final TextStyle getSubtitle_style() {
            return this.subtitle_style;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public final TextStyle getTitle_style() {
            return this.title_style;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.subtitle);
            TextStyle textStyle = this.title_style;
            int iHashCode = (iB + (textStyle != null ? textStyle.hashCode() : 0)) * 37;
            TextStyle textStyle2 = this.subtitle_style;
            int iHashCode2 = iHashCode + (textStyle2 != null ? textStyle2.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
            com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
            TextStyle textStyle = this.title_style;
            if (textStyle != null) {
                arrayList.add("title_style=" + textStyle);
            }
            TextStyle textStyle2 = this.subtitle_style;
            if (textStyle2 != null) {
                arrayList.add("subtitle_style=" + textStyle2);
            }
            return CollectionsKt.b0(arrayList, ", ", "Header{", "}", null, 56);
        }

        public Header() {
            this(null, null, null, null, null, 31, null);
        }

        public Header(@NotNull String str, @NotNull String str2, TextStyle textStyle, TextStyle textStyle2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.title = str;
            this.subtitle = str2;
            this.title_style = textStyle;
            this.subtitle_style = textStyle2;
        }
    }

    public Container() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public Container(@NotNull String str, Header header, Background background, Layout.ContainerStyle containerStyle, AnimationConfig animationConfig, @NotNull List<Card> list, ContainerSize containerSize, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.header_ = header;
        this.background = background;
        this.style = containerStyle;
        this.animation = animationConfig;
        this.size = containerSize;
        this.cards = Internal.immutableCopyOf("cards", list);
    }
}
