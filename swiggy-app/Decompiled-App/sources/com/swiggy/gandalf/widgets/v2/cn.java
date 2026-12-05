package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class cn extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Alignment alignmentDecode = Alignment.ALIGNMENT_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Dimension dimensionDecode = null;
        Dimension dimensionDecode2 = null;
        Style.Background backgroundDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Style(dimensionDecode, dimensionDecode2, alignmentDecode, backgroundDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                dimensionDecode = Dimension.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                dimensionDecode2 = Dimension.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                try {
                    alignmentDecode = Alignment.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                backgroundDecode = Style.Background.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Style style = (Style) obj;
        if (style.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 1, style.getWidth());
        }
        if (style.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 2, style.getHeight());
        }
        if (!Intrinsics.e(style.getAlignment(), Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            Alignment.ADAPTER.encodeWithTag(protoWriter, 3, style.getAlignment());
        }
        if (style.getBackground() != null) {
            Style.Background.ADAPTER.encodeWithTag(protoWriter, 4, style.getBackground());
        }
        protoWriter.writeBytes(style.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Style style = (Style) obj;
        int iE = style.unknownFields().e();
        if (style.getWidth() != null) {
            iE += Dimension.ADAPTER.encodedSizeWithTag(1, style.getWidth());
        }
        if (style.getHeight() != null) {
            iE += Dimension.ADAPTER.encodedSizeWithTag(2, style.getHeight());
        }
        if (!Intrinsics.e(style.getAlignment(), Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            iE += Alignment.ADAPTER.encodedSizeWithTag(3, style.getAlignment());
        }
        return style.getBackground() != null ? Style.Background.ADAPTER.encodedSizeWithTag(4, style.getBackground()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Style style = (Style) obj;
        Dimension width = style.getWidth();
        Dimension dimensionRedact = width != null ? Dimension.ADAPTER.redact(width) : null;
        Dimension height = style.getHeight();
        Dimension dimensionRedact2 = height != null ? Dimension.ADAPTER.redact(height) : null;
        Style.Background background = style.getBackground();
        return Style.a(style, dimensionRedact, dimensionRedact2, background != null ? Style.Background.ADAPTER.redact(background) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Style style = (Style) obj;
        reverseProtoWriter.writeBytes(style.unknownFields());
        if (style.getBackground() != null) {
            Style.Background.ADAPTER.encodeWithTag(reverseProtoWriter, 4, style.getBackground());
        }
        if (!Intrinsics.e(style.getAlignment(), Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            Alignment.ADAPTER.encodeWithTag(reverseProtoWriter, 3, style.getAlignment());
        }
        if (style.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 2, style.getHeight());
        }
        if (style.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 1, style.getWidth());
        }
    }
}
