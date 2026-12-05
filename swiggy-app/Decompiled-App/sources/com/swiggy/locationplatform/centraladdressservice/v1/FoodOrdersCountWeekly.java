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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/FoodOrdersCountWeekly;", "Lcom/squareup/wire/Message;", "", "", "count_week_day_30_45_days", "count_week_end_30_45_days", "count_week_day_2_month", "count_week_end_2_month", "Lokio/ByteString;", "unknownFields", "<init>", "(JJJJLokio/ByteString;)V", "J", "getCount_week_day_30_45_days", "()J", "getCount_week_end_30_45_days", "getCount_week_day_2_month", "getCount_week_end_2_month", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FoodOrdersCountWeekly extends Message {

    @NotNull
    public static final ProtoAdapter<FoodOrdersCountWeekly> ADAPTER = new a0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FoodOrdersCountWeekly.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.FoodOrdersCountWeekly", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "countWeekDay2Month", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final long count_week_day_2_month;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "countWeekDay3045Days", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final long count_week_day_30_45_days;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "countWeekEnd2Month", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final long count_week_end_2_month;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "countWeekEnd3045Days", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final long count_week_end_30_45_days;

    public /* synthetic */ FoodOrdersCountWeekly(long j2, long j3, long j4, long j5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? 0L : j3, (i2 & 4) != 0 ? 0L : j4, (i2 & 8) != 0 ? 0L : j5, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static FoodOrdersCountWeekly a(FoodOrdersCountWeekly foodOrdersCountWeekly, ByteString byteString) {
        long j2 = foodOrdersCountWeekly.count_week_day_30_45_days;
        long j3 = foodOrdersCountWeekly.count_week_end_30_45_days;
        long j4 = foodOrdersCountWeekly.count_week_day_2_month;
        long j5 = foodOrdersCountWeekly.count_week_end_2_month;
        foodOrdersCountWeekly.getClass();
        return new FoodOrdersCountWeekly(j2, j3, j4, j5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FoodOrdersCountWeekly)) {
            return false;
        }
        FoodOrdersCountWeekly foodOrdersCountWeekly = (FoodOrdersCountWeekly) obj;
        return Intrinsics.e(unknownFields(), foodOrdersCountWeekly.unknownFields()) && this.count_week_day_30_45_days == foodOrdersCountWeekly.count_week_day_30_45_days && this.count_week_end_30_45_days == foodOrdersCountWeekly.count_week_end_30_45_days && this.count_week_day_2_month == foodOrdersCountWeekly.count_week_day_2_month && this.count_week_end_2_month == foodOrdersCountWeekly.count_week_end_2_month;
    }

    public final long getCount_week_day_2_month() {
        return this.count_week_day_2_month;
    }

    public final long getCount_week_day_30_45_days() {
        return this.count_week_day_30_45_days;
    }

    public final long getCount_week_end_2_month() {
        return this.count_week_end_2_month;
    }

    public final long getCount_week_end_30_45_days() {
        return this.count_week_end_30_45_days;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Long.hashCode(this.count_week_end_2_month) + androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(unknownFields().hashCode() * 37, 37, this.count_week_day_30_45_days), 37, this.count_week_end_30_45_days), 37, this.count_week_day_2_month);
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
        com.google.android.gms.internal.ads.a.o(this.count_week_day_30_45_days, "count_week_day_30_45_days=", arrayList);
        com.google.android.gms.internal.ads.a.o(this.count_week_end_30_45_days, "count_week_end_30_45_days=", arrayList);
        com.google.android.gms.internal.ads.a.o(this.count_week_day_2_month, "count_week_day_2_month=", arrayList);
        com.google.android.gms.internal.ads.a.o(this.count_week_end_2_month, "count_week_end_2_month=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "FoodOrdersCountWeekly{", "}", null, 56);
    }

    public FoodOrdersCountWeekly() {
        this(0L, 0L, 0L, 0L, null, 31, null);
    }

    public FoodOrdersCountWeekly(long j2, long j3, long j4, long j5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.count_week_day_30_45_days = j2;
        this.count_week_end_30_45_days = j3;
        this.count_week_day_2_month = j4;
        this.count_week_end_2_month = j5;
    }
}
