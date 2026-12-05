package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class vh extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        GridElements gridElementsDecode = null;
        int iIntValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PmmConfig(gridElementsDecode, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                gridElementsDecode = GridElements.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PmmConfig pmmConfig = (PmmConfig) obj;
        if (pmmConfig.getPmm_asset() != null) {
            GridElements.ADAPTER.encodeWithTag(protoWriter, 1, pmmConfig.getPmm_asset());
        }
        if (pmmConfig.getPmm_scroll_threshold() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(pmmConfig.getPmm_scroll_threshold()));
        }
        protoWriter.writeBytes(pmmConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PmmConfig pmmConfig = (PmmConfig) obj;
        int iE = pmmConfig.unknownFields().e();
        if (pmmConfig.getPmm_asset() != null) {
            iE += GridElements.ADAPTER.encodedSizeWithTag(1, pmmConfig.getPmm_asset());
        }
        return pmmConfig.getPmm_scroll_threshold() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(pmmConfig.getPmm_scroll_threshold())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PmmConfig pmmConfig = (PmmConfig) obj;
        GridElements pmm_asset = pmmConfig.getPmm_asset();
        return PmmConfig.a(pmmConfig, pmm_asset != null ? GridElements.ADAPTER.redact(pmm_asset) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PmmConfig pmmConfig = (PmmConfig) obj;
        reverseProtoWriter.writeBytes(pmmConfig.unknownFields());
        if (pmmConfig.getPmm_scroll_threshold() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(pmmConfig.getPmm_scroll_threshold()));
        }
        if (pmmConfig.getPmm_asset() != null) {
            GridElements.ADAPTER.encodeWithTag(reverseProtoWriter, 1, pmmConfig.getPmm_asset());
        }
    }
}
