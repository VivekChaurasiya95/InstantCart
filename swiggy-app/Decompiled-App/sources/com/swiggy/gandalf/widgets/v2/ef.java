package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ef extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        long jLongValue = 0;
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MoreFilter(strDecode, strDecode2, strDecode3, jLongValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MoreFilter moreFilter = (MoreFilter) obj;
        if (!Intrinsics.e(moreFilter.getLabel(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, moreFilter.getLabel());
        }
        if (!Intrinsics.e(moreFilter.getPlaceholder(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, moreFilter.getPlaceholder());
        }
        if (!Intrinsics.e(moreFilter.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, moreFilter.getIcon());
        }
        if (moreFilter.getThreshold() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 4, Long.valueOf(moreFilter.getThreshold()));
        }
        protoWriter.writeBytes(moreFilter.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MoreFilter moreFilter = (MoreFilter) obj;
        int iE = moreFilter.unknownFields().e();
        if (!Intrinsics.e(moreFilter.getLabel(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, moreFilter.getLabel());
        }
        if (!Intrinsics.e(moreFilter.getPlaceholder(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, moreFilter.getPlaceholder());
        }
        if (!Intrinsics.e(moreFilter.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, moreFilter.getIcon());
        }
        return moreFilter.getThreshold() != 0 ? ProtoAdapter.INT64.encodedSizeWithTag(4, Long.valueOf(moreFilter.getThreshold())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return MoreFilter.a((MoreFilter) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MoreFilter moreFilter = (MoreFilter) obj;
        reverseProtoWriter.writeBytes(moreFilter.unknownFields());
        if (moreFilter.getThreshold() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 4, Long.valueOf(moreFilter.getThreshold()));
        }
        if (!Intrinsics.e(moreFilter.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, moreFilter.getIcon());
        }
        if (!Intrinsics.e(moreFilter.getPlaceholder(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, moreFilter.getPlaceholder());
        }
        if (Intrinsics.e(moreFilter.getLabel(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, moreFilter.getLabel());
    }
}
