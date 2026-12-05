package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        long jLongValue = 0;
        long jLongValue2 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BrandPagesInfoCard(arrayList, jLongValue, jLongValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(AnyMessage.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                jLongValue2 = ProtoAdapter.INT64.decode(protoReader).longValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BrandPagesInfoCard brandPagesInfoCard = (BrandPagesInfoCard) obj;
        AnyMessage.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, brandPagesInfoCard.getInfo());
        if (brandPagesInfoCard.getImage_max_duration() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(brandPagesInfoCard.getImage_max_duration()));
        }
        if (brandPagesInfoCard.getLottie_max_duration() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, Long.valueOf(brandPagesInfoCard.getLottie_max_duration()));
        }
        protoWriter.writeBytes(brandPagesInfoCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BrandPagesInfoCard brandPagesInfoCard = (BrandPagesInfoCard) obj;
        int iEncodedSizeWithTag = AnyMessage.ADAPTER.asRepeated().encodedSizeWithTag(1, brandPagesInfoCard.getInfo()) + brandPagesInfoCard.unknownFields().e();
        if (brandPagesInfoCard.getImage_max_duration() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(brandPagesInfoCard.getImage_max_duration()));
        }
        return brandPagesInfoCard.getLottie_max_duration() != 0 ? ProtoAdapter.INT64.encodedSizeWithTag(3, Long.valueOf(brandPagesInfoCard.getLottie_max_duration())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BrandPagesInfoCard brandPagesInfoCard = (BrandPagesInfoCard) obj;
        return BrandPagesInfoCard.a(brandPagesInfoCard, Internal.m256redactElements(brandPagesInfoCard.getInfo(), AnyMessage.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BrandPagesInfoCard brandPagesInfoCard = (BrandPagesInfoCard) obj;
        reverseProtoWriter.writeBytes(brandPagesInfoCard.unknownFields());
        if (brandPagesInfoCard.getLottie_max_duration() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 3, Long.valueOf(brandPagesInfoCard.getLottie_max_duration()));
        }
        if (brandPagesInfoCard.getImage_max_duration() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 2, Long.valueOf(brandPagesInfoCard.getImage_max_duration()));
        }
        AnyMessage.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, brandPagesInfoCard.getInfo());
    }
}
