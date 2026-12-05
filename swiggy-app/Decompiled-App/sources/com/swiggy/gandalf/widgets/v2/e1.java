package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BookingDetails(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BookingDetails bookingDetails = (BookingDetails) obj;
        if (!Intrinsics.e(bookingDetails.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, bookingDetails.getId());
        }
        if (!Intrinsics.e(bookingDetails.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, bookingDetails.getType());
        }
        protoWriter.writeBytes(bookingDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BookingDetails bookingDetails = (BookingDetails) obj;
        int iE = bookingDetails.unknownFields().e();
        if (!Intrinsics.e(bookingDetails.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, bookingDetails.getId());
        }
        return !Intrinsics.e(bookingDetails.getType(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, bookingDetails.getType()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return BookingDetails.a((BookingDetails) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BookingDetails bookingDetails = (BookingDetails) obj;
        reverseProtoWriter.writeBytes(bookingDetails.unknownFields());
        if (!Intrinsics.e(bookingDetails.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, bookingDetails.getType());
        }
        if (Intrinsics.e(bookingDetails.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, bookingDetails.getId());
    }
}
