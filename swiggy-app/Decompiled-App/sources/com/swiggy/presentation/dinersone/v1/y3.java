package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class y3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TileMedia tileMediaDecode = null;
        Overlay overlayDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TileMediaSection(tileMediaDecode, overlayDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                tileMediaDecode = TileMedia.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                overlayDecode = Overlay.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TileMediaSection tileMediaSection = (TileMediaSection) obj;
        if (tileMediaSection.getMedia() != null) {
            TileMedia.ADAPTER.encodeWithTag(protoWriter, 1, tileMediaSection.getMedia());
        }
        if (tileMediaSection.getOverlay() != null) {
            Overlay.ADAPTER.encodeWithTag(protoWriter, 2, tileMediaSection.getOverlay());
        }
        protoWriter.writeBytes(tileMediaSection.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TileMediaSection tileMediaSection = (TileMediaSection) obj;
        int iE = tileMediaSection.unknownFields().e();
        if (tileMediaSection.getMedia() != null) {
            iE += TileMedia.ADAPTER.encodedSizeWithTag(1, tileMediaSection.getMedia());
        }
        return tileMediaSection.getOverlay() != null ? Overlay.ADAPTER.encodedSizeWithTag(2, tileMediaSection.getOverlay()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TileMediaSection tileMediaSection = (TileMediaSection) obj;
        TileMedia media = tileMediaSection.getMedia();
        TileMedia tileMediaRedact = media != null ? TileMedia.ADAPTER.redact(media) : null;
        Overlay overlay = tileMediaSection.getOverlay();
        return new TileMediaSection(tileMediaRedact, overlay != null ? Overlay.ADAPTER.redact(overlay) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TileMediaSection tileMediaSection = (TileMediaSection) obj;
        reverseProtoWriter.writeBytes(tileMediaSection.unknownFields());
        if (tileMediaSection.getOverlay() != null) {
            Overlay.ADAPTER.encodeWithTag(reverseProtoWriter, 2, tileMediaSection.getOverlay());
        }
        if (tileMediaSection.getMedia() != null) {
            TileMedia.ADAPTER.encodeWithTag(reverseProtoWriter, 1, tileMediaSection.getMedia());
        }
    }
}
