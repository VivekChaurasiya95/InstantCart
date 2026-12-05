package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class u extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LabelStyle labelStyleDecode = LabelStyle.LABEL_STYLE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Label(zBooleanValue, strDecode, labelStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    labelStyleDecode = LabelStyle.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Label label = (Label) obj;
        if (label.getShow_label()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(label.getShow_label()));
        }
        if (!Intrinsics.e(label.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, label.getText());
        }
        if (!Intrinsics.e(label.getLabel_style(), LabelStyle.LABEL_STYLE_INVALID.INSTANCE)) {
            LabelStyle.ADAPTER.encodeWithTag(protoWriter, 3, label.getLabel_style());
        }
        protoWriter.writeBytes(label.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Label label = (Label) obj;
        int iE = label.unknownFields().e();
        if (label.getShow_label()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(label.getShow_label()));
        }
        if (!Intrinsics.e(label.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, label.getText());
        }
        return !Intrinsics.e(label.getLabel_style(), LabelStyle.LABEL_STYLE_INVALID.INSTANCE) ? LabelStyle.ADAPTER.encodedSizeWithTag(3, label.getLabel_style()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Label.a((Label) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Label label = (Label) obj;
        reverseProtoWriter.writeBytes(label.unknownFields());
        if (!Intrinsics.e(label.getLabel_style(), LabelStyle.LABEL_STYLE_INVALID.INSTANCE)) {
            LabelStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, label.getLabel_style());
        }
        if (!Intrinsics.e(label.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, label.getText());
        }
        if (label.getShow_label()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(label.getShow_label()));
        }
    }
}
