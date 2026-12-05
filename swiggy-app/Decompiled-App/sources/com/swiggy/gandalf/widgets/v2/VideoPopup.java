package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002;<B\u00ad\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\r\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010*\u001a\u0004\b-\u0010,R\u001a\u0010\u000e\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010!\u001a\u0004\b.\u0010#R\u001a\u0010\u000f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010!\u001a\u0004\b/\u0010#R\u001a\u0010\u0013\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010!\u001a\u0004\b0\u0010#R\u001a\u0010\u0014\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010!\u001a\u0004\b1\u0010#R\u001a\u0010\u0015\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010*\u001a\u0004\b2\u0010,R\u001a\u0010\u0016\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010*\u001a\u0004\b3\u0010,R\u001a\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b4\u0010 R\u001a\u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u00105\u001a\u0004\b6\u00107R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00108\u001a\u0004\b9\u0010:¨\u0006="}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VideoPopup;", "Lcom/squareup/wire/Message;", "", "", "thumbnail", "", "can_expand", "", "aspect_ratio", "Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position;", "position", "", "horizontal_margin", "vertical_margin", "auto_play", "mute", "", "Lcom/swiggy/gandalf/widgets/v2/Videos;", "videos", "auto_dismiss", "should_loop", "max_count_per_day", "max_allowed_videos", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "Lcom/swiggy/gandalf/widgets/v2/VideoPopup$VideoPopupType;", "video_popup_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ZFLcom/swiggy/gandalf/widgets/v2/VideoPopup$Position;IIZZLjava/util/List;ZZIILjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/VideoPopup$VideoPopupType;Lokio/ByteString;)V", "Ljava/lang/String;", "getThumbnail", "()Ljava/lang/String;", "Z", "getCan_expand", "()Z", "F", "getAspect_ratio", "()F", "Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position;", "getPosition", "()Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position;", "I", "getHorizontal_margin", "()I", "getVertical_margin", "getAuto_play", "getMute", "getAuto_dismiss", "getShould_loop", "getMax_count_per_day", "getMax_allowed_videos", "getWidget_id", "Lcom/swiggy/gandalf/widgets/v2/VideoPopup$VideoPopupType;", "getVideo_popup_type", "()Lcom/swiggy/gandalf/widgets/v2/VideoPopup$VideoPopupType;", "Ljava/util/List;", "getVideos", "()Ljava/util/List;", "VideoPopupType", "Position", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VideoPopup extends Message {

    @NotNull
    public static final ProtoAdapter<VideoPopup> ADAPTER = new sq(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(VideoPopup.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.VideoPopup", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/video_popup.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "aspectRatio", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final float aspect_ratio;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "autoDismiss", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final boolean auto_dismiss;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "autoPlay", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final boolean auto_play;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "canExpand", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean can_expand;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "horizontalMargin", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final int horizontal_margin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxAllowedVideos", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final int max_allowed_videos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxCountPerDay", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final int max_count_per_day;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final boolean mute;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.VideoPopup$Position#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final Position position;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "shouldLoop", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final boolean should_loop;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String thumbnail;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "verticalMargin", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final int vertical_margin;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.VideoPopup$VideoPopupType#ADAPTER", jsonName = "videoPopupType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    @NotNull
    private final VideoPopupType video_popup_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Videos#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 8, tag = 9)
    @NotNull
    private final List<Videos> videos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final String widget_id;

    public VideoPopup(String str, boolean z, float f2, Position position, int i2, int i3, boolean z2, boolean z3, List list, boolean z4, boolean z5, int i4, int i5, String str2, VideoPopupType videoPopupType, ByteString byteString, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? "" : str, (i6 & 2) != 0 ? false : z, (i6 & 4) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i6 & 8) != 0 ? Position.POSITION_INVALID.INSTANCE : position, (i6 & 16) != 0 ? 0 : i2, (i6 & 32) != 0 ? 0 : i3, (i6 & 64) != 0 ? false : z2, (i6 & 128) != 0 ? false : z3, (i6 & 256) != 0 ? EmptyList.f87280a : list, (i6 & 512) != 0 ? false : z4, (i6 & 1024) != 0 ? false : z5, (i6 & Barcode.FORMAT_PDF417) != 0 ? 0 : i4, (i6 & 4096) == 0 ? i5 : 0, (i6 & 8192) == 0 ? str2 : "", (i6 & 16384) != 0 ? VideoPopupType.VIDEO_POPUP_TYPE_INVALID.INSTANCE : videoPopupType, (i6 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? ByteString.f88811d : byteString);
    }

    public static VideoPopup a(VideoPopup videoPopup, List list, ByteString byteString) {
        String str = videoPopup.thumbnail;
        boolean z = videoPopup.can_expand;
        float f2 = videoPopup.aspect_ratio;
        Position position = videoPopup.position;
        int i2 = videoPopup.horizontal_margin;
        int i3 = videoPopup.vertical_margin;
        boolean z2 = videoPopup.auto_play;
        boolean z3 = videoPopup.mute;
        boolean z4 = videoPopup.auto_dismiss;
        boolean z5 = videoPopup.should_loop;
        int i4 = videoPopup.max_count_per_day;
        int i5 = videoPopup.max_allowed_videos;
        String str2 = videoPopup.widget_id;
        VideoPopupType videoPopupType = videoPopup.video_popup_type;
        videoPopup.getClass();
        return new VideoPopup(str, z, f2, position, i2, i3, z2, z3, list, z4, z5, i4, i5, str2, videoPopupType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VideoPopup)) {
            return false;
        }
        VideoPopup videoPopup = (VideoPopup) obj;
        return Intrinsics.e(unknownFields(), videoPopup.unknownFields()) && Intrinsics.e(this.thumbnail, videoPopup.thumbnail) && this.can_expand == videoPopup.can_expand && this.aspect_ratio == videoPopup.aspect_ratio && Intrinsics.e(this.position, videoPopup.position) && this.horizontal_margin == videoPopup.horizontal_margin && this.vertical_margin == videoPopup.vertical_margin && this.auto_play == videoPopup.auto_play && this.mute == videoPopup.mute && Intrinsics.e(this.videos, videoPopup.videos) && this.auto_dismiss == videoPopup.auto_dismiss && this.should_loop == videoPopup.should_loop && this.max_count_per_day == videoPopup.max_count_per_day && this.max_allowed_videos == videoPopup.max_allowed_videos && Intrinsics.e(this.widget_id, videoPopup.widget_id) && Intrinsics.e(this.video_popup_type, videoPopup.video_popup_type);
    }

    public final float getAspect_ratio() {
        return this.aspect_ratio;
    }

    public final boolean getAuto_dismiss() {
        return this.auto_dismiss;
    }

    public final boolean getAuto_play() {
        return this.auto_play;
    }

    public final boolean getCan_expand() {
        return this.can_expand;
    }

    public final int getHorizontal_margin() {
        return this.horizontal_margin;
    }

    public final int getMax_allowed_videos() {
        return this.max_allowed_videos;
    }

    public final int getMax_count_per_day() {
        return this.max_count_per_day;
    }

    public final boolean getMute() {
        return this.mute;
    }

    @NotNull
    public final Position getPosition() {
        return this.position;
    }

    public final boolean getShould_loop() {
        return this.should_loop;
    }

    @NotNull
    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final int getVertical_margin() {
        return this.vertical_margin;
    }

    @NotNull
    public final VideoPopupType getVideo_popup_type() {
        return this.video_popup_type;
    }

    @NotNull
    public final List<Videos> getVideos() {
        return this.videos;
    }

    @NotNull
    public final String getWidget_id() {
        return this.widget_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.video_popup_type.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.b(this.max_allowed_videos, androidx.camera.camera2.internal.l.b(this.max_count_per_day, defpackage.w.c(defpackage.w.c(androidx.camera.camera2.internal.l.d(defpackage.w.c(defpackage.w.c(androidx.camera.camera2.internal.l.b(this.vertical_margin, androidx.camera.camera2.internal.l.b(this.horizontal_margin, (this.position.hashCode() + androidx.appcompat.widget.a1.c(this.aspect_ratio, defpackage.w.c(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.thumbnail), 37, this.can_expand), 37)) * 37, 37), 37), 37, this.auto_play), 37, this.mute), 37, this.videos), 37, this.auto_dismiss), 37, this.should_loop), 37), 37), 37, this.widget_id);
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
        com.google.android.gms.internal.ads.a.v("thumbnail=", Internal.sanitize(this.thumbnail), arrayList);
        com.appsflyer.internal.k.y("can_expand=", arrayList, this.can_expand);
        com.google.android.gms.internal.ads.a.p("aspect_ratio=", this.aspect_ratio, arrayList);
        arrayList.add("position=" + this.position);
        com.appsflyer.internal.k.q(this.horizontal_margin, "horizontal_margin=", arrayList);
        com.appsflyer.internal.k.q(this.vertical_margin, "vertical_margin=", arrayList);
        com.appsflyer.internal.k.y("auto_play=", arrayList, this.auto_play);
        com.appsflyer.internal.k.y("mute=", arrayList, this.mute);
        if (!this.videos.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("videos=", arrayList, this.videos);
        }
        com.appsflyer.internal.k.y("auto_dismiss=", arrayList, this.auto_dismiss);
        com.appsflyer.internal.k.y("should_loop=", arrayList, this.should_loop);
        com.appsflyer.internal.k.q(this.max_count_per_day, "max_count_per_day=", arrayList);
        com.appsflyer.internal.k.q(this.max_allowed_videos, "max_allowed_videos=", arrayList);
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        arrayList.add("video_popup_type=" + this.video_popup_type);
        return CollectionsKt.b0(arrayList, ", ", "VideoPopup{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "POSITION_INVALID", "POSITION_TOP_LEFT", "POSITION_TOP_RIGHT", "POSITION_BOTTOM_LEFT", "POSITION_BOTTOM_RIGHT", "POSITION_FULL_SCREEN", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position$POSITION_BOTTOM_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position$POSITION_BOTTOM_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position$POSITION_FULL_SCREEN;", "Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position$POSITION_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position$POSITION_TOP_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position$POSITION_TOP_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class Position implements WireEnum {

        @NotNull
        public static final ProtoAdapter<Position> ADAPTER = new tq(kotlin.jvm.internal.q.a(Position.class), Syntax.PROTO_3, POSITION_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26815a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static Position a(int i2) {
                if (i2 == 0) {
                    return POSITION_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return POSITION_TOP_LEFT.INSTANCE;
                }
                if (i2 == 2) {
                    return POSITION_TOP_RIGHT.INSTANCE;
                }
                if (i2 == 3) {
                    return POSITION_BOTTOM_LEFT.INSTANCE;
                }
                if (i2 != 4) {
                    return i2 != 5 ? new Unrecognized(i2) : POSITION_FULL_SCREEN.INSTANCE;
                }
                return POSITION_BOTTOM_RIGHT.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position$POSITION_BOTTOM_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class POSITION_BOTTOM_LEFT extends Position {

            @NotNull
            public static final POSITION_BOTTOM_LEFT INSTANCE = new POSITION_BOTTOM_LEFT();

            private POSITION_BOTTOM_LEFT() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof POSITION_BOTTOM_LEFT);
            }

            public final int hashCode() {
                return 1135210000;
            }

            public final String toString() {
                return "POSITION_BOTTOM_LEFT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position$POSITION_BOTTOM_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class POSITION_BOTTOM_RIGHT extends Position {

            @NotNull
            public static final POSITION_BOTTOM_RIGHT INSTANCE = new POSITION_BOTTOM_RIGHT();

            private POSITION_BOTTOM_RIGHT() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof POSITION_BOTTOM_RIGHT);
            }

            public final int hashCode() {
                return 837432595;
            }

            public final String toString() {
                return "POSITION_BOTTOM_RIGHT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position$POSITION_FULL_SCREEN;", "Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class POSITION_FULL_SCREEN extends Position {

            @NotNull
            public static final POSITION_FULL_SCREEN INSTANCE = new POSITION_FULL_SCREEN();

            private POSITION_FULL_SCREEN() {
                super(5, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof POSITION_FULL_SCREEN);
            }

            public final int hashCode() {
                return -958304111;
            }

            public final String toString() {
                return "POSITION_FULL_SCREEN";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position$POSITION_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class POSITION_INVALID extends Position {

            @NotNull
            public static final POSITION_INVALID INSTANCE = new POSITION_INVALID();

            private POSITION_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof POSITION_INVALID);
            }

            public final int hashCode() {
                return -187234100;
            }

            public final String toString() {
                return "POSITION_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position$POSITION_TOP_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class POSITION_TOP_LEFT extends Position {

            @NotNull
            public static final POSITION_TOP_LEFT INSTANCE = new POSITION_TOP_LEFT();

            private POSITION_TOP_LEFT() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof POSITION_TOP_LEFT);
            }

            public final int hashCode() {
                return 1225185404;
            }

            public final String toString() {
                return "POSITION_TOP_LEFT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position$POSITION_TOP_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class POSITION_TOP_RIGHT extends Position {

            @NotNull
            public static final POSITION_TOP_RIGHT INSTANCE = new POSITION_TOP_RIGHT();

            private POSITION_TOP_RIGHT() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof POSITION_TOP_RIGHT);
            }

            public final int hashCode() {
                return -668297177;
            }

            public final String toString() {
                return "POSITION_TOP_RIGHT";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/VideoPopup$Position;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends Position {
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

            @Override // com.swiggy.gandalf.widgets.v2.VideoPopup.Position, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26787a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private Position(int i2) {
            this.f26815a = i2;
        }

        @NotNull
        public static final Position fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26787a() {
            return this.f26815a;
        }

        public /* synthetic */ Position(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VideoPopup$VideoPopupType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "VIDEO_POPUP_TYPE_INVALID", "VIDEO_POPUP_TYPE_AD", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/VideoPopup$VideoPopupType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/VideoPopup$VideoPopupType$VIDEO_POPUP_TYPE_AD;", "Lcom/swiggy/gandalf/widgets/v2/VideoPopup$VideoPopupType$VIDEO_POPUP_TYPE_INVALID;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class VideoPopupType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<VideoPopupType> ADAPTER = new uq(kotlin.jvm.internal.q.a(VideoPopupType.class), Syntax.PROTO_3, VIDEO_POPUP_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26816a;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VideoPopup$VideoPopupType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/VideoPopup$VideoPopupType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends VideoPopupType {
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

            @Override // com.swiggy.gandalf.widgets.v2.VideoPopup.VideoPopupType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26787a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VideoPopup$VideoPopupType$VIDEO_POPUP_TYPE_AD;", "Lcom/swiggy/gandalf/widgets/v2/VideoPopup$VideoPopupType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIDEO_POPUP_TYPE_AD extends VideoPopupType {

            @NotNull
            public static final VIDEO_POPUP_TYPE_AD INSTANCE = new VIDEO_POPUP_TYPE_AD();

            private VIDEO_POPUP_TYPE_AD() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIDEO_POPUP_TYPE_AD);
            }

            public final int hashCode() {
                return 922685416;
            }

            public final String toString() {
                return "VIDEO_POPUP_TYPE_AD";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VideoPopup$VideoPopupType$VIDEO_POPUP_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/VideoPopup$VideoPopupType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIDEO_POPUP_TYPE_INVALID extends VideoPopupType {

            @NotNull
            public static final VIDEO_POPUP_TYPE_INVALID INSTANCE = new VIDEO_POPUP_TYPE_INVALID();

            private VIDEO_POPUP_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIDEO_POPUP_TYPE_INVALID);
            }

            public final int hashCode() {
                return 840141106;
            }

            public final String toString() {
                return "VIDEO_POPUP_TYPE_INVALID";
            }
        }

        private VideoPopupType(int i2) {
            this.f26816a = i2;
        }

        @NotNull
        public static final VideoPopupType fromValue(int i2) {
            if (i2 != 0) {
                return i2 != 1 ? new Unrecognized(i2) : VIDEO_POPUP_TYPE_AD.INSTANCE;
            }
            return VIDEO_POPUP_TYPE_INVALID.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26787a() {
            return this.f26816a;
        }

        public /* synthetic */ VideoPopupType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public VideoPopup() {
        this(null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 0, 0, false, false, null, false, false, 0, 0, null, null, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, null);
    }

    public VideoPopup(@NotNull String str, boolean z, float f2, @NotNull Position position, int i2, int i3, boolean z2, boolean z3, @NotNull List<Videos> list, boolean z4, boolean z5, int i4, int i5, @NotNull String str2, @NotNull VideoPopupType videoPopupType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.thumbnail = str;
        this.can_expand = z;
        this.aspect_ratio = f2;
        this.position = position;
        this.horizontal_margin = i2;
        this.vertical_margin = i3;
        this.auto_play = z2;
        this.mute = z3;
        this.auto_dismiss = z4;
        this.should_loop = z5;
        this.max_count_per_day = i4;
        this.max_allowed_videos = i5;
        this.widget_id = str2;
        this.video_popup_type = videoPopupType;
        this.videos = Internal.immutableCopyOf("videos", list);
    }
}
