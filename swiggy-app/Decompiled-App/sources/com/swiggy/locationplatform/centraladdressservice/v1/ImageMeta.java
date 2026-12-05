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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BM\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageMeta;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageDisplayStatus;", "display_status", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageValidationStatus;", "validation_status", "", "rejection_reason", "", "likes_count", "dislikes_count", "", "uploaded_at_secs", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageDisplayStatus;Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageValidationStatus;Ljava/lang/String;IIJLokio/ByteString;)V", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageDisplayStatus;", "getDisplay_status", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageDisplayStatus;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageValidationStatus;", "getValidation_status", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageValidationStatus;", "Ljava/lang/String;", "getRejection_reason", "()Ljava/lang/String;", "I", "getLikes_count", "()I", "getDislikes_count", "J", "getUploaded_at_secs", "()J", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ImageMeta extends Message {

    @NotNull
    public static final ProtoAdapter<ImageMeta> ADAPTER = new j0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ImageMeta.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.ImageMeta", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "dislikesCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final int dislikes_count;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.ImageDisplayStatus#ADAPTER", jsonName = "displayStatus", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final ImageDisplayStatus display_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "likesCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int likes_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "rejectionReason", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String rejection_reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "uploadedAtSecs", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final long uploaded_at_secs;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.ImageValidationStatus#ADAPTER", jsonName = "validationStatus", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final ImageValidationStatus validation_status;

    public /* synthetic */ ImageMeta(ImageDisplayStatus imageDisplayStatus, ImageValidationStatus imageValidationStatus, String str, int i2, int i3, long j2, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? ImageDisplayStatus.IMAGE_DISPLAY_STATUS_INVALID.INSTANCE : imageDisplayStatus, (i4 & 2) != 0 ? ImageValidationStatus.IMAGE_VALIDATION_STATUS_INVALID.INSTANCE : imageValidationStatus, (i4 & 4) != 0 ? "" : str, (i4 & 8) != 0 ? 0 : i2, (i4 & 16) != 0 ? 0 : i3, (i4 & 32) != 0 ? 0L : j2, (i4 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static ImageMeta a(ImageMeta imageMeta, ByteString byteString) {
        ImageDisplayStatus imageDisplayStatus = imageMeta.display_status;
        ImageValidationStatus imageValidationStatus = imageMeta.validation_status;
        String str = imageMeta.rejection_reason;
        int i2 = imageMeta.likes_count;
        int i3 = imageMeta.dislikes_count;
        long j2 = imageMeta.uploaded_at_secs;
        imageMeta.getClass();
        return new ImageMeta(imageDisplayStatus, imageValidationStatus, str, i2, i3, j2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImageMeta)) {
            return false;
        }
        ImageMeta imageMeta = (ImageMeta) obj;
        return Intrinsics.e(unknownFields(), imageMeta.unknownFields()) && Intrinsics.e(this.display_status, imageMeta.display_status) && Intrinsics.e(this.validation_status, imageMeta.validation_status) && Intrinsics.e(this.rejection_reason, imageMeta.rejection_reason) && this.likes_count == imageMeta.likes_count && this.dislikes_count == imageMeta.dislikes_count && this.uploaded_at_secs == imageMeta.uploaded_at_secs;
    }

    public final int getDislikes_count() {
        return this.dislikes_count;
    }

    @NotNull
    public final ImageDisplayStatus getDisplay_status() {
        return this.display_status;
    }

    public final int getLikes_count() {
        return this.likes_count;
    }

    @NotNull
    public final String getRejection_reason() {
        return this.rejection_reason;
    }

    public final long getUploaded_at_secs() {
        return this.uploaded_at_secs;
    }

    @NotNull
    public final ImageValidationStatus getValidation_status() {
        return this.validation_status;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Long.hashCode(this.uploaded_at_secs) + androidx.camera.camera2.internal.l.b(this.dislikes_count, androidx.camera.camera2.internal.l.b(this.likes_count, defpackage.w.b((this.validation_status.hashCode() + ((this.display_status.hashCode() + (unknownFields().hashCode() * 37)) * 37)) * 37, 37, this.rejection_reason), 37), 37);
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
        arrayList.add("display_status=" + this.display_status);
        arrayList.add("validation_status=" + this.validation_status);
        com.google.android.gms.internal.ads.a.v("rejection_reason=", Internal.sanitize(this.rejection_reason), arrayList);
        com.appsflyer.internal.k.q(this.likes_count, "likes_count=", arrayList);
        com.appsflyer.internal.k.q(this.dislikes_count, "dislikes_count=", arrayList);
        com.google.android.gms.internal.ads.a.o(this.uploaded_at_secs, "uploaded_at_secs=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ImageMeta{", "}", null, 56);
    }

    public ImageMeta() {
        this(null, null, null, 0, 0, 0L, null, 127, null);
    }

    public ImageMeta(@NotNull ImageDisplayStatus imageDisplayStatus, @NotNull ImageValidationStatus imageValidationStatus, @NotNull String str, int i2, int i3, long j2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.display_status = imageDisplayStatus;
        this.validation_status = imageValidationStatus;
        this.rejection_reason = str;
        this.likes_count = i2;
        this.dislikes_count = i3;
        this.uploaded_at_secs = j2;
    }
}
