package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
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
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressMedia;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/locationplatform/centraladdressservice/v1/Image;", "images", "Lcom/swiggy/locationplatform/centraladdressservice/v1/VoiceDirections;", "voice_directions", "ext_uploaded_images", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/locationplatform/centraladdressservice/v1/VoiceDirections;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/locationplatform/centraladdressservice/v1/VoiceDirections;", "getVoice_directions", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/VoiceDirections;", "Ljava/util/List;", "getImages", "()Ljava/util/List;", "getExt_uploaded_images", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AddressMedia extends Message {

    @NotNull
    public static final ProtoAdapter<AddressMedia> ADAPTER = new i(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AddressMedia.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.AddressMedia", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.Image#ADAPTER", jsonName = "extUploadedImages", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<Image> ext_uploaded_images;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.Image#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<Image> images;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.VoiceDirections#ADAPTER", jsonName = "voiceDirections", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final VoiceDirections voice_directions;

    public AddressMedia(List list, VoiceDirections voiceDirections, List list2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : voiceDirections, (i2 & 4) != 0 ? EmptyList.f87280a : list2, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AddressMedia)) {
            return false;
        }
        AddressMedia addressMedia = (AddressMedia) obj;
        return Intrinsics.e(unknownFields(), addressMedia.unknownFields()) && Intrinsics.e(this.images, addressMedia.images) && Intrinsics.e(this.voice_directions, addressMedia.voice_directions) && Intrinsics.e(this.ext_uploaded_images, addressMedia.ext_uploaded_images);
    }

    @NotNull
    public final List<Image> getExt_uploaded_images() {
        return this.ext_uploaded_images;
    }

    @NotNull
    public final List<Image> getImages() {
        return this.images;
    }

    public final VoiceDirections getVoice_directions() {
        return this.voice_directions;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.images);
        VoiceDirections voiceDirections = this.voice_directions;
        int iHashCode = this.ext_uploaded_images.hashCode() + ((iD + (voiceDirections != null ? voiceDirections.hashCode() : 0)) * 37);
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
        if (!this.images.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("images=", arrayList, this.images);
        }
        VoiceDirections voiceDirections = this.voice_directions;
        if (voiceDirections != null) {
            arrayList.add("voice_directions=" + voiceDirections);
        }
        if (!this.ext_uploaded_images.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("ext_uploaded_images=", arrayList, this.ext_uploaded_images);
        }
        return CollectionsKt.b0(arrayList, ", ", "AddressMedia{", "}", null, 56);
    }

    public AddressMedia(@NotNull List<Image> list, VoiceDirections voiceDirections, @NotNull List<Image> list2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.voice_directions = voiceDirections;
        this.images = Internal.immutableCopyOf("images", list);
        this.ext_uploaded_images = Internal.immutableCopyOf("ext_uploaded_images", list2);
    }

    public AddressMedia() {
        this(null, null, null, null, 15, null);
    }
}
