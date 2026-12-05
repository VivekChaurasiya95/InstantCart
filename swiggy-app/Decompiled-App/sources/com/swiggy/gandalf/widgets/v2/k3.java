package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class k3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CategoryDetails(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        CategoryDetails categoryDetails = (CategoryDetails) obj;
        if (!Intrinsics.e(categoryDetails.getCategory(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, categoryDetails.getCategory());
        }
        if (!Intrinsics.e(categoryDetails.getSub_category(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, categoryDetails.getSub_category());
        }
        protoWriter.writeBytes(categoryDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CategoryDetails categoryDetails = (CategoryDetails) obj;
        int iE = categoryDetails.unknownFields().e();
        if (!Intrinsics.e(categoryDetails.getCategory(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, categoryDetails.getCategory());
        }
        return !Intrinsics.e(categoryDetails.getSub_category(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, categoryDetails.getSub_category()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return CategoryDetails.a((CategoryDetails) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CategoryDetails categoryDetails = (CategoryDetails) obj;
        reverseProtoWriter.writeBytes(categoryDetails.unknownFields());
        if (!Intrinsics.e(categoryDetails.getSub_category(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, categoryDetails.getSub_category());
        }
        if (Intrinsics.e(categoryDetails.getCategory(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, categoryDetails.getCategory());
    }
}
