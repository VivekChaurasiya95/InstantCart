package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        boolean zBooleanValue = false;
        TextInfo textInfoDecode = null;
        Layout.CornerRadius cornerRadiusDecode = null;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DineoutRestaurantInfo.Offers.OfferInfo(strDecode, zBooleanValue, textInfoDecode, strDecode3, strDecode4, cornerRadiusDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 3:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    cornerRadiusDecode = Layout.CornerRadius.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DineoutRestaurantInfo.Offers.OfferInfo offerInfo = (DineoutRestaurantInfo.Offers.OfferInfo) obj;
        if (!Intrinsics.e(offerInfo.getLogo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, offerInfo.getLogo());
        }
        if (offerInfo.getShow_separator()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(offerInfo.getShow_separator()));
        }
        if (offerInfo.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 3, offerInfo.getText());
        }
        if (!Intrinsics.e(offerInfo.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, offerInfo.getIcon());
        }
        if (!Intrinsics.e(offerInfo.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, offerInfo.getBackground_color());
        }
        if (offerInfo.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(protoWriter, 6, offerInfo.getCorner_radius());
        }
        if (!Intrinsics.e(offerInfo.getStroke_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, offerInfo.getStroke_color());
        }
        protoWriter.writeBytes(offerInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DineoutRestaurantInfo.Offers.OfferInfo offerInfo = (DineoutRestaurantInfo.Offers.OfferInfo) obj;
        int iE = offerInfo.unknownFields().e();
        if (!Intrinsics.e(offerInfo.getLogo(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, offerInfo.getLogo());
        }
        if (offerInfo.getShow_separator()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(offerInfo.getShow_separator()));
        }
        if (offerInfo.getText() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(3, offerInfo.getText());
        }
        if (!Intrinsics.e(offerInfo.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, offerInfo.getIcon());
        }
        if (!Intrinsics.e(offerInfo.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, offerInfo.getBackground_color());
        }
        if (offerInfo.getCorner_radius() != null) {
            iE += Layout.CornerRadius.ADAPTER.encodedSizeWithTag(6, offerInfo.getCorner_radius());
        }
        return !Intrinsics.e(offerInfo.getStroke_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(7, offerInfo.getStroke_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DineoutRestaurantInfo.Offers.OfferInfo offerInfo = (DineoutRestaurantInfo.Offers.OfferInfo) obj;
        TextInfo text = offerInfo.getText();
        TextInfo textInfoRedact = text != null ? TextInfo.ADAPTER.redact(text) : null;
        Layout.CornerRadius corner_radius = offerInfo.getCorner_radius();
        return DineoutRestaurantInfo.Offers.OfferInfo.a(offerInfo, textInfoRedact, corner_radius != null ? Layout.CornerRadius.ADAPTER.redact(corner_radius) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DineoutRestaurantInfo.Offers.OfferInfo offerInfo = (DineoutRestaurantInfo.Offers.OfferInfo) obj;
        reverseProtoWriter.writeBytes(offerInfo.unknownFields());
        if (!Intrinsics.e(offerInfo.getStroke_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, offerInfo.getStroke_color());
        }
        if (offerInfo.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 6, offerInfo.getCorner_radius());
        }
        if (!Intrinsics.e(offerInfo.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, offerInfo.getBackground_color());
        }
        if (!Intrinsics.e(offerInfo.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, offerInfo.getIcon());
        }
        if (offerInfo.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, offerInfo.getText());
        }
        if (offerInfo.getShow_separator()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(offerInfo.getShow_separator()));
        }
        if (Intrinsics.e(offerInfo.getLogo(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, offerInfo.getLogo());
    }
}
