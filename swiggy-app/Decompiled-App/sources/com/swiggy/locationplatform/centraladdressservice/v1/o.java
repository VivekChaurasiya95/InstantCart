package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class o extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        List arrayList = null;
        FoodOrdersCountDays foodOrdersCountDaysDecode = null;
        FoodOrdersCountMonths foodOrdersCountMonthsDecode = null;
        FoodOrdersCountWeekly foodOrdersCountWeeklyDecode = null;
        InstamartOrdersCountDays instamartOrdersCountDaysDecode = null;
        InstamartOrdersCountMonths instamartOrdersCountMonthsDecode = null;
        NotificationTimeStamps notificationTimeStampsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                ByteString byteStringEndMessageAndGetUnknownFields = protoReader.endMessageAndGetUnknownFields(jBeginMessage);
                if (arrayList == null) {
                    arrayList = EmptyList.f87280a;
                }
                return new CustomerEnrichmentBlock(arrayList, foodOrdersCountDaysDecode, foodOrdersCountMonthsDecode, foodOrdersCountWeeklyDecode, instamartOrdersCountDaysDecode, instamartOrdersCountMonthsDecode, notificationTimeStampsDecode, byteStringEndMessageAndGetUnknownFields);
            }
            switch (iNextTag) {
                case 1:
                    if (arrayList == null) {
                        long jNextFieldMinLengthInBytes = protoReader.nextFieldMinLengthInBytes();
                        if (jNextFieldMinLengthInBytes > 2147483647L) {
                            jNextFieldMinLengthInBytes = 2147483647L;
                        }
                        arrayList = new ArrayList((int) jNextFieldMinLengthInBytes);
                    }
                    arrayList.add(ProtoAdapter.INT64.decode(protoReader));
                    break;
                case 2:
                    foodOrdersCountDaysDecode = FoodOrdersCountDays.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    foodOrdersCountMonthsDecode = FoodOrdersCountMonths.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    foodOrdersCountWeeklyDecode = FoodOrdersCountWeekly.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    instamartOrdersCountDaysDecode = InstamartOrdersCountDays.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    instamartOrdersCountMonthsDecode = InstamartOrdersCountMonths.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    notificationTimeStampsDecode = NotificationTimeStamps.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CustomerEnrichmentBlock customerEnrichmentBlock = (CustomerEnrichmentBlock) obj;
        ProtoAdapter.INT64.asPacked().encodeWithTag(protoWriter, 1, customerEnrichmentBlock.getDi_pn_order_timestamps());
        if (customerEnrichmentBlock.getFood_orders_count_in_days() != null) {
            FoodOrdersCountDays.ADAPTER.encodeWithTag(protoWriter, 2, customerEnrichmentBlock.getFood_orders_count_in_days());
        }
        if (customerEnrichmentBlock.getFood_orders_count_in_month() != null) {
            FoodOrdersCountMonths.ADAPTER.encodeWithTag(protoWriter, 3, customerEnrichmentBlock.getFood_orders_count_in_month());
        }
        if (customerEnrichmentBlock.getFood_orders_count_in_weekly() != null) {
            FoodOrdersCountWeekly.ADAPTER.encodeWithTag(protoWriter, 4, customerEnrichmentBlock.getFood_orders_count_in_weekly());
        }
        if (customerEnrichmentBlock.getInstamart_count_in_days() != null) {
            InstamartOrdersCountDays.ADAPTER.encodeWithTag(protoWriter, 5, customerEnrichmentBlock.getInstamart_count_in_days());
        }
        if (customerEnrichmentBlock.getInstamart_count_in_months() != null) {
            InstamartOrdersCountMonths.ADAPTER.encodeWithTag(protoWriter, 6, customerEnrichmentBlock.getInstamart_count_in_months());
        }
        if (customerEnrichmentBlock.getNotification_timestamps() != null) {
            NotificationTimeStamps.ADAPTER.encodeWithTag(protoWriter, 7, customerEnrichmentBlock.getNotification_timestamps());
        }
        protoWriter.writeBytes(customerEnrichmentBlock.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CustomerEnrichmentBlock customerEnrichmentBlock = (CustomerEnrichmentBlock) obj;
        int iEncodedSizeWithTag = ProtoAdapter.INT64.asPacked().encodedSizeWithTag(1, customerEnrichmentBlock.getDi_pn_order_timestamps()) + customerEnrichmentBlock.unknownFields().e();
        if (customerEnrichmentBlock.getFood_orders_count_in_days() != null) {
            iEncodedSizeWithTag += FoodOrdersCountDays.ADAPTER.encodedSizeWithTag(2, customerEnrichmentBlock.getFood_orders_count_in_days());
        }
        if (customerEnrichmentBlock.getFood_orders_count_in_month() != null) {
            iEncodedSizeWithTag += FoodOrdersCountMonths.ADAPTER.encodedSizeWithTag(3, customerEnrichmentBlock.getFood_orders_count_in_month());
        }
        if (customerEnrichmentBlock.getFood_orders_count_in_weekly() != null) {
            iEncodedSizeWithTag += FoodOrdersCountWeekly.ADAPTER.encodedSizeWithTag(4, customerEnrichmentBlock.getFood_orders_count_in_weekly());
        }
        if (customerEnrichmentBlock.getInstamart_count_in_days() != null) {
            iEncodedSizeWithTag += InstamartOrdersCountDays.ADAPTER.encodedSizeWithTag(5, customerEnrichmentBlock.getInstamart_count_in_days());
        }
        if (customerEnrichmentBlock.getInstamart_count_in_months() != null) {
            iEncodedSizeWithTag += InstamartOrdersCountMonths.ADAPTER.encodedSizeWithTag(6, customerEnrichmentBlock.getInstamart_count_in_months());
        }
        return customerEnrichmentBlock.getNotification_timestamps() != null ? NotificationTimeStamps.ADAPTER.encodedSizeWithTag(7, customerEnrichmentBlock.getNotification_timestamps()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CustomerEnrichmentBlock customerEnrichmentBlock = (CustomerEnrichmentBlock) obj;
        FoodOrdersCountDays food_orders_count_in_days = customerEnrichmentBlock.getFood_orders_count_in_days();
        FoodOrdersCountDays foodOrdersCountDaysRedact = food_orders_count_in_days != null ? FoodOrdersCountDays.ADAPTER.redact(food_orders_count_in_days) : null;
        FoodOrdersCountMonths food_orders_count_in_month = customerEnrichmentBlock.getFood_orders_count_in_month();
        FoodOrdersCountMonths foodOrdersCountMonthsRedact = food_orders_count_in_month != null ? FoodOrdersCountMonths.ADAPTER.redact(food_orders_count_in_month) : null;
        FoodOrdersCountWeekly food_orders_count_in_weekly = customerEnrichmentBlock.getFood_orders_count_in_weekly();
        FoodOrdersCountWeekly foodOrdersCountWeeklyRedact = food_orders_count_in_weekly != null ? FoodOrdersCountWeekly.ADAPTER.redact(food_orders_count_in_weekly) : null;
        InstamartOrdersCountDays instamart_count_in_days = customerEnrichmentBlock.getInstamart_count_in_days();
        InstamartOrdersCountDays instamartOrdersCountDaysRedact = instamart_count_in_days != null ? InstamartOrdersCountDays.ADAPTER.redact(instamart_count_in_days) : null;
        InstamartOrdersCountMonths instamart_count_in_months = customerEnrichmentBlock.getInstamart_count_in_months();
        InstamartOrdersCountMonths instamartOrdersCountMonthsRedact = instamart_count_in_months != null ? InstamartOrdersCountMonths.ADAPTER.redact(instamart_count_in_months) : null;
        NotificationTimeStamps notification_timestamps = customerEnrichmentBlock.getNotification_timestamps();
        return CustomerEnrichmentBlock.a(customerEnrichmentBlock, foodOrdersCountDaysRedact, foodOrdersCountMonthsRedact, foodOrdersCountWeeklyRedact, instamartOrdersCountDaysRedact, instamartOrdersCountMonthsRedact, notification_timestamps != null ? NotificationTimeStamps.ADAPTER.redact(notification_timestamps) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CustomerEnrichmentBlock customerEnrichmentBlock = (CustomerEnrichmentBlock) obj;
        reverseProtoWriter.writeBytes(customerEnrichmentBlock.unknownFields());
        if (customerEnrichmentBlock.getNotification_timestamps() != null) {
            NotificationTimeStamps.ADAPTER.encodeWithTag(reverseProtoWriter, 7, customerEnrichmentBlock.getNotification_timestamps());
        }
        if (customerEnrichmentBlock.getInstamart_count_in_months() != null) {
            InstamartOrdersCountMonths.ADAPTER.encodeWithTag(reverseProtoWriter, 6, customerEnrichmentBlock.getInstamart_count_in_months());
        }
        if (customerEnrichmentBlock.getInstamart_count_in_days() != null) {
            InstamartOrdersCountDays.ADAPTER.encodeWithTag(reverseProtoWriter, 5, customerEnrichmentBlock.getInstamart_count_in_days());
        }
        if (customerEnrichmentBlock.getFood_orders_count_in_weekly() != null) {
            FoodOrdersCountWeekly.ADAPTER.encodeWithTag(reverseProtoWriter, 4, customerEnrichmentBlock.getFood_orders_count_in_weekly());
        }
        if (customerEnrichmentBlock.getFood_orders_count_in_month() != null) {
            FoodOrdersCountMonths.ADAPTER.encodeWithTag(reverseProtoWriter, 3, customerEnrichmentBlock.getFood_orders_count_in_month());
        }
        if (customerEnrichmentBlock.getFood_orders_count_in_days() != null) {
            FoodOrdersCountDays.ADAPTER.encodeWithTag(reverseProtoWriter, 2, customerEnrichmentBlock.getFood_orders_count_in_days());
        }
        ProtoAdapter.INT64.asPacked().encodeWithTag(reverseProtoWriter, 1, customerEnrichmentBlock.getDi_pn_order_timestamps());
    }
}
