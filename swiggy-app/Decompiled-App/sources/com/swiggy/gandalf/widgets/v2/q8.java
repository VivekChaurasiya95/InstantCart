package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        GridWidget gridWidgetDecode = null;
        GenricBottomButton genricBottomButtonDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GenericWidgetWithBottomButton(gridWidgetDecode, genricBottomButtonDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                gridWidgetDecode = GridWidget.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                genricBottomButtonDecode = GenricBottomButton.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GenericWidgetWithBottomButton genericWidgetWithBottomButton = (GenericWidgetWithBottomButton) obj;
        if (genericWidgetWithBottomButton.getWidget() != null) {
            GridWidget.ADAPTER.encodeWithTag(protoWriter, 1, genericWidgetWithBottomButton.getWidget());
        }
        if (genericWidgetWithBottomButton.getButton() != null) {
            GenricBottomButton.ADAPTER.encodeWithTag(protoWriter, 2, genericWidgetWithBottomButton.getButton());
        }
        protoWriter.writeBytes(genericWidgetWithBottomButton.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GenericWidgetWithBottomButton genericWidgetWithBottomButton = (GenericWidgetWithBottomButton) obj;
        int iE = genericWidgetWithBottomButton.unknownFields().e();
        if (genericWidgetWithBottomButton.getWidget() != null) {
            iE += GridWidget.ADAPTER.encodedSizeWithTag(1, genericWidgetWithBottomButton.getWidget());
        }
        return genericWidgetWithBottomButton.getButton() != null ? GenricBottomButton.ADAPTER.encodedSizeWithTag(2, genericWidgetWithBottomButton.getButton()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GenericWidgetWithBottomButton genericWidgetWithBottomButton = (GenericWidgetWithBottomButton) obj;
        GridWidget widget = genericWidgetWithBottomButton.getWidget();
        GridWidget gridWidgetRedact = widget != null ? GridWidget.ADAPTER.redact(widget) : null;
        GenricBottomButton button = genericWidgetWithBottomButton.getButton();
        return new GenericWidgetWithBottomButton(gridWidgetRedact, button != null ? GenricBottomButton.ADAPTER.redact(button) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GenericWidgetWithBottomButton genericWidgetWithBottomButton = (GenericWidgetWithBottomButton) obj;
        reverseProtoWriter.writeBytes(genericWidgetWithBottomButton.unknownFields());
        if (genericWidgetWithBottomButton.getButton() != null) {
            GenricBottomButton.ADAPTER.encodeWithTag(reverseProtoWriter, 2, genericWidgetWithBottomButton.getButton());
        }
        if (genericWidgetWithBottomButton.getWidget() != null) {
            GridWidget.ADAPTER.encodeWithTag(reverseProtoWriter, 1, genericWidgetWithBottomButton.getWidget());
        }
    }
}
