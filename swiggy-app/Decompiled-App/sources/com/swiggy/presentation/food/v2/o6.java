package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class o6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        ContainerStyle containerStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Masthead(arrayList, containerStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(Masthead.Media.ADAPTER.decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                containerStyleDecode = ContainerStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Masthead masthead = (Masthead) obj;
        Masthead.Media.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, masthead.getMedia_list());
        if (masthead.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 2, masthead.getContainer_style());
        }
        protoWriter.writeBytes(masthead.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Masthead masthead = (Masthead) obj;
        int iEncodedSizeWithTag = Masthead.Media.ADAPTER.asRepeated().encodedSizeWithTag(1, masthead.getMedia_list()) + masthead.unknownFields().e();
        return masthead.getContainer_style() != null ? ContainerStyle.ADAPTER.encodedSizeWithTag(2, masthead.getContainer_style()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Masthead masthead = (Masthead) obj;
        List listM256redactElements = Internal.m256redactElements(masthead.getMedia_list(), Masthead.Media.ADAPTER);
        ContainerStyle container_style = masthead.getContainer_style();
        return new Masthead(listM256redactElements, container_style != null ? ContainerStyle.ADAPTER.redact(container_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Masthead masthead = (Masthead) obj;
        reverseProtoWriter.writeBytes(masthead.unknownFields());
        if (masthead.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, masthead.getContainer_style());
        }
        Masthead.Media.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, masthead.getMedia_list());
    }
}
