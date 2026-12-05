package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B3\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LiteMedia;", "Lcom/squareup/wire/Message;", "", "", "id", "Lcom/swiggy/gandalf/widgets/v2/LiteMedia$MediaStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LiteMedia$MediaStyle;Lcom/swiggy/gandalf/widgets/v2/Cta;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/LiteMedia$MediaStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/LiteMedia$MediaStyle;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "MediaStyle", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LiteMedia extends Message {

    @NotNull
    public static final ProtoAdapter<LiteMedia> ADAPTER = new id(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LiteMedia.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.LiteMedia", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/media.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LiteMedia$MediaStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final MediaStyle style;

    public /* synthetic */ LiteMedia(String str, MediaStyle mediaStyle, Cta cta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : mediaStyle, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static LiteMedia a(LiteMedia liteMedia, MediaStyle mediaStyle, Cta cta, ByteString byteString) {
        String str = liteMedia.id;
        liteMedia.getClass();
        return new LiteMedia(str, mediaStyle, cta, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LiteMedia)) {
            return false;
        }
        LiteMedia liteMedia = (LiteMedia) obj;
        return Intrinsics.e(unknownFields(), liteMedia.unknownFields()) && Intrinsics.e(this.id, liteMedia.id) && Intrinsics.e(this.style, liteMedia.style) && Intrinsics.e(this.cta, liteMedia.cta);
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final MediaStyle getStyle() {
        return this.style;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id);
        MediaStyle mediaStyle = this.style;
        int iHashCode = (iB + (mediaStyle != null ? mediaStyle.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode2 = iHashCode + (cta != null ? cta.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        MediaStyle mediaStyle = this.style;
        if (mediaStyle != null) {
            arrayList.add("style=" + mediaStyle);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "LiteMedia{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LiteMedia$MediaStyle;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "corner_radius", "Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;", "size", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$StrokeConfig;", "stroke_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$StrokeConfig;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "getCorner_radius", "()Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;", "getSize", "()Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$StrokeConfig;", "getStroke_config", "()Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$StrokeConfig;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class MediaStyle extends Message {

        @NotNull
        public static final ProtoAdapter<MediaStyle> ADAPTER = new jd(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MediaStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.LiteMedia.MediaStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/media.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$CornerRadius#ADAPTER", jsonName = "cornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Layout.CornerRadius corner_radius;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Container$ContainerSize#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final Container.ContainerSize size;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FloatingProgressButton$StrokeConfig#ADAPTER", jsonName = "strokeConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final FloatingProgressButton.StrokeConfig stroke_config;

        public /* synthetic */ MediaStyle(Layout.CornerRadius cornerRadius, Container.ContainerSize containerSize, FloatingProgressButton.StrokeConfig strokeConfig, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : cornerRadius, (i2 & 2) != 0 ? null : containerSize, (i2 & 4) != 0 ? null : strokeConfig, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MediaStyle)) {
                return false;
            }
            MediaStyle mediaStyle = (MediaStyle) obj;
            return Intrinsics.e(unknownFields(), mediaStyle.unknownFields()) && Intrinsics.e(this.corner_radius, mediaStyle.corner_radius) && Intrinsics.e(this.size, mediaStyle.size) && Intrinsics.e(this.stroke_config, mediaStyle.stroke_config);
        }

        public final Layout.CornerRadius getCorner_radius() {
            return this.corner_radius;
        }

        public final Container.ContainerSize getSize() {
            return this.size;
        }

        public final FloatingProgressButton.StrokeConfig getStroke_config() {
            return this.stroke_config;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            Layout.CornerRadius cornerRadius = this.corner_radius;
            int iHashCode2 = (iHashCode + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 37;
            Container.ContainerSize containerSize = this.size;
            int iHashCode3 = (iHashCode2 + (containerSize != null ? containerSize.hashCode() : 0)) * 37;
            FloatingProgressButton.StrokeConfig strokeConfig = this.stroke_config;
            int iHashCode4 = iHashCode3 + (strokeConfig != null ? strokeConfig.hashCode() : 0);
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
            Layout.CornerRadius cornerRadius = this.corner_radius;
            if (cornerRadius != null) {
                arrayList.add("corner_radius=" + cornerRadius);
            }
            Container.ContainerSize containerSize = this.size;
            if (containerSize != null) {
                arrayList.add("size=" + containerSize);
            }
            FloatingProgressButton.StrokeConfig strokeConfig = this.stroke_config;
            if (strokeConfig != null) {
                arrayList.add("stroke_config=" + strokeConfig);
            }
            return CollectionsKt.b0(arrayList, ", ", "MediaStyle{", "}", null, 56);
        }

        public MediaStyle() {
            this(null, null, null, null, 15, null);
        }

        public MediaStyle(Layout.CornerRadius cornerRadius, Container.ContainerSize containerSize, FloatingProgressButton.StrokeConfig strokeConfig, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.corner_radius = cornerRadius;
            this.size = containerSize;
            this.stroke_config = strokeConfig;
        }
    }

    public LiteMedia() {
        this(null, null, null, null, 15, null);
    }

    public LiteMedia(@NotNull String str, MediaStyle mediaStyle, Cta cta, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.style = mediaStyle;
        this.cta = cta;
    }
}
