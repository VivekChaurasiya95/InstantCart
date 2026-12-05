package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.ugc.rnr.v1.OrderItem;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p5 extends ProtoAdapter {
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
                return new InstamartFeedbackCard(strDecode, strDecode3, zBooleanValue, arrayList, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 4) {
                arrayList.add(OrderItem.ADAPTER.decode(protoReader));
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        InstamartFeedbackCard instamartFeedbackCard = (InstamartFeedbackCard) obj;
        if (!Intrinsics.e(instamartFeedbackCard.getOrder_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, instamartFeedbackCard.getOrder_id());
        }
        if (!Intrinsics.e(instamartFeedbackCard.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, instamartFeedbackCard.getTitle());
        }
        if (instamartFeedbackCard.getShow_crouton()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(instamartFeedbackCard.getShow_crouton()));
        }
        OrderItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, instamartFeedbackCard.getOrder_items());
        if (!Intrinsics.e(instamartFeedbackCard.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, instamartFeedbackCard.getIcon());
        }
        protoWriter.writeBytes(instamartFeedbackCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        InstamartFeedbackCard instamartFeedbackCard = (InstamartFeedbackCard) obj;
        int iE = instamartFeedbackCard.unknownFields().e();
        if (!Intrinsics.e(instamartFeedbackCard.getOrder_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, instamartFeedbackCard.getOrder_id());
        }
        if (!Intrinsics.e(instamartFeedbackCard.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, instamartFeedbackCard.getTitle());
        }
        if (instamartFeedbackCard.getShow_crouton()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(instamartFeedbackCard.getShow_crouton()));
        }
        int iEncodedSizeWithTag = OrderItem.ADAPTER.asRepeated().encodedSizeWithTag(4, instamartFeedbackCard.getOrder_items()) + iE;
        return !Intrinsics.e(instamartFeedbackCard.getIcon(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, instamartFeedbackCard.getIcon()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        InstamartFeedbackCard instamartFeedbackCard = (InstamartFeedbackCard) obj;
        return InstamartFeedbackCard.a(instamartFeedbackCard, Internal.m256redactElements(instamartFeedbackCard.getOrder_items(), OrderItem.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        InstamartFeedbackCard instamartFeedbackCard = (InstamartFeedbackCard) obj;
        reverseProtoWriter.writeBytes(instamartFeedbackCard.unknownFields());
        if (!Intrinsics.e(instamartFeedbackCard.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, instamartFeedbackCard.getIcon());
        }
        OrderItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, instamartFeedbackCard.getOrder_items());
        if (instamartFeedbackCard.getShow_crouton()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(instamartFeedbackCard.getShow_crouton()));
        }
        if (!Intrinsics.e(instamartFeedbackCard.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, instamartFeedbackCard.getTitle());
        }
        if (Intrinsics.e(instamartFeedbackCard.getOrder_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, instamartFeedbackCard.getOrder_id());
    }
}
