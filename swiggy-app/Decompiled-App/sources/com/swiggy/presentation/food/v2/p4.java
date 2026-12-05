package com.swiggy.presentation.food.v2;

import com.google.type.Money;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Money moneyDecode = null;
        Money moneyDecode2 = null;
        Money moneyDecode3 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FreebieOffer(strDecode, moneyDecode, moneyDecode2, moneyDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                moneyDecode = Money.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                moneyDecode2 = Money.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                moneyDecode3 = Money.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FreebieOffer freebieOffer = (FreebieOffer) obj;
        if (!Intrinsics.e(freebieOffer.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, freebieOffer.getId());
        }
        if (freebieOffer.getMin_cart_amount() != null) {
            Money.ADAPTER.encodeWithTag(protoWriter, 2, freebieOffer.getMin_cart_amount());
        }
        if (freebieOffer.getDiscount_cap() != null) {
            Money.ADAPTER.encodeWithTag(protoWriter, 3, freebieOffer.getDiscount_cap());
        }
        if (freebieOffer.getAmount() != null) {
            Money.ADAPTER.encodeWithTag(protoWriter, 4, freebieOffer.getAmount());
        }
        protoWriter.writeBytes(freebieOffer.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FreebieOffer freebieOffer = (FreebieOffer) obj;
        int iE = freebieOffer.unknownFields().e();
        if (!Intrinsics.e(freebieOffer.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, freebieOffer.getId());
        }
        if (freebieOffer.getMin_cart_amount() != null) {
            iE += Money.ADAPTER.encodedSizeWithTag(2, freebieOffer.getMin_cart_amount());
        }
        if (freebieOffer.getDiscount_cap() != null) {
            iE += Money.ADAPTER.encodedSizeWithTag(3, freebieOffer.getDiscount_cap());
        }
        return freebieOffer.getAmount() != null ? Money.ADAPTER.encodedSizeWithTag(4, freebieOffer.getAmount()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FreebieOffer freebieOffer = (FreebieOffer) obj;
        Money min_cart_amount = freebieOffer.getMin_cart_amount();
        Money moneyRedact = min_cart_amount != null ? Money.ADAPTER.redact(min_cart_amount) : null;
        Money discount_cap = freebieOffer.getDiscount_cap();
        Money moneyRedact2 = discount_cap != null ? Money.ADAPTER.redact(discount_cap) : null;
        Money amount = freebieOffer.getAmount();
        return FreebieOffer.a(freebieOffer, moneyRedact, moneyRedact2, amount != null ? Money.ADAPTER.redact(amount) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FreebieOffer freebieOffer = (FreebieOffer) obj;
        reverseProtoWriter.writeBytes(freebieOffer.unknownFields());
        if (freebieOffer.getAmount() != null) {
            Money.ADAPTER.encodeWithTag(reverseProtoWriter, 4, freebieOffer.getAmount());
        }
        if (freebieOffer.getDiscount_cap() != null) {
            Money.ADAPTER.encodeWithTag(reverseProtoWriter, 3, freebieOffer.getDiscount_cap());
        }
        if (freebieOffer.getMin_cart_amount() != null) {
            Money.ADAPTER.encodeWithTag(reverseProtoWriter, 2, freebieOffer.getMin_cart_amount());
        }
        if (Intrinsics.e(freebieOffer.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, freebieOffer.getId());
    }
}
