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
public final class vj extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Relevance.RelevanceType relevanceTypeDecode = Relevance.RelevanceType.RELEVANCE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Relevance(relevanceTypeDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    relevanceTypeDecode = Relevance.RelevanceType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Relevance relevance = (Relevance) obj;
        if (!Intrinsics.e(relevance.getType(), Relevance.RelevanceType.RELEVANCE_TYPE_INVALID.INSTANCE)) {
            Relevance.RelevanceType.ADAPTER.encodeWithTag(protoWriter, 1, relevance.getType());
        }
        if (!Intrinsics.e(relevance.getSection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, relevance.getSection_id());
        }
        protoWriter.writeBytes(relevance.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Relevance relevance = (Relevance) obj;
        int iE = relevance.unknownFields().e();
        if (!Intrinsics.e(relevance.getType(), Relevance.RelevanceType.RELEVANCE_TYPE_INVALID.INSTANCE)) {
            iE += Relevance.RelevanceType.ADAPTER.encodedSizeWithTag(1, relevance.getType());
        }
        return !Intrinsics.e(relevance.getSection_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, relevance.getSection_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Relevance.a((Relevance) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Relevance relevance = (Relevance) obj;
        reverseProtoWriter.writeBytes(relevance.unknownFields());
        if (!Intrinsics.e(relevance.getSection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, relevance.getSection_id());
        }
        if (Intrinsics.e(relevance.getType(), Relevance.RelevanceType.RELEVANCE_TYPE_INVALID.INSTANCE)) {
            return;
        }
        Relevance.RelevanceType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, relevance.getType());
    }
}
