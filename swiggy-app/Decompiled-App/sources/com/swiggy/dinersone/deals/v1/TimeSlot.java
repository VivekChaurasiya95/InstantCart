package com.swiggy.dinersone.deals.v1;

import com.google.type.DayOfWeek;
import com.google.type.TimeOfDay;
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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/TimeSlot;", "Lcom/squareup/wire/Message;", "", "Lcom/google/type/DayOfWeek;", "day_of_week", "Lcom/google/type/TimeOfDay;", "start_time", "end_time", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/google/type/DayOfWeek;Lcom/google/type/TimeOfDay;Lcom/google/type/TimeOfDay;Lokio/ByteString;)V", "Lcom/google/type/DayOfWeek;", "getDay_of_week", "()Lcom/google/type/DayOfWeek;", "Lcom/google/type/TimeOfDay;", "getStart_time", "()Lcom/google/type/TimeOfDay;", "getEnd_time", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TimeSlot extends Message {

    @NotNull
    public static final ProtoAdapter<TimeSlot> ADAPTER = new w(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TimeSlot.class), "type.googleapis.com/swiggy.dinersone.deals.v1.TimeSlot", Syntax.PROTO_3, null, "swiggy/dinersone/deals/v1/offer_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.google.type.DayOfWeek#ADAPTER", jsonName = "dayOfWeek", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final DayOfWeek day_of_week;

    @WireField(adapter = "com.google.type.TimeOfDay#ADAPTER", jsonName = "endTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final TimeOfDay end_time;

    @WireField(adapter = "com.google.type.TimeOfDay#ADAPTER", jsonName = "startTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final TimeOfDay start_time;

    public /* synthetic */ TimeSlot(DayOfWeek dayOfWeek, TimeOfDay timeOfDay, TimeOfDay timeOfDay2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? DayOfWeek.DAY_OF_WEEK_UNSPECIFIED : dayOfWeek, (i2 & 2) != 0 ? null : timeOfDay, (i2 & 4) != 0 ? null : timeOfDay2, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static TimeSlot a(TimeSlot timeSlot, TimeOfDay timeOfDay, TimeOfDay timeOfDay2, ByteString byteString) {
        DayOfWeek dayOfWeek = timeSlot.day_of_week;
        timeSlot.getClass();
        return new TimeSlot(dayOfWeek, timeOfDay, timeOfDay2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TimeSlot)) {
            return false;
        }
        TimeSlot timeSlot = (TimeSlot) obj;
        return Intrinsics.e(unknownFields(), timeSlot.unknownFields()) && this.day_of_week == timeSlot.day_of_week && Intrinsics.e(this.start_time, timeSlot.start_time) && Intrinsics.e(this.end_time, timeSlot.end_time);
    }

    @NotNull
    public final DayOfWeek getDay_of_week() {
        return this.day_of_week;
    }

    public final TimeOfDay getEnd_time() {
        return this.end_time;
    }

    public final TimeOfDay getStart_time() {
        return this.start_time;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.day_of_week.hashCode() + (unknownFields().hashCode() * 37)) * 37;
        TimeOfDay timeOfDay = this.start_time;
        int iHashCode2 = (iHashCode + (timeOfDay != null ? timeOfDay.hashCode() : 0)) * 37;
        TimeOfDay timeOfDay2 = this.end_time;
        int iHashCode3 = iHashCode2 + (timeOfDay2 != null ? timeOfDay2.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("day_of_week=" + this.day_of_week);
        TimeOfDay timeOfDay = this.start_time;
        if (timeOfDay != null) {
            arrayList.add("start_time=" + timeOfDay);
        }
        TimeOfDay timeOfDay2 = this.end_time;
        if (timeOfDay2 != null) {
            arrayList.add("end_time=" + timeOfDay2);
        }
        return CollectionsKt.b0(arrayList, ", ", "TimeSlot{", "}", null, 56);
    }

    public TimeSlot() {
        this(null, null, null, null, 15, null);
    }

    public TimeSlot(@NotNull DayOfWeek dayOfWeek, TimeOfDay timeOfDay, TimeOfDay timeOfDay2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.day_of_week = dayOfWeek;
        this.start_time = timeOfDay;
        this.end_time = timeOfDay2;
    }
}
