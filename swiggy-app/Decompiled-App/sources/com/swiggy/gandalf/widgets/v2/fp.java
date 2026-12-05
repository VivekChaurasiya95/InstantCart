package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class fp extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        int iIntValue = 0;
        ToggleTextOption toggleTextOptionDecode = null;
        ToggleTextOption toggleTextOptionDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TextLimiter(iIntValue, textInfoDecode, toggleTextOptionDecode, toggleTextOptionDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                toggleTextOptionDecode = ToggleTextOption.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                toggleTextOptionDecode2 = ToggleTextOption.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TextLimiter textLimiter = (TextLimiter) obj;
        if (textLimiter.getMax_concise_lines() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(textLimiter.getMax_concise_lines()));
        }
        if (textLimiter.getTrailing_text() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, textLimiter.getTrailing_text());
        }
        if (textLimiter.getExpand_option() != null) {
            ToggleTextOption.ADAPTER.encodeWithTag(protoWriter, 3, textLimiter.getExpand_option());
        }
        if (textLimiter.getCollapse_option() != null) {
            ToggleTextOption.ADAPTER.encodeWithTag(protoWriter, 4, textLimiter.getCollapse_option());
        }
        protoWriter.writeBytes(textLimiter.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TextLimiter textLimiter = (TextLimiter) obj;
        int iE = textLimiter.unknownFields().e();
        if (textLimiter.getMax_concise_lines() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(textLimiter.getMax_concise_lines()));
        }
        if (textLimiter.getTrailing_text() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, textLimiter.getTrailing_text());
        }
        if (textLimiter.getExpand_option() != null) {
            iE += ToggleTextOption.ADAPTER.encodedSizeWithTag(3, textLimiter.getExpand_option());
        }
        return textLimiter.getCollapse_option() != null ? ToggleTextOption.ADAPTER.encodedSizeWithTag(4, textLimiter.getCollapse_option()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TextLimiter textLimiter = (TextLimiter) obj;
        TextInfo trailing_text = textLimiter.getTrailing_text();
        TextInfo textInfoRedact = trailing_text != null ? TextInfo.ADAPTER.redact(trailing_text) : null;
        ToggleTextOption expand_option = textLimiter.getExpand_option();
        ToggleTextOption toggleTextOptionRedact = expand_option != null ? ToggleTextOption.ADAPTER.redact(expand_option) : null;
        ToggleTextOption collapse_option = textLimiter.getCollapse_option();
        return TextLimiter.a(textLimiter, textInfoRedact, toggleTextOptionRedact, collapse_option != null ? ToggleTextOption.ADAPTER.redact(collapse_option) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TextLimiter textLimiter = (TextLimiter) obj;
        reverseProtoWriter.writeBytes(textLimiter.unknownFields());
        if (textLimiter.getCollapse_option() != null) {
            ToggleTextOption.ADAPTER.encodeWithTag(reverseProtoWriter, 4, textLimiter.getCollapse_option());
        }
        if (textLimiter.getExpand_option() != null) {
            ToggleTextOption.ADAPTER.encodeWithTag(reverseProtoWriter, 3, textLimiter.getExpand_option());
        }
        if (textLimiter.getTrailing_text() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, textLimiter.getTrailing_text());
        }
        if (textLimiter.getMax_concise_lines() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(textLimiter.getMax_concise_lines()));
        }
    }
}
