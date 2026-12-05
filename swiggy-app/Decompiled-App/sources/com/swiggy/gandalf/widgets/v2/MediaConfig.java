package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\u0014\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "Lcom/squareup/wire/Message;", "", "", "creative_id", "thumbnail_id", "Lcom/swiggy/gandalf/widgets/v2/MediaType;", "media_type", "deeplink", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/MediaType;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getCreative_id", "()Ljava/lang/String;", "getThumbnail_id", "Lcom/swiggy/gandalf/widgets/v2/MediaType;", "getMedia_type", "()Lcom/swiggy/gandalf/widgets/v2/MediaType;", "getDeeplink", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MediaConfig extends Message {

    @NotNull
    public static final ProtoAdapter<MediaConfig> ADAPTER = new re(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MediaConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MediaConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/media_config.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "creativeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String creative_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String deeplink;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaType#ADAPTER", jsonName = "mediaType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final MediaType media_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "thumbnailId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String thumbnail_id;

    public /* synthetic */ MediaConfig(String str, String str2, MediaType mediaType, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? MediaType.MEDIA_TYPE_INVALID.INSTANCE : mediaType, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static MediaConfig a(MediaConfig mediaConfig, ByteString byteString) {
        String str = mediaConfig.creative_id;
        String str2 = mediaConfig.thumbnail_id;
        MediaType mediaType = mediaConfig.media_type;
        String str3 = mediaConfig.deeplink;
        mediaConfig.getClass();
        return new MediaConfig(str, str2, mediaType, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MediaConfig)) {
            return false;
        }
        MediaConfig mediaConfig = (MediaConfig) obj;
        return Intrinsics.e(unknownFields(), mediaConfig.unknownFields()) && Intrinsics.e(this.creative_id, mediaConfig.creative_id) && Intrinsics.e(this.thumbnail_id, mediaConfig.thumbnail_id) && Intrinsics.e(this.media_type, mediaConfig.media_type) && Intrinsics.e(this.deeplink, mediaConfig.deeplink);
    }

    @NotNull
    public final String getCreative_id() {
        return this.creative_id;
    }

    @NotNull
    public final String getDeeplink() {
        return this.deeplink;
    }

    @NotNull
    public final MediaType getMedia_type() {
        return this.media_type;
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
        int iHashCode = this.deeplink.hashCode() + ((this.media_type.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.creative_id), 37, this.thumbnail_id)) * 37);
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
        com.google.android.gms.internal.ads.a.v("creative_id=", Internal.sanitize(this.creative_id), arrayList);
        com.google.android.gms.internal.ads.a.v("thumbnail_id=", Internal.sanitize(this.thumbnail_id), arrayList);
        arrayList.add("media_type=" + this.media_type);
        com.google.android.gms.internal.ads.a.v("deeplink=", Internal.sanitize(this.deeplink), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "MediaConfig{", "}", null, 56);
    }

    public MediaConfig() {
        this(null, null, null, null, null, 31, null);
    }

    public MediaConfig(@NotNull String str, @NotNull String str2, @NotNull MediaType mediaType, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.creative_id = str;
        this.thumbnail_id = str2;
        this.media_type = mediaType;
        this.deeplink = str3;
    }
}
