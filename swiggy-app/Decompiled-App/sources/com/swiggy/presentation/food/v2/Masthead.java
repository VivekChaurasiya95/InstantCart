package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.Cta;
import in.juspay.hypersdk.core.PaymentConstants;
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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0012\u0013B-\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/swiggy/presentation/food/v2/Masthead;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/Masthead$Media;", "media_list", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "container_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "getContainer_style", "()Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "Ljava/util/List;", "getMedia_list", "()Ljava/util/List;", "Media", "MediaType", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Masthead extends Message {

    @NotNull
    public static final ProtoAdapter<Masthead> ADAPTER = new o6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Masthead.class), "type.googleapis.com/swiggy.presentation.food.v2.Masthead", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/item_category.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerStyle#ADAPTER", jsonName = "containerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final ContainerStyle container_style;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Masthead$Media#ADAPTER", jsonName = "mediaList", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<Media> media_list;

    public Masthead(List list, ContainerStyle containerStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : containerStyle, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Masthead)) {
            return false;
        }
        Masthead masthead = (Masthead) obj;
        return Intrinsics.e(unknownFields(), masthead.unknownFields()) && Intrinsics.e(this.media_list, masthead.media_list) && Intrinsics.e(this.container_style, masthead.container_style);
    }

    public final ContainerStyle getContainer_style() {
        return this.container_style;
    }

    @NotNull
    public final List<Media> getMedia_list() {
        return this.media_list;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.media_list);
        ContainerStyle containerStyle = this.container_style;
        int iHashCode = iD + (containerStyle != null ? containerStyle.hashCode() : 0);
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
        if (!this.media_list.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("media_list=", arrayList, this.media_list);
        }
        ContainerStyle containerStyle = this.container_style;
        if (containerStyle != null) {
            com.swiggy.assure.v1.x0.x("container_style=", containerStyle, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "Masthead{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/Masthead$MediaType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "MEDIA_TYPE_INVALID", "MEDIA_TYPE_IMAGE", "MEDIA_TYPE_VIDEO", "Unrecognized", "Lcom/swiggy/presentation/food/v2/Masthead$MediaType$MEDIA_TYPE_IMAGE;", "Lcom/swiggy/presentation/food/v2/Masthead$MediaType$MEDIA_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/Masthead$MediaType$MEDIA_TYPE_VIDEO;", "Lcom/swiggy/presentation/food/v2/Masthead$MediaType$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class MediaType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<MediaType> ADAPTER = new q6(kotlin.jvm.internal.q.a(MediaType.class), Syntax.PROTO_3, MEDIA_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27108a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Masthead$MediaType$MEDIA_TYPE_IMAGE;", "Lcom/swiggy/presentation/food/v2/Masthead$MediaType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class MEDIA_TYPE_IMAGE extends MediaType {

            @NotNull
            public static final MEDIA_TYPE_IMAGE INSTANCE = new MEDIA_TYPE_IMAGE();

            private MEDIA_TYPE_IMAGE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof MEDIA_TYPE_IMAGE);
            }

            public final int hashCode() {
                return 1886126801;
            }

            public final String toString() {
                return "MEDIA_TYPE_IMAGE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Masthead$MediaType$MEDIA_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/Masthead$MediaType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class MEDIA_TYPE_INVALID extends MediaType {

            @NotNull
            public static final MEDIA_TYPE_INVALID INSTANCE = new MEDIA_TYPE_INVALID();

            private MEDIA_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof MEDIA_TYPE_INVALID);
            }

            public final int hashCode() {
                return 139510253;
            }

            public final String toString() {
                return "MEDIA_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Masthead$MediaType$MEDIA_TYPE_VIDEO;", "Lcom/swiggy/presentation/food/v2/Masthead$MediaType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class MEDIA_TYPE_VIDEO extends MediaType {

            @NotNull
            public static final MEDIA_TYPE_VIDEO INSTANCE = new MEDIA_TYPE_VIDEO();

            private MEDIA_TYPE_VIDEO() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof MEDIA_TYPE_VIDEO);
            }

            public final int hashCode() {
                return 1898016241;
            }

            public final String toString() {
                return "MEDIA_TYPE_VIDEO";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/Masthead$MediaType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/Masthead$MediaType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends MediaType {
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

            @Override // com.swiggy.presentation.food.v2.Masthead.MediaType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26734a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private MediaType(int i2) {
            this.f27108a = i2;
        }

        @NotNull
        public static final MediaType fromValue(int i2) {
            if (i2 == 0) {
                return MEDIA_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : MEDIA_TYPE_VIDEO.INSTANCE;
            }
            return MEDIA_TYPE_IMAGE.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26734a() {
            return this.f27108a;
        }

        public /* synthetic */ MediaType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public Masthead(@NotNull List<Media> list, ContainerStyle containerStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.container_style = containerStyle;
        this.media_list = Internal.immutableCopyOf("media_list", list);
    }

    public Masthead() {
        this(null, null, null, 7, null);
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BG\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/swiggy/presentation/food/v2/Masthead$Media;", "Lcom/squareup/wire/Message;", "", "", PaymentConstants.URL, "thumbnail_url", "Lcom/swiggy/presentation/food/v2/Masthead$MediaType;", "type", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/Masthead$MediaType;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/Cta;Lokio/ByteString;)V", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "getThumbnail_url", "Lcom/swiggy/presentation/food/v2/Masthead$MediaType;", "getType", "()Lcom/swiggy/presentation/food/v2/Masthead$MediaType;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Media extends Message {

        @NotNull
        public static final ProtoAdapter<Media> ADAPTER = new p6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Media.class), "type.googleapis.com/swiggy.presentation.food.v2.Masthead.Media", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/item_category.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final Analytics analytics;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final Cta cta;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "thumbnailUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String thumbnail_url;

        @WireField(adapter = "com.swiggy.presentation.food.v2.Masthead$MediaType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final MediaType type;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String url;

        public /* synthetic */ Media(String str, String str2, MediaType mediaType, Analytics analytics, Cta cta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? MediaType.MEDIA_TYPE_INVALID.INSTANCE : mediaType, (i2 & 8) != 0 ? null : analytics, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
        }

        public static Media a(Media media, Analytics analytics, Cta cta, ByteString byteString) {
            String str = media.url;
            String str2 = media.thumbnail_url;
            MediaType mediaType = media.type;
            media.getClass();
            return new Media(str, str2, mediaType, analytics, cta, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Media)) {
                return false;
            }
            Media media = (Media) obj;
            return Intrinsics.e(unknownFields(), media.unknownFields()) && Intrinsics.e(this.url, media.url) && Intrinsics.e(this.thumbnail_url, media.thumbnail_url) && Intrinsics.e(this.type, media.type) && Intrinsics.e(this.analytics, media.analytics) && Intrinsics.e(this.cta, media.cta);
        }

        public final Analytics getAnalytics() {
            return this.analytics;
        }

        public final Cta getCta() {
            return this.cta;
        }

        @NotNull
        public final String getThumbnail_url() {
            return this.thumbnail_url;
        }

        @NotNull
        public final MediaType getType() {
            return this.type;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = (this.type.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.url), 37, this.thumbnail_url)) * 37;
            Analytics analytics = this.analytics;
            int iHashCode2 = (iHashCode + (analytics != null ? analytics.hashCode() : 0)) * 37;
            Cta cta = this.cta;
            int iHashCode3 = iHashCode2 + (cta != null ? cta.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("url=", Internal.sanitize(this.url), arrayList);
            com.google.android.gms.internal.ads.a.v("thumbnail_url=", Internal.sanitize(this.thumbnail_url), arrayList);
            arrayList.add("type=" + this.type);
            Analytics analytics = this.analytics;
            if (analytics != null) {
                com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
            }
            Cta cta = this.cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("cta=", cta, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "Media{", "}", null, 56);
        }

        public Media() {
            this(null, null, null, null, null, null, 63, null);
        }

        public Media(@NotNull String str, @NotNull String str2, @NotNull MediaType mediaType, Analytics analytics, Cta cta, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.url = str;
            this.thumbnail_url = str2;
            this.type = mediaType;
            this.analytics = analytics;
            this.cta = cta;
        }
    }
}
