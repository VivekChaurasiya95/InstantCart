package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/TimeSlot;", "Lcom/squareup/wire/Message;", "", "", "start_time", "end_time", "Lokio/ByteString;", "unknownFields", "<init>", "(JJLokio/ByteString;)V", "J", "getStart_time", "()J", "getEnd_time", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TimeSlot extends Message {

    @NotNull
    public static final ProtoAdapter<TimeSlot> ADAPTER = new bd(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TimeSlot.class), "type.googleapis.com/swiggy.presentation.food.v2.TimeSlot", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "endTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final long end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "startTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final long start_time;

    public /* synthetic */ TimeSlot(long j2, long j3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? 0L : j3, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static TimeSlot a(TimeSlot timeSlot, ByteString byteString) {
        long j2 = timeSlot.start_time;
        long j3 = timeSlot.end_time;
        timeSlot.getClass();
        return new TimeSlot(j2, j3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TimeSlot)) {
            return false;
        }
        TimeSlot timeSlot = (TimeSlot) obj;
        return Intrinsics.e(unknownFields(), timeSlot.unknownFields()) && this.start_time == timeSlot.start_time && this.end_time == timeSlot.end_time;
    }

    public final long getEnd_time() {
        return this.end_time;
    }

    public final long getStart_time() {
        return this.start_time;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Long.hashCode(this.end_time) + androidx.camera.camera2.internal.l.c(unknownFields().hashCode() * 37, 37, this.start_time);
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
        com.google.android.gms.internal.ads.a.o(this.start_time, "start_time=", arrayList);
        com.google.android.gms.internal.ads.a.o(this.end_time, "end_time=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "TimeSlot{", "}", null, 56);
    }

    public TimeSlot() {
        this(0L, 0L, null, 7, null);
    }

    public TimeSlot(long j2, long j3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.start_time = j2;
        this.end_time = j3;
    }
}
