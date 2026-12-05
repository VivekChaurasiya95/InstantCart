package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class y extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BookingSlots.EmptyState(textInfoDecode, textInfoDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BookingSlots.EmptyState emptyState = (BookingSlots.EmptyState) obj;
        if (emptyState.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, emptyState.getTitle());
        }
        if (emptyState.getSub_title() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, emptyState.getSub_title());
        }
        protoWriter.writeBytes(emptyState.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BookingSlots.EmptyState emptyState = (BookingSlots.EmptyState) obj;
        int iE = emptyState.unknownFields().e();
        if (emptyState.getTitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, emptyState.getTitle());
        }
        return emptyState.getSub_title() != null ? TextInfo.ADAPTER.encodedSizeWithTag(2, emptyState.getSub_title()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BookingSlots.EmptyState emptyState = (BookingSlots.EmptyState) obj;
        TextInfo title = emptyState.getTitle();
        TextInfo textInfoRedact = title != null ? TextInfo.ADAPTER.redact(title) : null;
        TextInfo sub_title = emptyState.getSub_title();
        return new BookingSlots.EmptyState(textInfoRedact, sub_title != null ? TextInfo.ADAPTER.redact(sub_title) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BookingSlots.EmptyState emptyState = (BookingSlots.EmptyState) obj;
        reverseProtoWriter.writeBytes(emptyState.unknownFields());
        if (emptyState.getSub_title() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, emptyState.getSub_title());
        }
        if (emptyState.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, emptyState.getTitle());
        }
    }
}
