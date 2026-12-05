package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b#\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001<B¯\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010 R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b%\u0010 R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b)\u0010$R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u001e\u001a\u0004\b-\u0010 R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010.\u001a\u0004\b/\u00100R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00101\u001a\u0004\b2\u00103R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00104\u001a\u0004\b5\u00106R\u001a\u0010\u0018\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b7\u0010 R\u001a\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b8\u0010 R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00109\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MediaCard;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "Lcom/swiggy/gandalf/widgets/v2/Media;", "files", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "count_description", "", "auto_play_duration", "help_cta", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "corner_radius", "category", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics_info", "Lcom/swiggy/gandalf/widgets/v2/MediaCard$MediaCardStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "auto_scroll_config", "sub_title", "pre_title", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;ILcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/MediaCard$MediaCardStyle;Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getDescription", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCount_description", "I", "getAuto_play_duration", "()I", "getHelp_cta", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "getCorner_radius", "()Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "getCategory", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics_info", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/MediaCard$MediaCardStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/MediaCard$MediaCardStyle;", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "getAuto_scroll_config", "()Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "getSub_title", "getPre_title", "Ljava/util/List;", "getFiles", "()Ljava/util/List;", "MediaCardStyle", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MediaCard extends Message {

    @NotNull
    public static final ProtoAdapter<MediaCard> ADAPTER = new oe(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MediaCard.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MediaCard", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/media.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", jsonName = "analyticsInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final Analytics analytics_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "autoPlayDuration", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final int auto_play_duration;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$AutoScrollConfig#ADAPTER", jsonName = "autoScrollConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final Layout.AutoScrollConfig auto_scroll_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String category;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$CornerRadius#ADAPTER", jsonName = "cornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Layout.CornerRadius corner_radius;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "countDescription", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String count_description;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String description;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Media#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<Media> files;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "helpCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Cta help_cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "preTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final String pre_title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaCard$MediaCardStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final MediaCardStyle style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String sub_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    public MediaCard(String str, String str2, List list, Cta cta, String str3, int i2, Cta cta2, Layout.CornerRadius cornerRadius, String str4, Analytics analytics, MediaCardStyle mediaCardStyle, Layout.AutoScrollConfig autoScrollConfig, String str5, String str6, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? EmptyList.f87280a : list, (i3 & 8) != 0 ? null : cta, (i3 & 16) != 0 ? "" : str3, (i3 & 32) != 0 ? 0 : i2, (i3 & 64) != 0 ? null : cta2, (i3 & 128) != 0 ? null : cornerRadius, (i3 & 256) != 0 ? "" : str4, (i3 & 512) != 0 ? null : analytics, (i3 & 1024) != 0 ? null : mediaCardStyle, (i3 & Barcode.FORMAT_PDF417) == 0 ? autoScrollConfig : null, (i3 & 4096) != 0 ? "" : str5, (i3 & 8192) == 0 ? str6 : "", (i3 & 16384) != 0 ? ByteString.f88811d : byteString);
    }

    public static MediaCard a(MediaCard mediaCard, List list, Cta cta, Cta cta2, Layout.CornerRadius cornerRadius, Analytics analytics, MediaCardStyle mediaCardStyle, Layout.AutoScrollConfig autoScrollConfig, ByteString byteString) {
        String str = mediaCard.title;
        String str2 = mediaCard.description;
        String str3 = mediaCard.count_description;
        int i2 = mediaCard.auto_play_duration;
        String str4 = mediaCard.category;
        String str5 = mediaCard.sub_title;
        String str6 = mediaCard.pre_title;
        mediaCard.getClass();
        return new MediaCard(str, str2, list, cta, str3, i2, cta2, cornerRadius, str4, analytics, mediaCardStyle, autoScrollConfig, str5, str6, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MediaCard)) {
            return false;
        }
        MediaCard mediaCard = (MediaCard) obj;
        return Intrinsics.e(unknownFields(), mediaCard.unknownFields()) && Intrinsics.e(this.title, mediaCard.title) && Intrinsics.e(this.description, mediaCard.description) && Intrinsics.e(this.files, mediaCard.files) && Intrinsics.e(this.cta, mediaCard.cta) && Intrinsics.e(this.count_description, mediaCard.count_description) && this.auto_play_duration == mediaCard.auto_play_duration && Intrinsics.e(this.help_cta, mediaCard.help_cta) && Intrinsics.e(this.corner_radius, mediaCard.corner_radius) && Intrinsics.e(this.category, mediaCard.category) && Intrinsics.e(this.analytics_info, mediaCard.analytics_info) && Intrinsics.e(this.style, mediaCard.style) && Intrinsics.e(this.auto_scroll_config, mediaCard.auto_scroll_config) && Intrinsics.e(this.sub_title, mediaCard.sub_title) && Intrinsics.e(this.pre_title, mediaCard.pre_title);
    }

    public final Analytics getAnalytics_info() {
        return this.analytics_info;
    }

    public final int getAuto_play_duration() {
        return this.auto_play_duration;
    }

    public final Layout.AutoScrollConfig getAuto_scroll_config() {
        return this.auto_scroll_config;
    }

    @NotNull
    public final String getCategory() {
        return this.category;
    }

    public final Layout.CornerRadius getCorner_radius() {
        return this.corner_radius;
    }

    @NotNull
    public final String getCount_description() {
        return this.count_description;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final List<Media> getFiles() {
        return this.files;
    }

    public final Cta getHelp_cta() {
        return this.help_cta;
    }

    @NotNull
    public final String getPre_title() {
        return this.pre_title;
    }

    public final MediaCardStyle getStyle() {
        return this.style;
    }

    @NotNull
    public final String getSub_title() {
        return this.sub_title;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.description), 37, this.files);
        Cta cta = this.cta;
        int iB = androidx.camera.camera2.internal.l.b(this.auto_play_duration, defpackage.w.b((iD + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.count_description), 37);
        Cta cta2 = this.help_cta;
        int iHashCode = (iB + (cta2 != null ? cta2.hashCode() : 0)) * 37;
        Layout.CornerRadius cornerRadius = this.corner_radius;
        int iB2 = defpackage.w.b((iHashCode + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 37, 37, this.category);
        Analytics analytics = this.analytics_info;
        int iHashCode2 = (iB2 + (analytics != null ? analytics.hashCode() : 0)) * 37;
        MediaCardStyle mediaCardStyle = this.style;
        int iHashCode3 = (iHashCode2 + (mediaCardStyle != null ? mediaCardStyle.hashCode() : 0)) * 37;
        Layout.AutoScrollConfig autoScrollConfig = this.auto_scroll_config;
        int iHashCode4 = this.pre_title.hashCode() + defpackage.w.b((iHashCode3 + (autoScrollConfig != null ? autoScrollConfig.hashCode() : 0)) * 37, 37, this.sub_title);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        if (!this.files.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("files=", arrayList, this.files);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("count_description=", Internal.sanitize(this.count_description), arrayList);
        com.appsflyer.internal.k.q(this.auto_play_duration, "auto_play_duration=", arrayList);
        Cta cta2 = this.help_cta;
        if (cta2 != null) {
            com.appsflyer.internal.k.u("help_cta=", cta2, arrayList);
        }
        Layout.CornerRadius cornerRadius = this.corner_radius;
        if (cornerRadius != null) {
            arrayList.add("corner_radius=" + cornerRadius);
        }
        com.google.android.gms.internal.ads.a.v("category=", Internal.sanitize(this.category), arrayList);
        Analytics analytics = this.analytics_info;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics_info=", analytics, arrayList);
        }
        MediaCardStyle mediaCardStyle = this.style;
        if (mediaCardStyle != null) {
            arrayList.add("style=" + mediaCardStyle);
        }
        Layout.AutoScrollConfig autoScrollConfig = this.auto_scroll_config;
        if (autoScrollConfig != null) {
            arrayList.add("auto_scroll_config=" + autoScrollConfig);
        }
        com.google.android.gms.internal.ads.a.v("sub_title=", Internal.sanitize(this.sub_title), arrayList);
        com.google.android.gms.internal.ads.a.v("pre_title=", Internal.sanitize(this.pre_title), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "MediaCard{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MediaCard$MediaCardStyle;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Dimension;Lcom/swiggy/gandalf/widgets/v2/Dimension;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getWidth", "()Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getHeight", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class MediaCardStyle extends Message {

        @NotNull
        public static final ProtoAdapter<MediaCardStyle> ADAPTER = new pe(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MediaCardStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MediaCard.MediaCardStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/media.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final Dimension height;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Dimension width;

        public /* synthetic */ MediaCardStyle(Dimension dimension, Dimension dimension2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : dimension, (i2 & 2) != 0 ? null : dimension2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MediaCardStyle)) {
                return false;
            }
            MediaCardStyle mediaCardStyle = (MediaCardStyle) obj;
            return Intrinsics.e(unknownFields(), mediaCardStyle.unknownFields()) && Intrinsics.e(this.width, mediaCardStyle.width) && Intrinsics.e(this.height, mediaCardStyle.height);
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
            return CollectionsKt.b0(arrayList, ", ", "MediaCardStyle{", "}", null, 56);
        }

        public MediaCardStyle() {
            this(null, null, null, 7, null);
        }

        public MediaCardStyle(Dimension dimension, Dimension dimension2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.width = dimension;
            this.height = dimension2;
        }
    }

    public MediaCard() {
        this(null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, 32767, null);
    }

    public MediaCard(@NotNull String str, @NotNull String str2, @NotNull List<Media> list, Cta cta, @NotNull String str3, int i2, Cta cta2, Layout.CornerRadius cornerRadius, @NotNull String str4, Analytics analytics, MediaCardStyle mediaCardStyle, Layout.AutoScrollConfig autoScrollConfig, @NotNull String str5, @NotNull String str6, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.description = str2;
        this.cta = cta;
        this.count_description = str3;
        this.auto_play_duration = i2;
        this.help_cta = cta2;
        this.corner_radius = cornerRadius;
        this.category = str4;
        this.analytics_info = analytics;
        this.style = mediaCardStyle;
        this.auto_scroll_config = autoScrollConfig;
        this.sub_title = str5;
        this.pre_title = str6;
        this.files = Internal.immutableCopyOf("files", list);
    }
}
