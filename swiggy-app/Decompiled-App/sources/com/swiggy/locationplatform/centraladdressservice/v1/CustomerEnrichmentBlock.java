package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bi\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010%\u001a\u0004\b&\u0010'R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/CustomerEnrichmentBlock;", "Lcom/squareup/wire/Message;", "", "", "", "di_pn_order_timestamps", "Lcom/swiggy/locationplatform/centraladdressservice/v1/FoodOrdersCountDays;", "food_orders_count_in_days", "Lcom/swiggy/locationplatform/centraladdressservice/v1/FoodOrdersCountMonths;", "food_orders_count_in_month", "Lcom/swiggy/locationplatform/centraladdressservice/v1/FoodOrdersCountWeekly;", "food_orders_count_in_weekly", "Lcom/swiggy/locationplatform/centraladdressservice/v1/InstamartOrdersCountDays;", "instamart_count_in_days", "Lcom/swiggy/locationplatform/centraladdressservice/v1/InstamartOrdersCountMonths;", "instamart_count_in_months", "Lcom/swiggy/locationplatform/centraladdressservice/v1/NotificationTimeStamps;", "notification_timestamps", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/locationplatform/centraladdressservice/v1/FoodOrdersCountDays;Lcom/swiggy/locationplatform/centraladdressservice/v1/FoodOrdersCountMonths;Lcom/swiggy/locationplatform/centraladdressservice/v1/FoodOrdersCountWeekly;Lcom/swiggy/locationplatform/centraladdressservice/v1/InstamartOrdersCountDays;Lcom/swiggy/locationplatform/centraladdressservice/v1/InstamartOrdersCountMonths;Lcom/swiggy/locationplatform/centraladdressservice/v1/NotificationTimeStamps;Lokio/ByteString;)V", "Lcom/swiggy/locationplatform/centraladdressservice/v1/FoodOrdersCountDays;", "getFood_orders_count_in_days", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/FoodOrdersCountDays;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/FoodOrdersCountMonths;", "getFood_orders_count_in_month", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/FoodOrdersCountMonths;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/FoodOrdersCountWeekly;", "getFood_orders_count_in_weekly", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/FoodOrdersCountWeekly;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/InstamartOrdersCountDays;", "getInstamart_count_in_days", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/InstamartOrdersCountDays;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/InstamartOrdersCountMonths;", "getInstamart_count_in_months", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/InstamartOrdersCountMonths;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/NotificationTimeStamps;", "getNotification_timestamps", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/NotificationTimeStamps;", "Ljava/util/List;", "getDi_pn_order_timestamps", "()Ljava/util/List;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CustomerEnrichmentBlock extends Message {

    @NotNull
    public static final ProtoAdapter<CustomerEnrichmentBlock> ADAPTER = new o(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CustomerEnrichmentBlock.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.CustomerEnrichmentBlock", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "diPnOrderTimestamps", label = WireField.Label.PACKED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<Long> di_pn_order_timestamps;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.FoodOrdersCountDays#ADAPTER", jsonName = "foodOrdersCountInDays", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final FoodOrdersCountDays food_orders_count_in_days;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.FoodOrdersCountMonths#ADAPTER", jsonName = "foodOrdersCountInMonth", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final FoodOrdersCountMonths food_orders_count_in_month;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.FoodOrdersCountWeekly#ADAPTER", jsonName = "foodOrdersCountInWeekly", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final FoodOrdersCountWeekly food_orders_count_in_weekly;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.InstamartOrdersCountDays#ADAPTER", jsonName = "instamartCountInDays", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final InstamartOrdersCountDays instamart_count_in_days;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.InstamartOrdersCountMonths#ADAPTER", jsonName = "instamartCountInMonths", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final InstamartOrdersCountMonths instamart_count_in_months;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.NotificationTimeStamps#ADAPTER", jsonName = "notificationTimestamps", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final NotificationTimeStamps notification_timestamps;

    public CustomerEnrichmentBlock(List list, FoodOrdersCountDays foodOrdersCountDays, FoodOrdersCountMonths foodOrdersCountMonths, FoodOrdersCountWeekly foodOrdersCountWeekly, InstamartOrdersCountDays instamartOrdersCountDays, InstamartOrdersCountMonths instamartOrdersCountMonths, NotificationTimeStamps notificationTimeStamps, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : foodOrdersCountDays, (i2 & 4) != 0 ? null : foodOrdersCountMonths, (i2 & 8) != 0 ? null : foodOrdersCountWeekly, (i2 & 16) != 0 ? null : instamartOrdersCountDays, (i2 & 32) != 0 ? null : instamartOrdersCountMonths, (i2 & 64) != 0 ? null : notificationTimeStamps, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static CustomerEnrichmentBlock a(CustomerEnrichmentBlock customerEnrichmentBlock, FoodOrdersCountDays foodOrdersCountDays, FoodOrdersCountMonths foodOrdersCountMonths, FoodOrdersCountWeekly foodOrdersCountWeekly, InstamartOrdersCountDays instamartOrdersCountDays, InstamartOrdersCountMonths instamartOrdersCountMonths, NotificationTimeStamps notificationTimeStamps, ByteString byteString) {
        List<Long> list = customerEnrichmentBlock.di_pn_order_timestamps;
        customerEnrichmentBlock.getClass();
        return new CustomerEnrichmentBlock(list, foodOrdersCountDays, foodOrdersCountMonths, foodOrdersCountWeekly, instamartOrdersCountDays, instamartOrdersCountMonths, notificationTimeStamps, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CustomerEnrichmentBlock)) {
            return false;
        }
        CustomerEnrichmentBlock customerEnrichmentBlock = (CustomerEnrichmentBlock) obj;
        return Intrinsics.e(unknownFields(), customerEnrichmentBlock.unknownFields()) && Intrinsics.e(this.di_pn_order_timestamps, customerEnrichmentBlock.di_pn_order_timestamps) && Intrinsics.e(this.food_orders_count_in_days, customerEnrichmentBlock.food_orders_count_in_days) && Intrinsics.e(this.food_orders_count_in_month, customerEnrichmentBlock.food_orders_count_in_month) && Intrinsics.e(this.food_orders_count_in_weekly, customerEnrichmentBlock.food_orders_count_in_weekly) && Intrinsics.e(this.instamart_count_in_days, customerEnrichmentBlock.instamart_count_in_days) && Intrinsics.e(this.instamart_count_in_months, customerEnrichmentBlock.instamart_count_in_months) && Intrinsics.e(this.notification_timestamps, customerEnrichmentBlock.notification_timestamps);
    }

    @NotNull
    public final List<Long> getDi_pn_order_timestamps() {
        return this.di_pn_order_timestamps;
    }

    public final FoodOrdersCountDays getFood_orders_count_in_days() {
        return this.food_orders_count_in_days;
    }

    public final FoodOrdersCountMonths getFood_orders_count_in_month() {
        return this.food_orders_count_in_month;
    }

    public final FoodOrdersCountWeekly getFood_orders_count_in_weekly() {
        return this.food_orders_count_in_weekly;
    }

    public final InstamartOrdersCountDays getInstamart_count_in_days() {
        return this.instamart_count_in_days;
    }

    public final InstamartOrdersCountMonths getInstamart_count_in_months() {
        return this.instamart_count_in_months;
    }

    public final NotificationTimeStamps getNotification_timestamps() {
        return this.notification_timestamps;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.di_pn_order_timestamps);
        FoodOrdersCountDays foodOrdersCountDays = this.food_orders_count_in_days;
        int iHashCode = (iD + (foodOrdersCountDays != null ? foodOrdersCountDays.hashCode() : 0)) * 37;
        FoodOrdersCountMonths foodOrdersCountMonths = this.food_orders_count_in_month;
        int iHashCode2 = (iHashCode + (foodOrdersCountMonths != null ? foodOrdersCountMonths.hashCode() : 0)) * 37;
        FoodOrdersCountWeekly foodOrdersCountWeekly = this.food_orders_count_in_weekly;
        int iHashCode3 = (iHashCode2 + (foodOrdersCountWeekly != null ? foodOrdersCountWeekly.hashCode() : 0)) * 37;
        InstamartOrdersCountDays instamartOrdersCountDays = this.instamart_count_in_days;
        int iHashCode4 = (iHashCode3 + (instamartOrdersCountDays != null ? instamartOrdersCountDays.hashCode() : 0)) * 37;
        InstamartOrdersCountMonths instamartOrdersCountMonths = this.instamart_count_in_months;
        int iHashCode5 = (iHashCode4 + (instamartOrdersCountMonths != null ? instamartOrdersCountMonths.hashCode() : 0)) * 37;
        NotificationTimeStamps notificationTimeStamps = this.notification_timestamps;
        int iHashCode6 = iHashCode5 + (notificationTimeStamps != null ? notificationTimeStamps.hashCode() : 0);
        this.hashCode = iHashCode6;
        return iHashCode6;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (!this.di_pn_order_timestamps.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("di_pn_order_timestamps=", arrayList, this.di_pn_order_timestamps);
        }
        FoodOrdersCountDays foodOrdersCountDays = this.food_orders_count_in_days;
        if (foodOrdersCountDays != null) {
            arrayList.add("food_orders_count_in_days=" + foodOrdersCountDays);
        }
        FoodOrdersCountMonths foodOrdersCountMonths = this.food_orders_count_in_month;
        if (foodOrdersCountMonths != null) {
            arrayList.add("food_orders_count_in_month=" + foodOrdersCountMonths);
        }
        FoodOrdersCountWeekly foodOrdersCountWeekly = this.food_orders_count_in_weekly;
        if (foodOrdersCountWeekly != null) {
            arrayList.add("food_orders_count_in_weekly=" + foodOrdersCountWeekly);
        }
        InstamartOrdersCountDays instamartOrdersCountDays = this.instamart_count_in_days;
        if (instamartOrdersCountDays != null) {
            arrayList.add("instamart_count_in_days=" + instamartOrdersCountDays);
        }
        InstamartOrdersCountMonths instamartOrdersCountMonths = this.instamart_count_in_months;
        if (instamartOrdersCountMonths != null) {
            arrayList.add("instamart_count_in_months=" + instamartOrdersCountMonths);
        }
        NotificationTimeStamps notificationTimeStamps = this.notification_timestamps;
        if (notificationTimeStamps != null) {
            arrayList.add("notification_timestamps=" + notificationTimeStamps);
        }
        return CollectionsKt.b0(arrayList, ", ", "CustomerEnrichmentBlock{", "}", null, 56);
    }

    public CustomerEnrichmentBlock() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public CustomerEnrichmentBlock(@NotNull List<Long> list, FoodOrdersCountDays foodOrdersCountDays, FoodOrdersCountMonths foodOrdersCountMonths, FoodOrdersCountWeekly foodOrdersCountWeekly, InstamartOrdersCountDays instamartOrdersCountDays, InstamartOrdersCountMonths instamartOrdersCountMonths, NotificationTimeStamps notificationTimeStamps, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.food_orders_count_in_days = foodOrdersCountDays;
        this.food_orders_count_in_month = foodOrdersCountMonths;
        this.food_orders_count_in_weekly = foodOrdersCountWeekly;
        this.instamart_count_in_days = instamartOrdersCountDays;
        this.instamart_count_in_months = instamartOrdersCountMonths;
        this.notification_timestamps = notificationTimeStamps;
        this.di_pn_order_timestamps = Internal.immutableCopyOf("di_pn_order_timestamps", list);
    }
}
