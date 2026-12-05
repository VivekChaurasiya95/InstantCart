package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class nl extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Cta ctaDecode = null;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ShareButton(ctaDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ShareButton shareButton = (ShareButton) obj;
        if (shareButton.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 1, shareButton.getCta());
        }
        if (!Intrinsics.e(shareButton.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, shareButton.getCreative_id());
        }
        protoWriter.writeBytes(shareButton.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ShareButton shareButton = (ShareButton) obj;
        int iE = shareButton.unknownFields().e();
        if (shareButton.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(1, shareButton.getCta());
        }
        return !Intrinsics.e(shareButton.getCreative_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, shareButton.getCreative_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ShareButton shareButton = (ShareButton) obj;
        Cta cta = shareButton.getCta();
        return ShareButton.a(shareButton, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ShareButton shareButton = (ShareButton) obj;
        reverseProtoWriter.writeBytes(shareButton.unknownFields());
        if (!Intrinsics.e(shareButton.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, shareButton.getCreative_id());
        }
        if (shareButton.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 1, shareButton.getCta());
        }
    }
}
