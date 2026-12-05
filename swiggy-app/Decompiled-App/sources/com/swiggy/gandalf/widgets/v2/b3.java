package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Padding paddingDecode = null;
        CornerRadius cornerRadiusDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CardListStyle(paddingDecode, cornerRadiusDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                paddingDecode = Padding.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                cornerRadiusDecode = CornerRadius.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CardListStyle cardListStyle = (CardListStyle) obj;
        if (cardListStyle.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 1, cardListStyle.getPadding());
        }
        if (cardListStyle.getCorner_radius() != null) {
            CornerRadius.ADAPTER.encodeWithTag(protoWriter, 2, cardListStyle.getCorner_radius());
        }
        protoWriter.writeBytes(cardListStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CardListStyle cardListStyle = (CardListStyle) obj;
        int iE = cardListStyle.unknownFields().e();
        if (cardListStyle.getPadding() != null) {
            iE += Padding.ADAPTER.encodedSizeWithTag(1, cardListStyle.getPadding());
        }
        return cardListStyle.getCorner_radius() != null ? CornerRadius.ADAPTER.encodedSizeWithTag(2, cardListStyle.getCorner_radius()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CardListStyle cardListStyle = (CardListStyle) obj;
        Padding padding = cardListStyle.getPadding();
        Padding paddingRedact = padding != null ? Padding.ADAPTER.redact(padding) : null;
        CornerRadius corner_radius = cardListStyle.getCorner_radius();
        return new CardListStyle(paddingRedact, corner_radius != null ? CornerRadius.ADAPTER.redact(corner_radius) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CardListStyle cardListStyle = (CardListStyle) obj;
        reverseProtoWriter.writeBytes(cardListStyle.unknownFields());
        if (cardListStyle.getCorner_radius() != null) {
            CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 2, cardListStyle.getCorner_radius());
        }
        if (cardListStyle.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 1, cardListStyle.getPadding());
        }
    }
}
