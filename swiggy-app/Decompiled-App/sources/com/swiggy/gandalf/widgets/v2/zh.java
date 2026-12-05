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
public final class zh extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Header headerDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PopUpEntity(headerDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                headerDecode = Header.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(Cta.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PopUpEntity popUpEntity = (PopUpEntity) obj;
        if (popUpEntity.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(protoWriter, 1, popUpEntity.getHeader_());
        }
        Cta.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, popUpEntity.getCta());
        protoWriter.writeBytes(popUpEntity.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PopUpEntity popUpEntity = (PopUpEntity) obj;
        int iE = popUpEntity.unknownFields().e();
        if (popUpEntity.getHeader_() != null) {
            iE += Header.ADAPTER.encodedSizeWithTag(1, popUpEntity.getHeader_());
        }
        return Cta.ADAPTER.asRepeated().encodedSizeWithTag(2, popUpEntity.getCta()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PopUpEntity popUpEntity = (PopUpEntity) obj;
        Header header_ = popUpEntity.getHeader_();
        return new PopUpEntity(header_ != null ? Header.ADAPTER.redact(header_) : null, Internal.m256redactElements(popUpEntity.getCta(), Cta.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PopUpEntity popUpEntity = (PopUpEntity) obj;
        reverseProtoWriter.writeBytes(popUpEntity.unknownFields());
        Cta.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, popUpEntity.getCta());
        if (popUpEntity.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(reverseProtoWriter, 1, popUpEntity.getHeader_());
        }
    }
}
