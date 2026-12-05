package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b+\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001HBÓ\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b%\u0010$R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b&\u0010$R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b'\u0010$R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00008\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b+\u0010$R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b,\u0010$R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010-\u001a\u0004\b.\u0010/R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00100\u001a\u0004\b1\u00102R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\"\u001a\u0004\b3\u0010$R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00104\u001a\u0004\b5\u00106R\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\"\u001a\u0004\b7\u0010$R\u001a\u0010\u0014\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00108\u001a\u0004\b9\u0010:R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010;\u001a\u0004\b<\u0010=R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010;\u001a\u0004\b>\u0010=R\u001a\u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010?\u001a\u0004\b@\u0010AR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010B\u001a\u0004\bC\u0010DR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010E\u001a\u0004\bF\u0010G¨\u0006I"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Media;", "Lcom/squareup/wire/Message;", "", "", "type", "tag", "id", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, ComposeSessionReplayConstants.CSS.PLACEHOLDER, "name", PaymentConstants.URL, "Lcom/swiggy/gandalf/widgets/v2/Position;", "position", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", EntityTileTextContainer.TITLE, "Lcom/swiggy/gandalf/widgets/v2/VideoCardInfo;", "video_card_info", "title_color", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "veg_classifier", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "Lcom/swiggy/gandalf/widgets/v2/Media$BytesVideoSource;", "video_source", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "corner_radius", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "padding", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Media;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Position;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/VideoCardInfo;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/VegClassifier;Lcom/swiggy/gandalf/widgets/v2/Dimension;Lcom/swiggy/gandalf/widgets/v2/Dimension;Lcom/swiggy/gandalf/widgets/v2/Media$BytesVideoSource;Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;Lcom/swiggy/gandalf/widgets/v2/Padding;Lokio/ByteString;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "getTag", "getId", "getDescription", "Lcom/swiggy/gandalf/widgets/v2/Media;", "getPlaceholder", "()Lcom/swiggy/gandalf/widgets/v2/Media;", "getName", "getUrl", "Lcom/swiggy/gandalf/widgets/v2/Position;", "getPosition", "()Lcom/swiggy/gandalf/widgets/v2/Position;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getTitle", "Lcom/swiggy/gandalf/widgets/v2/VideoCardInfo;", "getVideo_card_info", "()Lcom/swiggy/gandalf/widgets/v2/VideoCardInfo;", "getTitle_color", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "getVeg_classifier", "()Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getWidth", "()Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getHeight", "Lcom/swiggy/gandalf/widgets/v2/Media$BytesVideoSource;", "getVideo_source", "()Lcom/swiggy/gandalf/widgets/v2/Media$BytesVideoSource;", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "getCorner_radius", "()Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getPadding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "BytesVideoSource", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Media extends Message {

    @NotNull
    public static final ProtoAdapter<Media> ADAPTER = new ne(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Media.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Media", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/media.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$CornerRadius#ADAPTER", jsonName = "cornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    private final Layout.CornerRadius corner_radius;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String description;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final Dimension height;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String name;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    private final Padding padding;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Media#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Media placeholder;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Position#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final Position position;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titleColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String title_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String url;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.VegClassifier#ADAPTER", jsonName = "vegClassifier", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final VegClassifier veg_classifier;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.VideoCardInfo#ADAPTER", jsonName = "videoCardInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final VideoCardInfo video_card_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Media$BytesVideoSource#ADAPTER", jsonName = "videoSource", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    @NotNull
    private final BytesVideoSource video_source;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final Dimension width;

    public /* synthetic */ Media(String str, String str2, String str3, String str4, Media media, String str5, String str6, Position position, Cta cta, String str7, VideoCardInfo videoCardInfo, String str8, VegClassifier vegClassifier, Dimension dimension, Dimension dimension2, BytesVideoSource bytesVideoSource, Layout.CornerRadius cornerRadius, Padding padding, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? null : media, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? "" : str6, (i2 & 128) != 0 ? Position.POSITION_INVALID.INSTANCE : position, (i2 & 256) != 0 ? null : cta, (i2 & 512) != 0 ? "" : str7, (i2 & 1024) != 0 ? null : videoCardInfo, (i2 & Barcode.FORMAT_PDF417) == 0 ? str8 : "", (i2 & 4096) != 0 ? VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE : vegClassifier, (i2 & 8192) != 0 ? null : dimension, (i2 & 16384) != 0 ? null : dimension2, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? BytesVideoSource.BYTES_VIDEO_SOURCE_INVALID.INSTANCE : bytesVideoSource, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : cornerRadius, (i2 & 131072) != 0 ? null : padding, (i2 & 262144) != 0 ? ByteString.f88811d : byteString);
    }

    public static Media a(Media media, Media media2, Cta cta, VideoCardInfo videoCardInfo, Dimension dimension, Dimension dimension2, Layout.CornerRadius cornerRadius, Padding padding, ByteString byteString) {
        String str = media.type;
        String str2 = media.tag;
        String str3 = media.id;
        String str4 = media.description;
        String str5 = media.name;
        String str6 = media.url;
        Position position = media.position;
        String str7 = media.title;
        String str8 = media.title_color;
        VegClassifier vegClassifier = media.veg_classifier;
        BytesVideoSource bytesVideoSource = media.video_source;
        media.getClass();
        return new Media(str, str2, str3, str4, media2, str5, str6, position, cta, str7, videoCardInfo, str8, vegClassifier, dimension, dimension2, bytesVideoSource, cornerRadius, padding, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Media)) {
            return false;
        }
        Media media = (Media) obj;
        return Intrinsics.e(unknownFields(), media.unknownFields()) && Intrinsics.e(this.type, media.type) && Intrinsics.e(this.tag, media.tag) && Intrinsics.e(this.id, media.id) && Intrinsics.e(this.description, media.description) && Intrinsics.e(this.placeholder, media.placeholder) && Intrinsics.e(this.name, media.name) && Intrinsics.e(this.url, media.url) && Intrinsics.e(this.position, media.position) && Intrinsics.e(this.cta, media.cta) && Intrinsics.e(this.title, media.title) && Intrinsics.e(this.video_card_info, media.video_card_info) && Intrinsics.e(this.title_color, media.title_color) && Intrinsics.e(this.veg_classifier, media.veg_classifier) && Intrinsics.e(this.width, media.width) && Intrinsics.e(this.height, media.height) && Intrinsics.e(this.video_source, media.video_source) && Intrinsics.e(this.corner_radius, media.corner_radius) && Intrinsics.e(this.padding, media.padding);
    }

    public final Layout.CornerRadius getCorner_radius() {
        return this.corner_radius;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final Dimension getHeight() {
        return this.height;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final Padding getPadding() {
        return this.padding;
    }

    public final Media getPlaceholder() {
        return this.placeholder;
    }

    @NotNull
    public final Position getPosition() {
        return this.position;
    }

    @NotNull
    public final String getTag() {
        return this.tag;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTitle_color() {
        return this.title_color;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final VegClassifier getVeg_classifier() {
        return this.veg_classifier;
    }

    public final VideoCardInfo getVideo_card_info() {
        return this.video_card_info;
    }

    @NotNull
    public final BytesVideoSource getVideo_source() {
        return this.video_source;
    }

    public final Dimension getWidth() {
        return this.width;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.type), 37, this.tag), 37, this.id), 37, this.description);
        Media media = this.placeholder;
        int iHashCode = (this.position.hashCode() + defpackage.w.b(defpackage.w.b((iB + (media != null ? media.hashCode() : 0)) * 37, 37, this.name), 37, this.url)) * 37;
        Cta cta = this.cta;
        int iB2 = defpackage.w.b((iHashCode + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.title);
        VideoCardInfo videoCardInfo = this.video_card_info;
        int iHashCode2 = (this.veg_classifier.hashCode() + defpackage.w.b((iB2 + (videoCardInfo != null ? videoCardInfo.hashCode() : 0)) * 37, 37, this.title_color)) * 37;
        Dimension dimension = this.width;
        int iHashCode3 = (iHashCode2 + (dimension != null ? dimension.hashCode() : 0)) * 37;
        Dimension dimension2 = this.height;
        int iHashCode4 = (this.video_source.hashCode() + ((iHashCode3 + (dimension2 != null ? dimension2.hashCode() : 0)) * 37)) * 37;
        Layout.CornerRadius cornerRadius = this.corner_radius;
        int iHashCode5 = (iHashCode4 + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 37;
        Padding padding = this.padding;
        int iHashCode6 = iHashCode5 + (padding != null ? padding.hashCode() : 0);
        this.hashCode = iHashCode6;
        return iHashCode6;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
        com.google.android.gms.internal.ads.a.v("tag=", Internal.sanitize(this.tag), arrayList);
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        Media media = this.placeholder;
        if (media != null) {
            arrayList.add("placeholder=" + media);
        }
        com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
        com.google.android.gms.internal.ads.a.v("url=", Internal.sanitize(this.url), arrayList);
        arrayList.add("position=" + this.position);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        VideoCardInfo videoCardInfo = this.video_card_info;
        if (videoCardInfo != null) {
            arrayList.add("video_card_info=" + videoCardInfo);
        }
        com.google.android.gms.internal.ads.a.v("title_color=", Internal.sanitize(this.title_color), arrayList);
        arrayList.add("veg_classifier=" + this.veg_classifier);
        Dimension dimension = this.width;
        if (dimension != null) {
            com.swiggy.assure.v1.x0.y("width=", dimension, arrayList);
        }
        Dimension dimension2 = this.height;
        if (dimension2 != null) {
            com.swiggy.assure.v1.x0.y("height=", dimension2, arrayList);
        }
        arrayList.add("video_source=" + this.video_source);
        Layout.CornerRadius cornerRadius = this.corner_radius;
        if (cornerRadius != null) {
            arrayList.add("corner_radius=" + cornerRadius);
        }
        Padding padding = this.padding;
        if (padding != null) {
            com.swiggy.assure.v1.x0.z("padding=", padding, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "Media{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Media$BytesVideoSource;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "BYTES_VIDEO_SOURCE_INVALID", "BYTES_VIDEO_SOURCE_AI", "BYTES_VIDEO_SOURCE_MANUAL", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/Media$BytesVideoSource$BYTES_VIDEO_SOURCE_AI;", "Lcom/swiggy/gandalf/widgets/v2/Media$BytesVideoSource$BYTES_VIDEO_SOURCE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Media$BytesVideoSource$BYTES_VIDEO_SOURCE_MANUAL;", "Lcom/swiggy/gandalf/widgets/v2/Media$BytesVideoSource$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class BytesVideoSource implements WireEnum {

        @NotNull
        public static final ProtoAdapter<BytesVideoSource> ADAPTER = new me(kotlin.jvm.internal.q.a(BytesVideoSource.class), Syntax.PROTO_3, BYTES_VIDEO_SOURCE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26765a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Media$BytesVideoSource$BYTES_VIDEO_SOURCE_AI;", "Lcom/swiggy/gandalf/widgets/v2/Media$BytesVideoSource;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BYTES_VIDEO_SOURCE_AI extends BytesVideoSource {

            @NotNull
            public static final BYTES_VIDEO_SOURCE_AI INSTANCE = new BYTES_VIDEO_SOURCE_AI();

            private BYTES_VIDEO_SOURCE_AI() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BYTES_VIDEO_SOURCE_AI);
            }

            public final int hashCode() {
                return -864362370;
            }

            public final String toString() {
                return "BYTES_VIDEO_SOURCE_AI";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Media$BytesVideoSource$BYTES_VIDEO_SOURCE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Media$BytesVideoSource;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BYTES_VIDEO_SOURCE_INVALID extends BytesVideoSource {

            @NotNull
            public static final BYTES_VIDEO_SOURCE_INVALID INSTANCE = new BYTES_VIDEO_SOURCE_INVALID();

            private BYTES_VIDEO_SOURCE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BYTES_VIDEO_SOURCE_INVALID);
            }

            public final int hashCode() {
                return -1192727743;
            }

            public final String toString() {
                return "BYTES_VIDEO_SOURCE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Media$BytesVideoSource$BYTES_VIDEO_SOURCE_MANUAL;", "Lcom/swiggy/gandalf/widgets/v2/Media$BytesVideoSource;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BYTES_VIDEO_SOURCE_MANUAL extends BytesVideoSource {

            @NotNull
            public static final BYTES_VIDEO_SOURCE_MANUAL INSTANCE = new BYTES_VIDEO_SOURCE_MANUAL();

            private BYTES_VIDEO_SOURCE_MANUAL() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BYTES_VIDEO_SOURCE_MANUAL);
            }

            public final int hashCode() {
                return 1864931612;
            }

            public final String toString() {
                return "BYTES_VIDEO_SOURCE_MANUAL";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Media$BytesVideoSource$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/Media$BytesVideoSource;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends BytesVideoSource {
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

            @Override // com.swiggy.gandalf.widgets.v2.Media.BytesVideoSource, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26678a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private BytesVideoSource(int i2) {
            this.f26765a = i2;
        }

        @NotNull
        public static final BytesVideoSource fromValue(int i2) {
            if (i2 == 0) {
                return BYTES_VIDEO_SOURCE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : BYTES_VIDEO_SOURCE_MANUAL.INSTANCE;
            }
            return BYTES_VIDEO_SOURCE_AI.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26678a() {
            return this.f26765a;
        }

        public /* synthetic */ BytesVideoSource(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public Media() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524287, null);
    }

    public Media(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, Media media, @NotNull String str5, @NotNull String str6, @NotNull Position position, Cta cta, @NotNull String str7, VideoCardInfo videoCardInfo, @NotNull String str8, @NotNull VegClassifier vegClassifier, Dimension dimension, Dimension dimension2, @NotNull BytesVideoSource bytesVideoSource, Layout.CornerRadius cornerRadius, Padding padding, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = str;
        this.tag = str2;
        this.id = str3;
        this.description = str4;
        this.placeholder = media;
        this.name = str5;
        this.url = str6;
        this.position = position;
        this.cta = cta;
        this.title = str7;
        this.video_card_info = videoCardInfo;
        this.title_color = str8;
        this.veg_classifier = vegClassifier;
        this.width = dimension;
        this.height = dimension2;
        this.video_source = bytesVideoSource;
        this.corner_radius = cornerRadius;
        this.padding = padding;
    }
}
