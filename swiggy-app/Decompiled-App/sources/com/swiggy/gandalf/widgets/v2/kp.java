package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class kp extends ProtoAdapter {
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
                return new ThemeDropWidget.PopupInfo(strDecode, strDecode3, ctaDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        ThemeDropWidget.PopupInfo popupInfo = (ThemeDropWidget.PopupInfo) obj;
        if (!Intrinsics.e(popupInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, popupInfo.getTitle());
        }
        if (!Intrinsics.e(popupInfo.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, popupInfo.getSub_title());
        }
        if (popupInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, popupInfo.getCta());
        }
        if (!Intrinsics.e(popupInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, popupInfo.getImage_id());
        }
        protoWriter.writeBytes(popupInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ThemeDropWidget.PopupInfo popupInfo = (ThemeDropWidget.PopupInfo) obj;
        int iE = popupInfo.unknownFields().e();
        if (!Intrinsics.e(popupInfo.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, popupInfo.getTitle());
        }
        if (!Intrinsics.e(popupInfo.getSub_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, popupInfo.getSub_title());
        }
        if (popupInfo.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(3, popupInfo.getCta());
        }
        return !Intrinsics.e(popupInfo.getImage_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, popupInfo.getImage_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ThemeDropWidget.PopupInfo popupInfo = (ThemeDropWidget.PopupInfo) obj;
        Cta cta = popupInfo.getCta();
        return ThemeDropWidget.PopupInfo.a(popupInfo, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ThemeDropWidget.PopupInfo popupInfo = (ThemeDropWidget.PopupInfo) obj;
        reverseProtoWriter.writeBytes(popupInfo.unknownFields());
        if (!Intrinsics.e(popupInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, popupInfo.getImage_id());
        }
        if (popupInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, popupInfo.getCta());
        }
        if (!Intrinsics.e(popupInfo.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, popupInfo.getSub_title());
        }
        if (Intrinsics.e(popupInfo.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, popupInfo.getTitle());
    }
}
