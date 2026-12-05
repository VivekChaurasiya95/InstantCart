package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0017\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/Buffer;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/pos/service/grpc/v1/TimeRemaining;", "time_remaining", "Lcom/swiggy/pos/service/grpc/v1/BufferType;", "type", "", "show_text", "initial_counter_value", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/pos/service/grpc/v1/TimeRemaining;Lcom/swiggy/pos/service/grpc/v1/BufferType;ZLcom/swiggy/pos/service/grpc/v1/TimeRemaining;Lokio/ByteString;)V", "Lcom/swiggy/pos/service/grpc/v1/TimeRemaining;", "getTime_remaining", "()Lcom/swiggy/pos/service/grpc/v1/TimeRemaining;", "Lcom/swiggy/pos/service/grpc/v1/BufferType;", "getType", "()Lcom/swiggy/pos/service/grpc/v1/BufferType;", "Z", "getShow_text", "()Z", "getInitial_counter_value", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Buffer extends Message {

    @NotNull
    public static final ProtoAdapter<Buffer> ADAPTER = new h(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Buffer.class), "type.googleapis.com/swiggy.pos.service.grpc.v1.Buffer", Syntax.PROTO_3, null, "swiggy/pos/service/grpc/v1/track_order.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.TimeRemaining#ADAPTER", jsonName = "initialCounterValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final TimeRemaining initial_counter_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean show_text;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.TimeRemaining#ADAPTER", jsonName = "timeRemaining", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TimeRemaining time_remaining;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.BufferType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final BufferType type;

    public /* synthetic */ Buffer(TimeRemaining timeRemaining, BufferType bufferType, boolean z, TimeRemaining timeRemaining2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : timeRemaining, (i2 & 2) != 0 ? BufferType.BUFFER_TYPE_INVALID.INSTANCE : bufferType, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? null : timeRemaining2, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static Buffer a(Buffer buffer, TimeRemaining timeRemaining, TimeRemaining timeRemaining2, ByteString byteString) {
        BufferType bufferType = buffer.type;
        boolean z = buffer.show_text;
        buffer.getClass();
        return new Buffer(timeRemaining, bufferType, z, timeRemaining2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Buffer)) {
            return false;
        }
        Buffer buffer = (Buffer) obj;
        return Intrinsics.e(unknownFields(), buffer.unknownFields()) && Intrinsics.e(this.time_remaining, buffer.time_remaining) && Intrinsics.e(this.type, buffer.type) && this.show_text == buffer.show_text && Intrinsics.e(this.initial_counter_value, buffer.initial_counter_value);
    }

    public final TimeRemaining getInitial_counter_value() {
        return this.initial_counter_value;
    }

    public final boolean getShow_text() {
        return this.show_text;
    }

    public final TimeRemaining getTime_remaining() {
        return this.time_remaining;
    }

    @NotNull
    public final BufferType getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TimeRemaining timeRemaining = this.time_remaining;
        int iC = defpackage.w.c((this.type.hashCode() + ((iHashCode + (timeRemaining != null ? timeRemaining.hashCode() : 0)) * 37)) * 37, 37, this.show_text);
        TimeRemaining timeRemaining2 = this.initial_counter_value;
        int iHashCode2 = iC + (timeRemaining2 != null ? timeRemaining2.hashCode() : 0);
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
        TimeRemaining timeRemaining = this.time_remaining;
        if (timeRemaining != null) {
            arrayList.add("time_remaining=" + timeRemaining);
        }
        arrayList.add("type=" + this.type);
        com.appsflyer.internal.k.y("show_text=", arrayList, this.show_text);
        TimeRemaining timeRemaining2 = this.initial_counter_value;
        if (timeRemaining2 != null) {
            arrayList.add("initial_counter_value=" + timeRemaining2);
        }
        return CollectionsKt.b0(arrayList, ", ", "Buffer{", "}", null, 56);
    }

    public Buffer() {
        this(null, null, false, null, null, 31, null);
    }

    public Buffer(TimeRemaining timeRemaining, @NotNull BufferType bufferType, boolean z, TimeRemaining timeRemaining2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.time_remaining = timeRemaining;
        this.type = bufferType;
        this.show_text = z;
        this.initial_counter_value = timeRemaining2;
    }
}
