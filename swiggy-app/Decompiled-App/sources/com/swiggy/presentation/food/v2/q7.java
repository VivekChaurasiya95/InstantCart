package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.rng.rngshared.v1.Amount;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Amount amountDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new NudgeDiscountValue(amountDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                amountDecode = Amount.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        NudgeDiscountValue nudgeDiscountValue = (NudgeDiscountValue) obj;
        if (nudgeDiscountValue.getAmount() != null) {
            Amount.ADAPTER.encodeWithTag(protoWriter, 1, nudgeDiscountValue.getAmount());
        }
        protoWriter.writeBytes(nudgeDiscountValue.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NudgeDiscountValue nudgeDiscountValue = (NudgeDiscountValue) obj;
        int iE = nudgeDiscountValue.unknownFields().e();
        return nudgeDiscountValue.getAmount() != null ? Amount.ADAPTER.encodedSizeWithTag(1, nudgeDiscountValue.getAmount()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Amount amount = ((NudgeDiscountValue) obj).getAmount();
        return new NudgeDiscountValue(amount != null ? Amount.ADAPTER.redact(amount) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NudgeDiscountValue nudgeDiscountValue = (NudgeDiscountValue) obj;
        reverseProtoWriter.writeBytes(nudgeDiscountValue.unknownFields());
        if (nudgeDiscountValue.getAmount() != null) {
            Amount.ADAPTER.encodeWithTag(reverseProtoWriter, 1, nudgeDiscountValue.getAmount());
        }
    }
}
