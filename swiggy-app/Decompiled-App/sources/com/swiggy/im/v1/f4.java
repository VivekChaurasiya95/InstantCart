package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        ReelPageConfigs.HeaderInfo headerInfoDecode = null;
        int iIntValue = 0;
        ReelPageConfigs.ScrollBarConfig scrollBarConfigDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ReelPageConfigs(headerInfoDecode, iIntValue, scrollBarConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                headerInfoDecode = ReelPageConfigs.HeaderInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                scrollBarConfigDecode = ReelPageConfigs.ScrollBarConfig.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ReelPageConfigs reelPageConfigs = (ReelPageConfigs) obj;
        if (reelPageConfigs.getHeader_info() != null) {
            ReelPageConfigs.HeaderInfo.ADAPTER.encodeWithTag(protoWriter, 1, reelPageConfigs.getHeader_info());
        }
        if (reelPageConfigs.getTotal_reels() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(reelPageConfigs.getTotal_reels()));
        }
        if (reelPageConfigs.getScroll_bar_config() != null) {
            ReelPageConfigs.ScrollBarConfig.ADAPTER.encodeWithTag(protoWriter, 3, reelPageConfigs.getScroll_bar_config());
        }
        protoWriter.writeBytes(reelPageConfigs.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ReelPageConfigs reelPageConfigs = (ReelPageConfigs) obj;
        int iE = reelPageConfigs.unknownFields().e();
        if (reelPageConfigs.getHeader_info() != null) {
            iE += ReelPageConfigs.HeaderInfo.ADAPTER.encodedSizeWithTag(1, reelPageConfigs.getHeader_info());
        }
        if (reelPageConfigs.getTotal_reels() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(reelPageConfigs.getTotal_reels()));
        }
        return reelPageConfigs.getScroll_bar_config() != null ? ReelPageConfigs.ScrollBarConfig.ADAPTER.encodedSizeWithTag(3, reelPageConfigs.getScroll_bar_config()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ReelPageConfigs reelPageConfigs = (ReelPageConfigs) obj;
        ReelPageConfigs.HeaderInfo header_info = reelPageConfigs.getHeader_info();
        ReelPageConfigs.HeaderInfo headerInfoRedact = header_info != null ? ReelPageConfigs.HeaderInfo.ADAPTER.redact(header_info) : null;
        ReelPageConfigs.ScrollBarConfig scroll_bar_config = reelPageConfigs.getScroll_bar_config();
        return ReelPageConfigs.a(reelPageConfigs, headerInfoRedact, scroll_bar_config != null ? ReelPageConfigs.ScrollBarConfig.ADAPTER.redact(scroll_bar_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ReelPageConfigs reelPageConfigs = (ReelPageConfigs) obj;
        reverseProtoWriter.writeBytes(reelPageConfigs.unknownFields());
        if (reelPageConfigs.getScroll_bar_config() != null) {
            ReelPageConfigs.ScrollBarConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 3, reelPageConfigs.getScroll_bar_config());
        }
        if (reelPageConfigs.getTotal_reels() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(reelPageConfigs.getTotal_reels()));
        }
        if (reelPageConfigs.getHeader_info() != null) {
            ReelPageConfigs.HeaderInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, reelPageConfigs.getHeader_info());
        }
    }
}
