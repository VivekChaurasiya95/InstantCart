package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B-\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/swiggy/im/v1/ReelsCollectionCard;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "item_style", "", "Lcom/swiggy/im/v1/ReelsCollectionCard$VideoItem;", "video_items", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getItem_style", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Ljava/util/List;", "getVideo_items", "()Ljava/util/List;", "VideoItem", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ReelsCollectionCard extends Message {

    @NotNull
    public static final ProtoAdapter<ReelsCollectionCard> ADAPTER = new l4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ReelsCollectionCard.class), "type.googleapis.com/swiggy.im.v1.ReelsCollectionCard", Syntax.PROTO_3, null, "swiggy/im/v1/reels_collection_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", jsonName = "itemStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final ImageInfoLayoutCard.ItemStyle item_style;

    @WireField(adapter = "com.swiggy.im.v1.ReelsCollectionCard$VideoItem#ADAPTER", jsonName = "videoItems", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<VideoItem> video_items;

    public ReelsCollectionCard(ImageInfoLayoutCard.ItemStyle itemStyle, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : itemStyle, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReelsCollectionCard)) {
            return false;
        }
        ReelsCollectionCard reelsCollectionCard = (ReelsCollectionCard) obj;
        return Intrinsics.e(unknownFields(), reelsCollectionCard.unknownFields()) && Intrinsics.e(this.item_style, reelsCollectionCard.item_style) && Intrinsics.e(this.video_items, reelsCollectionCard.video_items);
    }

    public final ImageInfoLayoutCard.ItemStyle getItem_style() {
        return this.item_style;
    }

    @NotNull
    public final List<VideoItem> getVideo_items() {
        return this.video_items;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        ImageInfoLayoutCard.ItemStyle itemStyle = this.item_style;
        int iHashCode2 = this.video_items.hashCode() + ((iHashCode + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37);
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
        ImageInfoLayoutCard.ItemStyle itemStyle = this.item_style;
        if (itemStyle != null) {
            com.google.android.gms.internal.ads.a.t("item_style=", itemStyle, arrayList);
        }
        if (!this.video_items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("video_items=", arrayList, this.video_items);
        }
        return CollectionsKt.b0(arrayList, ", ", "ReelsCollectionCard{", "}", null, 56);
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B]\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\b\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/swiggy/im/v1/ReelsCollectionCard$VideoItem;", "Lcom/squareup/wire/Message;", "", "", "autoplay_video_id", "thumbnail_id", "reel_id", "", "is_viewed", "Lcom/swiggy/im/v1/ReelsCollectionCard$VideoItem$BorderConfig;", "border_config", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/swiggy/im/v1/ReelsCollectionCard$VideoItem$BorderConfig;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Ljava/lang/String;", "getAutoplay_video_id", "()Ljava/lang/String;", "getThumbnail_id", "getReel_id", "Z", "()Z", "Lcom/swiggy/im/v1/ReelsCollectionCard$VideoItem$BorderConfig;", "getBorder_config", "()Lcom/swiggy/im/v1/ReelsCollectionCard$VideoItem$BorderConfig;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "BorderConfig", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class VideoItem extends Message {

        @NotNull
        public static final ProtoAdapter<VideoItem> ADAPTER = new n4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(VideoItem.class), "type.googleapis.com/swiggy.im.v1.ReelsCollectionCard.VideoItem", Syntax.PROTO_3, null, "swiggy/im/v1/reels_collection_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        private final Analytics analytics;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "autoplayVideoId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String autoplay_video_id;

        @WireField(adapter = "com.swiggy.im.v1.ReelsCollectionCard$VideoItem$BorderConfig#ADAPTER", jsonName = "borderConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final BorderConfig border_config;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final Cta cta;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isViewed", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final boolean is_viewed;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "reelId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String reel_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "thumbnailId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String thumbnail_id;

        public /* synthetic */ VideoItem(String str, String str2, String str3, boolean z, BorderConfig borderConfig, Cta cta, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? null : borderConfig, (i2 & 32) != 0 ? null : cta, (i2 & 64) != 0 ? null : analytics, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
        }

        public static VideoItem a(VideoItem videoItem, BorderConfig borderConfig, Cta cta, Analytics analytics, ByteString byteString) {
            String str = videoItem.autoplay_video_id;
            String str2 = videoItem.thumbnail_id;
            String str3 = videoItem.reel_id;
            boolean z = videoItem.is_viewed;
            videoItem.getClass();
            return new VideoItem(str, str2, str3, z, borderConfig, cta, analytics, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof VideoItem)) {
                return false;
            }
            VideoItem videoItem = (VideoItem) obj;
            return Intrinsics.e(unknownFields(), videoItem.unknownFields()) && Intrinsics.e(this.autoplay_video_id, videoItem.autoplay_video_id) && Intrinsics.e(this.thumbnail_id, videoItem.thumbnail_id) && Intrinsics.e(this.reel_id, videoItem.reel_id) && this.is_viewed == videoItem.is_viewed && Intrinsics.e(this.border_config, videoItem.border_config) && Intrinsics.e(this.cta, videoItem.cta) && Intrinsics.e(this.analytics, videoItem.analytics);
        }

        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        public final String getAutoplay_video_id() {
            return this.autoplay_video_id;
        }

        public final BorderConfig getBorder_config() {
            return this.border_config;
        }

        public final Cta getCta() {
            return this.cta;
        }

        @NotNull
        public final String getReel_id() {
            return this.reel_id;
        }

        @NotNull
        public final String getThumbnail_id() {
            return this.thumbnail_id;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iC = defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.autoplay_video_id), 37, this.thumbnail_id), 37, this.reel_id), 37, this.is_viewed);
            BorderConfig borderConfig = this.border_config;
            int iHashCode = (iC + (borderConfig != null ? borderConfig.hashCode() : 0)) * 37;
            Cta cta = this.cta;
            int iHashCode2 = (iHashCode + (cta != null ? cta.hashCode() : 0)) * 37;
            Analytics analytics = this.analytics;
            int iHashCode3 = iHashCode2 + (analytics != null ? analytics.hashCode() : 0);
            this.hashCode = iHashCode3;
            return iHashCode3;
        }

        /* JADX INFO: renamed from: is_viewed, reason: from getter */
        public final boolean getIs_viewed() {
            return this.is_viewed;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("autoplay_video_id=", Internal.sanitize(this.autoplay_video_id), arrayList);
            com.google.android.gms.internal.ads.a.v("thumbnail_id=", Internal.sanitize(this.thumbnail_id), arrayList);
            com.google.android.gms.internal.ads.a.v("reel_id=", Internal.sanitize(this.reel_id), arrayList);
            com.appsflyer.internal.k.y("is_viewed=", arrayList, this.is_viewed);
            BorderConfig borderConfig = this.border_config;
            if (borderConfig != null) {
                arrayList.add("border_config=" + borderConfig);
            }
            Cta cta = this.cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("cta=", cta, arrayList);
            }
            Analytics analytics = this.analytics;
            if (analytics != null) {
                com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "VideoItem{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/im/v1/ReelsCollectionCard$VideoItem$BorderConfig;", "Lcom/squareup/wire/Message;", "", "", "seen_color", "unseen_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getSeen_color", "()Ljava/lang/String;", "getUnseen_color", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class BorderConfig extends Message {

            @NotNull
            public static final ProtoAdapter<BorderConfig> ADAPTER = new m4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BorderConfig.class), "type.googleapis.com/swiggy.im.v1.ReelsCollectionCard.VideoItem.BorderConfig", Syntax.PROTO_3, null, "swiggy/im/v1/reels_collection_card.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "seenColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            @NotNull
            private final String seen_color;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unseenColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            @NotNull
            private final String unseen_color;

            public /* synthetic */ BorderConfig(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
            }

            public static BorderConfig a(BorderConfig borderConfig, ByteString byteString) {
                String str = borderConfig.seen_color;
                String str2 = borderConfig.unseen_color;
                borderConfig.getClass();
                return new BorderConfig(str, str2, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof BorderConfig)) {
                    return false;
                }
                BorderConfig borderConfig = (BorderConfig) obj;
                return Intrinsics.e(unknownFields(), borderConfig.unknownFields()) && Intrinsics.e(this.seen_color, borderConfig.seen_color) && Intrinsics.e(this.unseen_color, borderConfig.unseen_color);
            }

            @NotNull
            public final String getSeen_color() {
                return this.seen_color;
            }

            @NotNull
            public final String getUnseen_color() {
                return this.unseen_color;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.unseen_color.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.seen_color);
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
                com.google.android.gms.internal.ads.a.v("seen_color=", Internal.sanitize(this.seen_color), arrayList);
                com.google.android.gms.internal.ads.a.v("unseen_color=", Internal.sanitize(this.unseen_color), arrayList);
                return CollectionsKt.b0(arrayList, ", ", "BorderConfig{", "}", null, 56);
            }

            public BorderConfig() {
                this(null, null, null, 7, null);
            }

            public BorderConfig(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.seen_color = str;
                this.unseen_color = str2;
            }
        }

        public VideoItem() {
            this(null, null, null, false, null, null, null, null, 255, null);
        }

        public VideoItem(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, BorderConfig borderConfig, Cta cta, Analytics analytics, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.autoplay_video_id = str;
            this.thumbnail_id = str2;
            this.reel_id = str3;
            this.is_viewed = z;
            this.border_config = borderConfig;
            this.cta = cta;
            this.analytics = analytics;
        }
    }

    public ReelsCollectionCard(ImageInfoLayoutCard.ItemStyle itemStyle, @NotNull List<VideoItem> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.item_style = itemStyle;
        this.video_items = Internal.immutableCopyOf("video_items", list);
    }

    public ReelsCollectionCard() {
        this(null, null, null, 7, null);
    }
}
