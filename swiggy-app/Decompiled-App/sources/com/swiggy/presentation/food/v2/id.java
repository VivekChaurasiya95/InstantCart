package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class id extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        int iIntValue = 0;
        int iIntValue2 = 0;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ToolTip(strDecode, strDecode3, strDecode2, iIntValue, iIntValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ToolTip toolTip = (ToolTip) obj;
        if (!Intrinsics.e(toolTip.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, toolTip.getType());
        }
        if (!Intrinsics.e(toolTip.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, toolTip.getIcon());
        }
        if (!Intrinsics.e(toolTip.getInfo_txt(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, toolTip.getInfo_txt());
        }
        if (toolTip.getTtl() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(toolTip.getTtl()));
        }
        if (toolTip.getDisplay_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(toolTip.getDisplay_count()));
        }
        protoWriter.writeBytes(toolTip.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ToolTip toolTip = (ToolTip) obj;
        int iE = toolTip.unknownFields().e();
        if (!Intrinsics.e(toolTip.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, toolTip.getType());
        }
        if (!Intrinsics.e(toolTip.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, toolTip.getIcon());
        }
        if (!Intrinsics.e(toolTip.getInfo_txt(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, toolTip.getInfo_txt());
        }
        if (toolTip.getTtl() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(toolTip.getTtl()));
        }
        return toolTip.getDisplay_count() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(toolTip.getDisplay_count())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ToolTip.a((ToolTip) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ToolTip toolTip = (ToolTip) obj;
        reverseProtoWriter.writeBytes(toolTip.unknownFields());
        if (toolTip.getDisplay_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(toolTip.getDisplay_count()));
        }
        if (toolTip.getTtl() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(toolTip.getTtl()));
        }
        if (!Intrinsics.e(toolTip.getInfo_txt(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, toolTip.getInfo_txt());
        }
        if (!Intrinsics.e(toolTip.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, toolTip.getIcon());
        }
        if (Intrinsics.e(toolTip.getType(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, toolTip.getType());
    }
}
