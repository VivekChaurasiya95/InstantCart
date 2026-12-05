package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import j$.time.Duration;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0005\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rR\"\u0010\u0006\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/PollingIntervals;", "Lcom/squareup/wire/Message;", "", "j$/time/Duration", "Lcom/squareup/wire/Duration;", "track_order_duration", "track_de_duration", "Lokio/ByteString;", "unknownFields", "<init>", "(Lj$/time/Duration;Lj$/time/Duration;Lokio/ByteString;)V", "Lj$/time/Duration;", "getTrack_order_duration", "()Lj$/time/Duration;", "getTrack_de_duration", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PollingIntervals extends Message {

    @NotNull
    public static final ProtoAdapter<PollingIntervals> ADAPTER = new d0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PollingIntervals.class), "type.googleapis.com/swiggy.pos.service.grpc.v1.PollingIntervals", Syntax.PROTO_3, null, "swiggy/pos/service/grpc/v1/track_order.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DURATION", jsonName = "trackDeDuration", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Duration track_de_duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DURATION", jsonName = "trackOrderDuration", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Duration track_order_duration;

    public /* synthetic */ PollingIntervals(Duration duration, Duration duration2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : duration, (i2 & 2) != 0 ? null : duration2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PollingIntervals)) {
            return false;
        }
        PollingIntervals pollingIntervals = (PollingIntervals) obj;
        return Intrinsics.e(unknownFields(), pollingIntervals.unknownFields()) && Intrinsics.e(this.track_order_duration, pollingIntervals.track_order_duration) && Intrinsics.e(this.track_de_duration, pollingIntervals.track_de_duration);
    }

    public final Duration getTrack_de_duration() {
        return this.track_de_duration;
    }

    public final Duration getTrack_order_duration() {
        return this.track_order_duration;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Duration duration = this.track_order_duration;
        int iHashCode2 = (iHashCode + (duration != null ? duration.hashCode() : 0)) * 37;
        Duration duration2 = this.track_de_duration;
        int iHashCode3 = iHashCode2 + (duration2 != null ? duration2.hashCode() : 0);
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
        Duration duration = this.track_order_duration;
        if (duration != null) {
            arrayList.add("track_order_duration=" + duration);
        }
        Duration duration2 = this.track_de_duration;
        if (duration2 != null) {
            arrayList.add("track_de_duration=" + duration2);
        }
        return CollectionsKt.b0(arrayList, ", ", "PollingIntervals{", "}", null, 56);
    }

    public PollingIntervals() {
        this(null, null, null, 7, null);
    }

    public PollingIntervals(Duration duration, Duration duration2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.track_order_duration = duration;
        this.track_de_duration = duration2;
    }
}
