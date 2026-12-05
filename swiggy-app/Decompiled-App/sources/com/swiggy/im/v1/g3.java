package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        Cta ctaDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new NoItemWidget(strDecode, strDecode3, ctaDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        NoItemWidget noItemWidget = (NoItemWidget) obj;
        if (!Intrinsics.e(noItemWidget.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, noItemWidget.getTitle());
        }
        if (!Intrinsics.e(noItemWidget.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, noItemWidget.getDescription());
        }
        if (noItemWidget.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, noItemWidget.getCta());
        }
        if (!Intrinsics.e(noItemWidget.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, noItemWidget.getImage_id());
        }
        protoWriter.writeBytes(noItemWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NoItemWidget noItemWidget = (NoItemWidget) obj;
        int iE = noItemWidget.unknownFields().e();
        if (!Intrinsics.e(noItemWidget.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, noItemWidget.getTitle());
        }
        if (!Intrinsics.e(noItemWidget.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, noItemWidget.getDescription());
        }
        if (noItemWidget.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(3, noItemWidget.getCta());
        }
        return !Intrinsics.e(noItemWidget.getImage_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, noItemWidget.getImage_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        NoItemWidget noItemWidget = (NoItemWidget) obj;
        Cta cta = noItemWidget.getCta();
        return NoItemWidget.a(noItemWidget, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NoItemWidget noItemWidget = (NoItemWidget) obj;
        reverseProtoWriter.writeBytes(noItemWidget.unknownFields());
        if (!Intrinsics.e(noItemWidget.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, noItemWidget.getImage_id());
        }
        if (noItemWidget.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, noItemWidget.getCta());
        }
        if (!Intrinsics.e(noItemWidget.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, noItemWidget.getDescription());
        }
        if (Intrinsics.e(noItemWidget.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, noItemWidget.getTitle());
    }
}
