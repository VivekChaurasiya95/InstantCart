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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/PreOrderSlot;", "Lcom/squareup/wire/Message;", "", "", "date", "Lcom/swiggy/presentation/food/v2/TimeSlot;", "time_slot", "Lokio/ByteString;", "unknownFields", "<init>", "(JLcom/swiggy/presentation/food/v2/TimeSlot;Lokio/ByteString;)V", "J", "getDate", "()J", "Lcom/swiggy/presentation/food/v2/TimeSlot;", "getTime_slot", "()Lcom/swiggy/presentation/food/v2/TimeSlot;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PreOrderSlot extends Message {

    @NotNull
    public static final ProtoAdapter<PreOrderSlot> ADAPTER = new v8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PreOrderSlot.class), "type.googleapis.com/swiggy.presentation.food.v2.PreOrderSlot", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final long date;

    @WireField(adapter = "com.swiggy.presentation.food.v2.TimeSlot#ADAPTER", jsonName = "timeSlot", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final TimeSlot time_slot;

    public /* synthetic */ PreOrderSlot(long j2, TimeSlot timeSlot, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? null : timeSlot, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static PreOrderSlot a(PreOrderSlot preOrderSlot, TimeSlot timeSlot, ByteString byteString) {
        long j2 = preOrderSlot.date;
        preOrderSlot.getClass();
        return new PreOrderSlot(j2, timeSlot, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PreOrderSlot)) {
            return false;
        }
        PreOrderSlot preOrderSlot = (PreOrderSlot) obj;
        return Intrinsics.e(unknownFields(), preOrderSlot.unknownFields()) && this.date == preOrderSlot.date && Intrinsics.e(this.time_slot, preOrderSlot.time_slot);
    }

    public final long getDate() {
        return this.date;
    }

    public final TimeSlot getTime_slot() {
        return this.time_slot;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = androidx.camera.camera2.internal.l.c(unknownFields().hashCode() * 37, 37, this.date);
        TimeSlot timeSlot = this.time_slot;
        int iHashCode = iC + (timeSlot != null ? timeSlot.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.o(this.date, "date=", arrayList);
        TimeSlot timeSlot = this.time_slot;
        if (timeSlot != null) {
            arrayList.add("time_slot=" + timeSlot);
        }
        return CollectionsKt.b0(arrayList, ", ", "PreOrderSlot{", "}", null, 56);
    }

    public PreOrderSlot() {
        this(0L, null, null, 7, null);
    }

    public PreOrderSlot(long j2, TimeSlot timeSlot, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.date = j2;
        this.time_slot = timeSlot;
    }
}
