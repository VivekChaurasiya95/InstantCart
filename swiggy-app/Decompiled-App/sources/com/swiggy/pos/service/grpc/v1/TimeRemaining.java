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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/TimeRemaining;", "Lcom/squareup/wire/Message;", "", "", "value_", "Lcom/swiggy/pos/service/grpc/v1/TimeRemainingType;", "type", "Lokio/ByteString;", "unknownFields", "<init>", "(JLcom/swiggy/pos/service/grpc/v1/TimeRemainingType;Lokio/ByteString;)V", "J", "getValue_", "()J", "Lcom/swiggy/pos/service/grpc/v1/TimeRemainingType;", "getType", "()Lcom/swiggy/pos/service/grpc/v1/TimeRemainingType;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TimeRemaining extends Message {

    @NotNull
    public static final ProtoAdapter<TimeRemaining> ADAPTER = new j0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TimeRemaining.class), "type.googleapis.com/swiggy.pos.service.grpc.v1.TimeRemaining", Syntax.PROTO_3, null, "swiggy/pos/service/grpc/v1/track_order.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.TimeRemainingType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final TimeRemainingType type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", declaredName = "value", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final long value_;

    public /* synthetic */ TimeRemaining(long j2, TimeRemainingType timeRemainingType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? TimeRemainingType.TIME_REMAINING_TYPE_INVALID.INSTANCE : timeRemainingType, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static TimeRemaining a(TimeRemaining timeRemaining, ByteString byteString) {
        long j2 = timeRemaining.value_;
        TimeRemainingType timeRemainingType = timeRemaining.type;
        timeRemaining.getClass();
        return new TimeRemaining(j2, timeRemainingType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TimeRemaining)) {
            return false;
        }
        TimeRemaining timeRemaining = (TimeRemaining) obj;
        return Intrinsics.e(unknownFields(), timeRemaining.unknownFields()) && this.value_ == timeRemaining.value_ && Intrinsics.e(this.type, timeRemaining.type);
    }

    @NotNull
    public final TimeRemainingType getType() {
        return this.type;
    }

    public final long getValue_() {
        return this.value_;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.type.hashCode() + androidx.camera.camera2.internal.l.c(unknownFields().hashCode() * 37, 37, this.value_);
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
        com.google.android.gms.internal.ads.a.o(this.value_, "value_=", arrayList);
        arrayList.add("type=" + this.type);
        return CollectionsKt.b0(arrayList, ", ", "TimeRemaining{", "}", null, 56);
    }

    public TimeRemaining() {
        this(0L, null, null, 7, null);
    }

    public TimeRemaining(long j2, @NotNull TimeRemainingType timeRemainingType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.value_ = j2;
        this.type = timeRemainingType;
    }
}
