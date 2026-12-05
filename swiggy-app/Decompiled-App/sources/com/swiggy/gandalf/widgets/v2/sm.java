package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class sm extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StatusCard.RatingDetails(ctaDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(ProtoAdapter.STRING.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StatusCard.RatingDetails ratingDetails = (StatusCard.RatingDetails) obj;
        if (ratingDetails.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 1, ratingDetails.getCta());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 2, ratingDetails.getRight_image_ids());
        protoWriter.writeBytes(ratingDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StatusCard.RatingDetails ratingDetails = (StatusCard.RatingDetails) obj;
        int iE = ratingDetails.unknownFields().e();
        if (ratingDetails.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(1, ratingDetails.getCta());
        }
        return ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(2, ratingDetails.getRight_image_ids()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StatusCard.RatingDetails ratingDetails = (StatusCard.RatingDetails) obj;
        Cta cta = ratingDetails.getCta();
        return StatusCard.RatingDetails.a(ratingDetails, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StatusCard.RatingDetails ratingDetails = (StatusCard.RatingDetails) obj;
        reverseProtoWriter.writeBytes(ratingDetails.unknownFields());
        ProtoAdapter.STRING.asRepeated().encodeWithTag(reverseProtoWriter, 2, ratingDetails.getRight_image_ids());
        if (ratingDetails.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 1, ratingDetails.getCta());
        }
    }
}
