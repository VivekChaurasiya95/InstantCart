package com.google.type;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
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
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/google/type/TimeOfDay;", "Lcom/squareup/wire/Message;", "", "", "hours", "minutes", "seconds", "nanos", "Lokio/ByteString;", "unknownFields", "<init>", "(IIIILokio/ByteString;)V", "I", "getHours", "()I", "getMinutes", "getSeconds", "getNanos", "google-types"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TimeOfDay extends Message {

    @NotNull
    public static final ProtoAdapter<TimeOfDay> ADAPTER = new d(FieldEncoding.LENGTH_DELIMITED, q.a(TimeOfDay.class), "type.googleapis.com/google.type.TimeOfDay", Syntax.PROTO_3, null, "google/type/timeofday.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int hours;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int minutes;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int nanos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int seconds;

    public /* synthetic */ TimeOfDay(int i2, int i3, int i4, int i5, ByteString byteString, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 0 : i2, (i6 & 2) != 0 ? 0 : i3, (i6 & 4) != 0 ? 0 : i4, (i6 & 8) != 0 ? 0 : i5, (i6 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static TimeOfDay a(TimeOfDay timeOfDay, ByteString byteString) {
        int i2 = timeOfDay.hours;
        int i3 = timeOfDay.minutes;
        int i4 = timeOfDay.seconds;
        int i5 = timeOfDay.nanos;
        timeOfDay.getClass();
        return new TimeOfDay(i2, i3, i4, i5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TimeOfDay)) {
            return false;
        }
        TimeOfDay timeOfDay = (TimeOfDay) obj;
        return Intrinsics.e(unknownFields(), timeOfDay.unknownFields()) && this.hours == timeOfDay.hours && this.minutes == timeOfDay.minutes && this.seconds == timeOfDay.seconds && this.nanos == timeOfDay.nanos;
    }

    public final int getHours() {
        return this.hours;
    }

    public final int getMinutes() {
        return this.minutes;
    }

    public final int getNanos() {
        return this.nanos;
    }

    public final int getSeconds() {
        return this.seconds;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Integer.hashCode(this.nanos) + l.b(this.seconds, l.b(this.minutes, l.b(this.hours, unknownFields().hashCode() * 37, 37), 37), 37);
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
        k.q(this.hours, "hours=", arrayList);
        k.q(this.minutes, "minutes=", arrayList);
        k.q(this.seconds, "seconds=", arrayList);
        k.q(this.nanos, "nanos=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "TimeOfDay{", "}", null, 56);
    }

    public TimeOfDay() {
        this(0, 0, 0, 0, null, 31, null);
    }

    public TimeOfDay(int i2, int i3, int i4, int i5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.hours = i2;
        this.minutes = i3;
        this.seconds = i4;
        this.nanos = i5;
    }
}
