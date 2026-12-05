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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/FoodOrdersCountDays;", "Lcom/squareup/wire/Message;", "", "", "count_15_days", "count_30_45_days", "Lokio/ByteString;", "unknownFields", "<init>", "(JJLokio/ByteString;)V", "J", "getCount_15_days", "()J", "getCount_30_45_days", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FoodOrdersCountDays extends Message {

    @NotNull
    public static final ProtoAdapter<FoodOrdersCountDays> ADAPTER = new y(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FoodOrdersCountDays.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.FoodOrdersCountDays", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "count15Days", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final long count_15_days;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "count3045Days", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final long count_30_45_days;

    public /* synthetic */ FoodOrdersCountDays(long j2, long j3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? 0L : j3, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static FoodOrdersCountDays a(FoodOrdersCountDays foodOrdersCountDays, ByteString byteString) {
        long j2 = foodOrdersCountDays.count_15_days;
        long j3 = foodOrdersCountDays.count_30_45_days;
        foodOrdersCountDays.getClass();
        return new FoodOrdersCountDays(j2, j3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FoodOrdersCountDays)) {
            return false;
        }
        FoodOrdersCountDays foodOrdersCountDays = (FoodOrdersCountDays) obj;
        return Intrinsics.e(unknownFields(), foodOrdersCountDays.unknownFields()) && this.count_15_days == foodOrdersCountDays.count_15_days && this.count_30_45_days == foodOrdersCountDays.count_30_45_days;
    }

    public final long getCount_15_days() {
        return this.count_15_days;
    }

    public final long getCount_30_45_days() {
        return this.count_30_45_days;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Long.hashCode(this.count_30_45_days) + androidx.camera.camera2.internal.l.c(unknownFields().hashCode() * 37, 37, this.count_15_days);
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
        com.google.android.gms.internal.ads.a.o(this.count_15_days, "count_15_days=", arrayList);
        com.google.android.gms.internal.ads.a.o(this.count_30_45_days, "count_30_45_days=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "FoodOrdersCountDays{", "}", null, 56);
    }

    public FoodOrdersCountDays() {
        this(0L, 0L, null, 7, null);
    }

    public FoodOrdersCountDays(long j2, long j3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.count_15_days = j2;
        this.count_30_45_days = j3;
    }
}
