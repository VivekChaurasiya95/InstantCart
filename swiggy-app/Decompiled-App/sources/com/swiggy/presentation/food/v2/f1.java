package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        com.swiggy.gandalf.widgets.v2.Style styleDecode = null;
        Cta ctaDecode = null;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Comms(strDecode, styleDecode, ctaDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                styleDecode = com.swiggy.gandalf.widgets.v2.Style.ADAPTER.decode(protoReader);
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
        Comms comms = (Comms) obj;
        if (!Intrinsics.e(comms.getAsset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, comms.getAsset_id());
        }
        if (comms.getStyle() != null) {
            com.swiggy.gandalf.widgets.v2.Style.ADAPTER.encodeWithTag(protoWriter, 2, comms.getStyle());
        }
        if (comms.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, comms.getAction());
        }
        if (!Intrinsics.e(comms.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, comms.getWidget_id());
        }
        protoWriter.writeBytes(comms.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Comms comms = (Comms) obj;
        int iE = comms.unknownFields().e();
        if (!Intrinsics.e(comms.getAsset_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, comms.getAsset_id());
        }
        if (comms.getStyle() != null) {
            iE += com.swiggy.gandalf.widgets.v2.Style.ADAPTER.encodedSizeWithTag(2, comms.getStyle());
        }
        if (comms.getAction() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(3, comms.getAction());
        }
        return !Intrinsics.e(comms.getWidget_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, comms.getWidget_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Comms comms = (Comms) obj;
        com.swiggy.gandalf.widgets.v2.Style style = comms.getStyle();
        com.swiggy.gandalf.widgets.v2.Style styleRedact = style != null ? com.swiggy.gandalf.widgets.v2.Style.ADAPTER.redact(style) : null;
        Cta action = comms.getAction();
        return Comms.a(comms, styleRedact, action != null ? Cta.ADAPTER.redact(action) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Comms comms = (Comms) obj;
        reverseProtoWriter.writeBytes(comms.unknownFields());
        if (!Intrinsics.e(comms.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, comms.getWidget_id());
        }
        if (comms.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, comms.getAction());
        }
        if (comms.getStyle() != null) {
            com.swiggy.gandalf.widgets.v2.Style.ADAPTER.encodeWithTag(reverseProtoWriter, 2, comms.getStyle());
        }
        if (Intrinsics.e(comms.getAsset_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, comms.getAsset_id());
    }
}
