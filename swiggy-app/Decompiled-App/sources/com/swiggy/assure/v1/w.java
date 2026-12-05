package com.swiggy.assure.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        boolean zBooleanValue = false;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Sla(strDecode, strDecode5, strDecode2, strDecode3, strDecode4, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Sla sla = (Sla) obj;
        if (!Intrinsics.e(sla.getValue_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, sla.getValue_());
        }
        if (!Intrinsics.e(sla.getUnit(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, sla.getUnit());
        }
        if (!Intrinsics.e(sla.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, sla.getBackground_color());
        }
        if (!Intrinsics.e(sla.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, sla.getText_color());
        }
        if (!Intrinsics.e(sla.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, sla.getIcon());
        }
        if (sla.getIs_item_level_sla_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(sla.getIs_item_level_sla_enabled()));
        }
        protoWriter.writeBytes(sla.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Sla sla = (Sla) obj;
        int iE = sla.unknownFields().e();
        if (!Intrinsics.e(sla.getValue_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, sla.getValue_());
        }
        if (!Intrinsics.e(sla.getUnit(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, sla.getUnit());
        }
        if (!Intrinsics.e(sla.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, sla.getBackground_color());
        }
        if (!Intrinsics.e(sla.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, sla.getText_color());
        }
        if (!Intrinsics.e(sla.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, sla.getIcon());
        }
        return sla.getIs_item_level_sla_enabled() ? ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(sla.getIs_item_level_sla_enabled())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Sla.a((Sla) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Sla sla = (Sla) obj;
        reverseProtoWriter.writeBytes(sla.unknownFields());
        if (sla.getIs_item_level_sla_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(sla.getIs_item_level_sla_enabled()));
        }
        if (!Intrinsics.e(sla.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, sla.getIcon());
        }
        if (!Intrinsics.e(sla.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, sla.getText_color());
        }
        if (!Intrinsics.e(sla.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, sla.getBackground_color());
        }
        if (!Intrinsics.e(sla.getUnit(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, sla.getUnit());
        }
        if (Intrinsics.e(sla.getValue_(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, sla.getValue_());
    }
}
