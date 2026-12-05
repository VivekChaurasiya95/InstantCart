package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ud extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LotteInfoLayoutCard.LotteRepeatMode lotteRepeatModeDecode = LotteInfoLayoutCard.LotteRepeatMode.LOTTE_REPEAT_MODE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        long jLongValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new LotteInfoLayoutCard.LotteStyle(jLongValue, lotteRepeatModeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    lotteRepeatModeDecode = LotteInfoLayoutCard.LotteRepeatMode.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        LotteInfoLayoutCard.LotteStyle lotteStyle = (LotteInfoLayoutCard.LotteStyle) obj;
        if (lotteStyle.getRepeat_count() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(lotteStyle.getRepeat_count()));
        }
        if (!Intrinsics.e(lotteStyle.getRepeat_mode(), LotteInfoLayoutCard.LotteRepeatMode.LOTTE_REPEAT_MODE_INVALID.INSTANCE)) {
            LotteInfoLayoutCard.LotteRepeatMode.ADAPTER.encodeWithTag(protoWriter, 2, lotteStyle.getRepeat_mode());
        }
        protoWriter.writeBytes(lotteStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LotteInfoLayoutCard.LotteStyle lotteStyle = (LotteInfoLayoutCard.LotteStyle) obj;
        int iE = lotteStyle.unknownFields().e();
        if (lotteStyle.getRepeat_count() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(lotteStyle.getRepeat_count()));
        }
        return !Intrinsics.e(lotteStyle.getRepeat_mode(), LotteInfoLayoutCard.LotteRepeatMode.LOTTE_REPEAT_MODE_INVALID.INSTANCE) ? LotteInfoLayoutCard.LotteRepeatMode.ADAPTER.encodedSizeWithTag(2, lotteStyle.getRepeat_mode()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return LotteInfoLayoutCard.LotteStyle.a((LotteInfoLayoutCard.LotteStyle) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LotteInfoLayoutCard.LotteStyle lotteStyle = (LotteInfoLayoutCard.LotteStyle) obj;
        reverseProtoWriter.writeBytes(lotteStyle.unknownFields());
        if (!Intrinsics.e(lotteStyle.getRepeat_mode(), LotteInfoLayoutCard.LotteRepeatMode.LOTTE_REPEAT_MODE_INVALID.INSTANCE)) {
            LotteInfoLayoutCard.LotteRepeatMode.ADAPTER.encodeWithTag(reverseProtoWriter, 2, lotteStyle.getRepeat_mode());
        }
        if (lotteStyle.getRepeat_count() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 1, Long.valueOf(lotteStyle.getRepeat_count()));
        }
    }
}
