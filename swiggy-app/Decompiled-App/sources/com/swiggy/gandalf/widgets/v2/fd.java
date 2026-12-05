package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class fd extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        ToggleTextOption toggleTextOptionDecode = null;
        int iIntValue = 0;
        boolean zBooleanValue = false;
        ToggleTextOption toggleTextOptionDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Limiter(iIntValue, toggleTextOptionDecode, toggleTextOptionDecode2, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                toggleTextOptionDecode = ToggleTextOption.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                toggleTextOptionDecode2 = ToggleTextOption.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Limiter limiter = (Limiter) obj;
        if (limiter.getMax_items() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(limiter.getMax_items()));
        }
        if (limiter.getExpand_option() != null) {
            ToggleTextOption.ADAPTER.encodeWithTag(protoWriter, 2, limiter.getExpand_option());
        }
        if (limiter.getCollapse_option() != null) {
            ToggleTextOption.ADAPTER.encodeWithTag(protoWriter, 3, limiter.getCollapse_option());
        }
        if (limiter.getCollapse_by_default()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(limiter.getCollapse_by_default()));
        }
        protoWriter.writeBytes(limiter.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Limiter limiter = (Limiter) obj;
        int iE = limiter.unknownFields().e();
        if (limiter.getMax_items() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(limiter.getMax_items()));
        }
        if (limiter.getExpand_option() != null) {
            iE += ToggleTextOption.ADAPTER.encodedSizeWithTag(2, limiter.getExpand_option());
        }
        if (limiter.getCollapse_option() != null) {
            iE += ToggleTextOption.ADAPTER.encodedSizeWithTag(3, limiter.getCollapse_option());
        }
        return limiter.getCollapse_by_default() ? ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(limiter.getCollapse_by_default())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Limiter limiter = (Limiter) obj;
        ToggleTextOption expand_option = limiter.getExpand_option();
        ToggleTextOption toggleTextOptionRedact = expand_option != null ? ToggleTextOption.ADAPTER.redact(expand_option) : null;
        ToggleTextOption collapse_option = limiter.getCollapse_option();
        return Limiter.a(limiter, toggleTextOptionRedact, collapse_option != null ? ToggleTextOption.ADAPTER.redact(collapse_option) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Limiter limiter = (Limiter) obj;
        reverseProtoWriter.writeBytes(limiter.unknownFields());
        if (limiter.getCollapse_by_default()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(limiter.getCollapse_by_default()));
        }
        if (limiter.getCollapse_option() != null) {
            ToggleTextOption.ADAPTER.encodeWithTag(reverseProtoWriter, 3, limiter.getCollapse_option());
        }
        if (limiter.getExpand_option() != null) {
            ToggleTextOption.ADAPTER.encodeWithTag(reverseProtoWriter, 2, limiter.getExpand_option());
        }
        if (limiter.getMax_items() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(limiter.getMax_items()));
        }
    }
}
