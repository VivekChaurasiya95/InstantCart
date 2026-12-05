package com.swiggy.im.v1;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0016\u0017B3\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/swiggy/im/v1/ReelPageConfigs;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/im/v1/ReelPageConfigs$HeaderInfo;", "header_info", "", "total_reels", "Lcom/swiggy/im/v1/ReelPageConfigs$ScrollBarConfig;", "scroll_bar_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/im/v1/ReelPageConfigs$HeaderInfo;ILcom/swiggy/im/v1/ReelPageConfigs$ScrollBarConfig;Lokio/ByteString;)V", "Lcom/swiggy/im/v1/ReelPageConfigs$HeaderInfo;", "getHeader_info", "()Lcom/swiggy/im/v1/ReelPageConfigs$HeaderInfo;", "I", "getTotal_reels", "()I", "Lcom/swiggy/im/v1/ReelPageConfigs$ScrollBarConfig;", "getScroll_bar_config", "()Lcom/swiggy/im/v1/ReelPageConfigs$ScrollBarConfig;", "HeaderInfo", "ScrollBarConfig", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ReelPageConfigs extends Message {

    @NotNull
    public static final ProtoAdapter<ReelPageConfigs> ADAPTER = new f4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ReelPageConfigs.class), "type.googleapis.com/swiggy.im.v1.ReelPageConfigs", Syntax.PROTO_3, null, "swiggy/im/v1/page_configs.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.im.v1.ReelPageConfigs$HeaderInfo#ADAPTER", jsonName = "headerInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final HeaderInfo header_info;

    @WireField(adapter = "com.swiggy.im.v1.ReelPageConfigs$ScrollBarConfig#ADAPTER", jsonName = "scrollBarConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final ScrollBarConfig scroll_bar_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "totalReels", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int total_reels;

    public /* synthetic */ ReelPageConfigs(HeaderInfo headerInfo, int i2, ScrollBarConfig scrollBarConfig, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : headerInfo, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? null : scrollBarConfig, (i3 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static ReelPageConfigs a(ReelPageConfigs reelPageConfigs, HeaderInfo headerInfo, ScrollBarConfig scrollBarConfig, ByteString byteString) {
        int i2 = reelPageConfigs.total_reels;
        reelPageConfigs.getClass();
        return new ReelPageConfigs(headerInfo, i2, scrollBarConfig, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReelPageConfigs)) {
            return false;
        }
        ReelPageConfigs reelPageConfigs = (ReelPageConfigs) obj;
        return Intrinsics.e(unknownFields(), reelPageConfigs.unknownFields()) && Intrinsics.e(this.header_info, reelPageConfigs.header_info) && this.total_reels == reelPageConfigs.total_reels && Intrinsics.e(this.scroll_bar_config, reelPageConfigs.scroll_bar_config);
    }

    public final HeaderInfo getHeader_info() {
        return this.header_info;
    }

    public final ScrollBarConfig getScroll_bar_config() {
        return this.scroll_bar_config;
    }

    public final int getTotal_reels() {
        return this.total_reels;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        HeaderInfo headerInfo = this.header_info;
        int iB = androidx.camera.camera2.internal.l.b(this.total_reels, (iHashCode + (headerInfo != null ? headerInfo.hashCode() : 0)) * 37, 37);
        ScrollBarConfig scrollBarConfig = this.scroll_bar_config;
        int iHashCode2 = iB + (scrollBarConfig != null ? scrollBarConfig.hashCode() : 0);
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
        HeaderInfo headerInfo = this.header_info;
        if (headerInfo != null) {
            arrayList.add("header_info=" + headerInfo);
        }
        com.appsflyer.internal.k.q(this.total_reels, "total_reels=", arrayList);
        ScrollBarConfig scrollBarConfig = this.scroll_bar_config;
        if (scrollBarConfig != null) {
            arrayList.add("scroll_bar_config=" + scrollBarConfig);
        }
        return CollectionsKt.b0(arrayList, ", ", "ReelPageConfigs{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/swiggy/im/v1/ReelPageConfigs$HeaderInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/im/v1/ReelPageConfigs$HeaderInfo$Image;", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "gradient", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/im/v1/ReelPageConfigs$HeaderInfo$Image;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Lokio/ByteString;)V", "Lcom/swiggy/im/v1/ReelPageConfigs$HeaderInfo$Image;", "getImage", "()Lcom/swiggy/im/v1/ReelPageConfigs$HeaderInfo$Image;", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getGradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "Image", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class HeaderInfo extends Message {

        @NotNull
        public static final ProtoAdapter<HeaderInfo> ADAPTER = new g4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(HeaderInfo.class), "type.googleapis.com/swiggy.im.v1.ReelPageConfigs.HeaderInfo", Syntax.PROTO_3, null, "swiggy/im/v1/page_configs.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final LinearGradient gradient;

        @WireField(adapter = "com.swiggy.im.v1.ReelPageConfigs$HeaderInfo$Image#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Image image;

        public /* synthetic */ HeaderInfo(Image image, LinearGradient linearGradient, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : image, (i2 & 2) != 0 ? null : linearGradient, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof HeaderInfo)) {
                return false;
            }
            HeaderInfo headerInfo = (HeaderInfo) obj;
            return Intrinsics.e(unknownFields(), headerInfo.unknownFields()) && Intrinsics.e(this.image, headerInfo.image) && Intrinsics.e(this.gradient, headerInfo.gradient);
        }

        public final LinearGradient getGradient() {
            return this.gradient;
        }

        public final Image getImage() {
            return this.image;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            Image image = this.image;
            int iHashCode2 = (iHashCode + (image != null ? image.hashCode() : 0)) * 37;
            LinearGradient linearGradient = this.gradient;
            int iHashCode3 = iHashCode2 + (linearGradient != null ? linearGradient.hashCode() : 0);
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
            Image image = this.image;
            if (image != null) {
                arrayList.add("image=" + image);
            }
            LinearGradient linearGradient = this.gradient;
            if (linearGradient != null) {
                com.appsflyer.internal.k.w("gradient=", linearGradient, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "HeaderInfo{", "}", null, 56);
        }

        public HeaderInfo() {
            this(null, null, null, 7, null);
        }

        public HeaderInfo(Image image, LinearGradient linearGradient, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.image = image;
            this.gradient = linearGradient;
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/swiggy/im/v1/ReelPageConfigs$HeaderInfo$Image;", "Lcom/squareup/wire/Message;", "", "", "image_path", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", ComposeSessionReplayConstants.CSS.HEIGHT, ComposeSessionReplayConstants.CSS.WIDTH, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Dimension;Lcom/swiggy/gandalf/widgets/v2/Dimension;Lokio/ByteString;)V", "Ljava/lang/String;", "getImage_path", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getHeight", "()Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getWidth", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Image extends Message {

            @NotNull
            public static final ProtoAdapter<Image> ADAPTER = new h4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Image.class), "type.googleapis.com/swiggy.im.v1.ReelPageConfigs.HeaderInfo.Image", Syntax.PROTO_3, null, "swiggy/im/v1/page_configs.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            private final Dimension height;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imagePath", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            @NotNull
            private final String image_path;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
            private final Dimension width;

            public /* synthetic */ Image(String str, Dimension dimension, Dimension dimension2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : dimension, (i2 & 4) != 0 ? null : dimension2, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
            }

            public static Image a(Image image, Dimension dimension, Dimension dimension2, ByteString byteString) {
                String str = image.image_path;
                image.getClass();
                return new Image(str, dimension, dimension2, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Image)) {
                    return false;
                }
                Image image = (Image) obj;
                return Intrinsics.e(unknownFields(), image.unknownFields()) && Intrinsics.e(this.image_path, image.image_path) && Intrinsics.e(this.height, image.height) && Intrinsics.e(this.width, image.width);
            }

            public final Dimension getHeight() {
                return this.height;
            }

            @NotNull
            public final String getImage_path() {
                return this.image_path;
            }

            public final Dimension getWidth() {
                return this.width;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.image_path);
                Dimension dimension = this.height;
                int iHashCode = (iB + (dimension != null ? dimension.hashCode() : 0)) * 37;
                Dimension dimension2 = this.width;
                int iHashCode2 = iHashCode + (dimension2 != null ? dimension2.hashCode() : 0);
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
                com.google.android.gms.internal.ads.a.v("image_path=", Internal.sanitize(this.image_path), arrayList);
                Dimension dimension = this.height;
                if (dimension != null) {
                    com.swiggy.assure.v1.x0.y("height=", dimension, arrayList);
                }
                Dimension dimension2 = this.width;
                if (dimension2 != null) {
                    com.swiggy.assure.v1.x0.y("width=", dimension2, arrayList);
                }
                return CollectionsKt.b0(arrayList, ", ", "Image{", "}", null, 56);
            }

            public Image() {
                this(null, null, null, null, 15, null);
            }

            public Image(@NotNull String str, Dimension dimension, Dimension dimension2, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.image_path = str;
                this.height = dimension;
                this.width = dimension2;
            }
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/im/v1/ReelPageConfigs$ScrollBarConfig;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "gradient", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Dimension;Lcom/swiggy/gandalf/widgets/v2/Dimension;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getWidth", "()Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getHeight", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getGradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ScrollBarConfig extends Message {

        @NotNull
        public static final ProtoAdapter<ScrollBarConfig> ADAPTER = new i4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ScrollBarConfig.class), "type.googleapis.com/swiggy.im.v1.ReelPageConfigs.ScrollBarConfig", Syntax.PROTO_3, null, "swiggy/im/v1/page_configs.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final LinearGradient gradient;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final Dimension height;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Dimension width;

        public /* synthetic */ ScrollBarConfig(Dimension dimension, Dimension dimension2, LinearGradient linearGradient, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : dimension, (i2 & 2) != 0 ? null : dimension2, (i2 & 4) != 0 ? null : linearGradient, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ScrollBarConfig)) {
                return false;
            }
            ScrollBarConfig scrollBarConfig = (ScrollBarConfig) obj;
            return Intrinsics.e(unknownFields(), scrollBarConfig.unknownFields()) && Intrinsics.e(this.width, scrollBarConfig.width) && Intrinsics.e(this.height, scrollBarConfig.height) && Intrinsics.e(this.gradient, scrollBarConfig.gradient);
        }

        public final LinearGradient getGradient() {
            return this.gradient;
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
            int iHashCode3 = (iHashCode2 + (dimension2 != null ? dimension2.hashCode() : 0)) * 37;
            LinearGradient linearGradient = this.gradient;
            int iHashCode4 = iHashCode3 + (linearGradient != null ? linearGradient.hashCode() : 0);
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
            LinearGradient linearGradient = this.gradient;
            if (linearGradient != null) {
                com.appsflyer.internal.k.w("gradient=", linearGradient, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "ScrollBarConfig{", "}", null, 56);
        }

        public ScrollBarConfig() {
            this(null, null, null, null, 15, null);
        }

        public ScrollBarConfig(Dimension dimension, Dimension dimension2, LinearGradient linearGradient, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.width = dimension;
            this.height = dimension2;
            this.gradient = linearGradient;
        }
    }

    public ReelPageConfigs() {
        this(null, 0, null, null, 15, null);
    }

    public ReelPageConfigs(HeaderInfo headerInfo, int i2, ScrollBarConfig scrollBarConfig, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.header_info = headerInfo;
        this.total_reels = i2;
        this.scroll_bar_config = scrollBarConfig;
    }
}
