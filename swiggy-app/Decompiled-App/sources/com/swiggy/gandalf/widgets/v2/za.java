package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class za extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Dimension dimensionDecode = null;
        Dimension dimensionDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ImageInfoLayoutCard.ItemStyle(dimensionDecode, dimensionDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                dimensionDecode = Dimension.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                dimensionDecode2 = Dimension.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ImageInfoLayoutCard.ItemStyle itemStyle = (ImageInfoLayoutCard.ItemStyle) obj;
        if (itemStyle.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 1, itemStyle.getWidth());
        }
        if (itemStyle.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 2, itemStyle.getHeight());
        }
        protoWriter.writeBytes(itemStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ImageInfoLayoutCard.ItemStyle itemStyle = (ImageInfoLayoutCard.ItemStyle) obj;
        int iE = itemStyle.unknownFields().e();
        if (itemStyle.getWidth() != null) {
            iE += Dimension.ADAPTER.encodedSizeWithTag(1, itemStyle.getWidth());
        }
        return itemStyle.getHeight() != null ? Dimension.ADAPTER.encodedSizeWithTag(2, itemStyle.getHeight()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ImageInfoLayoutCard.ItemStyle itemStyle = (ImageInfoLayoutCard.ItemStyle) obj;
        Dimension width = itemStyle.getWidth();
        Dimension dimensionRedact = width != null ? Dimension.ADAPTER.redact(width) : null;
        Dimension height = itemStyle.getHeight();
        return new ImageInfoLayoutCard.ItemStyle(dimensionRedact, height != null ? Dimension.ADAPTER.redact(height) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ImageInfoLayoutCard.ItemStyle itemStyle = (ImageInfoLayoutCard.ItemStyle) obj;
        reverseProtoWriter.writeBytes(itemStyle.unknownFields());
        if (itemStyle.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 2, itemStyle.getHeight());
        }
        if (itemStyle.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 1, itemStyle.getWidth());
        }
    }
}
