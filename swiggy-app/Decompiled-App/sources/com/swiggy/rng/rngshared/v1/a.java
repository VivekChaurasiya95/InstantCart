package com.swiggy.rng.rngshared.v1;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.platform.shared.money.v1.CurrencyCode;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CurrencyCode currencyCodeDecode = CurrencyCode.CURRENCY_CODE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        double dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Amount(currencyCodeDecode, dDoubleValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    currencyCodeDecode = CurrencyCode.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                dDoubleValue = ProtoAdapter.DOUBLE.decode(protoReader).doubleValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Amount amount = (Amount) obj;
        if (!Intrinsics.e(amount.getCurrency(), CurrencyCode.CURRENCY_CODE_INVALID.INSTANCE)) {
            CurrencyCode.ADAPTER.encodeWithTag(protoWriter, 1, amount.getCurrency());
        }
        if (!Double.valueOf(amount.getValue_()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 2, Double.valueOf(amount.getValue_()));
        }
        protoWriter.writeBytes(amount.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Amount amount = (Amount) obj;
        int iE = amount.unknownFields().e();
        if (!Intrinsics.e(amount.getCurrency(), CurrencyCode.CURRENCY_CODE_INVALID.INSTANCE)) {
            iE += CurrencyCode.ADAPTER.encodedSizeWithTag(1, amount.getCurrency());
        }
        return !Double.valueOf(amount.getValue_()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) ? ProtoAdapter.DOUBLE.encodedSizeWithTag(2, Double.valueOf(amount.getValue_())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Amount.a((Amount) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Amount amount = (Amount) obj;
        reverseProtoWriter.writeBytes(amount.unknownFields());
        if (!Double.valueOf(amount.getValue_()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 2, Double.valueOf(amount.getValue_()));
        }
        if (Intrinsics.e(amount.getCurrency(), CurrencyCode.CURRENCY_CODE_INVALID.INSTANCE)) {
            return;
        }
        CurrencyCode.ADAPTER.encodeWithTag(reverseProtoWriter, 1, amount.getCurrency());
    }
}
