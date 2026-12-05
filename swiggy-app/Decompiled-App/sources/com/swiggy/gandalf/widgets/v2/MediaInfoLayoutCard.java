package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.AnyMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002()Ba\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\u0010\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001e\u001a\u0004\b$\u0010 R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;", "Lcom/squareup/wire/Message;", "", "", "Lcom/squareup/wire/AnyMessage;", "info", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$ItemStyle;", ComposeSessionReplayConstants.CSS.STYLE, "", "aspect_ratio", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$MediaInfoWidgetType;", "media_grid_layout_type", "", "fab_timer", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", CollectionLinkProcessor.THEME, "initial_banner_position", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$ItemStyle;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$MediaInfoWidgetType;ILcom/swiggy/gandalf/widgets/v2/Layout$Theme;ILokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$ItemStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$ItemStyle;", "Ljava/lang/String;", "getAspect_ratio", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$MediaInfoWidgetType;", "getMedia_grid_layout_type", "()Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$MediaInfoWidgetType;", "I", "getFab_timer", "()I", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "getTheme", "()Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "getInitial_banner_position", "Ljava/util/List;", "getInfo", "()Ljava/util/List;", "ItemStyle", "MediaInfoWidgetType", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MediaInfoLayoutCard extends Message {

    @NotNull
    public static final ProtoAdapter<MediaInfoLayoutCard> ADAPTER = new se(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MediaInfoLayoutCard.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MediaInfoLayoutCard", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/media_info_layout_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "aspectRatio", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String aspect_ratio;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "fabTimer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final int fab_timer;

    @WireField(adapter = "com.squareup.wire.AnyMessage#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<AnyMessage> info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "initialBannerPosition", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final int initial_banner_position;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard$MediaInfoWidgetType#ADAPTER", jsonName = "mediaGridLayoutType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final MediaInfoWidgetType media_grid_layout_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard$ItemStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final ItemStyle style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$Theme#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Layout.Theme theme;

    public MediaInfoLayoutCard(List list, ItemStyle itemStyle, String str, MediaInfoWidgetType mediaInfoWidgetType, int i2, Layout.Theme theme, int i3, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? EmptyList.f87280a : list, (i4 & 2) != 0 ? null : itemStyle, (i4 & 4) != 0 ? "" : str, (i4 & 8) != 0 ? MediaInfoWidgetType.MEDIA_INFO_WIDGET_TYPE_INVALID.INSTANCE : mediaInfoWidgetType, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? null : theme, (i4 & 64) != 0 ? 0 : i3, (i4 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static MediaInfoLayoutCard a(MediaInfoLayoutCard mediaInfoLayoutCard, List list, ItemStyle itemStyle, Layout.Theme theme, ByteString byteString) {
        String str = mediaInfoLayoutCard.aspect_ratio;
        MediaInfoWidgetType mediaInfoWidgetType = mediaInfoLayoutCard.media_grid_layout_type;
        int i2 = mediaInfoLayoutCard.fab_timer;
        int i3 = mediaInfoLayoutCard.initial_banner_position;
        mediaInfoLayoutCard.getClass();
        return new MediaInfoLayoutCard(list, itemStyle, str, mediaInfoWidgetType, i2, theme, i3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MediaInfoLayoutCard)) {
            return false;
        }
        MediaInfoLayoutCard mediaInfoLayoutCard = (MediaInfoLayoutCard) obj;
        return Intrinsics.e(unknownFields(), mediaInfoLayoutCard.unknownFields()) && Intrinsics.e(this.info, mediaInfoLayoutCard.info) && Intrinsics.e(this.style, mediaInfoLayoutCard.style) && Intrinsics.e(this.aspect_ratio, mediaInfoLayoutCard.aspect_ratio) && Intrinsics.e(this.media_grid_layout_type, mediaInfoLayoutCard.media_grid_layout_type) && this.fab_timer == mediaInfoLayoutCard.fab_timer && Intrinsics.e(this.theme, mediaInfoLayoutCard.theme) && this.initial_banner_position == mediaInfoLayoutCard.initial_banner_position;
    }

    @NotNull
    public final String getAspect_ratio() {
        return this.aspect_ratio;
    }

    public final int getFab_timer() {
        return this.fab_timer;
    }

    @NotNull
    public final List<AnyMessage> getInfo() {
        return this.info;
    }

    public final int getInitial_banner_position() {
        return this.initial_banner_position;
    }

    @NotNull
    public final MediaInfoWidgetType getMedia_grid_layout_type() {
        return this.media_grid_layout_type;
    }

    public final ItemStyle getStyle() {
        return this.style;
    }

    public final Layout.Theme getTheme() {
        return this.theme;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.info);
        ItemStyle itemStyle = this.style;
        int iB = androidx.camera.camera2.internal.l.b(this.fab_timer, (this.media_grid_layout_type.hashCode() + defpackage.w.b((iD + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37, 37, this.aspect_ratio)) * 37, 37);
        Layout.Theme theme = this.theme;
        int iHashCode = Integer.hashCode(this.initial_banner_position) + ((iB + (theme != null ? theme.hashCode() : 0)) * 37);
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
        if (!this.info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("info=", arrayList, this.info);
        }
        ItemStyle itemStyle = this.style;
        if (itemStyle != null) {
            arrayList.add("style=" + itemStyle);
        }
        com.google.android.gms.internal.ads.a.v("aspect_ratio=", Internal.sanitize(this.aspect_ratio), arrayList);
        arrayList.add("media_grid_layout_type=" + this.media_grid_layout_type);
        com.appsflyer.internal.k.q(this.fab_timer, "fab_timer=", arrayList);
        Layout.Theme theme = this.theme;
        if (theme != null) {
            arrayList.add("theme=" + theme);
        }
        com.appsflyer.internal.k.q(this.initial_banner_position, "initial_banner_position=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "MediaInfoLayoutCard{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$MediaInfoWidgetType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "MEDIA_INFO_WIDGET_TYPE_INVALID", "MEDIA_INFO_WIDGET_TYPE_DEFAULT", "MEDIA_INFO_WIDGET_TYPE_IMMERSIVE_TRACK", "MEDIA_INFO_WIDGET_TYPE_IMMERSIVE_TRACK_REVAMPED", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$MediaInfoWidgetType$MEDIA_INFO_WIDGET_TYPE_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$MediaInfoWidgetType$MEDIA_INFO_WIDGET_TYPE_IMMERSIVE_TRACK;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$MediaInfoWidgetType$MEDIA_INFO_WIDGET_TYPE_IMMERSIVE_TRACK_REVAMPED;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$MediaInfoWidgetType$MEDIA_INFO_WIDGET_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$MediaInfoWidgetType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class MediaInfoWidgetType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<MediaInfoWidgetType> ADAPTER = new ue(kotlin.jvm.internal.q.a(MediaInfoWidgetType.class), Syntax.PROTO_3, MEDIA_INFO_WIDGET_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26766a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$MediaInfoWidgetType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$MediaInfoWidgetType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static MediaInfoWidgetType a(int i2) {
                if (i2 == 0) {
                    return MEDIA_INFO_WIDGET_TYPE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return MEDIA_INFO_WIDGET_TYPE_DEFAULT.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : MEDIA_INFO_WIDGET_TYPE_IMMERSIVE_TRACK_REVAMPED.INSTANCE;
                }
                return MEDIA_INFO_WIDGET_TYPE_IMMERSIVE_TRACK.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$MediaInfoWidgetType$MEDIA_INFO_WIDGET_TYPE_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$MediaInfoWidgetType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class MEDIA_INFO_WIDGET_TYPE_DEFAULT extends MediaInfoWidgetType {

            @NotNull
            public static final MEDIA_INFO_WIDGET_TYPE_DEFAULT INSTANCE = new MEDIA_INFO_WIDGET_TYPE_DEFAULT();

            private MEDIA_INFO_WIDGET_TYPE_DEFAULT() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof MEDIA_INFO_WIDGET_TYPE_DEFAULT);
            }

            public final int hashCode() {
                return 319390884;
            }

            public final String toString() {
                return "MEDIA_INFO_WIDGET_TYPE_DEFAULT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$MediaInfoWidgetType$MEDIA_INFO_WIDGET_TYPE_IMMERSIVE_TRACK;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$MediaInfoWidgetType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class MEDIA_INFO_WIDGET_TYPE_IMMERSIVE_TRACK extends MediaInfoWidgetType {

            @NotNull
            public static final MEDIA_INFO_WIDGET_TYPE_IMMERSIVE_TRACK INSTANCE = new MEDIA_INFO_WIDGET_TYPE_IMMERSIVE_TRACK();

            private MEDIA_INFO_WIDGET_TYPE_IMMERSIVE_TRACK() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof MEDIA_INFO_WIDGET_TYPE_IMMERSIVE_TRACK);
            }

            public final int hashCode() {
                return 313026058;
            }

            public final String toString() {
                return "MEDIA_INFO_WIDGET_TYPE_IMMERSIVE_TRACK";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$MediaInfoWidgetType$MEDIA_INFO_WIDGET_TYPE_IMMERSIVE_TRACK_REVAMPED;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$MediaInfoWidgetType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class MEDIA_INFO_WIDGET_TYPE_IMMERSIVE_TRACK_REVAMPED extends MediaInfoWidgetType {

            @NotNull
            public static final MEDIA_INFO_WIDGET_TYPE_IMMERSIVE_TRACK_REVAMPED INSTANCE = new MEDIA_INFO_WIDGET_TYPE_IMMERSIVE_TRACK_REVAMPED();

            private MEDIA_INFO_WIDGET_TYPE_IMMERSIVE_TRACK_REVAMPED() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof MEDIA_INFO_WIDGET_TYPE_IMMERSIVE_TRACK_REVAMPED);
            }

            public final int hashCode() {
                return 1549091125;
            }

            public final String toString() {
                return "MEDIA_INFO_WIDGET_TYPE_IMMERSIVE_TRACK_REVAMPED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$MediaInfoWidgetType$MEDIA_INFO_WIDGET_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$MediaInfoWidgetType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class MEDIA_INFO_WIDGET_TYPE_INVALID extends MediaInfoWidgetType {

            @NotNull
            public static final MEDIA_INFO_WIDGET_TYPE_INVALID INSTANCE = new MEDIA_INFO_WIDGET_TYPE_INVALID();

            private MEDIA_INFO_WIDGET_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof MEDIA_INFO_WIDGET_TYPE_INVALID);
            }

            public final int hashCode() {
                return 734371930;
            }

            public final String toString() {
                return "MEDIA_INFO_WIDGET_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$MediaInfoWidgetType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$MediaInfoWidgetType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends MediaInfoWidgetType {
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

            @Override // com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard.MediaInfoWidgetType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27057a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private MediaInfoWidgetType(int i2) {
            this.f26766a = i2;
        }

        @NotNull
        public static final MediaInfoWidgetType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27057a() {
            return this.f26766a;
        }

        public /* synthetic */ MediaInfoWidgetType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BY\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$ItemStyle;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "border_style", "Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "corner_radius", "Lcom/swiggy/gandalf/widgets/v2/Layout$WidgetBorderStyle;", "widget_border_style", "Lcom/swiggy/gandalf/widgets/v2/GyroConfig;", "gyro_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Dimension;Lcom/swiggy/gandalf/widgets/v2/Dimension;Lcom/swiggy/gandalf/widgets/v2/BorderStyle;Lcom/swiggy/gandalf/widgets/v2/CornerRadius;Lcom/swiggy/gandalf/widgets/v2/Layout$WidgetBorderStyle;Lcom/swiggy/gandalf/widgets/v2/GyroConfig;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getWidth", "()Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getHeight", "Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "getBorder_style", "()Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "getCorner_radius", "()Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "Lcom/swiggy/gandalf/widgets/v2/Layout$WidgetBorderStyle;", "getWidget_border_style", "()Lcom/swiggy/gandalf/widgets/v2/Layout$WidgetBorderStyle;", "Lcom/swiggy/gandalf/widgets/v2/GyroConfig;", "getGyro_config", "()Lcom/swiggy/gandalf/widgets/v2/GyroConfig;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ItemStyle extends Message {

        @NotNull
        public static final ProtoAdapter<ItemStyle> ADAPTER = new te(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ItemStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MediaInfoLayoutCard.ItemStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/media_info_layout_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BorderStyle#ADAPTER", jsonName = "borderStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final BorderStyle border_style;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CornerRadius#ADAPTER", jsonName = "cornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final CornerRadius corner_radius;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GyroConfig#ADAPTER", jsonName = "gyroConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final GyroConfig gyro_config;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final Dimension height;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$WidgetBorderStyle#ADAPTER", jsonName = "widgetBorderStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final Layout.WidgetBorderStyle widget_border_style;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Dimension width;

        public /* synthetic */ ItemStyle(Dimension dimension, Dimension dimension2, BorderStyle borderStyle, CornerRadius cornerRadius, Layout.WidgetBorderStyle widgetBorderStyle, GyroConfig gyroConfig, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : dimension, (i2 & 2) != 0 ? null : dimension2, (i2 & 4) != 0 ? null : borderStyle, (i2 & 8) != 0 ? null : cornerRadius, (i2 & 16) != 0 ? null : widgetBorderStyle, (i2 & 32) != 0 ? null : gyroConfig, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ItemStyle)) {
                return false;
            }
            ItemStyle itemStyle = (ItemStyle) obj;
            return Intrinsics.e(unknownFields(), itemStyle.unknownFields()) && Intrinsics.e(this.width, itemStyle.width) && Intrinsics.e(this.height, itemStyle.height) && Intrinsics.e(this.border_style, itemStyle.border_style) && Intrinsics.e(this.corner_radius, itemStyle.corner_radius) && Intrinsics.e(this.widget_border_style, itemStyle.widget_border_style) && Intrinsics.e(this.gyro_config, itemStyle.gyro_config);
        }

        public final BorderStyle getBorder_style() {
            return this.border_style;
        }

        public final CornerRadius getCorner_radius() {
            return this.corner_radius;
        }

        public final GyroConfig getGyro_config() {
            return this.gyro_config;
        }

        public final Dimension getHeight() {
            return this.height;
        }

        public final Layout.WidgetBorderStyle getWidget_border_style() {
            return this.widget_border_style;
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
            BorderStyle borderStyle = this.border_style;
            int iHashCode4 = (iHashCode3 + (borderStyle != null ? borderStyle.hashCode() : 0)) * 37;
            CornerRadius cornerRadius = this.corner_radius;
            int iHashCode5 = (iHashCode4 + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 37;
            Layout.WidgetBorderStyle widgetBorderStyle = this.widget_border_style;
            int iHashCode6 = (iHashCode5 + (widgetBorderStyle != null ? widgetBorderStyle.hashCode() : 0)) * 37;
            GyroConfig gyroConfig = this.gyro_config;
            int iHashCode7 = iHashCode6 + (gyroConfig != null ? gyroConfig.hashCode() : 0);
            this.hashCode = iHashCode7;
            return iHashCode7;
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
            BorderStyle borderStyle = this.border_style;
            if (borderStyle != null) {
                arrayList.add("border_style=" + borderStyle);
            }
            CornerRadius cornerRadius = this.corner_radius;
            if (cornerRadius != null) {
                arrayList.add("corner_radius=" + cornerRadius);
            }
            Layout.WidgetBorderStyle widgetBorderStyle = this.widget_border_style;
            if (widgetBorderStyle != null) {
                arrayList.add("widget_border_style=" + widgetBorderStyle);
            }
            GyroConfig gyroConfig = this.gyro_config;
            if (gyroConfig != null) {
                arrayList.add("gyro_config=" + gyroConfig);
            }
            return CollectionsKt.b0(arrayList, ", ", "ItemStyle{", "}", null, 56);
        }

        public ItemStyle() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        public ItemStyle(Dimension dimension, Dimension dimension2, BorderStyle borderStyle, CornerRadius cornerRadius, Layout.WidgetBorderStyle widgetBorderStyle, GyroConfig gyroConfig, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.width = dimension;
            this.height = dimension2;
            this.border_style = borderStyle;
            this.corner_radius = cornerRadius;
            this.widget_border_style = widgetBorderStyle;
            this.gyro_config = gyroConfig;
        }
    }

    public MediaInfoLayoutCard() {
        this(null, null, null, null, 0, null, 0, null, 255, null);
    }

    public MediaInfoLayoutCard(@NotNull List<AnyMessage> list, ItemStyle itemStyle, @NotNull String str, @NotNull MediaInfoWidgetType mediaInfoWidgetType, int i2, Layout.Theme theme, int i3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.style = itemStyle;
        this.aspect_ratio = str;
        this.media_grid_layout_type = mediaInfoWidgetType;
        this.fab_timer = i2;
        this.theme = theme;
        this.initial_banner_position = i3;
        this.info = Internal.immutableCopyOf("info", list);
    }
}
