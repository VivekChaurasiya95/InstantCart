package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class sn extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        Plan planDecode = null;
        Cta ctaDecode = null;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SuperV2Masthead(strDecode, strDecode5, strDecode2, strDecode3, planDecode, ctaDecode, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    planDecode = Plan.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SuperV2Masthead superV2Masthead = (SuperV2Masthead) obj;
        if (!Intrinsics.e(superV2Masthead.getUser_status(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, superV2Masthead.getUser_status());
        }
        if (!Intrinsics.e(superV2Masthead.getSuper_state(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, superV2Masthead.getSuper_state());
        }
        if (!Intrinsics.e(superV2Masthead.getSuper_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, superV2Masthead.getSuper_type());
        }
        if (!Intrinsics.e(superV2Masthead.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, superV2Masthead.getCreative_id());
        }
        if (superV2Masthead.getPlan() != null) {
            Plan.ADAPTER.encodeWithTag(protoWriter, 5, superV2Masthead.getPlan());
        }
        if (superV2Masthead.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 6, superV2Masthead.getCta());
        }
        if (!Intrinsics.e(superV2Masthead.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, superV2Masthead.getTitle());
        }
        protoWriter.writeBytes(superV2Masthead.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SuperV2Masthead superV2Masthead = (SuperV2Masthead) obj;
        int iE = superV2Masthead.unknownFields().e();
        if (!Intrinsics.e(superV2Masthead.getUser_status(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, superV2Masthead.getUser_status());
        }
        if (!Intrinsics.e(superV2Masthead.getSuper_state(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, superV2Masthead.getSuper_state());
        }
        if (!Intrinsics.e(superV2Masthead.getSuper_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, superV2Masthead.getSuper_type());
        }
        if (!Intrinsics.e(superV2Masthead.getCreative_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, superV2Masthead.getCreative_id());
        }
        if (superV2Masthead.getPlan() != null) {
            iE += Plan.ADAPTER.encodedSizeWithTag(5, superV2Masthead.getPlan());
        }
        if (superV2Masthead.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(6, superV2Masthead.getCta());
        }
        return !Intrinsics.e(superV2Masthead.getTitle(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(7, superV2Masthead.getTitle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SuperV2Masthead superV2Masthead = (SuperV2Masthead) obj;
        Plan plan = superV2Masthead.getPlan();
        Plan planRedact = plan != null ? Plan.ADAPTER.redact(plan) : null;
        Cta cta = superV2Masthead.getCta();
        return SuperV2Masthead.a(superV2Masthead, planRedact, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SuperV2Masthead superV2Masthead = (SuperV2Masthead) obj;
        reverseProtoWriter.writeBytes(superV2Masthead.unknownFields());
        if (!Intrinsics.e(superV2Masthead.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, superV2Masthead.getTitle());
        }
        if (superV2Masthead.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 6, superV2Masthead.getCta());
        }
        if (superV2Masthead.getPlan() != null) {
            Plan.ADAPTER.encodeWithTag(reverseProtoWriter, 5, superV2Masthead.getPlan());
        }
        if (!Intrinsics.e(superV2Masthead.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, superV2Masthead.getCreative_id());
        }
        if (!Intrinsics.e(superV2Masthead.getSuper_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, superV2Masthead.getSuper_type());
        }
        if (!Intrinsics.e(superV2Masthead.getSuper_state(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, superV2Masthead.getSuper_state());
        }
        if (Intrinsics.e(superV2Masthead.getUser_status(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, superV2Masthead.getUser_status());
    }
}
