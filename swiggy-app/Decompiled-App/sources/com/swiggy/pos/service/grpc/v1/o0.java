package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class o0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        String strDecode = "";
        float fFloatValue2 = 0.0f;
        float fFloatValue3 = 0.0f;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        TipMessages tipMessagesDecode = null;
        float fFloatValue4 = 0.0f;
        boolean zBooleanValue4 = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TippingInfo(arrayList, fFloatValue, fFloatValue4, strDecode, zBooleanValue4, zBooleanValue, zBooleanValue2, tipMessagesDecode, fFloatValue2, fFloatValue3, zBooleanValue3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    arrayList.add(TipOptionView.ADAPTER.decode(protoReader));
                    break;
                case 2:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 3:
                    fFloatValue4 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 4:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    zBooleanValue4 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 6:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 7:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 8:
                    tipMessagesDecode = TipMessages.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    fFloatValue2 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 10:
                    fFloatValue3 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 11:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TippingInfo tippingInfo = (TippingInfo) obj;
        TipOptionView.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, tippingInfo.getTip_options());
        Float fValueOf = Float.valueOf(tippingInfo.getCustom_amount());
        Float fValueOf2 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!fValueOf.equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, Float.valueOf(tippingInfo.getCustom_amount()));
        }
        if (!Float.valueOf(tippingInfo.getTip_for_this_order()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, Float.valueOf(tippingInfo.getTip_for_this_order()));
        }
        if (!Intrinsics.e(tippingInfo.getPrefix_to_amount(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, tippingInfo.getPrefix_to_amount());
        }
        if (tippingInfo.getDefault_opt_in()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(tippingInfo.getDefault_opt_in()));
        }
        if (tippingInfo.getOrder_is_tipped()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(tippingInfo.getOrder_is_tipped()));
        }
        if (tippingInfo.getTip_opt_in_option_showable()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 7, Boolean.valueOf(tippingInfo.getTip_opt_in_option_showable()));
        }
        if (tippingInfo.getTip_messages() != null) {
            TipMessages.ADAPTER.encodeWithTag(protoWriter, 8, tippingInfo.getTip_messages());
        }
        if (!Float.valueOf(tippingInfo.getMin_valid_tip_amount()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 9, Float.valueOf(tippingInfo.getMin_valid_tip_amount()));
        }
        if (!Float.valueOf(tippingInfo.getMax_valid_tip_amount()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 10, Float.valueOf(tippingInfo.getMax_valid_tip_amount()));
        }
        if (tippingInfo.getTip_options_showable()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 11, Boolean.valueOf(tippingInfo.getTip_options_showable()));
        }
        protoWriter.writeBytes(tippingInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TippingInfo tippingInfo = (TippingInfo) obj;
        int iEncodedSizeWithTag = TipOptionView.ADAPTER.asRepeated().encodedSizeWithTag(1, tippingInfo.getTip_options()) + tippingInfo.unknownFields().e();
        Float fValueOf = Float.valueOf(tippingInfo.getCustom_amount());
        Float fValueOf2 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!fValueOf.equals(fValueOf2)) {
            iEncodedSizeWithTag += ProtoAdapter.FLOAT.encodedSizeWithTag(2, Float.valueOf(tippingInfo.getCustom_amount()));
        }
        if (!Float.valueOf(tippingInfo.getTip_for_this_order()).equals(fValueOf2)) {
            iEncodedSizeWithTag += ProtoAdapter.FLOAT.encodedSizeWithTag(3, Float.valueOf(tippingInfo.getTip_for_this_order()));
        }
        if (!Intrinsics.e(tippingInfo.getPrefix_to_amount(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(4, tippingInfo.getPrefix_to_amount());
        }
        if (tippingInfo.getDefault_opt_in()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(tippingInfo.getDefault_opt_in()));
        }
        if (tippingInfo.getOrder_is_tipped()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(tippingInfo.getOrder_is_tipped()));
        }
        if (tippingInfo.getTip_opt_in_option_showable()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(7, Boolean.valueOf(tippingInfo.getTip_opt_in_option_showable()));
        }
        if (tippingInfo.getTip_messages() != null) {
            iEncodedSizeWithTag += TipMessages.ADAPTER.encodedSizeWithTag(8, tippingInfo.getTip_messages());
        }
        if (!Float.valueOf(tippingInfo.getMin_valid_tip_amount()).equals(fValueOf2)) {
            iEncodedSizeWithTag += ProtoAdapter.FLOAT.encodedSizeWithTag(9, Float.valueOf(tippingInfo.getMin_valid_tip_amount()));
        }
        if (!Float.valueOf(tippingInfo.getMax_valid_tip_amount()).equals(fValueOf2)) {
            iEncodedSizeWithTag += ProtoAdapter.FLOAT.encodedSizeWithTag(10, Float.valueOf(tippingInfo.getMax_valid_tip_amount()));
        }
        return tippingInfo.getTip_options_showable() ? ProtoAdapter.BOOL.encodedSizeWithTag(11, Boolean.valueOf(tippingInfo.getTip_options_showable())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TippingInfo tippingInfo = (TippingInfo) obj;
        List listM256redactElements = Internal.m256redactElements(tippingInfo.getTip_options(), TipOptionView.ADAPTER);
        TipMessages tip_messages = tippingInfo.getTip_messages();
        return TippingInfo.a(tippingInfo, listM256redactElements, tip_messages != null ? TipMessages.ADAPTER.redact(tip_messages) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TippingInfo tippingInfo = (TippingInfo) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        reverseProtoWriter.writeBytes(tippingInfo.unknownFields());
        if (tippingInfo.getTip_options_showable()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 11, Boolean.valueOf(tippingInfo.getTip_options_showable()));
        }
        if (!Float.valueOf(tippingInfo.getMax_valid_tip_amount()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 10, Float.valueOf(tippingInfo.getMax_valid_tip_amount()));
        }
        if (!Float.valueOf(tippingInfo.getMin_valid_tip_amount()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 9, Float.valueOf(tippingInfo.getMin_valid_tip_amount()));
        }
        if (tippingInfo.getTip_messages() != null) {
            TipMessages.ADAPTER.encodeWithTag(reverseProtoWriter, 8, tippingInfo.getTip_messages());
        }
        if (tippingInfo.getTip_opt_in_option_showable()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 7, Boolean.valueOf(tippingInfo.getTip_opt_in_option_showable()));
        }
        if (tippingInfo.getOrder_is_tipped()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(tippingInfo.getOrder_is_tipped()));
        }
        if (tippingInfo.getDefault_opt_in()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(tippingInfo.getDefault_opt_in()));
        }
        if (!Intrinsics.e(tippingInfo.getPrefix_to_amount(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, tippingInfo.getPrefix_to_amount());
        }
        if (!Float.valueOf(tippingInfo.getTip_for_this_order()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 3, Float.valueOf(tippingInfo.getTip_for_this_order()));
        }
        if (!Float.valueOf(tippingInfo.getCustom_amount()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 2, Float.valueOf(tippingInfo.getCustom_amount()));
        }
        TipOptionView.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, tippingInfo.getTip_options());
    }
}
