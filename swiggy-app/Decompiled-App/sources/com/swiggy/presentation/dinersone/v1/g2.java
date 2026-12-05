package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Outlets(zBooleanValue, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(Outlets.OutletInfo.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Outlets outlets = (Outlets) obj;
        if (outlets.getHas_multiple_outlets()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(outlets.getHas_multiple_outlets()));
        }
        Outlets.OutletInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, outlets.getOutlets());
        protoWriter.writeBytes(outlets.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Outlets outlets = (Outlets) obj;
        int iE = outlets.unknownFields().e();
        if (outlets.getHas_multiple_outlets()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(outlets.getHas_multiple_outlets()));
        }
        return Outlets.OutletInfo.ADAPTER.asRepeated().encodedSizeWithTag(2, outlets.getOutlets()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Outlets outlets = (Outlets) obj;
        return Outlets.a(outlets, Internal.m256redactElements(outlets.getOutlets(), Outlets.OutletInfo.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Outlets outlets = (Outlets) obj;
        reverseProtoWriter.writeBytes(outlets.unknownFields());
        Outlets.OutletInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, outlets.getOutlets());
        if (outlets.getHas_multiple_outlets()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(outlets.getHas_multiple_outlets()));
        }
    }
}
