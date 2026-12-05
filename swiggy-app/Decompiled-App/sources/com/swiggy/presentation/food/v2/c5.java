package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Padding;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Padding paddingDecode = null;
        String strDecode = "";
        int iIntValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new HeaderStyling(paddingDecode, strDecode, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                paddingDecode = Padding.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        HeaderStyling headerStyling = (HeaderStyling) obj;
        if (headerStyling.getContainer_padding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 1, headerStyling.getContainer_padding());
        }
        if (!Intrinsics.e(headerStyling.getArrow_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, headerStyling.getArrow_color());
        }
        if (headerStyling.getItem_spacing() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(headerStyling.getItem_spacing()));
        }
        protoWriter.writeBytes(headerStyling.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        HeaderStyling headerStyling = (HeaderStyling) obj;
        int iE = headerStyling.unknownFields().e();
        if (headerStyling.getContainer_padding() != null) {
            iE += Padding.ADAPTER.encodedSizeWithTag(1, headerStyling.getContainer_padding());
        }
        if (!Intrinsics.e(headerStyling.getArrow_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, headerStyling.getArrow_color());
        }
        return headerStyling.getItem_spacing() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(headerStyling.getItem_spacing())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        HeaderStyling headerStyling = (HeaderStyling) obj;
        Padding container_padding = headerStyling.getContainer_padding();
        return HeaderStyling.a(headerStyling, container_padding != null ? Padding.ADAPTER.redact(container_padding) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        HeaderStyling headerStyling = (HeaderStyling) obj;
        reverseProtoWriter.writeBytes(headerStyling.unknownFields());
        if (headerStyling.getItem_spacing() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(headerStyling.getItem_spacing()));
        }
        if (!Intrinsics.e(headerStyling.getArrow_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, headerStyling.getArrow_color());
        }
        if (headerStyling.getContainer_padding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 1, headerStyling.getContainer_padding());
        }
    }
}
