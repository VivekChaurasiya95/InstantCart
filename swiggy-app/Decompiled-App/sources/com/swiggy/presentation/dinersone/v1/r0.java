package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.Margin;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Dimension dimensionDecode = null;
        Dimension dimensionDecode2 = null;
        Margin marginDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DynamicBanner.LogoStyle(dimensionDecode, dimensionDecode2, marginDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                dimensionDecode = Dimension.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                dimensionDecode2 = Dimension.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                marginDecode = Margin.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DynamicBanner.LogoStyle logoStyle = (DynamicBanner.LogoStyle) obj;
        if (logoStyle.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 1, logoStyle.getHeight());
        }
        if (logoStyle.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 2, logoStyle.getWidth());
        }
        if (logoStyle.getMargin() != null) {
            Margin.ADAPTER.encodeWithTag(protoWriter, 3, logoStyle.getMargin());
        }
        protoWriter.writeBytes(logoStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DynamicBanner.LogoStyle logoStyle = (DynamicBanner.LogoStyle) obj;
        int iE = logoStyle.unknownFields().e();
        if (logoStyle.getHeight() != null) {
            iE += Dimension.ADAPTER.encodedSizeWithTag(1, logoStyle.getHeight());
        }
        if (logoStyle.getWidth() != null) {
            iE += Dimension.ADAPTER.encodedSizeWithTag(2, logoStyle.getWidth());
        }
        return logoStyle.getMargin() != null ? Margin.ADAPTER.encodedSizeWithTag(3, logoStyle.getMargin()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DynamicBanner.LogoStyle logoStyle = (DynamicBanner.LogoStyle) obj;
        Dimension height = logoStyle.getHeight();
        Dimension dimensionRedact = height != null ? Dimension.ADAPTER.redact(height) : null;
        Dimension width = logoStyle.getWidth();
        Dimension dimensionRedact2 = width != null ? Dimension.ADAPTER.redact(width) : null;
        Margin margin = logoStyle.getMargin();
        return new DynamicBanner.LogoStyle(dimensionRedact, dimensionRedact2, margin != null ? Margin.ADAPTER.redact(margin) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DynamicBanner.LogoStyle logoStyle = (DynamicBanner.LogoStyle) obj;
        reverseProtoWriter.writeBytes(logoStyle.unknownFields());
        if (logoStyle.getMargin() != null) {
            Margin.ADAPTER.encodeWithTag(reverseProtoWriter, 3, logoStyle.getMargin());
        }
        if (logoStyle.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 2, logoStyle.getWidth());
        }
        if (logoStyle.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 1, logoStyle.getHeight());
        }
    }
}
