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
public final class ai extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        PopUpOnboardingLotteStyle.LotteRepeatMode lotteRepeatModeDecode = PopUpOnboardingLotteStyle.LotteRepeatMode.LOTTE_REPEAT_MODE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        long jLongValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PopUpOnboardingLotteStyle(jLongValue, lotteRepeatModeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    lotteRepeatModeDecode = PopUpOnboardingLotteStyle.LotteRepeatMode.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PopUpOnboardingLotteStyle popUpOnboardingLotteStyle = (PopUpOnboardingLotteStyle) obj;
        if (popUpOnboardingLotteStyle.getRepeat_count() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(popUpOnboardingLotteStyle.getRepeat_count()));
        }
        if (!Intrinsics.e(popUpOnboardingLotteStyle.getRepeat_mode(), PopUpOnboardingLotteStyle.LotteRepeatMode.LOTTE_REPEAT_MODE_INVALID.INSTANCE)) {
            PopUpOnboardingLotteStyle.LotteRepeatMode.ADAPTER.encodeWithTag(protoWriter, 2, popUpOnboardingLotteStyle.getRepeat_mode());
        }
        protoWriter.writeBytes(popUpOnboardingLotteStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PopUpOnboardingLotteStyle popUpOnboardingLotteStyle = (PopUpOnboardingLotteStyle) obj;
        int iE = popUpOnboardingLotteStyle.unknownFields().e();
        if (popUpOnboardingLotteStyle.getRepeat_count() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(popUpOnboardingLotteStyle.getRepeat_count()));
        }
        return !Intrinsics.e(popUpOnboardingLotteStyle.getRepeat_mode(), PopUpOnboardingLotteStyle.LotteRepeatMode.LOTTE_REPEAT_MODE_INVALID.INSTANCE) ? PopUpOnboardingLotteStyle.LotteRepeatMode.ADAPTER.encodedSizeWithTag(2, popUpOnboardingLotteStyle.getRepeat_mode()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return PopUpOnboardingLotteStyle.a((PopUpOnboardingLotteStyle) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PopUpOnboardingLotteStyle popUpOnboardingLotteStyle = (PopUpOnboardingLotteStyle) obj;
        reverseProtoWriter.writeBytes(popUpOnboardingLotteStyle.unknownFields());
        if (!Intrinsics.e(popUpOnboardingLotteStyle.getRepeat_mode(), PopUpOnboardingLotteStyle.LotteRepeatMode.LOTTE_REPEAT_MODE_INVALID.INSTANCE)) {
            PopUpOnboardingLotteStyle.LotteRepeatMode.ADAPTER.encodeWithTag(reverseProtoWriter, 2, popUpOnboardingLotteStyle.getRepeat_mode());
        }
        if (popUpOnboardingLotteStyle.getRepeat_count() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 1, Long.valueOf(popUpOnboardingLotteStyle.getRepeat_count()));
        }
    }
}
