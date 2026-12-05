package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = null;
        LinearGradient linearGradientDecode = null;
        String strDecode2 = null;
        String strDecode3 = "";
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        boolean zBooleanValue = false;
        String strDecode8 = null;
        String strDecode9 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BackgroundDetails(strDecode, strDecode8, strDecode9, linearGradientDecode, strDecode2, strDecode3, strDecode4, zBooleanValue, strDecode5, strDecode6, strDecode7, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 8:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 10:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 11:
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
        BackgroundDetails backgroundDetails = (BackgroundDetails) obj;
        if (!Intrinsics.e(backgroundDetails.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, backgroundDetails.getBackground_color());
        }
        if (!Intrinsics.e(backgroundDetails.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, backgroundDetails.getText_color());
        }
        if (backgroundDetails.getIs_full_screen()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 7, Boolean.valueOf(backgroundDetails.getIs_full_screen()));
        }
        if (!Intrinsics.e(backgroundDetails.getScrolled_selected_pathway_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, backgroundDetails.getScrolled_selected_pathway_color());
        }
        if (!Intrinsics.e(backgroundDetails.getIcon_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, backgroundDetails.getIcon_color());
        }
        if (!Intrinsics.e(backgroundDetails.getUnselected_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, backgroundDetails.getUnselected_background_color());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, backgroundDetails.getImage());
        protoAdapter.encodeWithTag(protoWriter, 2, backgroundDetails.getColor());
        protoAdapter.encodeWithTag(protoWriter, 3, backgroundDetails.getLottie());
        LinearGradient.ADAPTER.encodeWithTag(protoWriter, 4, backgroundDetails.getLinear_gradient());
        protoAdapter.encodeWithTag(protoWriter, 11, backgroundDetails.getRive());
        protoWriter.writeBytes(backgroundDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BackgroundDetails backgroundDetails = (BackgroundDetails) obj;
        int iE = backgroundDetails.unknownFields().e();
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(11, backgroundDetails.getRive()) + LinearGradient.ADAPTER.encodedSizeWithTag(4, backgroundDetails.getLinear_gradient()) + protoAdapter.encodedSizeWithTag(3, backgroundDetails.getLottie()) + protoAdapter.encodedSizeWithTag(2, backgroundDetails.getColor()) + protoAdapter.encodedSizeWithTag(1, backgroundDetails.getImage()) + iE;
        if (!Intrinsics.e(backgroundDetails.getBackground_color(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(5, backgroundDetails.getBackground_color());
        }
        if (!Intrinsics.e(backgroundDetails.getText_color(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(6, backgroundDetails.getText_color());
        }
        if (backgroundDetails.getIs_full_screen()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(7, Boolean.valueOf(backgroundDetails.getIs_full_screen()));
        }
        if (!Intrinsics.e(backgroundDetails.getScrolled_selected_pathway_color(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(8, backgroundDetails.getScrolled_selected_pathway_color());
        }
        if (!Intrinsics.e(backgroundDetails.getIcon_color(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(9, backgroundDetails.getIcon_color());
        }
        return !Intrinsics.e(backgroundDetails.getUnselected_background_color(), "") ? protoAdapter.encodedSizeWithTag(10, backgroundDetails.getUnselected_background_color()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BackgroundDetails backgroundDetails = (BackgroundDetails) obj;
        LinearGradient linear_gradient = backgroundDetails.getLinear_gradient();
        return BackgroundDetails.a(backgroundDetails, linear_gradient != null ? LinearGradient.ADAPTER.redact(linear_gradient) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BackgroundDetails backgroundDetails = (BackgroundDetails) obj;
        reverseProtoWriter.writeBytes(backgroundDetails.unknownFields());
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(reverseProtoWriter, 11, backgroundDetails.getRive());
        LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 4, backgroundDetails.getLinear_gradient());
        protoAdapter.encodeWithTag(reverseProtoWriter, 3, backgroundDetails.getLottie());
        protoAdapter.encodeWithTag(reverseProtoWriter, 2, backgroundDetails.getColor());
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, backgroundDetails.getImage());
        if (!Intrinsics.e(backgroundDetails.getUnselected_background_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 10, backgroundDetails.getUnselected_background_color());
        }
        if (!Intrinsics.e(backgroundDetails.getIcon_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 9, backgroundDetails.getIcon_color());
        }
        if (!Intrinsics.e(backgroundDetails.getScrolled_selected_pathway_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 8, backgroundDetails.getScrolled_selected_pathway_color());
        }
        if (backgroundDetails.getIs_full_screen()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 7, Boolean.valueOf(backgroundDetails.getIs_full_screen()));
        }
        if (!Intrinsics.e(backgroundDetails.getText_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 6, backgroundDetails.getText_color());
        }
        if (Intrinsics.e(backgroundDetails.getBackground_color(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 5, backgroundDetails.getBackground_color());
    }
}
