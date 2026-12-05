package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        float fFloatValue = 0.0f;
        String strDecode7 = strDecode6;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SlotStyle(strDecode, strDecode7, strDecode2, strDecode3, strDecode4, strDecode5, strDecode6, fFloatValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SlotStyle slotStyle = (SlotStyle) obj;
        if (!Intrinsics.e(slotStyle.getBorder_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, slotStyle.getBorder_color());
        }
        if (!Intrinsics.e(slotStyle.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, slotStyle.getBackground_color());
        }
        if (!Intrinsics.e(slotStyle.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, slotStyle.getText_color());
        }
        if (!Intrinsics.e(slotStyle.getSecondary_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, slotStyle.getSecondary_text_color());
        }
        if (!Intrinsics.e(slotStyle.getSubtext_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, slotStyle.getSubtext_color());
        }
        if (!Intrinsics.e(slotStyle.getSubtext_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, slotStyle.getSubtext_background_color());
        }
        if (!Intrinsics.e(slotStyle.getRadio_button_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, slotStyle.getRadio_button_color());
        }
        if (!Float.valueOf(slotStyle.getBackground_color_opacity()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 8, Float.valueOf(slotStyle.getBackground_color_opacity()));
        }
        protoWriter.writeBytes(slotStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SlotStyle slotStyle = (SlotStyle) obj;
        int iE = slotStyle.unknownFields().e();
        if (!Intrinsics.e(slotStyle.getBorder_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, slotStyle.getBorder_color());
        }
        if (!Intrinsics.e(slotStyle.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, slotStyle.getBackground_color());
        }
        if (!Intrinsics.e(slotStyle.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, slotStyle.getText_color());
        }
        if (!Intrinsics.e(slotStyle.getSecondary_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, slotStyle.getSecondary_text_color());
        }
        if (!Intrinsics.e(slotStyle.getSubtext_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, slotStyle.getSubtext_color());
        }
        if (!Intrinsics.e(slotStyle.getSubtext_background_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, slotStyle.getSubtext_background_color());
        }
        if (!Intrinsics.e(slotStyle.getRadio_button_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, slotStyle.getRadio_button_color());
        }
        return !Float.valueOf(slotStyle.getBackground_color_opacity()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) ? ProtoAdapter.FLOAT.encodedSizeWithTag(8, Float.valueOf(slotStyle.getBackground_color_opacity())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return SlotStyle.a((SlotStyle) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SlotStyle slotStyle = (SlotStyle) obj;
        reverseProtoWriter.writeBytes(slotStyle.unknownFields());
        if (!Float.valueOf(slotStyle.getBackground_color_opacity()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 8, Float.valueOf(slotStyle.getBackground_color_opacity()));
        }
        if (!Intrinsics.e(slotStyle.getRadio_button_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, slotStyle.getRadio_button_color());
        }
        if (!Intrinsics.e(slotStyle.getSubtext_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, slotStyle.getSubtext_background_color());
        }
        if (!Intrinsics.e(slotStyle.getSubtext_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, slotStyle.getSubtext_color());
        }
        if (!Intrinsics.e(slotStyle.getSecondary_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, slotStyle.getSecondary_text_color());
        }
        if (!Intrinsics.e(slotStyle.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, slotStyle.getText_color());
        }
        if (!Intrinsics.e(slotStyle.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, slotStyle.getBackground_color());
        }
        if (Intrinsics.e(slotStyle.getBorder_color(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, slotStyle.getBorder_color());
    }
}
