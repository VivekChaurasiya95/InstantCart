package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class bc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        IrctcOrderMetaInfo.MetainfoHeader metainfoHeaderDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new IrctcOrderMetaInfo(metainfoHeaderDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                metainfoHeaderDecode = IrctcOrderMetaInfo.MetainfoHeader.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(IrctcOrderMetaInfo.IrctcOrderDetails.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        IrctcOrderMetaInfo irctcOrderMetaInfo = (IrctcOrderMetaInfo) obj;
        if (irctcOrderMetaInfo.getMetainfo_header() != null) {
            IrctcOrderMetaInfo.MetainfoHeader.ADAPTER.encodeWithTag(protoWriter, 1, irctcOrderMetaInfo.getMetainfo_header());
        }
        IrctcOrderMetaInfo.IrctcOrderDetails.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, irctcOrderMetaInfo.getIrctc_order_details());
        protoWriter.writeBytes(irctcOrderMetaInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        IrctcOrderMetaInfo irctcOrderMetaInfo = (IrctcOrderMetaInfo) obj;
        int iE = irctcOrderMetaInfo.unknownFields().e();
        if (irctcOrderMetaInfo.getMetainfo_header() != null) {
            iE += IrctcOrderMetaInfo.MetainfoHeader.ADAPTER.encodedSizeWithTag(1, irctcOrderMetaInfo.getMetainfo_header());
        }
        return IrctcOrderMetaInfo.IrctcOrderDetails.ADAPTER.asRepeated().encodedSizeWithTag(2, irctcOrderMetaInfo.getIrctc_order_details()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        IrctcOrderMetaInfo irctcOrderMetaInfo = (IrctcOrderMetaInfo) obj;
        IrctcOrderMetaInfo.MetainfoHeader metainfo_header = irctcOrderMetaInfo.getMetainfo_header();
        return new IrctcOrderMetaInfo(metainfo_header != null ? IrctcOrderMetaInfo.MetainfoHeader.ADAPTER.redact(metainfo_header) : null, Internal.m256redactElements(irctcOrderMetaInfo.getIrctc_order_details(), IrctcOrderMetaInfo.IrctcOrderDetails.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        IrctcOrderMetaInfo irctcOrderMetaInfo = (IrctcOrderMetaInfo) obj;
        reverseProtoWriter.writeBytes(irctcOrderMetaInfo.unknownFields());
        IrctcOrderMetaInfo.IrctcOrderDetails.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, irctcOrderMetaInfo.getIrctc_order_details());
        if (irctcOrderMetaInfo.getMetainfo_header() != null) {
            IrctcOrderMetaInfo.MetainfoHeader.ADAPTER.encodeWithTag(reverseProtoWriter, 1, irctcOrderMetaInfo.getMetainfo_header());
        }
    }
}
