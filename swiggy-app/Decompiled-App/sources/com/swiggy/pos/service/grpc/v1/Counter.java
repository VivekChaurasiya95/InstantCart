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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/Counter;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/pos/service/grpc/v1/CounterType;", "type", "Lcom/swiggy/pos/service/grpc/v1/Buffer;", "buffer", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/pos/service/grpc/v1/CounterType;Lcom/swiggy/pos/service/grpc/v1/Buffer;Lokio/ByteString;)V", "Lcom/swiggy/pos/service/grpc/v1/CounterType;", "getType", "()Lcom/swiggy/pos/service/grpc/v1/CounterType;", "Lcom/swiggy/pos/service/grpc/v1/Buffer;", "getBuffer", "()Lcom/swiggy/pos/service/grpc/v1/Buffer;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Counter extends Message {

    @NotNull
    public static final ProtoAdapter<Counter> ADAPTER = new m(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Counter.class), "type.googleapis.com/swiggy.pos.service.grpc.v1.Counter", Syntax.PROTO_3, null, "swiggy/pos/service/grpc/v1/track_order.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.Buffer#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Buffer buffer;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.CounterType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final CounterType type;

    public /* synthetic */ Counter(CounterType counterType, Buffer buffer, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? CounterType.COUNTER_TYPE_INVALID.INSTANCE : counterType, (i2 & 2) != 0 ? null : buffer, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static Counter a(Counter counter, Buffer buffer, ByteString byteString) {
        CounterType counterType = counter.type;
        counter.getClass();
        return new Counter(counterType, buffer, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Counter)) {
            return false;
        }
        Counter counter = (Counter) obj;
        return Intrinsics.e(unknownFields(), counter.unknownFields()) && Intrinsics.e(this.type, counter.type) && Intrinsics.e(this.buffer, counter.buffer);
    }

    public final Buffer getBuffer() {
        return this.buffer;
    }

    @NotNull
    public final CounterType getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.type.hashCode() + (unknownFields().hashCode() * 37)) * 37;
        Buffer buffer = this.buffer;
        int iHashCode2 = iHashCode + (buffer != null ? buffer.hashCode() : 0);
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
        arrayList.add("type=" + this.type);
        Buffer buffer = this.buffer;
        if (buffer != null) {
            arrayList.add("buffer=" + buffer);
        }
        return CollectionsKt.b0(arrayList, ", ", "Counter{", "}", null, 56);
    }

    public Counter() {
        this(null, null, null, 7, null);
    }

    public Counter(@NotNull CounterType counterType, Buffer buffer, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = counterType;
        this.buffer = buffer;
    }
}
