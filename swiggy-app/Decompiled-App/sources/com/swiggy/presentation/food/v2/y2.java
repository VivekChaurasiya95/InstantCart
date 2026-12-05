package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class y2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        Quantity quantityDecode = null;
        boolean zBooleanValue = false;
        int iIntValue = 0;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DishAttribute(strDecode, strDecode6, strDecode7, strDecode2, strDecode3, strDecode4, strDecode5, quantityDecode, zBooleanValue, iIntValue, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    quantityDecode = Quantity.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 10:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 11:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DishAttribute dishAttribute = (DishAttribute) obj;
        if (!Intrinsics.e(dishAttribute.getVeg_classifier(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, dishAttribute.getVeg_classifier());
        }
        if (!Intrinsics.e(dishAttribute.getSpice_level(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, dishAttribute.getSpice_level());
        }
        if (!Intrinsics.e(dishAttribute.getAccompaniments(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, dishAttribute.getAccompaniments());
        }
        if (!Intrinsics.e(dishAttribute.getPortion_size(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, dishAttribute.getPortion_size());
        }
        if (!Intrinsics.e(dishAttribute.getAllergen_info(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, dishAttribute.getAllergen_info());
        }
        if (!Intrinsics.e(dishAttribute.getGravy_property(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, dishAttribute.getGravy_property());
        }
        if (!Intrinsics.e(dishAttribute.getBone_property(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, dishAttribute.getBone_property());
        }
        if (dishAttribute.getQuantity() != null) {
            Quantity.ADAPTER.encodeWithTag(protoWriter, 8, dishAttribute.getQuantity());
        }
        if (dishAttribute.getContains_seasonal_ingredient()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 9, Boolean.valueOf(dishAttribute.getContains_seasonal_ingredient()));
        }
        if (dishAttribute.getServes_how_many() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 10, Integer.valueOf(dishAttribute.getServes_how_many()));
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 11, dishAttribute.getAccompaniments_list());
        protoWriter.writeBytes(dishAttribute.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DishAttribute dishAttribute = (DishAttribute) obj;
        int iE = dishAttribute.unknownFields().e();
        if (!Intrinsics.e(dishAttribute.getVeg_classifier(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, dishAttribute.getVeg_classifier());
        }
        if (!Intrinsics.e(dishAttribute.getSpice_level(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, dishAttribute.getSpice_level());
        }
        if (!Intrinsics.e(dishAttribute.getAccompaniments(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, dishAttribute.getAccompaniments());
        }
        if (!Intrinsics.e(dishAttribute.getPortion_size(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, dishAttribute.getPortion_size());
        }
        if (!Intrinsics.e(dishAttribute.getAllergen_info(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, dishAttribute.getAllergen_info());
        }
        if (!Intrinsics.e(dishAttribute.getGravy_property(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, dishAttribute.getGravy_property());
        }
        if (!Intrinsics.e(dishAttribute.getBone_property(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, dishAttribute.getBone_property());
        }
        if (dishAttribute.getQuantity() != null) {
            iE += Quantity.ADAPTER.encodedSizeWithTag(8, dishAttribute.getQuantity());
        }
        if (dishAttribute.getContains_seasonal_ingredient()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(9, Boolean.valueOf(dishAttribute.getContains_seasonal_ingredient()));
        }
        if (dishAttribute.getServes_how_many() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(10, Integer.valueOf(dishAttribute.getServes_how_many()));
        }
        return ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(11, dishAttribute.getAccompaniments_list()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DishAttribute dishAttribute = (DishAttribute) obj;
        Quantity quantity = dishAttribute.getQuantity();
        return DishAttribute.a(dishAttribute, quantity != null ? Quantity.ADAPTER.redact(quantity) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DishAttribute dishAttribute = (DishAttribute) obj;
        reverseProtoWriter.writeBytes(dishAttribute.unknownFields());
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 11, dishAttribute.getAccompaniments_list());
        if (dishAttribute.getServes_how_many() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 10, Integer.valueOf(dishAttribute.getServes_how_many()));
        }
        if (dishAttribute.getContains_seasonal_ingredient()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 9, Boolean.valueOf(dishAttribute.getContains_seasonal_ingredient()));
        }
        if (dishAttribute.getQuantity() != null) {
            Quantity.ADAPTER.encodeWithTag(reverseProtoWriter, 8, dishAttribute.getQuantity());
        }
        if (!Intrinsics.e(dishAttribute.getBone_property(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 7, dishAttribute.getBone_property());
        }
        if (!Intrinsics.e(dishAttribute.getGravy_property(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 6, dishAttribute.getGravy_property());
        }
        if (!Intrinsics.e(dishAttribute.getAllergen_info(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 5, dishAttribute.getAllergen_info());
        }
        if (!Intrinsics.e(dishAttribute.getPortion_size(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, dishAttribute.getPortion_size());
        }
        if (!Intrinsics.e(dishAttribute.getAccompaniments(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, dishAttribute.getAccompaniments());
        }
        if (!Intrinsics.e(dishAttribute.getSpice_level(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, dishAttribute.getSpice_level());
        }
        if (Intrinsics.e(dishAttribute.getVeg_classifier(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, dishAttribute.getVeg_classifier());
    }
}
