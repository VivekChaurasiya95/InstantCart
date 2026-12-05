package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class le extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f26829a;

    public le(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.gandalf.widgets.v2.MealItem", syntax, (Object) null, "swiggy/gandalf/widgets/v2/order_details.proto");
        this.f26829a = LazyKt.lazy(new com.swiggy.android.dw.schema.properties.a8(16));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        long jLongValue = 0;
        long jLongValue2 = 0;
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        String strDecode9 = strDecode8;
        String strDecode10 = strDecode9;
        String strDecode11 = strDecode10;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str = strDecode9;
            if (iNextTag == -1) {
                return new MealItem(strDecode8, jLongValue, str, strDecode10, strDecode11, iIntValue, strDecode, strDecode2, strDecode3, strDecode4, iIntValue2, iIntValue3, strDecode5, arrayList, jLongValue2, strDecode6, linkedHashMap, strDecode7, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    break;
                case 3:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 4:
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode11 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 7:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 10:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 11:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 12:
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 13:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 14:
                    arrayList.add(MealGroup.ADAPTER.decode(protoReader));
                    break;
                case 15:
                    jLongValue2 = ProtoAdapter.INT64.decode(protoReader).longValue();
                    break;
                case 16:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 17:
                    linkedHashMap.putAll((Map) ((ProtoAdapter) this.f26829a.getF87262a()).decode(protoReader));
                    break;
                case 18:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode9 = str;
                    continue;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
            strDecode9 = str;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MealItem mealItem = (MealItem) obj;
        if (!Intrinsics.e(mealItem.getMeal_key(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, mealItem.getMeal_key());
        }
        if (mealItem.getMeal_id() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(mealItem.getMeal_id()));
        }
        if (!Intrinsics.e(mealItem.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, mealItem.getName());
        }
        if (!Intrinsics.e(mealItem.getMeal_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, mealItem.getMeal_description());
        }
        if (!Intrinsics.e(mealItem.getMeal_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, mealItem.getMeal_type());
        }
        if (mealItem.getQuantity() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(mealItem.getQuantity()));
        }
        if (!Intrinsics.e(mealItem.getSubtotal(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, mealItem.getSubtotal());
        }
        if (!Intrinsics.e(mealItem.getSubtotal_trade_discount(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, mealItem.getSubtotal_trade_discount());
        }
        if (!Intrinsics.e(mealItem.getPacking_charge(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, mealItem.getPacking_charge());
        }
        if (!Intrinsics.e(mealItem.getTotal(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, mealItem.getTotal());
        }
        if (mealItem.getIs_veg() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 11, Integer.valueOf(mealItem.getIs_veg()));
        }
        if (mealItem.getIn_stock() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 12, Integer.valueOf(mealItem.getIn_stock()));
        }
        if (!Intrinsics.e(mealItem.getReward_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, mealItem.getReward_type());
        }
        MealGroup.ADAPTER.asRepeated().encodeWithTag(protoWriter, 14, mealItem.getGroups());
        if (mealItem.getAdded_by_user_id() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 15, Long.valueOf(mealItem.getAdded_by_user_id()));
        }
        if (!Intrinsics.e(mealItem.getAdded_by_user_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 16, mealItem.getAdded_by_user_name());
        }
        ((ProtoAdapter) this.f26829a.getF87262a()).encodeWithTag(protoWriter, 17, mealItem.getGroup_user_meal_map());
        if (!Intrinsics.e(mealItem.getExternal_meal_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 18, mealItem.getExternal_meal_id());
        }
        protoWriter.writeBytes(mealItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MealItem mealItem = (MealItem) obj;
        int iE = mealItem.unknownFields().e();
        if (!Intrinsics.e(mealItem.getMeal_key(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, mealItem.getMeal_key());
        }
        if (mealItem.getMeal_id() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(mealItem.getMeal_id()));
        }
        if (!Intrinsics.e(mealItem.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, mealItem.getName());
        }
        if (!Intrinsics.e(mealItem.getMeal_description(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, mealItem.getMeal_description());
        }
        if (!Intrinsics.e(mealItem.getMeal_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, mealItem.getMeal_type());
        }
        if (mealItem.getQuantity() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(mealItem.getQuantity()));
        }
        if (!Intrinsics.e(mealItem.getSubtotal(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, mealItem.getSubtotal());
        }
        if (!Intrinsics.e(mealItem.getSubtotal_trade_discount(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, mealItem.getSubtotal_trade_discount());
        }
        if (!Intrinsics.e(mealItem.getPacking_charge(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, mealItem.getPacking_charge());
        }
        if (!Intrinsics.e(mealItem.getTotal(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, mealItem.getTotal());
        }
        if (mealItem.getIs_veg() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(11, Integer.valueOf(mealItem.getIs_veg()));
        }
        if (mealItem.getIn_stock() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(12, Integer.valueOf(mealItem.getIn_stock()));
        }
        if (!Intrinsics.e(mealItem.getReward_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(13, mealItem.getReward_type());
        }
        int iEncodedSizeWithTag = MealGroup.ADAPTER.asRepeated().encodedSizeWithTag(14, mealItem.getGroups()) + iE;
        if (mealItem.getAdded_by_user_id() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT64.encodedSizeWithTag(15, Long.valueOf(mealItem.getAdded_by_user_id()));
        }
        if (!Intrinsics.e(mealItem.getAdded_by_user_name(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(16, mealItem.getAdded_by_user_name());
        }
        int iEncodedSizeWithTag2 = ((ProtoAdapter) this.f26829a.getF87262a()).encodedSizeWithTag(17, mealItem.getGroup_user_meal_map()) + iEncodedSizeWithTag;
        return !Intrinsics.e(mealItem.getExternal_meal_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(18, mealItem.getExternal_meal_id()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MealItem mealItem = (MealItem) obj;
        return MealItem.a(mealItem, Internal.m256redactElements(mealItem.getGroups(), MealGroup.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MealItem mealItem = (MealItem) obj;
        reverseProtoWriter.writeBytes(mealItem.unknownFields());
        if (!Intrinsics.e(mealItem.getExternal_meal_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 18, mealItem.getExternal_meal_id());
        }
        ((ProtoAdapter) this.f26829a.getF87262a()).encodeWithTag(reverseProtoWriter, 17, mealItem.getGroup_user_meal_map());
        if (!Intrinsics.e(mealItem.getAdded_by_user_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 16, mealItem.getAdded_by_user_name());
        }
        if (mealItem.getAdded_by_user_id() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 15, Long.valueOf(mealItem.getAdded_by_user_id()));
        }
        MealGroup.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 14, mealItem.getGroups());
        if (!Intrinsics.e(mealItem.getReward_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, mealItem.getReward_type());
        }
        if (mealItem.getIn_stock() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 12, Integer.valueOf(mealItem.getIn_stock()));
        }
        if (mealItem.getIs_veg() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 11, Integer.valueOf(mealItem.getIs_veg()));
        }
        if (!Intrinsics.e(mealItem.getTotal(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, mealItem.getTotal());
        }
        if (!Intrinsics.e(mealItem.getPacking_charge(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, mealItem.getPacking_charge());
        }
        if (!Intrinsics.e(mealItem.getSubtotal_trade_discount(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, mealItem.getSubtotal_trade_discount());
        }
        if (!Intrinsics.e(mealItem.getSubtotal(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, mealItem.getSubtotal());
        }
        if (mealItem.getQuantity() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(mealItem.getQuantity()));
        }
        if (!Intrinsics.e(mealItem.getMeal_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, mealItem.getMeal_type());
        }
        if (!Intrinsics.e(mealItem.getMeal_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, mealItem.getMeal_description());
        }
        if (!Intrinsics.e(mealItem.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, mealItem.getName());
        }
        if (mealItem.getMeal_id() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 2, Long.valueOf(mealItem.getMeal_id()));
        }
        if (Intrinsics.e(mealItem.getMeal_key(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, mealItem.getMeal_key());
    }
}
