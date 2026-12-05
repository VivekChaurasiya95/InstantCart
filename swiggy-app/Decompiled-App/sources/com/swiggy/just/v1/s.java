package com.swiggy.just.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Macro.Header headerDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Macro(headerDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                headerDecode = Macro.Header.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(Macro.Info.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Macro macro = (Macro) obj;
        if (macro.getHeader_() != null) {
            Macro.Header.ADAPTER.encodeWithTag(protoWriter, 1, macro.getHeader_());
        }
        Macro.Info.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, macro.getInfos());
        protoWriter.writeBytes(macro.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Macro macro = (Macro) obj;
        int iE = macro.unknownFields().e();
        if (macro.getHeader_() != null) {
            iE += Macro.Header.ADAPTER.encodedSizeWithTag(1, macro.getHeader_());
        }
        return Macro.Info.ADAPTER.asRepeated().encodedSizeWithTag(2, macro.getInfos()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Macro macro = (Macro) obj;
        Macro.Header header_ = macro.getHeader_();
        return new Macro(header_ != null ? Macro.Header.ADAPTER.redact(header_) : null, Internal.m256redactElements(macro.getInfos(), Macro.Info.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Macro macro = (Macro) obj;
        reverseProtoWriter.writeBytes(macro.unknownFields());
        Macro.Info.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, macro.getInfos());
        if (macro.getHeader_() != null) {
            Macro.Header.ADAPTER.encodeWithTag(reverseProtoWriter, 1, macro.getHeader_());
        }
    }
}
