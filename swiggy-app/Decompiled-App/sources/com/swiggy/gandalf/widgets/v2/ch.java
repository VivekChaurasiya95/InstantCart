package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ch extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OrderabilityCommunication(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OrderabilityCommunication orderabilityCommunication = (OrderabilityCommunication) obj;
        if (!Intrinsics.e(orderabilityCommunication.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, orderabilityCommunication.getText());
        }
        if (!Intrinsics.e(orderabilityCommunication.getText_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, orderabilityCommunication.getText_colour());
        }
        if (!Intrinsics.e(orderabilityCommunication.getIcon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, orderabilityCommunication.getIcon_id());
        }
        protoWriter.writeBytes(orderabilityCommunication.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OrderabilityCommunication orderabilityCommunication = (OrderabilityCommunication) obj;
        int iE = orderabilityCommunication.unknownFields().e();
        if (!Intrinsics.e(orderabilityCommunication.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, orderabilityCommunication.getText());
        }
        if (!Intrinsics.e(orderabilityCommunication.getText_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, orderabilityCommunication.getText_colour());
        }
        return !Intrinsics.e(orderabilityCommunication.getIcon_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, orderabilityCommunication.getIcon_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return OrderabilityCommunication.a((OrderabilityCommunication) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OrderabilityCommunication orderabilityCommunication = (OrderabilityCommunication) obj;
        reverseProtoWriter.writeBytes(orderabilityCommunication.unknownFields());
        if (!Intrinsics.e(orderabilityCommunication.getIcon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, orderabilityCommunication.getIcon_id());
        }
        if (!Intrinsics.e(orderabilityCommunication.getText_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, orderabilityCommunication.getText_colour());
        }
        if (Intrinsics.e(orderabilityCommunication.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, orderabilityCommunication.getText());
    }
}
