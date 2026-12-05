package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class o7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FlipTextCommunication(strDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(CompositeMessage.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FlipTextCommunication flipTextCommunication = (FlipTextCommunication) obj;
        if (!Intrinsics.e(flipTextCommunication.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, flipTextCommunication.getCreative_id());
        }
        CompositeMessage.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, flipTextCommunication.getMessage());
        protoWriter.writeBytes(flipTextCommunication.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FlipTextCommunication flipTextCommunication = (FlipTextCommunication) obj;
        int iE = flipTextCommunication.unknownFields().e();
        if (!Intrinsics.e(flipTextCommunication.getCreative_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, flipTextCommunication.getCreative_id());
        }
        return CompositeMessage.ADAPTER.asRepeated().encodedSizeWithTag(2, flipTextCommunication.getMessage()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FlipTextCommunication flipTextCommunication = (FlipTextCommunication) obj;
        return FlipTextCommunication.a(flipTextCommunication, Internal.m256redactElements(flipTextCommunication.getMessage(), CompositeMessage.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FlipTextCommunication flipTextCommunication = (FlipTextCommunication) obj;
        reverseProtoWriter.writeBytes(flipTextCommunication.unknownFields());
        CompositeMessage.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, flipTextCommunication.getMessage());
        if (Intrinsics.e(flipTextCommunication.getCreative_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, flipTextCommunication.getCreative_id());
    }
}
