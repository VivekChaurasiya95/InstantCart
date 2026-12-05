package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ji extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PopupInfo(strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PopupInfo popupInfo = (PopupInfo) obj;
        if (!Intrinsics.e(popupInfo.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, popupInfo.getType());
        }
        if (!Intrinsics.e(popupInfo.getExisting_linked_partner_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, popupInfo.getExisting_linked_partner_id());
        }
        if (!Intrinsics.e(popupInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, popupInfo.getTitle());
        }
        if (!Intrinsics.e(popupInfo.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, popupInfo.getSubtitle());
        }
        protoWriter.writeBytes(popupInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PopupInfo popupInfo = (PopupInfo) obj;
        int iE = popupInfo.unknownFields().e();
        if (!Intrinsics.e(popupInfo.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, popupInfo.getType());
        }
        if (!Intrinsics.e(popupInfo.getExisting_linked_partner_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, popupInfo.getExisting_linked_partner_id());
        }
        if (!Intrinsics.e(popupInfo.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, popupInfo.getTitle());
        }
        return !Intrinsics.e(popupInfo.getSubtitle(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, popupInfo.getSubtitle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return PopupInfo.a((PopupInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PopupInfo popupInfo = (PopupInfo) obj;
        reverseProtoWriter.writeBytes(popupInfo.unknownFields());
        if (!Intrinsics.e(popupInfo.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, popupInfo.getSubtitle());
        }
        if (!Intrinsics.e(popupInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, popupInfo.getTitle());
        }
        if (!Intrinsics.e(popupInfo.getExisting_linked_partner_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, popupInfo.getExisting_linked_partner_id());
        }
        if (Intrinsics.e(popupInfo.getType(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, popupInfo.getType());
    }
}
