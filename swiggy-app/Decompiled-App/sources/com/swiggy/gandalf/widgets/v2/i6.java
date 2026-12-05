package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        String strDecode10 = strDecode9;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new EntityTaxDefinition(strDecode, strDecode2, strDecode3, strDecode4, strDecode5, strDecode6, strDecode7, strDecode8, strDecode9, strDecode10, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 10:
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        EntityTaxDefinition entityTaxDefinition = (EntityTaxDefinition) obj;
        if (!Intrinsics.e(entityTaxDefinition.getService_charges(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, entityTaxDefinition.getService_charges());
        }
        if (!Intrinsics.e(entityTaxDefinition.getSbc(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, entityTaxDefinition.getSbc());
        }
        if (!Intrinsics.e(entityTaxDefinition.getKkc(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, entityTaxDefinition.getKkc());
        }
        if (!Intrinsics.e(entityTaxDefinition.getSgst(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, entityTaxDefinition.getSgst());
        }
        if (!Intrinsics.e(entityTaxDefinition.getIgst(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, entityTaxDefinition.getIgst());
        }
        if (!Intrinsics.e(entityTaxDefinition.getCgst(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, entityTaxDefinition.getCgst());
        }
        if (!Intrinsics.e(entityTaxDefinition.getGst_inclusive(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, entityTaxDefinition.getGst_inclusive());
        }
        if (!Intrinsics.e(entityTaxDefinition.getVat(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, entityTaxDefinition.getVat());
        }
        if (!Intrinsics.e(entityTaxDefinition.getService_tax(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, entityTaxDefinition.getService_tax());
        }
        if (!Intrinsics.e(entityTaxDefinition.getGst_liability(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, entityTaxDefinition.getGst_liability());
        }
        protoWriter.writeBytes(entityTaxDefinition.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EntityTaxDefinition entityTaxDefinition = (EntityTaxDefinition) obj;
        int iE = entityTaxDefinition.unknownFields().e();
        if (!Intrinsics.e(entityTaxDefinition.getService_charges(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, entityTaxDefinition.getService_charges());
        }
        if (!Intrinsics.e(entityTaxDefinition.getSbc(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, entityTaxDefinition.getSbc());
        }
        if (!Intrinsics.e(entityTaxDefinition.getKkc(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, entityTaxDefinition.getKkc());
        }
        if (!Intrinsics.e(entityTaxDefinition.getSgst(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, entityTaxDefinition.getSgst());
        }
        if (!Intrinsics.e(entityTaxDefinition.getIgst(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, entityTaxDefinition.getIgst());
        }
        if (!Intrinsics.e(entityTaxDefinition.getCgst(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, entityTaxDefinition.getCgst());
        }
        if (!Intrinsics.e(entityTaxDefinition.getGst_inclusive(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, entityTaxDefinition.getGst_inclusive());
        }
        if (!Intrinsics.e(entityTaxDefinition.getVat(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, entityTaxDefinition.getVat());
        }
        if (!Intrinsics.e(entityTaxDefinition.getService_tax(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, entityTaxDefinition.getService_tax());
        }
        return !Intrinsics.e(entityTaxDefinition.getGst_liability(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(10, entityTaxDefinition.getGst_liability()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return EntityTaxDefinition.a((EntityTaxDefinition) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EntityTaxDefinition entityTaxDefinition = (EntityTaxDefinition) obj;
        reverseProtoWriter.writeBytes(entityTaxDefinition.unknownFields());
        if (!Intrinsics.e(entityTaxDefinition.getGst_liability(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, entityTaxDefinition.getGst_liability());
        }
        if (!Intrinsics.e(entityTaxDefinition.getService_tax(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, entityTaxDefinition.getService_tax());
        }
        if (!Intrinsics.e(entityTaxDefinition.getVat(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, entityTaxDefinition.getVat());
        }
        if (!Intrinsics.e(entityTaxDefinition.getGst_inclusive(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, entityTaxDefinition.getGst_inclusive());
        }
        if (!Intrinsics.e(entityTaxDefinition.getCgst(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, entityTaxDefinition.getCgst());
        }
        if (!Intrinsics.e(entityTaxDefinition.getIgst(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, entityTaxDefinition.getIgst());
        }
        if (!Intrinsics.e(entityTaxDefinition.getSgst(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, entityTaxDefinition.getSgst());
        }
        if (!Intrinsics.e(entityTaxDefinition.getKkc(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, entityTaxDefinition.getKkc());
        }
        if (!Intrinsics.e(entityTaxDefinition.getSbc(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, entityTaxDefinition.getSbc());
        }
        if (Intrinsics.e(entityTaxDefinition.getService_charges(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, entityTaxDefinition.getService_charges());
    }
}
