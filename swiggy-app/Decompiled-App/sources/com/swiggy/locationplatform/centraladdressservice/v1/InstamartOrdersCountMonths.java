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
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/InstamartOrdersCountMonths;", "Lcom/squareup/wire/Message;", "", "", "count_2_month", "Lokio/ByteString;", "unknownFields", "<init>", "(JLokio/ByteString;)V", "J", "getCount_2_month", "()J", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InstamartOrdersCountMonths extends Message {

    @NotNull
    public static final ProtoAdapter<InstamartOrdersCountMonths> ADAPTER = new m0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(InstamartOrdersCountMonths.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.InstamartOrdersCountMonths", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "count2Month", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final long count_2_month;

    public /* synthetic */ InstamartOrdersCountMonths(long j2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    public static InstamartOrdersCountMonths a(InstamartOrdersCountMonths instamartOrdersCountMonths, ByteString byteString) {
        long j2 = instamartOrdersCountMonths.count_2_month;
        instamartOrdersCountMonths.getClass();
        return new InstamartOrdersCountMonths(j2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InstamartOrdersCountMonths)) {
            return false;
        }
        InstamartOrdersCountMonths instamartOrdersCountMonths = (InstamartOrdersCountMonths) obj;
        return Intrinsics.e(unknownFields(), instamartOrdersCountMonths.unknownFields()) && this.count_2_month == instamartOrdersCountMonths.count_2_month;
    }

    public final long getCount_2_month() {
        return this.count_2_month;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Long.hashCode(this.count_2_month) + (unknownFields().hashCode() * 37);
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
        com.google.android.gms.internal.ads.a.o(this.count_2_month, "count_2_month=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "InstamartOrdersCountMonths{", "}", null, 56);
    }

    public InstamartOrdersCountMonths() {
        this(0L, null, 3, null);
    }

    public InstamartOrdersCountMonths(long j2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.count_2_month = j2;
    }
}
