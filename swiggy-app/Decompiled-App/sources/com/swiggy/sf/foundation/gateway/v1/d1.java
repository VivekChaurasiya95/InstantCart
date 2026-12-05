package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Card;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Card cardDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new WidgetInfo(strDecode, cardDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                cardDecode = Card.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        WidgetInfo widgetInfo = (WidgetInfo) obj;
        if (!Intrinsics.e(widgetInfo.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, widgetInfo.getWidget_id());
        }
        if (widgetInfo.getCard() != null) {
            Card.ADAPTER.encodeWithTag(protoWriter, 2, widgetInfo.getCard());
        }
        protoWriter.writeBytes(widgetInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        WidgetInfo widgetInfo = (WidgetInfo) obj;
        int iE = widgetInfo.unknownFields().e();
        if (!Intrinsics.e(widgetInfo.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, widgetInfo.getWidget_id());
        }
        return widgetInfo.getCard() != null ? Card.ADAPTER.encodedSizeWithTag(2, widgetInfo.getCard()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        WidgetInfo widgetInfo = (WidgetInfo) obj;
        Card card = widgetInfo.getCard();
        return WidgetInfo.a(widgetInfo, card != null ? Card.ADAPTER.redact(card) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        WidgetInfo widgetInfo = (WidgetInfo) obj;
        reverseProtoWriter.writeBytes(widgetInfo.unknownFields());
        if (widgetInfo.getCard() != null) {
            Card.ADAPTER.encodeWithTag(reverseProtoWriter, 2, widgetInfo.getCard());
        }
        if (Intrinsics.e(widgetInfo.getWidget_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, widgetInfo.getWidget_id());
    }
}
