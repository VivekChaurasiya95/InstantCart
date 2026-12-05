package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SelectionGroup(strDecode, strDecode2, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(SelectionOption.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SelectionGroup selectionGroup = (SelectionGroup) obj;
        if (!Intrinsics.e(selectionGroup.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, selectionGroup.getId());
        }
        if (!Intrinsics.e(selectionGroup.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, selectionGroup.getTitle());
        }
        SelectionOption.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, selectionGroup.getOptions());
        protoWriter.writeBytes(selectionGroup.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SelectionGroup selectionGroup = (SelectionGroup) obj;
        int iE = selectionGroup.unknownFields().e();
        if (!Intrinsics.e(selectionGroup.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, selectionGroup.getId());
        }
        if (!Intrinsics.e(selectionGroup.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, selectionGroup.getTitle());
        }
        return SelectionOption.ADAPTER.asRepeated().encodedSizeWithTag(3, selectionGroup.getOptions()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SelectionGroup selectionGroup = (SelectionGroup) obj;
        return SelectionGroup.a(selectionGroup, Internal.m256redactElements(selectionGroup.getOptions(), SelectionOption.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SelectionGroup selectionGroup = (SelectionGroup) obj;
        reverseProtoWriter.writeBytes(selectionGroup.unknownFields());
        SelectionOption.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, selectionGroup.getOptions());
        if (!Intrinsics.e(selectionGroup.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, selectionGroup.getTitle());
        }
        if (Intrinsics.e(selectionGroup.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, selectionGroup.getId());
    }
}
