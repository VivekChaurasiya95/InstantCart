package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class jl extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        HeaderType headerTypeDecode = HeaderType.HEADER_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Cta ctaDecode = null;
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SearchTabHeader(strDecode2, strDecode, headerTypeDecode, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                try {
                    headerTypeDecode = HeaderType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SearchTabHeader searchTabHeader = (SearchTabHeader) obj;
        if (!Intrinsics.e(searchTabHeader.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, searchTabHeader.getImage_id());
        }
        if (!Intrinsics.e(searchTabHeader.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, searchTabHeader.getDescription());
        }
        if (!Intrinsics.e(searchTabHeader.getHeader_type(), HeaderType.HEADER_TYPE_INVALID.INSTANCE)) {
            HeaderType.ADAPTER.encodeWithTag(protoWriter, 3, searchTabHeader.getHeader_type());
        }
        if (searchTabHeader.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, searchTabHeader.getCta());
        }
        protoWriter.writeBytes(searchTabHeader.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SearchTabHeader searchTabHeader = (SearchTabHeader) obj;
        int iE = searchTabHeader.unknownFields().e();
        if (!Intrinsics.e(searchTabHeader.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, searchTabHeader.getImage_id());
        }
        if (!Intrinsics.e(searchTabHeader.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, searchTabHeader.getDescription());
        }
        if (!Intrinsics.e(searchTabHeader.getHeader_type(), HeaderType.HEADER_TYPE_INVALID.INSTANCE)) {
            iE += HeaderType.ADAPTER.encodedSizeWithTag(3, searchTabHeader.getHeader_type());
        }
        return searchTabHeader.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(4, searchTabHeader.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SearchTabHeader searchTabHeader = (SearchTabHeader) obj;
        Cta cta = searchTabHeader.getCta();
        return SearchTabHeader.a(searchTabHeader, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SearchTabHeader searchTabHeader = (SearchTabHeader) obj;
        reverseProtoWriter.writeBytes(searchTabHeader.unknownFields());
        if (searchTabHeader.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, searchTabHeader.getCta());
        }
        if (!Intrinsics.e(searchTabHeader.getHeader_type(), HeaderType.HEADER_TYPE_INVALID.INSTANCE)) {
            HeaderType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, searchTabHeader.getHeader_type());
        }
        if (!Intrinsics.e(searchTabHeader.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, searchTabHeader.getDescription());
        }
        if (Intrinsics.e(searchTabHeader.getImage_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, searchTabHeader.getImage_id());
    }
}
