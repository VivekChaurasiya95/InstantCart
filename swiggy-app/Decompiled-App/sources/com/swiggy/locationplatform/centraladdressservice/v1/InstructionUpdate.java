package com.swiggy.locationplatform.centraladdressservice.v1;

import com.payu.threeDS2.constants.LoggingConstants;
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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\u0014\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/InstructionUpdate;", "Lcom/squareup/wire/Message;", "", "", "id", "", LoggingConstants.VERSION_KEY, "instruction", "voice_directions_s3_uri", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "I", "getVersion", "()I", "getInstruction", "getVoice_directions_s3_uri", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InstructionUpdate extends Message {

    @NotNull
    public static final ProtoAdapter<InstructionUpdate> ADAPTER = new n0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(InstructionUpdate.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.InstructionUpdate", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_middleware_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String instruction;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "voiceDirectionsS3Uri", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String voice_directions_s3_uri;

    public /* synthetic */ InstructionUpdate(String str, int i2, String str2, String str3, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? "" : str3, (i3 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static InstructionUpdate a(InstructionUpdate instructionUpdate, ByteString byteString) {
        String str = instructionUpdate.id;
        int i2 = instructionUpdate.version;
        String str2 = instructionUpdate.instruction;
        String str3 = instructionUpdate.voice_directions_s3_uri;
        instructionUpdate.getClass();
        return new InstructionUpdate(str, i2, str2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InstructionUpdate)) {
            return false;
        }
        InstructionUpdate instructionUpdate = (InstructionUpdate) obj;
        return Intrinsics.e(unknownFields(), instructionUpdate.unknownFields()) && Intrinsics.e(this.id, instructionUpdate.id) && this.version == instructionUpdate.version && Intrinsics.e(this.instruction, instructionUpdate.instruction) && Intrinsics.e(this.voice_directions_s3_uri, instructionUpdate.voice_directions_s3_uri);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getInstruction() {
        return this.instruction;
    }

    public final int getVersion() {
        return this.version;
    }

    @NotNull
    public final String getVoice_directions_s3_uri() {
        return this.voice_directions_s3_uri;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.voice_directions_s3_uri.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.b(this.version, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37), 37, this.instruction);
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
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.appsflyer.internal.k.q(this.version, "version=", arrayList);
        com.google.android.gms.internal.ads.a.v("instruction=", Internal.sanitize(this.instruction), arrayList);
        com.google.android.gms.internal.ads.a.v("voice_directions_s3_uri=", Internal.sanitize(this.voice_directions_s3_uri), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "InstructionUpdate{", "}", null, 56);
    }

    public InstructionUpdate() {
        this(null, 0, null, null, null, 31, null);
    }

    public InstructionUpdate(@NotNull String str, int i2, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.version = i2;
        this.instruction = str2;
        this.voice_directions_s3_uri = str3;
    }
}
