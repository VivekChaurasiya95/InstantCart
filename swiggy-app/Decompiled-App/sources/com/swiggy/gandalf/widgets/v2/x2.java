package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        StylizedText stylizedTextDecode = null;
        SuperButton superButtonDecode = null;
        boolean zBooleanValue = false;
        StylizedText stylizedTextDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CalloutWidgetItem(stylizedTextDecode, stylizedTextDecode2, superButtonDecode, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                stylizedTextDecode = StylizedText.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                stylizedTextDecode2 = StylizedText.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                superButtonDecode = SuperButton.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CalloutWidgetItem calloutWidgetItem = (CalloutWidgetItem) obj;
        if (calloutWidgetItem.getTitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 1, calloutWidgetItem.getTitle());
        }
        if (calloutWidgetItem.getSub_title() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 2, calloutWidgetItem.getSub_title());
        }
        if (calloutWidgetItem.getButton() != null) {
            SuperButton.ADAPTER.encodeWithTag(protoWriter, 3, calloutWidgetItem.getButton());
        }
        if (calloutWidgetItem.getShow_divider()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(calloutWidgetItem.getShow_divider()));
        }
        protoWriter.writeBytes(calloutWidgetItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CalloutWidgetItem calloutWidgetItem = (CalloutWidgetItem) obj;
        int iE = calloutWidgetItem.unknownFields().e();
        if (calloutWidgetItem.getTitle() != null) {
            iE += StylizedText.ADAPTER.encodedSizeWithTag(1, calloutWidgetItem.getTitle());
        }
        if (calloutWidgetItem.getSub_title() != null) {
            iE += StylizedText.ADAPTER.encodedSizeWithTag(2, calloutWidgetItem.getSub_title());
        }
        if (calloutWidgetItem.getButton() != null) {
            iE += SuperButton.ADAPTER.encodedSizeWithTag(3, calloutWidgetItem.getButton());
        }
        return calloutWidgetItem.getShow_divider() ? ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(calloutWidgetItem.getShow_divider())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CalloutWidgetItem calloutWidgetItem = (CalloutWidgetItem) obj;
        StylizedText title = calloutWidgetItem.getTitle();
        StylizedText stylizedTextRedact = title != null ? StylizedText.ADAPTER.redact(title) : null;
        StylizedText sub_title = calloutWidgetItem.getSub_title();
        StylizedText stylizedTextRedact2 = sub_title != null ? StylizedText.ADAPTER.redact(sub_title) : null;
        SuperButton button = calloutWidgetItem.getButton();
        return CalloutWidgetItem.a(calloutWidgetItem, stylizedTextRedact, stylizedTextRedact2, button != null ? SuperButton.ADAPTER.redact(button) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CalloutWidgetItem calloutWidgetItem = (CalloutWidgetItem) obj;
        reverseProtoWriter.writeBytes(calloutWidgetItem.unknownFields());
        if (calloutWidgetItem.getShow_divider()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(calloutWidgetItem.getShow_divider()));
        }
        if (calloutWidgetItem.getButton() != null) {
            SuperButton.ADAPTER.encodeWithTag(reverseProtoWriter, 3, calloutWidgetItem.getButton());
        }
        if (calloutWidgetItem.getSub_title() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 2, calloutWidgetItem.getSub_title());
        }
        if (calloutWidgetItem.getTitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 1, calloutWidgetItem.getTitle());
        }
    }
}
