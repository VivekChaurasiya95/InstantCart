package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class qf extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        MxNFlipTextCardInfo.FlipTextCardInfo flipTextCardInfoDecode = null;
        ItemStyle itemStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MxNFlipTextCardInfo(flipTextCardInfoDecode, itemStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                flipTextCardInfoDecode = MxNFlipTextCardInfo.FlipTextCardInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                itemStyleDecode = ItemStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MxNFlipTextCardInfo mxNFlipTextCardInfo = (MxNFlipTextCardInfo) obj;
        if (mxNFlipTextCardInfo.getInfo() != null) {
            MxNFlipTextCardInfo.FlipTextCardInfo.ADAPTER.encodeWithTag(protoWriter, 1, mxNFlipTextCardInfo.getInfo());
        }
        if (mxNFlipTextCardInfo.getStyle() != null) {
            ItemStyle.ADAPTER.encodeWithTag(protoWriter, 2, mxNFlipTextCardInfo.getStyle());
        }
        protoWriter.writeBytes(mxNFlipTextCardInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MxNFlipTextCardInfo mxNFlipTextCardInfo = (MxNFlipTextCardInfo) obj;
        int iE = mxNFlipTextCardInfo.unknownFields().e();
        if (mxNFlipTextCardInfo.getInfo() != null) {
            iE += MxNFlipTextCardInfo.FlipTextCardInfo.ADAPTER.encodedSizeWithTag(1, mxNFlipTextCardInfo.getInfo());
        }
        return mxNFlipTextCardInfo.getStyle() != null ? ItemStyle.ADAPTER.encodedSizeWithTag(2, mxNFlipTextCardInfo.getStyle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MxNFlipTextCardInfo mxNFlipTextCardInfo = (MxNFlipTextCardInfo) obj;
        MxNFlipTextCardInfo.FlipTextCardInfo info = mxNFlipTextCardInfo.getInfo();
        MxNFlipTextCardInfo.FlipTextCardInfo flipTextCardInfoRedact = info != null ? MxNFlipTextCardInfo.FlipTextCardInfo.ADAPTER.redact(info) : null;
        ItemStyle style = mxNFlipTextCardInfo.getStyle();
        return new MxNFlipTextCardInfo(flipTextCardInfoRedact, style != null ? ItemStyle.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MxNFlipTextCardInfo mxNFlipTextCardInfo = (MxNFlipTextCardInfo) obj;
        reverseProtoWriter.writeBytes(mxNFlipTextCardInfo.unknownFields());
        if (mxNFlipTextCardInfo.getStyle() != null) {
            ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, mxNFlipTextCardInfo.getStyle());
        }
        if (mxNFlipTextCardInfo.getInfo() != null) {
            MxNFlipTextCardInfo.FlipTextCardInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, mxNFlipTextCardInfo.getInfo());
        }
    }
}
