package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        long jLongValue = 0;
        long jLongValue2 = 0;
        long jLongValue3 = 0;
        long jLongValue4 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FacetWidget.RangeSelection(jLongValue, jLongValue2, jLongValue3, jLongValue4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag == 2) {
                jLongValue2 = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag == 3) {
                jLongValue3 = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                jLongValue4 = ProtoAdapter.INT64.decode(protoReader).longValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FacetWidget.RangeSelection rangeSelection = (FacetWidget.RangeSelection) obj;
        if (rangeSelection.getMin_value() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(rangeSelection.getMin_value()));
        }
        if (rangeSelection.getMax_value() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(rangeSelection.getMax_value()));
        }
        if (rangeSelection.getSelected_min_value() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, Long.valueOf(rangeSelection.getSelected_min_value()));
        }
        if (rangeSelection.getSelected_max_value() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 4, Long.valueOf(rangeSelection.getSelected_max_value()));
        }
        protoWriter.writeBytes(rangeSelection.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FacetWidget.RangeSelection rangeSelection = (FacetWidget.RangeSelection) obj;
        int iE = rangeSelection.unknownFields().e();
        if (rangeSelection.getMin_value() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(rangeSelection.getMin_value()));
        }
        if (rangeSelection.getMax_value() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(rangeSelection.getMax_value()));
        }
        if (rangeSelection.getSelected_min_value() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(3, Long.valueOf(rangeSelection.getSelected_min_value()));
        }
        return rangeSelection.getSelected_max_value() != 0 ? ProtoAdapter.INT64.encodedSizeWithTag(4, Long.valueOf(rangeSelection.getSelected_max_value())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return FacetWidget.RangeSelection.a((FacetWidget.RangeSelection) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FacetWidget.RangeSelection rangeSelection = (FacetWidget.RangeSelection) obj;
        reverseProtoWriter.writeBytes(rangeSelection.unknownFields());
        if (rangeSelection.getSelected_max_value() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 4, Long.valueOf(rangeSelection.getSelected_max_value()));
        }
        if (rangeSelection.getSelected_min_value() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 3, Long.valueOf(rangeSelection.getSelected_min_value()));
        }
        if (rangeSelection.getMax_value() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 2, Long.valueOf(rangeSelection.getMax_value()));
        }
        if (rangeSelection.getMin_value() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 1, Long.valueOf(rangeSelection.getMin_value()));
        }
    }
}
