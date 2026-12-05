package com.google.type;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        long jLongValue = 0;
        int iIntValue = 0;
        while (true) {
            long j2 = jLongValue;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new Money(strDecode, j2, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag == 1) {
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                } else if (iNextTag != 2) {
                    if (iNextTag != 3) {
                        protoReader.readUnknownField(iNextTag);
                    } else {
                        iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    }
                }
            }
            jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Money money = (Money) obj;
        if (!Intrinsics.e(money.getCurrency_code(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, money.getCurrency_code());
        }
        if (money.getUnits() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(money.getUnits()));
        }
        if (money.getNanos() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(money.getNanos()));
        }
        protoWriter.writeBytes(money.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Money money = (Money) obj;
        int iE = money.unknownFields().e();
        if (!Intrinsics.e(money.getCurrency_code(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, money.getCurrency_code());
        }
        if (money.getUnits() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(money.getUnits()));
        }
        return money.getNanos() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(money.getNanos())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Money.a((Money) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Money money = (Money) obj;
        reverseProtoWriter.writeBytes(money.unknownFields());
        if (money.getNanos() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(money.getNanos()));
        }
        if (money.getUnits() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 2, Long.valueOf(money.getUnits()));
        }
        if (Intrinsics.e(money.getCurrency_code(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, money.getCurrency_code());
    }
}
