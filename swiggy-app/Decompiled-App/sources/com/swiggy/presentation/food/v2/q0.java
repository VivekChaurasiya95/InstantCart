package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        DynamicContentList dynamicContentListDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new COCList.ContentList(dynamicContentListDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                dynamicContentListDecode = DynamicContentList.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        COCList.ContentList contentList = (COCList.ContentList) obj;
        DynamicContentList.ADAPTER.encodeWithTag(protoWriter, 1, contentList.getDineout_list());
        protoWriter.writeBytes(contentList.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        COCList.ContentList contentList = (COCList.ContentList) obj;
        return DynamicContentList.ADAPTER.encodedSizeWithTag(1, contentList.getDineout_list()) + contentList.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DynamicContentList dineout_list = ((COCList.ContentList) obj).getDineout_list();
        return new COCList.ContentList(dineout_list != null ? DynamicContentList.ADAPTER.redact(dineout_list) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        COCList.ContentList contentList = (COCList.ContentList) obj;
        reverseProtoWriter.writeBytes(contentList.unknownFields());
        DynamicContentList.ADAPTER.encodeWithTag(reverseProtoWriter, 1, contentList.getDineout_list());
    }
}
