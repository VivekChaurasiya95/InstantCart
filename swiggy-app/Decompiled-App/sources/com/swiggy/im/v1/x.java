package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CrossSellWidget.Category(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CrossSellWidget.Category category = (CrossSellWidget.Category) obj;
        if (!Intrinsics.e(category.getCategory(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, category.getCategory());
        }
        if (!Intrinsics.e(category.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, category.getImage_id());
        }
        protoWriter.writeBytes(category.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CrossSellWidget.Category category = (CrossSellWidget.Category) obj;
        int iE = category.unknownFields().e();
        if (!Intrinsics.e(category.getCategory(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, category.getCategory());
        }
        return !Intrinsics.e(category.getImage_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, category.getImage_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return CrossSellWidget.Category.a((CrossSellWidget.Category) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CrossSellWidget.Category category = (CrossSellWidget.Category) obj;
        reverseProtoWriter.writeBytes(category.unknownFields());
        if (!Intrinsics.e(category.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, category.getImage_id());
        }
        if (Intrinsics.e(category.getCategory(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, category.getCategory());
    }
}
