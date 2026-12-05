package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CPPopupWidget.BLInfo(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CPPopupWidget.BLInfo bLInfo = (CPPopupWidget.BLInfo) obj;
        if (!Intrinsics.e(bLInfo.getBl_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, bLInfo.getBl_id());
        }
        if (!Intrinsics.e(bLInfo.getIcon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, bLInfo.getIcon_id());
        }
        protoWriter.writeBytes(bLInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CPPopupWidget.BLInfo bLInfo = (CPPopupWidget.BLInfo) obj;
        int iE = bLInfo.unknownFields().e();
        if (!Intrinsics.e(bLInfo.getBl_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, bLInfo.getBl_id());
        }
        return !Intrinsics.e(bLInfo.getIcon_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, bLInfo.getIcon_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return CPPopupWidget.BLInfo.a((CPPopupWidget.BLInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CPPopupWidget.BLInfo bLInfo = (CPPopupWidget.BLInfo) obj;
        reverseProtoWriter.writeBytes(bLInfo.unknownFields());
        if (!Intrinsics.e(bLInfo.getIcon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, bLInfo.getIcon_id());
        }
        if (Intrinsics.e(bLInfo.getBl_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, bLInfo.getBl_id());
    }
}
