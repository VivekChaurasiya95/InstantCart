package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        OrderabilityCommunication orderabilityCommunicationDecode = null;
        PopUpMessage popUpMessageDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PopUpCrouton(strDecode, orderabilityCommunicationDecode, popUpMessageDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                orderabilityCommunicationDecode = OrderabilityCommunication.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                popUpMessageDecode = PopUpMessage.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PopUpCrouton popUpCrouton = (PopUpCrouton) obj;
        if (!Intrinsics.e(popUpCrouton.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, popUpCrouton.getMessage());
        }
        if (popUpCrouton.getOrderability_communication() != null) {
            OrderabilityCommunication.ADAPTER.encodeWithTag(protoWriter, 2, popUpCrouton.getOrderability_communication());
        }
        if (popUpCrouton.getPop_up_message() != null) {
            PopUpMessage.ADAPTER.encodeWithTag(protoWriter, 3, popUpCrouton.getPop_up_message());
        }
        protoWriter.writeBytes(popUpCrouton.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PopUpCrouton popUpCrouton = (PopUpCrouton) obj;
        int iE = popUpCrouton.unknownFields().e();
        if (!Intrinsics.e(popUpCrouton.getMessage(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, popUpCrouton.getMessage());
        }
        if (popUpCrouton.getOrderability_communication() != null) {
            iE += OrderabilityCommunication.ADAPTER.encodedSizeWithTag(2, popUpCrouton.getOrderability_communication());
        }
        return popUpCrouton.getPop_up_message() != null ? PopUpMessage.ADAPTER.encodedSizeWithTag(3, popUpCrouton.getPop_up_message()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PopUpCrouton popUpCrouton = (PopUpCrouton) obj;
        OrderabilityCommunication orderability_communication = popUpCrouton.getOrderability_communication();
        OrderabilityCommunication orderabilityCommunicationRedact = orderability_communication != null ? OrderabilityCommunication.ADAPTER.redact(orderability_communication) : null;
        PopUpMessage pop_up_message = popUpCrouton.getPop_up_message();
        return PopUpCrouton.a(popUpCrouton, orderabilityCommunicationRedact, pop_up_message != null ? PopUpMessage.ADAPTER.redact(pop_up_message) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PopUpCrouton popUpCrouton = (PopUpCrouton) obj;
        reverseProtoWriter.writeBytes(popUpCrouton.unknownFields());
        if (popUpCrouton.getPop_up_message() != null) {
            PopUpMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 3, popUpCrouton.getPop_up_message());
        }
        if (popUpCrouton.getOrderability_communication() != null) {
            OrderabilityCommunication.ADAPTER.encodeWithTag(reverseProtoWriter, 2, popUpCrouton.getOrderability_communication());
        }
        if (Intrinsics.e(popUpCrouton.getMessage(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, popUpCrouton.getMessage());
    }
}
