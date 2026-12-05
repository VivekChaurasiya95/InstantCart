package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        boolean zBooleanValue = false;
        Padding paddingDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BookingSlots.Header(textInfoDecode, zBooleanValue, paddingDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                paddingDecode = Padding.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BookingSlots.Header header = (BookingSlots.Header) obj;
        if (header.getHeader_() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, header.getHeader_());
        }
        if (header.getShow_separator()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(header.getShow_separator()));
        }
        if (header.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 3, header.getPadding());
        }
        protoWriter.writeBytes(header.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BookingSlots.Header header = (BookingSlots.Header) obj;
        int iE = header.unknownFields().e();
        if (header.getHeader_() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, header.getHeader_());
        }
        if (header.getShow_separator()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(header.getShow_separator()));
        }
        return header.getPadding() != null ? Padding.ADAPTER.encodedSizeWithTag(3, header.getPadding()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BookingSlots.Header header = (BookingSlots.Header) obj;
        TextInfo header_ = header.getHeader_();
        TextInfo textInfoRedact = header_ != null ? TextInfo.ADAPTER.redact(header_) : null;
        Padding padding = header.getPadding();
        return BookingSlots.Header.a(header, textInfoRedact, padding != null ? Padding.ADAPTER.redact(padding) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BookingSlots.Header header = (BookingSlots.Header) obj;
        reverseProtoWriter.writeBytes(header.unknownFields());
        if (header.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 3, header.getPadding());
        }
        if (header.getShow_separator()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(header.getShow_separator()));
        }
        if (header.getHeader_() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, header.getHeader_());
        }
    }
}
