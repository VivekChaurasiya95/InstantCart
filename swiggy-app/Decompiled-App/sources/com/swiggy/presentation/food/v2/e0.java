package com.swiggy.presentation.food.v2;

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
public final class e0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        long jLongValue = 0;
        long jLongValue2 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BrandPages(jLongValue, jLongValue2, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag == 2) {
                jLongValue2 = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(AnyMessage.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BrandPages brandPages = (BrandPages) obj;
        if (brandPages.getImage_max_duration() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(brandPages.getImage_max_duration()));
        }
        if (brandPages.getLottie_max_duration() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(brandPages.getLottie_max_duration()));
        }
        AnyMessage.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, brandPages.getInfo());
        protoWriter.writeBytes(brandPages.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BrandPages brandPages = (BrandPages) obj;
        int iE = brandPages.unknownFields().e();
        if (brandPages.getImage_max_duration() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(brandPages.getImage_max_duration()));
        }
        if (brandPages.getLottie_max_duration() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(brandPages.getLottie_max_duration()));
        }
        return AnyMessage.ADAPTER.asRepeated().encodedSizeWithTag(3, brandPages.getInfo()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BrandPages brandPages = (BrandPages) obj;
        return BrandPages.a(brandPages, Internal.m256redactElements(brandPages.getInfo(), AnyMessage.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BrandPages brandPages = (BrandPages) obj;
        reverseProtoWriter.writeBytes(brandPages.unknownFields());
        AnyMessage.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, brandPages.getInfo());
        if (brandPages.getLottie_max_duration() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 2, Long.valueOf(brandPages.getLottie_max_duration()));
        }
        if (brandPages.getImage_max_duration() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 1, Long.valueOf(brandPages.getImage_max_duration()));
        }
    }
}
