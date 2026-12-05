package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        SegmentInfo segmentInfoDecode = null;
        OffersInfo offersInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OffersTab(segmentInfoDecode, offersInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                segmentInfoDecode = SegmentInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                offersInfoDecode = OffersInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OffersTab offersTab = (OffersTab) obj;
        if (offersTab.getTab_info() != null) {
            SegmentInfo.ADAPTER.encodeWithTag(protoWriter, 1, offersTab.getTab_info());
        }
        if (offersTab.getTab_offers() != null) {
            OffersInfo.ADAPTER.encodeWithTag(protoWriter, 2, offersTab.getTab_offers());
        }
        protoWriter.writeBytes(offersTab.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OffersTab offersTab = (OffersTab) obj;
        int iE = offersTab.unknownFields().e();
        if (offersTab.getTab_info() != null) {
            iE += SegmentInfo.ADAPTER.encodedSizeWithTag(1, offersTab.getTab_info());
        }
        return offersTab.getTab_offers() != null ? OffersInfo.ADAPTER.encodedSizeWithTag(2, offersTab.getTab_offers()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OffersTab offersTab = (OffersTab) obj;
        SegmentInfo tab_info = offersTab.getTab_info();
        SegmentInfo segmentInfoRedact = tab_info != null ? SegmentInfo.ADAPTER.redact(tab_info) : null;
        OffersInfo tab_offers = offersTab.getTab_offers();
        return new OffersTab(segmentInfoRedact, tab_offers != null ? OffersInfo.ADAPTER.redact(tab_offers) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OffersTab offersTab = (OffersTab) obj;
        reverseProtoWriter.writeBytes(offersTab.unknownFields());
        if (offersTab.getTab_offers() != null) {
            OffersInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, offersTab.getTab_offers());
        }
        if (offersTab.getTab_info() != null) {
            SegmentInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, offersTab.getTab_info());
        }
    }
}
