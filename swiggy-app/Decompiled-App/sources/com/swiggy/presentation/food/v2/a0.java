package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BookingSlots.Slot(strDecode, textInfoDecode, textInfoDecode2, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BookingSlots.Slot slot = (BookingSlots.Slot) obj;
        if (!Intrinsics.e(slot.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, slot.getId());
        }
        if (slot.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, slot.getTitle());
        }
        if (slot.getSub_title() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 3, slot.getSub_title());
        }
        if (slot.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, slot.getCta());
        }
        protoWriter.writeBytes(slot.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BookingSlots.Slot slot = (BookingSlots.Slot) obj;
        int iE = slot.unknownFields().e();
        if (!Intrinsics.e(slot.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, slot.getId());
        }
        if (slot.getTitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, slot.getTitle());
        }
        if (slot.getSub_title() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(3, slot.getSub_title());
        }
        return slot.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(4, slot.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BookingSlots.Slot slot = (BookingSlots.Slot) obj;
        TextInfo title = slot.getTitle();
        TextInfo textInfoRedact = title != null ? TextInfo.ADAPTER.redact(title) : null;
        TextInfo sub_title = slot.getSub_title();
        TextInfo textInfoRedact2 = sub_title != null ? TextInfo.ADAPTER.redact(sub_title) : null;
        Cta cta = slot.getCta();
        return BookingSlots.Slot.a(slot, textInfoRedact, textInfoRedact2, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BookingSlots.Slot slot = (BookingSlots.Slot) obj;
        reverseProtoWriter.writeBytes(slot.unknownFields());
        if (slot.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, slot.getCta());
        }
        if (slot.getSub_title() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, slot.getSub_title());
        }
        if (slot.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, slot.getTitle());
        }
        if (Intrinsics.e(slot.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, slot.getId());
    }
}
