package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class t0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Dimension dimensionDecode = null;
        Dimension dimensionDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BannerStyle(dimensionDecode, dimensionDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        BannerStyle bannerStyle = (BannerStyle) obj;
        if (bannerStyle.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 1, bannerStyle.getWidth());
        }
        if (bannerStyle.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 2, bannerStyle.getHeight());
        }
        protoWriter.writeBytes(bannerStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BannerStyle bannerStyle = (BannerStyle) obj;
        int iE = bannerStyle.unknownFields().e();
        if (bannerStyle.getWidth() != null) {
            iE += Dimension.ADAPTER.encodedSizeWithTag(1, bannerStyle.getWidth());
        }
        return bannerStyle.getHeight() != null ? Dimension.ADAPTER.encodedSizeWithTag(2, bannerStyle.getHeight()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BannerStyle bannerStyle = (BannerStyle) obj;
        Dimension width = bannerStyle.getWidth();
        Dimension dimensionRedact = width != null ? Dimension.ADAPTER.redact(width) : null;
        Dimension height = bannerStyle.getHeight();
        return new BannerStyle(dimensionRedact, height != null ? Dimension.ADAPTER.redact(height) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BannerStyle bannerStyle = (BannerStyle) obj;
        reverseProtoWriter.writeBytes(bannerStyle.unknownFields());
        if (bannerStyle.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 2, bannerStyle.getHeight());
        }
        if (bannerStyle.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 1, bannerStyle.getWidth());
        }
    }
}
