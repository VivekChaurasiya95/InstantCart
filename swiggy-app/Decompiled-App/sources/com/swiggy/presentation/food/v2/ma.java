package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ma extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        RestaurantSla.NonServiceableReason nonServiceableReason;
        RestaurantSla.RainMode rainMode;
        RestaurantSla.LongDistance longDistance;
        RestaurantSla.NonServiceableReason.NON_SERVICEABLE_REASON_INVALID non_serviceable_reason_invalid = RestaurantSla.NonServiceableReason.NON_SERVICEABLE_REASON_INVALID.INSTANCE;
        RestaurantSla.RainMode.RAIN_MODE_INVALID rain_mode_invalid = RestaurantSla.RainMode.RAIN_MODE_INVALID.INSTANCE;
        RestaurantSla.LongDistance.LONG_DISTANCE_INVALID long_distance_invalid = RestaurantSla.LongDistance.LONG_DISTANCE_INVALID.INSTANCE;
        RestaurantSla.IconType.ICON_TYPE_INVALID icon_type_invalid = RestaurantSla.IconType.ICON_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        int iIntValue4 = 0;
        float fFloatValue = 0.0f;
        float fFloatValue2 = 0.0f;
        Surge surgeDecode = null;
        RestaurantSla.IconType iconTypeDecode = icon_type_invalid;
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        RestaurantSla.LongDistance longDistanceDecode = long_distance_invalid;
        RestaurantSla.RainMode rainModeDecode = rain_mode_invalid;
        RestaurantSla.NonServiceableReason nonServiceableReasonDecode = non_serviceable_reason_invalid;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RestaurantSla(strDecode2, iIntValue, iIntValue2, iIntValue3, fFloatValue, zBooleanValue, strDecode3, fFloatValue2, nonServiceableReasonDecode, rainModeDecode, longDistanceDecode, zBooleanValue2, zBooleanValue3, surgeDecode, iIntValue4, strDecode4, strDecode, iconTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 3:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 4:
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 5:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 6:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 7:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    fFloatValue2 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 9:
                    nonServiceableReason = nonServiceableReasonDecode;
                    rainMode = rainModeDecode;
                    longDistance = longDistanceDecode;
                    try {
                        nonServiceableReasonDecode = RestaurantSla.NonServiceableReason.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        nonServiceableReasonDecode = nonServiceableReason;
                    }
                    rainModeDecode = rainMode;
                    longDistanceDecode = longDistance;
                    break;
                case 10:
                    nonServiceableReason = nonServiceableReasonDecode;
                    rainMode = rainModeDecode;
                    longDistance = longDistanceDecode;
                    try {
                        nonServiceableReasonDecode = nonServiceableReason;
                        rainModeDecode = RestaurantSla.RainMode.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        nonServiceableReasonDecode = nonServiceableReason;
                        rainModeDecode = rainMode;
                    }
                    longDistanceDecode = longDistance;
                    break;
                case 11:
                    nonServiceableReason = nonServiceableReasonDecode;
                    rainMode = rainModeDecode;
                    longDistance = longDistanceDecode;
                    try {
                        nonServiceableReasonDecode = nonServiceableReason;
                        longDistanceDecode = RestaurantSla.LongDistance.ADAPTER.decode(protoReader);
                        rainModeDecode = rainMode;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                        nonServiceableReasonDecode = nonServiceableReason;
                        rainModeDecode = rainMode;
                        longDistanceDecode = longDistance;
                    }
                    break;
                case 12:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 13:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 14:
                    surgeDecode = Surge.ADAPTER.decode(protoReader);
                    break;
                case 15:
                    iIntValue4 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 16:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 17:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 18:
                    try {
                        iconTypeDecode = RestaurantSla.IconType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e5) {
                        nonServiceableReason = nonServiceableReasonDecode;
                        rainMode = rainModeDecode;
                        longDistance = longDistanceDecode;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e5.value));
                        nonServiceableReasonDecode = nonServiceableReason;
                        rainModeDecode = rainMode;
                        longDistanceDecode = longDistance;
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    nonServiceableReason = nonServiceableReasonDecode;
                    rainMode = rainModeDecode;
                    longDistance = longDistanceDecode;
                    nonServiceableReasonDecode = nonServiceableReason;
                    rainModeDecode = rainMode;
                    longDistanceDecode = longDistance;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RestaurantSla restaurantSla = (RestaurantSla) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!Intrinsics.e(restaurantSla.getRestaurant_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, restaurantSla.getRestaurant_id());
        }
        if (restaurantSla.getDelivery_time() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(restaurantSla.getDelivery_time()));
        }
        if (restaurantSla.getMin_delivery_time() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(restaurantSla.getMin_delivery_time()));
        }
        if (restaurantSla.getMax_delivery_time() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(restaurantSla.getMax_delivery_time()));
        }
        if (!Float.valueOf(restaurantSla.getLast_mile_travel()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 5, Float.valueOf(restaurantSla.getLast_mile_travel()));
        }
        if (restaurantSla.getThirty_min_or_free()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(restaurantSla.getThirty_min_or_free()));
        }
        if (!Intrinsics.e(restaurantSla.getServiceability(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, restaurantSla.getServiceability());
        }
        if (!Float.valueOf(restaurantSla.getStress_factor()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 8, Float.valueOf(restaurantSla.getStress_factor()));
        }
        if (!Intrinsics.e(restaurantSla.getNon_serviceable_reason(), RestaurantSla.NonServiceableReason.NON_SERVICEABLE_REASON_INVALID.INSTANCE)) {
            RestaurantSla.NonServiceableReason.ADAPTER.encodeWithTag(protoWriter, 9, restaurantSla.getNon_serviceable_reason());
        }
        if (!Intrinsics.e(restaurantSla.getRain_mode(), RestaurantSla.RainMode.RAIN_MODE_INVALID.INSTANCE)) {
            RestaurantSla.RainMode.ADAPTER.encodeWithTag(protoWriter, 10, restaurantSla.getRain_mode());
        }
        if (!Intrinsics.e(restaurantSla.getLong_distance(), RestaurantSla.LongDistance.LONG_DISTANCE_INVALID.INSTANCE)) {
            RestaurantSla.LongDistance.ADAPTER.encodeWithTag(protoWriter, 11, restaurantSla.getLong_distance());
        }
        if (restaurantSla.getPreferential_service()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 12, Boolean.valueOf(restaurantSla.getPreferential_service()));
        }
        if (restaurantSla.getBatchable()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 13, Boolean.valueOf(restaurantSla.getBatchable()));
        }
        if (restaurantSla.getSurge() != null) {
            Surge.ADAPTER.encodeWithTag(protoWriter, 14, restaurantSla.getSurge());
        }
        if (restaurantSla.getZone_id() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 15, Integer.valueOf(restaurantSla.getZone_id()));
        }
        if (!Intrinsics.e(restaurantSla.getSla_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 16, restaurantSla.getSla_string());
        }
        if (!Intrinsics.e(restaurantSla.getLast_mile_travel_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 17, restaurantSla.getLast_mile_travel_string());
        }
        if (!Intrinsics.e(restaurantSla.getIcon_type(), RestaurantSla.IconType.ICON_TYPE_INVALID.INSTANCE)) {
            RestaurantSla.IconType.ADAPTER.encodeWithTag(protoWriter, 18, restaurantSla.getIcon_type());
        }
        protoWriter.writeBytes(restaurantSla.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantSla restaurantSla = (RestaurantSla) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        int iE = restaurantSla.unknownFields().e();
        if (!Intrinsics.e(restaurantSla.getRestaurant_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, restaurantSla.getRestaurant_id());
        }
        if (restaurantSla.getDelivery_time() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(restaurantSla.getDelivery_time()));
        }
        if (restaurantSla.getMin_delivery_time() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(restaurantSla.getMin_delivery_time()));
        }
        if (restaurantSla.getMax_delivery_time() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(restaurantSla.getMax_delivery_time()));
        }
        if (!Float.valueOf(restaurantSla.getLast_mile_travel()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(5, Float.valueOf(restaurantSla.getLast_mile_travel()));
        }
        if (restaurantSla.getThirty_min_or_free()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(restaurantSla.getThirty_min_or_free()));
        }
        if (!Intrinsics.e(restaurantSla.getServiceability(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, restaurantSla.getServiceability());
        }
        if (!Float.valueOf(restaurantSla.getStress_factor()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(8, Float.valueOf(restaurantSla.getStress_factor()));
        }
        if (!Intrinsics.e(restaurantSla.getNon_serviceable_reason(), RestaurantSla.NonServiceableReason.NON_SERVICEABLE_REASON_INVALID.INSTANCE)) {
            iE += RestaurantSla.NonServiceableReason.ADAPTER.encodedSizeWithTag(9, restaurantSla.getNon_serviceable_reason());
        }
        if (!Intrinsics.e(restaurantSla.getRain_mode(), RestaurantSla.RainMode.RAIN_MODE_INVALID.INSTANCE)) {
            iE += RestaurantSla.RainMode.ADAPTER.encodedSizeWithTag(10, restaurantSla.getRain_mode());
        }
        if (!Intrinsics.e(restaurantSla.getLong_distance(), RestaurantSla.LongDistance.LONG_DISTANCE_INVALID.INSTANCE)) {
            iE += RestaurantSla.LongDistance.ADAPTER.encodedSizeWithTag(11, restaurantSla.getLong_distance());
        }
        if (restaurantSla.getPreferential_service()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(12, Boolean.valueOf(restaurantSla.getPreferential_service()));
        }
        if (restaurantSla.getBatchable()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(13, Boolean.valueOf(restaurantSla.getBatchable()));
        }
        if (restaurantSla.getSurge() != null) {
            iE += Surge.ADAPTER.encodedSizeWithTag(14, restaurantSla.getSurge());
        }
        if (restaurantSla.getZone_id() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(15, Integer.valueOf(restaurantSla.getZone_id()));
        }
        if (!Intrinsics.e(restaurantSla.getSla_string(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(16, restaurantSla.getSla_string());
        }
        if (!Intrinsics.e(restaurantSla.getLast_mile_travel_string(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(17, restaurantSla.getLast_mile_travel_string());
        }
        return !Intrinsics.e(restaurantSla.getIcon_type(), RestaurantSla.IconType.ICON_TYPE_INVALID.INSTANCE) ? RestaurantSla.IconType.ADAPTER.encodedSizeWithTag(18, restaurantSla.getIcon_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RestaurantSla restaurantSla = (RestaurantSla) obj;
        Surge surge = restaurantSla.getSurge();
        return RestaurantSla.a(restaurantSla, surge != null ? Surge.ADAPTER.redact(surge) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantSla restaurantSla = (RestaurantSla) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        reverseProtoWriter.writeBytes(restaurantSla.unknownFields());
        if (!Intrinsics.e(restaurantSla.getIcon_type(), RestaurantSla.IconType.ICON_TYPE_INVALID.INSTANCE)) {
            RestaurantSla.IconType.ADAPTER.encodeWithTag(reverseProtoWriter, 18, restaurantSla.getIcon_type());
        }
        if (!Intrinsics.e(restaurantSla.getLast_mile_travel_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 17, restaurantSla.getLast_mile_travel_string());
        }
        if (!Intrinsics.e(restaurantSla.getSla_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 16, restaurantSla.getSla_string());
        }
        if (restaurantSla.getZone_id() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 15, Integer.valueOf(restaurantSla.getZone_id()));
        }
        if (restaurantSla.getSurge() != null) {
            Surge.ADAPTER.encodeWithTag(reverseProtoWriter, 14, restaurantSla.getSurge());
        }
        if (restaurantSla.getBatchable()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 13, Boolean.valueOf(restaurantSla.getBatchable()));
        }
        if (restaurantSla.getPreferential_service()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 12, Boolean.valueOf(restaurantSla.getPreferential_service()));
        }
        if (!Intrinsics.e(restaurantSla.getLong_distance(), RestaurantSla.LongDistance.LONG_DISTANCE_INVALID.INSTANCE)) {
            RestaurantSla.LongDistance.ADAPTER.encodeWithTag(reverseProtoWriter, 11, restaurantSla.getLong_distance());
        }
        if (!Intrinsics.e(restaurantSla.getRain_mode(), RestaurantSla.RainMode.RAIN_MODE_INVALID.INSTANCE)) {
            RestaurantSla.RainMode.ADAPTER.encodeWithTag(reverseProtoWriter, 10, restaurantSla.getRain_mode());
        }
        if (!Intrinsics.e(restaurantSla.getNon_serviceable_reason(), RestaurantSla.NonServiceableReason.NON_SERVICEABLE_REASON_INVALID.INSTANCE)) {
            RestaurantSla.NonServiceableReason.ADAPTER.encodeWithTag(reverseProtoWriter, 9, restaurantSla.getNon_serviceable_reason());
        }
        if (!Float.valueOf(restaurantSla.getStress_factor()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 8, Float.valueOf(restaurantSla.getStress_factor()));
        }
        if (!Intrinsics.e(restaurantSla.getServiceability(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, restaurantSla.getServiceability());
        }
        if (restaurantSla.getThirty_min_or_free()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(restaurantSla.getThirty_min_or_free()));
        }
        if (!Float.valueOf(restaurantSla.getLast_mile_travel()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 5, Float.valueOf(restaurantSla.getLast_mile_travel()));
        }
        if (restaurantSla.getMax_delivery_time() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(restaurantSla.getMax_delivery_time()));
        }
        if (restaurantSla.getMin_delivery_time() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(restaurantSla.getMin_delivery_time()));
        }
        if (restaurantSla.getDelivery_time() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(restaurantSla.getDelivery_time()));
        }
        if (Intrinsics.e(restaurantSla.getRestaurant_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, restaurantSla.getRestaurant_id());
    }
}
