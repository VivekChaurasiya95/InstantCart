package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class gj extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new QuickFacetConfig(strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        QuickFacetConfig quickFacetConfig = (QuickFacetConfig) obj;
        if (!Intrinsics.e(quickFacetConfig.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, quickFacetConfig.getTitle());
        }
        protoWriter.writeBytes(quickFacetConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        QuickFacetConfig quickFacetConfig = (QuickFacetConfig) obj;
        int iE = quickFacetConfig.unknownFields().e();
        return !Intrinsics.e(quickFacetConfig.getTitle(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(1, quickFacetConfig.getTitle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return QuickFacetConfig.a((QuickFacetConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        QuickFacetConfig quickFacetConfig = (QuickFacetConfig) obj;
        reverseProtoWriter.writeBytes(quickFacetConfig.unknownFields());
        if (Intrinsics.e(quickFacetConfig.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, quickFacetConfig.getTitle());
    }
}
