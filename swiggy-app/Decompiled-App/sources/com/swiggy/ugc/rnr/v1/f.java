package com.swiggy.ugc.rnr.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        RatingDisposition.Type typeDecode = RatingDisposition.Type.TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RatingDisposition(typeDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    typeDecode = RatingDisposition.Type.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(RatingDisposition.Disposition.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RatingDisposition ratingDisposition = (RatingDisposition) obj;
        if (!Intrinsics.e(ratingDisposition.getType(), RatingDisposition.Type.TYPE_INVALID.INSTANCE)) {
            RatingDisposition.Type.ADAPTER.encodeWithTag(protoWriter, 1, ratingDisposition.getType());
        }
        RatingDisposition.Disposition.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, ratingDisposition.getDispositions());
        protoWriter.writeBytes(ratingDisposition.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RatingDisposition ratingDisposition = (RatingDisposition) obj;
        int iE = ratingDisposition.unknownFields().e();
        if (!Intrinsics.e(ratingDisposition.getType(), RatingDisposition.Type.TYPE_INVALID.INSTANCE)) {
            iE += RatingDisposition.Type.ADAPTER.encodedSizeWithTag(1, ratingDisposition.getType());
        }
        return RatingDisposition.Disposition.ADAPTER.asRepeated().encodedSizeWithTag(2, ratingDisposition.getDispositions()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RatingDisposition ratingDisposition = (RatingDisposition) obj;
        return RatingDisposition.a(ratingDisposition, Internal.m256redactElements(ratingDisposition.getDispositions(), RatingDisposition.Disposition.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RatingDisposition ratingDisposition = (RatingDisposition) obj;
        reverseProtoWriter.writeBytes(ratingDisposition.unknownFields());
        RatingDisposition.Disposition.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, ratingDisposition.getDispositions());
        if (Intrinsics.e(ratingDisposition.getType(), RatingDisposition.Type.TYPE_INVALID.INSTANCE)) {
            return;
        }
        RatingDisposition.Type.ADAPTER.encodeWithTag(reverseProtoWriter, 1, ratingDisposition.getType());
    }
}
