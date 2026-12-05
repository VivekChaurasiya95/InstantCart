package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class xc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SuffixCallout(strDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(ProtoAdapter.STRING.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SuffixCallout suffixCallout = (SuffixCallout) obj;
        if (!Intrinsics.e(suffixCallout.getDisplay_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, suffixCallout.getDisplay_text());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 2, suffixCallout.getOffer_ids());
        protoWriter.writeBytes(suffixCallout.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SuffixCallout suffixCallout = (SuffixCallout) obj;
        int iE = suffixCallout.unknownFields().e();
        if (!Intrinsics.e(suffixCallout.getDisplay_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, suffixCallout.getDisplay_text());
        }
        return ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(2, suffixCallout.getOffer_ids()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return SuffixCallout.a((SuffixCallout) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SuffixCallout suffixCallout = (SuffixCallout) obj;
        reverseProtoWriter.writeBytes(suffixCallout.unknownFields());
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 2, suffixCallout.getOffer_ids());
        if (Intrinsics.e(suffixCallout.getDisplay_text(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, suffixCallout.getDisplay_text());
    }
}
