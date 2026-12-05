package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        DishAttribute dishAttributeDecode = null;
        float fFloatValue = 0.0f;
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        int iIntValue4 = 0;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AddonChoiceStaticInfo(strDecode, strDecode2, fFloatValue, iIntValue, iIntValue2, iIntValue3, iIntValue4, dishAttributeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 4:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 5:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 6:
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 7:
                    iIntValue4 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 8:
                    dishAttributeDecode = DishAttribute.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AddonChoiceStaticInfo addonChoiceStaticInfo = (AddonChoiceStaticInfo) obj;
        if (!Intrinsics.e(addonChoiceStaticInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, addonChoiceStaticInfo.getId());
        }
        if (!Intrinsics.e(addonChoiceStaticInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, addonChoiceStaticInfo.getName());
        }
        if (!Float.valueOf(addonChoiceStaticInfo.getPrice()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, Float.valueOf(addonChoiceStaticInfo.getPrice()));
        }
        if (addonChoiceStaticInfo.getIn_stock() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(addonChoiceStaticInfo.getIn_stock()));
        }
        if (addonChoiceStaticInfo.getIs_veg() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(addonChoiceStaticInfo.getIs_veg()));
        }
        if (addonChoiceStaticInfo.getIs_enabled() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(addonChoiceStaticInfo.getIs_enabled()));
        }
        if (addonChoiceStaticInfo.getIs_selected() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, Integer.valueOf(addonChoiceStaticInfo.getIs_selected()));
        }
        if (addonChoiceStaticInfo.getItem_attribute() != null) {
            DishAttribute.ADAPTER.encodeWithTag(protoWriter, 8, addonChoiceStaticInfo.getItem_attribute());
        }
        protoWriter.writeBytes(addonChoiceStaticInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AddonChoiceStaticInfo addonChoiceStaticInfo = (AddonChoiceStaticInfo) obj;
        int iE = addonChoiceStaticInfo.unknownFields().e();
        if (!Intrinsics.e(addonChoiceStaticInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, addonChoiceStaticInfo.getId());
        }
        if (!Intrinsics.e(addonChoiceStaticInfo.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, addonChoiceStaticInfo.getName());
        }
        if (!Float.valueOf(addonChoiceStaticInfo.getPrice()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(3, Float.valueOf(addonChoiceStaticInfo.getPrice()));
        }
        if (addonChoiceStaticInfo.getIn_stock() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(addonChoiceStaticInfo.getIn_stock()));
        }
        if (addonChoiceStaticInfo.getIs_veg() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(addonChoiceStaticInfo.getIs_veg()));
        }
        if (addonChoiceStaticInfo.getIs_enabled() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(addonChoiceStaticInfo.getIs_enabled()));
        }
        if (addonChoiceStaticInfo.getIs_selected() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(7, Integer.valueOf(addonChoiceStaticInfo.getIs_selected()));
        }
        return addonChoiceStaticInfo.getItem_attribute() != null ? DishAttribute.ADAPTER.encodedSizeWithTag(8, addonChoiceStaticInfo.getItem_attribute()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AddonChoiceStaticInfo addonChoiceStaticInfo = (AddonChoiceStaticInfo) obj;
        DishAttribute item_attribute = addonChoiceStaticInfo.getItem_attribute();
        return AddonChoiceStaticInfo.a(addonChoiceStaticInfo, item_attribute != null ? DishAttribute.ADAPTER.redact(item_attribute) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AddonChoiceStaticInfo addonChoiceStaticInfo = (AddonChoiceStaticInfo) obj;
        reverseProtoWriter.writeBytes(addonChoiceStaticInfo.unknownFields());
        if (addonChoiceStaticInfo.getItem_attribute() != null) {
            DishAttribute.ADAPTER.encodeWithTag(reverseProtoWriter, 8, addonChoiceStaticInfo.getItem_attribute());
        }
        if (addonChoiceStaticInfo.getIs_selected() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 7, Integer.valueOf(addonChoiceStaticInfo.getIs_selected()));
        }
        if (addonChoiceStaticInfo.getIs_enabled() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(addonChoiceStaticInfo.getIs_enabled()));
        }
        if (addonChoiceStaticInfo.getIs_veg() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(addonChoiceStaticInfo.getIs_veg()));
        }
        if (addonChoiceStaticInfo.getIn_stock() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(addonChoiceStaticInfo.getIn_stock()));
        }
        if (!Float.valueOf(addonChoiceStaticInfo.getPrice()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 3, Float.valueOf(addonChoiceStaticInfo.getPrice()));
        }
        if (!Intrinsics.e(addonChoiceStaticInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, addonChoiceStaticInfo.getName());
        }
        if (Intrinsics.e(addonChoiceStaticInfo.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, addonChoiceStaticInfo.getId());
    }
}
