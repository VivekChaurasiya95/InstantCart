package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class k4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ContextTriggerWidgetGroup(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(ContextTriggerWidget.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ContextTriggerWidgetGroup contextTriggerWidgetGroup = (ContextTriggerWidgetGroup) obj;
        ContextTriggerWidget.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, contextTriggerWidgetGroup.getContext_trigger_widgets());
        protoWriter.writeBytes(contextTriggerWidgetGroup.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ContextTriggerWidgetGroup contextTriggerWidgetGroup = (ContextTriggerWidgetGroup) obj;
        return ContextTriggerWidget.ADAPTER.asRepeated().encodedSizeWithTag(1, contextTriggerWidgetGroup.getContext_trigger_widgets()) + contextTriggerWidgetGroup.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new ContextTriggerWidgetGroup(Internal.m256redactElements(((ContextTriggerWidgetGroup) obj).getContext_trigger_widgets(), ContextTriggerWidget.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ContextTriggerWidgetGroup contextTriggerWidgetGroup = (ContextTriggerWidgetGroup) obj;
        reverseProtoWriter.writeBytes(contextTriggerWidgetGroup.unknownFields());
        ContextTriggerWidget.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, contextTriggerWidgetGroup.getContext_trigger_widgets());
    }
}
