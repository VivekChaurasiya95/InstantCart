package com.swiggy.presentation.dinersone.v1;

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
public final class h0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DineoutEntityLottie(iIntValue, strDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(DineoutEntityLottie.Lottie.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DineoutEntityLottie dineoutEntityLottie = (DineoutEntityLottie) obj;
        if (dineoutEntityLottie.getFrequency_capping() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(dineoutEntityLottie.getFrequency_capping()));
        }
        if (!Intrinsics.e(dineoutEntityLottie.getImage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, dineoutEntityLottie.getImage());
        }
        DineoutEntityLottie.Lottie.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, dineoutEntityLottie.getLotte_files());
        protoWriter.writeBytes(dineoutEntityLottie.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DineoutEntityLottie dineoutEntityLottie = (DineoutEntityLottie) obj;
        int iE = dineoutEntityLottie.unknownFields().e();
        if (dineoutEntityLottie.getFrequency_capping() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(dineoutEntityLottie.getFrequency_capping()));
        }
        if (!Intrinsics.e(dineoutEntityLottie.getImage(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, dineoutEntityLottie.getImage());
        }
        return DineoutEntityLottie.Lottie.ADAPTER.asRepeated().encodedSizeWithTag(3, dineoutEntityLottie.getLotte_files()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DineoutEntityLottie dineoutEntityLottie = (DineoutEntityLottie) obj;
        return DineoutEntityLottie.a(dineoutEntityLottie, Internal.m256redactElements(dineoutEntityLottie.getLotte_files(), DineoutEntityLottie.Lottie.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DineoutEntityLottie dineoutEntityLottie = (DineoutEntityLottie) obj;
        reverseProtoWriter.writeBytes(dineoutEntityLottie.unknownFields());
        DineoutEntityLottie.Lottie.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, dineoutEntityLottie.getLotte_files());
        if (!Intrinsics.e(dineoutEntityLottie.getImage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, dineoutEntityLottie.getImage());
        }
        if (dineoutEntityLottie.getFrequency_capping() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(dineoutEntityLottie.getFrequency_capping()));
        }
    }
}
