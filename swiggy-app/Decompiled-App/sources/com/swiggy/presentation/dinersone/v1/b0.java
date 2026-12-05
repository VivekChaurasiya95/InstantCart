package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Header;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Header headerDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DealsInfo(headerDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                headerDecode = Header.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(DineoutDeal.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DealsInfo dealsInfo = (DealsInfo) obj;
        if (dealsInfo.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(protoWriter, 1, dealsInfo.getHeader_());
        }
        DineoutDeal.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, dealsInfo.getBooked_deal_list());
        protoWriter.writeBytes(dealsInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DealsInfo dealsInfo = (DealsInfo) obj;
        int iE = dealsInfo.unknownFields().e();
        if (dealsInfo.getHeader_() != null) {
            iE += Header.ADAPTER.encodedSizeWithTag(1, dealsInfo.getHeader_());
        }
        return DineoutDeal.ADAPTER.asRepeated().encodedSizeWithTag(2, dealsInfo.getBooked_deal_list()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DealsInfo dealsInfo = (DealsInfo) obj;
        Header header_ = dealsInfo.getHeader_();
        return new DealsInfo(header_ != null ? Header.ADAPTER.redact(header_) : null, Internal.m256redactElements(dealsInfo.getBooked_deal_list(), DineoutDeal.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DealsInfo dealsInfo = (DealsInfo) obj;
        reverseProtoWriter.writeBytes(dealsInfo.unknownFields());
        DineoutDeal.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, dealsInfo.getBooked_deal_list());
        if (dealsInfo.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(reverseProtoWriter, 1, dealsInfo.getHeader_());
        }
    }
}
