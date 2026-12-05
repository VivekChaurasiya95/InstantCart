package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        BotSummary.Type typeDecode = BotSummary.Type.TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Label labelDecode = null;
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BotSummary(strDecode2, labelDecode, typeDecode, strDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                labelDecode = Label.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                try {
                    typeDecode = BotSummary.Type.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 4) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(ProtoAdapter.STRING.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BotSummary botSummary = (BotSummary) obj;
        if (!Intrinsics.e(botSummary.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, botSummary.getId());
        }
        if (botSummary.getLabel() != null) {
            Label.ADAPTER.encodeWithTag(protoWriter, 2, botSummary.getLabel());
        }
        if (!Intrinsics.e(botSummary.getType(), BotSummary.Type.TYPE_INVALID.INSTANCE)) {
            BotSummary.Type.ADAPTER.encodeWithTag(protoWriter, 3, botSummary.getType());
        }
        if (!Intrinsics.e(botSummary.getSource_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, botSummary.getSource_image_id());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 5, botSummary.getSource_images());
        protoWriter.writeBytes(botSummary.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BotSummary botSummary = (BotSummary) obj;
        int iE = botSummary.unknownFields().e();
        if (!Intrinsics.e(botSummary.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, botSummary.getId());
        }
        if (botSummary.getLabel() != null) {
            iE += Label.ADAPTER.encodedSizeWithTag(2, botSummary.getLabel());
        }
        if (!Intrinsics.e(botSummary.getType(), BotSummary.Type.TYPE_INVALID.INSTANCE)) {
            iE += BotSummary.Type.ADAPTER.encodedSizeWithTag(3, botSummary.getType());
        }
        if (!Intrinsics.e(botSummary.getSource_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, botSummary.getSource_image_id());
        }
        return ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(5, botSummary.getSource_images()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BotSummary botSummary = (BotSummary) obj;
        Label label = botSummary.getLabel();
        return BotSummary.a(botSummary, label != null ? Label.ADAPTER.redact(label) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BotSummary botSummary = (BotSummary) obj;
        reverseProtoWriter.writeBytes(botSummary.unknownFields());
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 5, botSummary.getSource_images());
        if (!Intrinsics.e(botSummary.getSource_image_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, botSummary.getSource_image_id());
        }
        if (!Intrinsics.e(botSummary.getType(), BotSummary.Type.TYPE_INVALID.INSTANCE)) {
            BotSummary.Type.ADAPTER.encodeWithTag(reverseProtoWriter, 3, botSummary.getType());
        }
        if (botSummary.getLabel() != null) {
            Label.ADAPTER.encodeWithTag(reverseProtoWriter, 2, botSummary.getLabel());
        }
        if (Intrinsics.e(botSummary.getId(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, botSummary.getId());
    }
}
