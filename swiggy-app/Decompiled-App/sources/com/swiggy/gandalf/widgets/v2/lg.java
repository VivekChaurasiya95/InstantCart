package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class lg extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        Cta ctaDecode = null;
        OneTapSwiggyOneEntryPoint.DarkMode darkModeDecode = null;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OneTapSwiggyOneEntryPoint(strDecode, strDecode4, strDecode2, strDecode3, ctaDecode, darkModeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    darkModeDecode = OneTapSwiggyOneEntryPoint.DarkMode.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OneTapSwiggyOneEntryPoint oneTapSwiggyOneEntryPoint = (OneTapSwiggyOneEntryPoint) obj;
        if (!Intrinsics.e(oneTapSwiggyOneEntryPoint.getIcon_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, oneTapSwiggyOneEntryPoint.getIcon_image());
        }
        if (!Intrinsics.e(oneTapSwiggyOneEntryPoint.getBg_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, oneTapSwiggyOneEntryPoint.getBg_image());
        }
        if (!Intrinsics.e(oneTapSwiggyOneEntryPoint.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, oneTapSwiggyOneEntryPoint.getText());
        }
        if (!Intrinsics.e(oneTapSwiggyOneEntryPoint.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, oneTapSwiggyOneEntryPoint.getText_color());
        }
        if (oneTapSwiggyOneEntryPoint.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, oneTapSwiggyOneEntryPoint.getCta());
        }
        if (oneTapSwiggyOneEntryPoint.getDark_mode() != null) {
            OneTapSwiggyOneEntryPoint.DarkMode.ADAPTER.encodeWithTag(protoWriter, 6, oneTapSwiggyOneEntryPoint.getDark_mode());
        }
        protoWriter.writeBytes(oneTapSwiggyOneEntryPoint.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OneTapSwiggyOneEntryPoint oneTapSwiggyOneEntryPoint = (OneTapSwiggyOneEntryPoint) obj;
        int iE = oneTapSwiggyOneEntryPoint.unknownFields().e();
        if (!Intrinsics.e(oneTapSwiggyOneEntryPoint.getIcon_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, oneTapSwiggyOneEntryPoint.getIcon_image());
        }
        if (!Intrinsics.e(oneTapSwiggyOneEntryPoint.getBg_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, oneTapSwiggyOneEntryPoint.getBg_image());
        }
        if (!Intrinsics.e(oneTapSwiggyOneEntryPoint.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, oneTapSwiggyOneEntryPoint.getText());
        }
        if (!Intrinsics.e(oneTapSwiggyOneEntryPoint.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, oneTapSwiggyOneEntryPoint.getText_color());
        }
        if (oneTapSwiggyOneEntryPoint.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(5, oneTapSwiggyOneEntryPoint.getCta());
        }
        return oneTapSwiggyOneEntryPoint.getDark_mode() != null ? OneTapSwiggyOneEntryPoint.DarkMode.ADAPTER.encodedSizeWithTag(6, oneTapSwiggyOneEntryPoint.getDark_mode()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OneTapSwiggyOneEntryPoint oneTapSwiggyOneEntryPoint = (OneTapSwiggyOneEntryPoint) obj;
        Cta cta = oneTapSwiggyOneEntryPoint.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        OneTapSwiggyOneEntryPoint.DarkMode dark_mode = oneTapSwiggyOneEntryPoint.getDark_mode();
        return OneTapSwiggyOneEntryPoint.a(oneTapSwiggyOneEntryPoint, ctaRedact, dark_mode != null ? OneTapSwiggyOneEntryPoint.DarkMode.ADAPTER.redact(dark_mode) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OneTapSwiggyOneEntryPoint oneTapSwiggyOneEntryPoint = (OneTapSwiggyOneEntryPoint) obj;
        reverseProtoWriter.writeBytes(oneTapSwiggyOneEntryPoint.unknownFields());
        if (oneTapSwiggyOneEntryPoint.getDark_mode() != null) {
            OneTapSwiggyOneEntryPoint.DarkMode.ADAPTER.encodeWithTag(reverseProtoWriter, 6, oneTapSwiggyOneEntryPoint.getDark_mode());
        }
        if (oneTapSwiggyOneEntryPoint.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, oneTapSwiggyOneEntryPoint.getCta());
        }
        if (!Intrinsics.e(oneTapSwiggyOneEntryPoint.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, oneTapSwiggyOneEntryPoint.getText_color());
        }
        if (!Intrinsics.e(oneTapSwiggyOneEntryPoint.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, oneTapSwiggyOneEntryPoint.getText());
        }
        if (!Intrinsics.e(oneTapSwiggyOneEntryPoint.getBg_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, oneTapSwiggyOneEntryPoint.getBg_image());
        }
        if (Intrinsics.e(oneTapSwiggyOneEntryPoint.getIcon_image(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, oneTapSwiggyOneEntryPoint.getIcon_image());
    }
}
