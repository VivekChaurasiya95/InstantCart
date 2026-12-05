package com.swiggy.locationplatform.centraladdressservice.v1;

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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/Image;", "Lcom/squareup/wire/Message;", "", "", "uri", "id", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UploaderInfo;", "uploader_info", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageMeta;", "meta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/locationplatform/centraladdressservice/v1/UploaderInfo;Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageMeta;Lokio/ByteString;)V", "Ljava/lang/String;", "getUri", "()Ljava/lang/String;", "getId", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UploaderInfo;", "getUploader_info", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/UploaderInfo;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageMeta;", "getMeta", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageMeta;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Image extends Message {

    @NotNull
    public static final ProtoAdapter<Image> ADAPTER = new h0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Image.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.Image", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.ImageMeta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final ImageMeta meta;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.UploaderInfo#ADAPTER", jsonName = "uploaderInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final UploaderInfo uploader_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String uri;

    public /* synthetic */ Image(String str, String str2, UploaderInfo uploaderInfo, ImageMeta imageMeta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : uploaderInfo, (i2 & 8) != 0 ? null : imageMeta, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static Image a(Image image, UploaderInfo uploaderInfo, ImageMeta imageMeta, ByteString byteString) {
        String str = image.uri;
        String str2 = image.id;
        image.getClass();
        return new Image(str, str2, uploaderInfo, imageMeta, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Image)) {
            return false;
        }
        Image image = (Image) obj;
        return Intrinsics.e(unknownFields(), image.unknownFields()) && Intrinsics.e(this.uri, image.uri) && Intrinsics.e(this.id, image.id) && Intrinsics.e(this.uploader_info, image.uploader_info) && Intrinsics.e(this.meta, image.meta);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final ImageMeta getMeta() {
        return this.meta;
    }

    public final UploaderInfo getUploader_info() {
        return this.uploader_info;
    }

    @NotNull
    public final String getUri() {
        return this.uri;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.uri), 37, this.id);
        UploaderInfo uploaderInfo = this.uploader_info;
        int iHashCode = (iB + (uploaderInfo != null ? uploaderInfo.hashCode() : 0)) * 37;
        ImageMeta imageMeta = this.meta;
        int iHashCode2 = iHashCode + (imageMeta != null ? imageMeta.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("uri=", Internal.sanitize(this.uri), arrayList);
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        UploaderInfo uploaderInfo = this.uploader_info;
        if (uploaderInfo != null) {
            arrayList.add("uploader_info=" + uploaderInfo);
        }
        ImageMeta imageMeta = this.meta;
        if (imageMeta != null) {
            arrayList.add("meta=" + imageMeta);
        }
        return CollectionsKt.b0(arrayList, ", ", "Image{", "}", null, 56);
    }

    public Image() {
        this(null, null, null, null, null, 31, null);
    }

    public Image(@NotNull String str, @NotNull String str2, UploaderInfo uploaderInfo, ImageMeta imageMeta, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.uri = str;
        this.id = str2;
        this.uploader_info = uploaderInfo;
        this.meta = imageMeta;
    }
}
