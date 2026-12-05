package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class up extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        int iIntValue = 0;
        int iIntValue2 = 0;
        String strDecode6 = strDecode5;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TooltipInfo(strDecode, strDecode6, strDecode2, strDecode3, iIntValue, iIntValue2, strDecode4, strDecode5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 6:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 7:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TooltipInfo tooltipInfo = (TooltipInfo) obj;
        if (!Intrinsics.e(tooltipInfo.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, tooltipInfo.getText());
        }
        if (!Intrinsics.e(tooltipInfo.getText_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, tooltipInfo.getText_colour());
        }
        if (!Intrinsics.e(tooltipInfo.getBg_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, tooltipInfo.getBg_colour());
        }
        if (!Intrinsics.e(tooltipInfo.getText_font_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, tooltipInfo.getText_font_name());
        }
        if (tooltipInfo.getFrequency_capping() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(tooltipInfo.getFrequency_capping()));
        }
        if (tooltipInfo.getDuration() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(tooltipInfo.getDuration()));
        }
        if (!Intrinsics.e(tooltipInfo.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, tooltipInfo.getIcon());
        }
        if (!Intrinsics.e(tooltipInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, tooltipInfo.getId());
        }
        protoWriter.writeBytes(tooltipInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TooltipInfo tooltipInfo = (TooltipInfo) obj;
        int iE = tooltipInfo.unknownFields().e();
        if (!Intrinsics.e(tooltipInfo.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, tooltipInfo.getText());
        }
        if (!Intrinsics.e(tooltipInfo.getText_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, tooltipInfo.getText_colour());
        }
        if (!Intrinsics.e(tooltipInfo.getBg_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, tooltipInfo.getBg_colour());
        }
        if (!Intrinsics.e(tooltipInfo.getText_font_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, tooltipInfo.getText_font_name());
        }
        if (tooltipInfo.getFrequency_capping() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(tooltipInfo.getFrequency_capping()));
        }
        if (tooltipInfo.getDuration() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(tooltipInfo.getDuration()));
        }
        if (!Intrinsics.e(tooltipInfo.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, tooltipInfo.getIcon());
        }
        return !Intrinsics.e(tooltipInfo.getId(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(8, tooltipInfo.getId()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return TooltipInfo.a((TooltipInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TooltipInfo tooltipInfo = (TooltipInfo) obj;
        reverseProtoWriter.writeBytes(tooltipInfo.unknownFields());
        if (!Intrinsics.e(tooltipInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, tooltipInfo.getId());
        }
        if (!Intrinsics.e(tooltipInfo.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, tooltipInfo.getIcon());
        }
        if (tooltipInfo.getDuration() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(tooltipInfo.getDuration()));
        }
        if (tooltipInfo.getFrequency_capping() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(tooltipInfo.getFrequency_capping()));
        }
        if (!Intrinsics.e(tooltipInfo.getText_font_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, tooltipInfo.getText_font_name());
        }
        if (!Intrinsics.e(tooltipInfo.getBg_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, tooltipInfo.getBg_colour());
        }
        if (!Intrinsics.e(tooltipInfo.getText_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, tooltipInfo.getText_colour());
        }
        if (Intrinsics.e(tooltipInfo.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, tooltipInfo.getText());
    }
}
