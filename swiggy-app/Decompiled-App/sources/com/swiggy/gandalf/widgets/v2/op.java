package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class op extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        Cta ctaDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TickerLayoutCard.TickerCardInfo(strDecode, strDecode3, strDecode2, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TickerLayoutCard.TickerCardInfo tickerCardInfo = (TickerLayoutCard.TickerCardInfo) obj;
        if (!Intrinsics.e(tickerCardInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, tickerCardInfo.getId());
        }
        if (!Intrinsics.e(tickerCardInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, tickerCardInfo.getImage_id());
        }
        if (!Intrinsics.e(tickerCardInfo.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, tickerCardInfo.getText());
        }
        if (tickerCardInfo.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, tickerCardInfo.getAction());
        }
        protoWriter.writeBytes(tickerCardInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TickerLayoutCard.TickerCardInfo tickerCardInfo = (TickerLayoutCard.TickerCardInfo) obj;
        int iE = tickerCardInfo.unknownFields().e();
        if (!Intrinsics.e(tickerCardInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, tickerCardInfo.getId());
        }
        if (!Intrinsics.e(tickerCardInfo.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, tickerCardInfo.getImage_id());
        }
        if (!Intrinsics.e(tickerCardInfo.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, tickerCardInfo.getText());
        }
        return tickerCardInfo.getAction() != null ? Cta.ADAPTER.encodedSizeWithTag(4, tickerCardInfo.getAction()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TickerLayoutCard.TickerCardInfo tickerCardInfo = (TickerLayoutCard.TickerCardInfo) obj;
        Cta action = tickerCardInfo.getAction();
        return TickerLayoutCard.TickerCardInfo.a(tickerCardInfo, action != null ? Cta.ADAPTER.redact(action) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TickerLayoutCard.TickerCardInfo tickerCardInfo = (TickerLayoutCard.TickerCardInfo) obj;
        reverseProtoWriter.writeBytes(tickerCardInfo.unknownFields());
        if (tickerCardInfo.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, tickerCardInfo.getAction());
        }
        if (!Intrinsics.e(tickerCardInfo.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, tickerCardInfo.getText());
        }
        if (!Intrinsics.e(tickerCardInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, tickerCardInfo.getImage_id());
        }
        if (Intrinsics.e(tickerCardInfo.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, tickerCardInfo.getId());
    }
}
