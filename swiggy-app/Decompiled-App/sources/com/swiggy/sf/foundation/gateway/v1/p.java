package com.swiggy.sf.foundation.gateway.v1;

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
public final class p extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        boolean zBooleanValue = false;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new LastCompletedOrderForFeedback(strDecode, strDecode3, zBooleanValue, arrayList, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 4) {
                arrayList.add(RnROrderItem.ADAPTER.decode(protoReader));
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        LastCompletedOrderForFeedback lastCompletedOrderForFeedback = (LastCompletedOrderForFeedback) obj;
        if (!Intrinsics.e(lastCompletedOrderForFeedback.getOrder_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, lastCompletedOrderForFeedback.getOrder_id());
        }
        if (!Intrinsics.e(lastCompletedOrderForFeedback.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, lastCompletedOrderForFeedback.getTitle());
        }
        if (lastCompletedOrderForFeedback.getShow_crouton()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(lastCompletedOrderForFeedback.getShow_crouton()));
        }
        RnROrderItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, lastCompletedOrderForFeedback.getOrder_items());
        if (!Intrinsics.e(lastCompletedOrderForFeedback.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, lastCompletedOrderForFeedback.getIcon());
        }
        protoWriter.writeBytes(lastCompletedOrderForFeedback.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LastCompletedOrderForFeedback lastCompletedOrderForFeedback = (LastCompletedOrderForFeedback) obj;
        int iE = lastCompletedOrderForFeedback.unknownFields().e();
        if (!Intrinsics.e(lastCompletedOrderForFeedback.getOrder_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, lastCompletedOrderForFeedback.getOrder_id());
        }
        if (!Intrinsics.e(lastCompletedOrderForFeedback.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, lastCompletedOrderForFeedback.getTitle());
        }
        if (lastCompletedOrderForFeedback.getShow_crouton()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(lastCompletedOrderForFeedback.getShow_crouton()));
        }
        int iEncodedSizeWithTag = RnROrderItem.ADAPTER.asRepeated().encodedSizeWithTag(4, lastCompletedOrderForFeedback.getOrder_items()) + iE;
        return !Intrinsics.e(lastCompletedOrderForFeedback.getIcon(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, lastCompletedOrderForFeedback.getIcon()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        LastCompletedOrderForFeedback lastCompletedOrderForFeedback = (LastCompletedOrderForFeedback) obj;
        return LastCompletedOrderForFeedback.a(lastCompletedOrderForFeedback, Internal.m256redactElements(lastCompletedOrderForFeedback.getOrder_items(), RnROrderItem.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LastCompletedOrderForFeedback lastCompletedOrderForFeedback = (LastCompletedOrderForFeedback) obj;
        reverseProtoWriter.writeBytes(lastCompletedOrderForFeedback.unknownFields());
        if (!Intrinsics.e(lastCompletedOrderForFeedback.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, lastCompletedOrderForFeedback.getIcon());
        }
        RnROrderItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, lastCompletedOrderForFeedback.getOrder_items());
        if (lastCompletedOrderForFeedback.getShow_crouton()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(lastCompletedOrderForFeedback.getShow_crouton()));
        }
        if (!Intrinsics.e(lastCompletedOrderForFeedback.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, lastCompletedOrderForFeedback.getTitle());
        }
        if (Intrinsics.e(lastCompletedOrderForFeedback.getOrder_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, lastCompletedOrderForFeedback.getOrder_id());
    }
}
