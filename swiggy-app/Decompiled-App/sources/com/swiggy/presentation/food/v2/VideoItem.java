package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\u0014\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/swiggy/presentation/food/v2/VideoItem;", "Lcom/squareup/wire/Message;", "", "", "resource", "", "mute", "loop", "thumbnail", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ZZLjava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getResource", "()Ljava/lang/String;", "Z", "getMute", "()Z", "getLoop", "getThumbnail", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VideoItem extends Message {

    @NotNull
    public static final ProtoAdapter<VideoItem> ADAPTER = new ae(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(VideoItem.class), "type.googleapis.com/swiggy.presentation.food.v2.VideoItem", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean loop;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean mute;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String resource;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String thumbnail;

    public /* synthetic */ VideoItem(String str, boolean z, boolean z2, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static VideoItem a(VideoItem videoItem, ByteString byteString) {
        String str = videoItem.resource;
        boolean z = videoItem.mute;
        boolean z2 = videoItem.loop;
        String str2 = videoItem.thumbnail;
        videoItem.getClass();
        return new VideoItem(str, z, z2, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VideoItem)) {
            return false;
        }
        VideoItem videoItem = (VideoItem) obj;
        return Intrinsics.e(unknownFields(), videoItem.unknownFields()) && Intrinsics.e(this.resource, videoItem.resource) && this.mute == videoItem.mute && this.loop == videoItem.loop && Intrinsics.e(this.thumbnail, videoItem.thumbnail);
    }

    public final boolean getLoop() {
        return this.loop;
    }

    public final boolean getMute() {
        return this.mute;
    }

    @NotNull
    public final String getResource() {
        return this.resource;
    }

    @NotNull
    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.thumbnail.hashCode() + defpackage.w.c(defpackage.w.c(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.resource), 37, this.mute), 37, this.loop);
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
        com.google.android.gms.internal.ads.a.v("resource=", Internal.sanitize(this.resource), arrayList);
        com.appsflyer.internal.k.y("mute=", arrayList, this.mute);
        com.appsflyer.internal.k.y("loop=", arrayList, this.loop);
        com.google.android.gms.internal.ads.a.v("thumbnail=", Internal.sanitize(this.thumbnail), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "VideoItem{", "}", null, 56);
    }

    public VideoItem() {
        this(null, false, false, null, null, 31, null);
    }

    public VideoItem(@NotNull String str, boolean z, boolean z2, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.resource = str;
        this.mute = z;
        this.loop = z2;
        this.thumbnail = str2;
    }
}
