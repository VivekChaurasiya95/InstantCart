package com.swiggy.locationplatform.centraladdressservice.v1;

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
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/InstamartOrdersCountDays;", "Lcom/squareup/wire/Message;", "", "", "count_30_45_days", "Lokio/ByteString;", "unknownFields", "<init>", "(JLokio/ByteString;)V", "J", "getCount_30_45_days", "()J", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InstamartOrdersCountDays extends Message {

    @NotNull
    public static final ProtoAdapter<InstamartOrdersCountDays> ADAPTER = new l0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(InstamartOrdersCountDays.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.InstamartOrdersCountDays", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "count3045Days", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final long count_30_45_days;

    public /* synthetic */ InstamartOrdersCountDays(long j2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    public static InstamartOrdersCountDays a(InstamartOrdersCountDays instamartOrdersCountDays, ByteString byteString) {
        long j2 = instamartOrdersCountDays.count_30_45_days;
        instamartOrdersCountDays.getClass();
        return new InstamartOrdersCountDays(j2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InstamartOrdersCountDays)) {
            return false;
        }
        InstamartOrdersCountDays instamartOrdersCountDays = (InstamartOrdersCountDays) obj;
        return Intrinsics.e(unknownFields(), instamartOrdersCountDays.unknownFields()) && this.count_30_45_days == instamartOrdersCountDays.count_30_45_days;
    }

    public final long getCount_30_45_days() {
        return this.count_30_45_days;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Long.hashCode(this.count_30_45_days) + (unknownFields().hashCode() * 37);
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
        com.google.android.gms.internal.ads.a.o(this.count_30_45_days, "count_30_45_days=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "InstamartOrdersCountDays{", "}", null, 56);
    }

    public InstamartOrdersCountDays() {
        this(0L, null, 3, null);
    }

    public InstamartOrdersCountDays(long j2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.count_30_45_days = j2;
    }
}
