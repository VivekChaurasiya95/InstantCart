package com.swiggy.gandalf.widgets.v2;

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
public final class uk extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SavingsBreakup(strDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(SavingsBreakupItem.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SavingsBreakup savingsBreakup = (SavingsBreakup) obj;
        if (!Intrinsics.e(savingsBreakup.getBg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, savingsBreakup.getBg_color());
        }
        SavingsBreakupItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, savingsBreakup.getSavings_list());
        protoWriter.writeBytes(savingsBreakup.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SavingsBreakup savingsBreakup = (SavingsBreakup) obj;
        int iE = savingsBreakup.unknownFields().e();
        if (!Intrinsics.e(savingsBreakup.getBg_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, savingsBreakup.getBg_color());
        }
        return SavingsBreakupItem.ADAPTER.asRepeated().encodedSizeWithTag(2, savingsBreakup.getSavings_list()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SavingsBreakup savingsBreakup = (SavingsBreakup) obj;
        return SavingsBreakup.a(savingsBreakup, Internal.m256redactElements(savingsBreakup.getSavings_list(), SavingsBreakupItem.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SavingsBreakup savingsBreakup = (SavingsBreakup) obj;
        reverseProtoWriter.writeBytes(savingsBreakup.unknownFields());
        SavingsBreakupItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, savingsBreakup.getSavings_list());
        if (Intrinsics.e(savingsBreakup.getBg_color(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, savingsBreakup.getBg_color());
    }
}
