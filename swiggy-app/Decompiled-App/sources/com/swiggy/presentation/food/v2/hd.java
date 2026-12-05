package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class hd extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ToolBarItemList(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(ToolBarItem.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ToolBarItemList toolBarItemList = (ToolBarItemList) obj;
        ToolBarItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, toolBarItemList.getTool_bar_items());
        protoWriter.writeBytes(toolBarItemList.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ToolBarItemList toolBarItemList = (ToolBarItemList) obj;
        return ToolBarItem.ADAPTER.asRepeated().encodedSizeWithTag(1, toolBarItemList.getTool_bar_items()) + toolBarItemList.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new ToolBarItemList(Internal.m256redactElements(((ToolBarItemList) obj).getTool_bar_items(), ToolBarItem.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ToolBarItemList toolBarItemList = (ToolBarItemList) obj;
        reverseProtoWriter.writeBytes(toolBarItemList.unknownFields());
        ToolBarItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, toolBarItemList.getTool_bar_items());
    }
}
