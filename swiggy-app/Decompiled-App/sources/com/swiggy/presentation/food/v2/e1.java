package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        float fFloatValue = 0.0f;
        float fFloatValue2 = 0.0f;
        float fFloatValue3 = 0.0f;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ComboEntity(strDecode, strDecode4, strDecode2, arrayList, fFloatValue, fFloatValue2, strDecode3, fFloatValue3, arrayList2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    arrayList.add(Dish.ADAPTER.decode(protoReader));
                    break;
                case 5:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 6:
                    fFloatValue2 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 7:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    fFloatValue3 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 9:
                    arrayList2.add(ProtoAdapter.STRING.decode(protoReader));
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ComboEntity comboEntity = (ComboEntity) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!Intrinsics.e(comboEntity.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, comboEntity.getName());
        }
        if (!Intrinsics.e(comboEntity.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, comboEntity.getId());
        }
        if (!Intrinsics.e(comboEntity.getVeg_classifier(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, comboEntity.getVeg_classifier());
        }
        Dish.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, comboEntity.getCombo_items());
        if (!Float.valueOf(comboEntity.getPrice()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 5, Float.valueOf(comboEntity.getPrice()));
        }
        if (!Float.valueOf(comboEntity.getFinal_price()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 6, Float.valueOf(comboEntity.getFinal_price()));
        }
        if (!Intrinsics.e(comboEntity.getSaving_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, comboEntity.getSaving_text());
        }
        if (!Float.valueOf(comboEntity.getPotential_discounted_price()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 8, Float.valueOf(comboEntity.getPotential_discounted_price()));
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 9, comboEntity.getMenu_filter_ids());
        protoWriter.writeBytes(comboEntity.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ComboEntity comboEntity = (ComboEntity) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        int iE = comboEntity.unknownFields().e();
        if (!Intrinsics.e(comboEntity.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, comboEntity.getName());
        }
        if (!Intrinsics.e(comboEntity.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, comboEntity.getId());
        }
        if (!Intrinsics.e(comboEntity.getVeg_classifier(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, comboEntity.getVeg_classifier());
        }
        int iEncodedSizeWithTag = Dish.ADAPTER.asRepeated().encodedSizeWithTag(4, comboEntity.getCombo_items()) + iE;
        if (!Float.valueOf(comboEntity.getPrice()).equals(fValueOf)) {
            iEncodedSizeWithTag += ProtoAdapter.FLOAT.encodedSizeWithTag(5, Float.valueOf(comboEntity.getPrice()));
        }
        if (!Float.valueOf(comboEntity.getFinal_price()).equals(fValueOf)) {
            iEncodedSizeWithTag += ProtoAdapter.FLOAT.encodedSizeWithTag(6, Float.valueOf(comboEntity.getFinal_price()));
        }
        if (!Intrinsics.e(comboEntity.getSaving_text(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, comboEntity.getSaving_text());
        }
        if (!Float.valueOf(comboEntity.getPotential_discounted_price()).equals(fValueOf)) {
            iEncodedSizeWithTag += ProtoAdapter.FLOAT.encodedSizeWithTag(8, Float.valueOf(comboEntity.getPotential_discounted_price()));
        }
        return ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(9, comboEntity.getMenu_filter_ids()) + iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ComboEntity comboEntity = (ComboEntity) obj;
        return ComboEntity.a(comboEntity, Internal.m256redactElements(comboEntity.getCombo_items(), Dish.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ComboEntity comboEntity = (ComboEntity) obj;
        reverseProtoWriter.writeBytes(comboEntity.unknownFields());
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 9, comboEntity.getMenu_filter_ids());
        Float fValueOf = Float.valueOf(comboEntity.getPotential_discounted_price());
        Float fValueOf2 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!fValueOf.equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 8, Float.valueOf(comboEntity.getPotential_discounted_price()));
        }
        if (!Intrinsics.e(comboEntity.getSaving_text(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 7, comboEntity.getSaving_text());
        }
        if (!Float.valueOf(comboEntity.getFinal_price()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 6, Float.valueOf(comboEntity.getFinal_price()));
        }
        if (!Float.valueOf(comboEntity.getPrice()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 5, Float.valueOf(comboEntity.getPrice()));
        }
        Dish.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, comboEntity.getCombo_items());
        if (!Intrinsics.e(comboEntity.getVeg_classifier(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, comboEntity.getVeg_classifier());
        }
        if (!Intrinsics.e(comboEntity.getId(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, comboEntity.getId());
        }
        if (Intrinsics.e(comboEntity.getName(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, comboEntity.getName());
    }
}
