package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Dimension dimensionDecode = null;
        boolean zBooleanValue = false;
        String strDecode = "";
        Dimension dimensionDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CtaIconStyle(dimensionDecode, dimensionDecode2, strDecode, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                dimensionDecode = Dimension.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                dimensionDecode2 = Dimension.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CtaIconStyle ctaIconStyle = (CtaIconStyle) obj;
        if (ctaIconStyle.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 1, ctaIconStyle.getHeight());
        }
        if (ctaIconStyle.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 2, ctaIconStyle.getWidth());
        }
        if (!Intrinsics.e(ctaIconStyle.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, ctaIconStyle.getColor());
        }
        if (ctaIconStyle.getShow_icon()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(ctaIconStyle.getShow_icon()));
        }
        protoWriter.writeBytes(ctaIconStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CtaIconStyle ctaIconStyle = (CtaIconStyle) obj;
        int iE = ctaIconStyle.unknownFields().e();
        if (ctaIconStyle.getHeight() != null) {
            iE += Dimension.ADAPTER.encodedSizeWithTag(1, ctaIconStyle.getHeight());
        }
        if (ctaIconStyle.getWidth() != null) {
            iE += Dimension.ADAPTER.encodedSizeWithTag(2, ctaIconStyle.getWidth());
        }
        if (!Intrinsics.e(ctaIconStyle.getColor(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, ctaIconStyle.getColor());
        }
        return ctaIconStyle.getShow_icon() ? ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(ctaIconStyle.getShow_icon())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CtaIconStyle ctaIconStyle = (CtaIconStyle) obj;
        Dimension height = ctaIconStyle.getHeight();
        Dimension dimensionRedact = height != null ? Dimension.ADAPTER.redact(height) : null;
        Dimension width = ctaIconStyle.getWidth();
        return CtaIconStyle.a(ctaIconStyle, dimensionRedact, width != null ? Dimension.ADAPTER.redact(width) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CtaIconStyle ctaIconStyle = (CtaIconStyle) obj;
        reverseProtoWriter.writeBytes(ctaIconStyle.unknownFields());
        if (ctaIconStyle.getShow_icon()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(ctaIconStyle.getShow_icon()));
        }
        if (!Intrinsics.e(ctaIconStyle.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, ctaIconStyle.getColor());
        }
        if (ctaIconStyle.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 2, ctaIconStyle.getWidth());
        }
        if (ctaIconStyle.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 1, ctaIconStyle.getHeight());
        }
    }
}
