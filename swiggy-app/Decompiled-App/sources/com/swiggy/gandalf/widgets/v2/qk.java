package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class qk extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        int iIntValue2 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RibbonAsset(strDecode, iIntValue, iIntValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RibbonAsset ribbonAsset = (RibbonAsset) obj;
        if (!Intrinsics.e(ribbonAsset.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, ribbonAsset.getIcon());
        }
        if (ribbonAsset.getHeight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(ribbonAsset.getHeight()));
        }
        if (ribbonAsset.getWidth() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(ribbonAsset.getWidth()));
        }
        protoWriter.writeBytes(ribbonAsset.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RibbonAsset ribbonAsset = (RibbonAsset) obj;
        int iE = ribbonAsset.unknownFields().e();
        if (!Intrinsics.e(ribbonAsset.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, ribbonAsset.getIcon());
        }
        if (ribbonAsset.getHeight() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(ribbonAsset.getHeight()));
        }
        return ribbonAsset.getWidth() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(ribbonAsset.getWidth())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RibbonAsset.a((RibbonAsset) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RibbonAsset ribbonAsset = (RibbonAsset) obj;
        reverseProtoWriter.writeBytes(ribbonAsset.unknownFields());
        if (ribbonAsset.getWidth() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(ribbonAsset.getWidth()));
        }
        if (ribbonAsset.getHeight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(ribbonAsset.getHeight()));
        }
        if (Intrinsics.e(ribbonAsset.getIcon(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, ribbonAsset.getIcon());
    }
}
