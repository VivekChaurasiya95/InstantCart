package com.swiggy.pos.service.grpc.v1;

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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\u0018\u0000 #2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J7\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/TrackServiceResponseV3;", "Lcom/squareup/wire/Message;", "", "", "status_code", "", "status_message", "Lcom/swiggy/pos/service/grpc/v1/TrackOrderV3;", "info", "Lokio/ByteString;", "unknownFields", "<init>", "(JLjava/lang/String;Lcom/swiggy/pos/service/grpc/v1/TrackOrderV3;Lokio/ByteString;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(JLjava/lang/String;Lcom/swiggy/pos/service/grpc/v1/TrackOrderV3;Lokio/ByteString;)Lcom/swiggy/pos/service/grpc/v1/TrackServiceResponseV3;", "J", "getStatus_code", "()J", "Ljava/lang/String;", "getStatus_message", "Lcom/swiggy/pos/service/grpc/v1/TrackOrderV3;", "getInfo", "()Lcom/swiggy/pos/service/grpc/v1/TrackOrderV3;", "Companion", "com/swiggy/pos/service/grpc/v1/s0", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackServiceResponseV3 extends Message {
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.TrackOrderV3#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final TrackOrderV3 info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "statusCode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final long status_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "statusMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String status_message;

    @NotNull
    public static final s0 Companion = new s0();

    @NotNull
    public static final ProtoAdapter<TrackServiceResponseV3> ADAPTER = new r0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TrackServiceResponseV3.class), "type.googleapis.com/swiggy.pos.service.grpc.v1.TrackServiceResponseV3", Syntax.PROTO_3, null, "swiggy/pos/service/grpc/v1/track_order.proto");

    public /* synthetic */ TrackServiceResponseV3(long j2, String str, TrackOrderV3 trackOrderV3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : trackOrderV3, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static /* synthetic */ TrackServiceResponseV3 copy$default(TrackServiceResponseV3 trackServiceResponseV3, long j2, String str, TrackOrderV3 trackOrderV3, ByteString byteString, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = trackServiceResponseV3.status_code;
        }
        long j3 = j2;
        if ((i2 & 2) != 0) {
            str = trackServiceResponseV3.status_message;
        }
        String str2 = str;
        if ((i2 & 4) != 0) {
            trackOrderV3 = trackServiceResponseV3.info;
        }
        TrackOrderV3 trackOrderV4 = trackOrderV3;
        if ((i2 & 8) != 0) {
            byteString = trackServiceResponseV3.unknownFields();
        }
        return trackServiceResponseV3.copy(j3, str2, trackOrderV4, byteString);
    }

    @NotNull
    public final TrackServiceResponseV3 copy(long status_code, @NotNull String status_message, TrackOrderV3 info, @NotNull ByteString unknownFields) {
        return new TrackServiceResponseV3(status_code, status_message, info, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof TrackServiceResponseV3)) {
            return false;
        }
        TrackServiceResponseV3 trackServiceResponseV3 = (TrackServiceResponseV3) other;
        return Intrinsics.e(unknownFields(), trackServiceResponseV3.unknownFields()) && this.status_code == trackServiceResponseV3.status_code && Intrinsics.e(this.status_message, trackServiceResponseV3.status_message) && Intrinsics.e(this.info, trackServiceResponseV3.info);
    }

    public final TrackOrderV3 getInfo() {
        return this.info;
    }

    public final long getStatus_code() {
        return this.status_code;
    }

    @NotNull
    public final String getStatus_message() {
        return this.status_message;
    }

    public int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.c(unknownFields().hashCode() * 37, 37, this.status_code), 37, this.status_message);
        TrackOrderV3 trackOrderV3 = this.info;
        int iHashCode = iB + (trackOrderV3 != null ? trackOrderV3.hashCode() : 0);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @kotlin.d
    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m264newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    @NotNull
    public String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.o(this.status_code, "status_code=", arrayList);
        com.google.android.gms.internal.ads.a.v("status_message=", Internal.sanitize(this.status_message), arrayList);
        TrackOrderV3 trackOrderV3 = this.info;
        if (trackOrderV3 != null) {
            arrayList.add("info=" + trackOrderV3);
        }
        return CollectionsKt.b0(arrayList, ", ", "TrackServiceResponseV3{", "}", null, 56);
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return (Message.Builder) m264newBuilder();
    }

    public TrackServiceResponseV3() {
        this(0L, null, null, null, 15, null);
    }

    public TrackServiceResponseV3(long j2, @NotNull String str, TrackOrderV3 trackOrderV3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.status_code = j2;
        this.status_message = str;
        this.info = trackOrderV3;
    }
}
