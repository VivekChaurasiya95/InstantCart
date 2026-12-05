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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/VoiceDirections;", "Lcom/squareup/wire/Message;", "", "", "uri", "", "duration", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ILokio/ByteString;)V", "Ljava/lang/String;", "getUri", "()Ljava/lang/String;", "I", "getDuration", "()I", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VoiceDirections extends Message {

    @NotNull
    public static final ProtoAdapter<VoiceDirections> ADAPTER = new k1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(VoiceDirections.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.VoiceDirections", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String uri;

    public /* synthetic */ VoiceDirections(String str, int i2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static VoiceDirections a(VoiceDirections voiceDirections, ByteString byteString) {
        String str = voiceDirections.uri;
        int i2 = voiceDirections.duration;
        voiceDirections.getClass();
        return new VoiceDirections(str, i2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VoiceDirections)) {
            return false;
        }
        VoiceDirections voiceDirections = (VoiceDirections) obj;
        return Intrinsics.e(unknownFields(), voiceDirections.unknownFields()) && Intrinsics.e(this.uri, voiceDirections.uri) && this.duration == voiceDirections.duration;
    }

    public final int getDuration() {
        return this.duration;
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
        int iHashCode = Integer.hashCode(this.duration) + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.uri);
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
        com.google.android.gms.internal.ads.a.v("uri=", Internal.sanitize(this.uri), arrayList);
        com.appsflyer.internal.k.q(this.duration, "duration=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "VoiceDirections{", "}", null, 56);
    }

    public VoiceDirections() {
        this(null, 0, null, 7, null);
    }

    public VoiceDirections(@NotNull String str, int i2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.uri = str;
        this.duration = i2;
    }
}
