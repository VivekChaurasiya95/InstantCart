package com.swiggy.assure.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ActionMenu(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(ActionMenu.Action.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ActionMenu actionMenu = (ActionMenu) obj;
        ActionMenu.Action.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, actionMenu.getActions());
        protoWriter.writeBytes(actionMenu.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ActionMenu actionMenu = (ActionMenu) obj;
        return ActionMenu.Action.ADAPTER.asRepeated().encodedSizeWithTag(1, actionMenu.getActions()) + actionMenu.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new ActionMenu(Internal.m256redactElements(((ActionMenu) obj).getActions(), ActionMenu.Action.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ActionMenu actionMenu = (ActionMenu) obj;
        reverseProtoWriter.writeBytes(actionMenu.unknownFields());
        ActionMenu.Action.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, actionMenu.getActions());
    }
}
