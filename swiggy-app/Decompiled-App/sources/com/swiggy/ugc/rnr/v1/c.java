package com.swiggy.ugc.rnr.v1;

import com.google.type.Money;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Money moneyDecode = null;
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Entity.InstamartInfo(moneyDecode, strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                moneyDecode = Money.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Entity.InstamartInfo instamartInfo = (Entity.InstamartInfo) obj;
        if (instamartInfo.getAmount() != null) {
            Money.ADAPTER.encodeWithTag(protoWriter, 1, instamartInfo.getAmount());
        }
        if (!Intrinsics.e(instamartInfo.getQuantity(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, instamartInfo.getQuantity());
        }
        if (!Intrinsics.e(instamartInfo.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, instamartInfo.getText());
        }
        if (!Intrinsics.e(instamartInfo.getProduct_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, instamartInfo.getProduct_id());
        }
        protoWriter.writeBytes(instamartInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Entity.InstamartInfo instamartInfo = (Entity.InstamartInfo) obj;
        int iE = instamartInfo.unknownFields().e();
        if (instamartInfo.getAmount() != null) {
            iE += Money.ADAPTER.encodedSizeWithTag(1, instamartInfo.getAmount());
        }
        if (!Intrinsics.e(instamartInfo.getQuantity(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, instamartInfo.getQuantity());
        }
        if (!Intrinsics.e(instamartInfo.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, instamartInfo.getText());
        }
        return !Intrinsics.e(instamartInfo.getProduct_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, instamartInfo.getProduct_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Entity.InstamartInfo instamartInfo = (Entity.InstamartInfo) obj;
        Money amount = instamartInfo.getAmount();
        return Entity.InstamartInfo.a(instamartInfo, amount != null ? Money.ADAPTER.redact(amount) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Entity.InstamartInfo instamartInfo = (Entity.InstamartInfo) obj;
        reverseProtoWriter.writeBytes(instamartInfo.unknownFields());
        if (!Intrinsics.e(instamartInfo.getProduct_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, instamartInfo.getProduct_id());
        }
        if (!Intrinsics.e(instamartInfo.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, instamartInfo.getText());
        }
        if (!Intrinsics.e(instamartInfo.getQuantity(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, instamartInfo.getQuantity());
        }
        if (instamartInfo.getAmount() != null) {
            Money.ADAPTER.encodeWithTag(reverseProtoWriter, 1, instamartInfo.getAmount());
        }
    }
}
