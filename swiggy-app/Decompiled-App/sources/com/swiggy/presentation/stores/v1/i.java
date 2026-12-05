package com.swiggy.presentation.stores.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StoresInfoWithStyle(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(Store.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StoresInfoWithStyle storesInfoWithStyle = (StoresInfoWithStyle) obj;
        Store.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, storesInfoWithStyle.getStores());
        protoWriter.writeBytes(storesInfoWithStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StoresInfoWithStyle storesInfoWithStyle = (StoresInfoWithStyle) obj;
        return Store.ADAPTER.asRepeated().encodedSizeWithTag(1, storesInfoWithStyle.getStores()) + storesInfoWithStyle.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new StoresInfoWithStyle(Internal.m256redactElements(((StoresInfoWithStyle) obj).getStores(), Store.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StoresInfoWithStyle storesInfoWithStyle = (StoresInfoWithStyle) obj;
        reverseProtoWriter.writeBytes(storesInfoWithStyle.unknownFields());
        Store.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, storesInfoWithStyle.getStores());
    }
}
