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
public final class wa extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        MarkerType markerTypeDecode = MarkerType.MARKER_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        while (true) {
            MarkerType markerType = markerTypeDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new RxPersonalizedMarker(strDecode, markerType, strDecode2, strDecode3, strDecode4, strDecode5, strDecode6, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                switch (iNextTag) {
                    case 1:
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        try {
                            markerTypeDecode = MarkerType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                        break;
                    case 3:
                    default:
                        protoReader.readUnknownField(iNextTag);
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
                        strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                        break;
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RxPersonalizedMarker rxPersonalizedMarker = (RxPersonalizedMarker) obj;
        if (!Intrinsics.e(rxPersonalizedMarker.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, rxPersonalizedMarker.getText());
        }
        if (!Intrinsics.e(rxPersonalizedMarker.getMarker_type(), MarkerType.MARKER_TYPE_INVALID.INSTANCE)) {
            MarkerType.ADAPTER.encodeWithTag(protoWriter, 2, rxPersonalizedMarker.getMarker_type());
        }
        if (!Intrinsics.e(rxPersonalizedMarker.getDeeplink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, rxPersonalizedMarker.getDeeplink());
        }
        if (!Intrinsics.e(rxPersonalizedMarker.getLeft_icon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, rxPersonalizedMarker.getLeft_icon_id());
        }
        if (!Intrinsics.e(rxPersonalizedMarker.getInfo_icon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, rxPersonalizedMarker.getInfo_icon_id());
        }
        if (!Intrinsics.e(rxPersonalizedMarker.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, rxPersonalizedMarker.getBackground_color());
        }
        if (!Intrinsics.e(rxPersonalizedMarker.getLottie_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, rxPersonalizedMarker.getLottie_url());
        }
        protoWriter.writeBytes(rxPersonalizedMarker.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RxPersonalizedMarker rxPersonalizedMarker = (RxPersonalizedMarker) obj;
        int iE = rxPersonalizedMarker.unknownFields().e();
        if (!Intrinsics.e(rxPersonalizedMarker.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, rxPersonalizedMarker.getText());
        }
        if (!Intrinsics.e(rxPersonalizedMarker.getMarker_type(), MarkerType.MARKER_TYPE_INVALID.INSTANCE)) {
            iE += MarkerType.ADAPTER.encodedSizeWithTag(2, rxPersonalizedMarker.getMarker_type());
        }
        if (!Intrinsics.e(rxPersonalizedMarker.getDeeplink(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, rxPersonalizedMarker.getDeeplink());
        }
        if (!Intrinsics.e(rxPersonalizedMarker.getLeft_icon_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, rxPersonalizedMarker.getLeft_icon_id());
        }
        if (!Intrinsics.e(rxPersonalizedMarker.getInfo_icon_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, rxPersonalizedMarker.getInfo_icon_id());
        }
        if (!Intrinsics.e(rxPersonalizedMarker.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, rxPersonalizedMarker.getBackground_color());
        }
        return !Intrinsics.e(rxPersonalizedMarker.getLottie_url(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(8, rxPersonalizedMarker.getLottie_url()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RxPersonalizedMarker.a((RxPersonalizedMarker) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RxPersonalizedMarker rxPersonalizedMarker = (RxPersonalizedMarker) obj;
        reverseProtoWriter.writeBytes(rxPersonalizedMarker.unknownFields());
        if (!Intrinsics.e(rxPersonalizedMarker.getLottie_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, rxPersonalizedMarker.getLottie_url());
        }
        if (!Intrinsics.e(rxPersonalizedMarker.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, rxPersonalizedMarker.getBackground_color());
        }
        if (!Intrinsics.e(rxPersonalizedMarker.getInfo_icon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, rxPersonalizedMarker.getInfo_icon_id());
        }
        if (!Intrinsics.e(rxPersonalizedMarker.getLeft_icon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, rxPersonalizedMarker.getLeft_icon_id());
        }
        if (!Intrinsics.e(rxPersonalizedMarker.getDeeplink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, rxPersonalizedMarker.getDeeplink());
        }
        if (!Intrinsics.e(rxPersonalizedMarker.getMarker_type(), MarkerType.MARKER_TYPE_INVALID.INSTANCE)) {
            MarkerType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, rxPersonalizedMarker.getMarker_type());
        }
        if (Intrinsics.e(rxPersonalizedMarker.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, rxPersonalizedMarker.getText());
    }
}
