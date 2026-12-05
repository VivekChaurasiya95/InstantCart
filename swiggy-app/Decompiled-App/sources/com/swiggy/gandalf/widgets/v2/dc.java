package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class dc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new IrctcOrderMetaInfo.MetainfoHeader(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        IrctcOrderMetaInfo.MetainfoHeader metainfoHeader = (IrctcOrderMetaInfo.MetainfoHeader) obj;
        if (!Intrinsics.e(metainfoHeader.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, metainfoHeader.getTitle());
        }
        if (!Intrinsics.e(metainfoHeader.getTop_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, metainfoHeader.getTop_text());
        }
        if (!Intrinsics.e(metainfoHeader.getTop_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, metainfoHeader.getTop_image_id());
        }
        protoWriter.writeBytes(metainfoHeader.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        IrctcOrderMetaInfo.MetainfoHeader metainfoHeader = (IrctcOrderMetaInfo.MetainfoHeader) obj;
        int iE = metainfoHeader.unknownFields().e();
        if (!Intrinsics.e(metainfoHeader.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, metainfoHeader.getTitle());
        }
        if (!Intrinsics.e(metainfoHeader.getTop_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, metainfoHeader.getTop_text());
        }
        return !Intrinsics.e(metainfoHeader.getTop_image_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, metainfoHeader.getTop_image_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return IrctcOrderMetaInfo.MetainfoHeader.a((IrctcOrderMetaInfo.MetainfoHeader) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        IrctcOrderMetaInfo.MetainfoHeader metainfoHeader = (IrctcOrderMetaInfo.MetainfoHeader) obj;
        reverseProtoWriter.writeBytes(metainfoHeader.unknownFields());
        if (!Intrinsics.e(metainfoHeader.getTop_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, metainfoHeader.getTop_image_id());
        }
        if (!Intrinsics.e(metainfoHeader.getTop_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, metainfoHeader.getTop_text());
        }
        if (Intrinsics.e(metainfoHeader.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, metainfoHeader.getTitle());
    }
}
