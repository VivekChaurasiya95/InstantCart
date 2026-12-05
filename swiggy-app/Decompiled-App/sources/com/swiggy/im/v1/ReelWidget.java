package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.GridWidget;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fBS\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/swiggy/im/v1/ReelWidget;", "Lcom/squareup/wire/Message;", "", "", "reel_id", "video_path", "thumbnail_path", "Lcom/swiggy/im/v1/ReelWidget$Header;", "header_", "Lcom/swiggy/gandalf/widgets/v2/GridWidget;", "grid", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/im/v1/ReelWidget$Header;Lcom/swiggy/gandalf/widgets/v2/GridWidget;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Ljava/lang/String;", "getReel_id", "()Ljava/lang/String;", "getVideo_path", "getThumbnail_path", "Lcom/swiggy/im/v1/ReelWidget$Header;", "getHeader_", "()Lcom/swiggy/im/v1/ReelWidget$Header;", "Lcom/swiggy/gandalf/widgets/v2/GridWidget;", "getGrid", "()Lcom/swiggy/gandalf/widgets/v2/GridWidget;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Header", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ReelWidget extends Message {

    @NotNull
    public static final ProtoAdapter<ReelWidget> ADAPTER = new j4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ReelWidget.class), "type.googleapis.com/swiggy.im.v1.ReelWidget", Syntax.PROTO_3, null, "swiggy/im/v1/reel_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GridWidget#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final GridWidget grid;

    @WireField(adapter = "com.swiggy.im.v1.ReelWidget$Header#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Header header_;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "reelId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String reel_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "thumbnailPath", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String thumbnail_path;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "videoPath", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String video_path;

    public /* synthetic */ ReelWidget(String str, String str2, String str3, Header header, GridWidget gridWidget, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : header, (i2 & 16) != 0 ? null : gridWidget, (i2 & 32) != 0 ? null : analytics, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static ReelWidget a(ReelWidget reelWidget, Header header, GridWidget gridWidget, Analytics analytics, ByteString byteString) {
        String str = reelWidget.reel_id;
        String str2 = reelWidget.video_path;
        String str3 = reelWidget.thumbnail_path;
        reelWidget.getClass();
        return new ReelWidget(str, str2, str3, header, gridWidget, analytics, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReelWidget)) {
            return false;
        }
        ReelWidget reelWidget = (ReelWidget) obj;
        return Intrinsics.e(unknownFields(), reelWidget.unknownFields()) && Intrinsics.e(this.reel_id, reelWidget.reel_id) && Intrinsics.e(this.video_path, reelWidget.video_path) && Intrinsics.e(this.thumbnail_path, reelWidget.thumbnail_path) && Intrinsics.e(this.header_, reelWidget.header_) && Intrinsics.e(this.grid, reelWidget.grid) && Intrinsics.e(this.analytics, reelWidget.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final GridWidget getGrid() {
        return this.grid;
    }

    public final Header getHeader_() {
        return this.header_;
    }

    @NotNull
    public final String getReel_id() {
        return this.reel_id;
    }

    @NotNull
    public final String getThumbnail_path() {
        return this.thumbnail_path;
    }

    @NotNull
    public final String getVideo_path() {
        return this.video_path;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.reel_id), 37, this.video_path), 37, this.thumbnail_path);
        Header header = this.header_;
        int iHashCode = (iB + (header != null ? header.hashCode() : 0)) * 37;
        GridWidget gridWidget = this.grid;
        int iHashCode2 = (iHashCode + (gridWidget != null ? gridWidget.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode3 = iHashCode2 + (analytics != null ? analytics.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("reel_id=", Internal.sanitize(this.reel_id), arrayList);
        com.google.android.gms.internal.ads.a.v("video_path=", Internal.sanitize(this.video_path), arrayList);
        com.google.android.gms.internal.ads.a.v("thumbnail_path=", Internal.sanitize(this.thumbnail_path), arrayList);
        Header header = this.header_;
        if (header != null) {
            arrayList.add("header_=" + header);
        }
        GridWidget gridWidget = this.grid;
        if (gridWidget != null) {
            arrayList.add("grid=" + gridWidget);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "ReelWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BI\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/swiggy/im/v1/ReelWidget$Header;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "title_color", "", "subtexts", "subtext_color", "subtext_icon", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getTitle_color", "getSubtext_color", "getSubtext_icon", "Ljava/util/List;", "getSubtexts", "()Ljava/util/List;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Header extends Message {

        @NotNull
        public static final ProtoAdapter<Header> ADAPTER = new k4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Header.class), "type.googleapis.com/swiggy.im.v1.ReelWidget.Header", Syntax.PROTO_3, null, "swiggy/im/v1/reel_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subtextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String subtext_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subtextIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String subtext_icon;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
        @NotNull
        private final List<String> subtexts;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String title;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titleColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String title_color;

        public Header(String str, String str2, List list, String str3, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
        }

        public static Header a(Header header, ByteString byteString) {
            String str = header.title;
            String str2 = header.title_color;
            List<String> list = header.subtexts;
            String str3 = header.subtext_color;
            String str4 = header.subtext_icon;
            header.getClass();
            return new Header(str, str2, list, str3, str4, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Header)) {
                return false;
            }
            Header header = (Header) obj;
            return Intrinsics.e(unknownFields(), header.unknownFields()) && Intrinsics.e(this.title, header.title) && Intrinsics.e(this.title_color, header.title_color) && Intrinsics.e(this.subtexts, header.subtexts) && Intrinsics.e(this.subtext_color, header.subtext_color) && Intrinsics.e(this.subtext_icon, header.subtext_icon);
        }

        @NotNull
        public final String getSubtext_color() {
            return this.subtext_color;
        }

        @NotNull
        public final String getSubtext_icon() {
            return this.subtext_icon;
        }

        @NotNull
        public final List<String> getSubtexts() {
            return this.subtexts;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final String getTitle_color() {
            return this.title_color;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.subtext_icon.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.title_color), 37, this.subtexts), 37, this.subtext_color);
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
            com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
            com.google.android.gms.internal.ads.a.v("title_color=", Internal.sanitize(this.title_color), arrayList);
            if (!this.subtexts.isEmpty()) {
                com.google.android.gms.internal.ads.a.v("subtexts=", Internal.sanitize(this.subtexts), arrayList);
            }
            com.google.android.gms.internal.ads.a.v("subtext_color=", Internal.sanitize(this.subtext_color), arrayList);
            com.google.android.gms.internal.ads.a.v("subtext_icon=", Internal.sanitize(this.subtext_icon), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Header{", "}", null, 56);
        }

        public Header() {
            this(null, null, null, null, null, null, 63, null);
        }

        public Header(@NotNull String str, @NotNull String str2, @NotNull List<String> list, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.title = str;
            this.title_color = str2;
            this.subtext_color = str3;
            this.subtext_icon = str4;
            this.subtexts = Internal.immutableCopyOf("subtexts", list);
        }
    }

    public ReelWidget() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public ReelWidget(@NotNull String str, @NotNull String str2, @NotNull String str3, Header header, GridWidget gridWidget, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.reel_id = str;
        this.video_path = str2;
        this.thumbnail_path = str3;
        this.header_ = header;
        this.grid = gridWidget;
        this.analytics = analytics;
    }
}
