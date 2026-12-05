package com.swiggy.ugc.rnr.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RatingDisposition.Disposition(strDecode, strDecode2, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    RatingDisposition.Disposition.PossibleRatings.ADAPTER.tryDecode(protoReader, arrayList);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RatingDisposition.Disposition disposition = (RatingDisposition.Disposition) obj;
        if (!Intrinsics.e(disposition.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, disposition.getId());
        }
        if (!Intrinsics.e(disposition.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, disposition.getText());
        }
        RatingDisposition.Disposition.PossibleRatings.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, disposition.getPossible_ratings());
        protoWriter.writeBytes(disposition.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RatingDisposition.Disposition disposition = (RatingDisposition.Disposition) obj;
        int iE = disposition.unknownFields().e();
        if (!Intrinsics.e(disposition.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, disposition.getId());
        }
        if (!Intrinsics.e(disposition.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, disposition.getText());
        }
        return RatingDisposition.Disposition.PossibleRatings.ADAPTER.asRepeated().encodedSizeWithTag(3, disposition.getPossible_ratings()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RatingDisposition.Disposition.a((RatingDisposition.Disposition) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RatingDisposition.Disposition disposition = (RatingDisposition.Disposition) obj;
        reverseProtoWriter.writeBytes(disposition.unknownFields());
        RatingDisposition.Disposition.PossibleRatings.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, disposition.getPossible_ratings());
        if (!Intrinsics.e(disposition.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, disposition.getText());
        }
        if (Intrinsics.e(disposition.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, disposition.getId());
    }
}
