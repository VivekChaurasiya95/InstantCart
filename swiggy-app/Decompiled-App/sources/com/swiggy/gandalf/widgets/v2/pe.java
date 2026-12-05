package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class pe extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Dimension dimensionDecode = null;
        Dimension dimensionDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MediaCard.MediaCardStyle(dimensionDecode, dimensionDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        MediaCard.MediaCardStyle mediaCardStyle = (MediaCard.MediaCardStyle) obj;
        if (mediaCardStyle.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 1, mediaCardStyle.getWidth());
        }
        if (mediaCardStyle.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 2, mediaCardStyle.getHeight());
        }
        protoWriter.writeBytes(mediaCardStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MediaCard.MediaCardStyle mediaCardStyle = (MediaCard.MediaCardStyle) obj;
        int iE = mediaCardStyle.unknownFields().e();
        if (mediaCardStyle.getWidth() != null) {
            iE += Dimension.ADAPTER.encodedSizeWithTag(1, mediaCardStyle.getWidth());
        }
        return mediaCardStyle.getHeight() != null ? Dimension.ADAPTER.encodedSizeWithTag(2, mediaCardStyle.getHeight()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MediaCard.MediaCardStyle mediaCardStyle = (MediaCard.MediaCardStyle) obj;
        Dimension width = mediaCardStyle.getWidth();
        Dimension dimensionRedact = width != null ? Dimension.ADAPTER.redact(width) : null;
        Dimension height = mediaCardStyle.getHeight();
        return new MediaCard.MediaCardStyle(dimensionRedact, height != null ? Dimension.ADAPTER.redact(height) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MediaCard.MediaCardStyle mediaCardStyle = (MediaCard.MediaCardStyle) obj;
        reverseProtoWriter.writeBytes(mediaCardStyle.unknownFields());
        if (mediaCardStyle.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 2, mediaCardStyle.getHeight());
        }
        if (mediaCardStyle.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 1, mediaCardStyle.getWidth());
        }
    }
}
