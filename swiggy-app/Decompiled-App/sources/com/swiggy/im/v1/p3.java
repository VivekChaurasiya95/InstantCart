package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        StickyBar stickyBarDecode = null;
        int iIntValue2 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PdpPageConfigs(iIntValue, iIntValue2, stickyBarDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                stickyBarDecode = StickyBar.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PdpPageConfigs pdpPageConfigs = (PdpPageConfigs) obj;
        if (pdpPageConfigs.getPdp_landing_page_image_index() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(pdpPageConfigs.getPdp_landing_page_image_index()));
        }
        if (pdpPageConfigs.getPdp_view_similar_index() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(pdpPageConfigs.getPdp_view_similar_index()));
        }
        if (pdpPageConfigs.getSticky_bar() != null) {
            StickyBar.ADAPTER.encodeWithTag(protoWriter, 3, pdpPageConfigs.getSticky_bar());
        }
        protoWriter.writeBytes(pdpPageConfigs.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PdpPageConfigs pdpPageConfigs = (PdpPageConfigs) obj;
        int iE = pdpPageConfigs.unknownFields().e();
        if (pdpPageConfigs.getPdp_landing_page_image_index() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(pdpPageConfigs.getPdp_landing_page_image_index()));
        }
        if (pdpPageConfigs.getPdp_view_similar_index() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(pdpPageConfigs.getPdp_view_similar_index()));
        }
        return pdpPageConfigs.getSticky_bar() != null ? StickyBar.ADAPTER.encodedSizeWithTag(3, pdpPageConfigs.getSticky_bar()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PdpPageConfigs pdpPageConfigs = (PdpPageConfigs) obj;
        StickyBar sticky_bar = pdpPageConfigs.getSticky_bar();
        return PdpPageConfigs.a(pdpPageConfigs, sticky_bar != null ? StickyBar.ADAPTER.redact(sticky_bar) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PdpPageConfigs pdpPageConfigs = (PdpPageConfigs) obj;
        reverseProtoWriter.writeBytes(pdpPageConfigs.unknownFields());
        if (pdpPageConfigs.getSticky_bar() != null) {
            StickyBar.ADAPTER.encodeWithTag(reverseProtoWriter, 3, pdpPageConfigs.getSticky_bar());
        }
        if (pdpPageConfigs.getPdp_view_similar_index() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(pdpPageConfigs.getPdp_view_similar_index()));
        }
        if (pdpPageConfigs.getPdp_landing_page_image_index() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(pdpPageConfigs.getPdp_landing_page_image_index()));
        }
    }
}
