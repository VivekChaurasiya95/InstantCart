package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ChevronType chevronTypeDecode = ChevronType.CHEVRON_TYPE_INVALID.INSTANCE;
        Position positionDecode = Position.POSITION_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Chevron(chevronTypeDecode, positionDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    chevronTypeDecode = ChevronType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                try {
                    positionDecode = Position.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                }
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Chevron chevron = (Chevron) obj;
        if (!Intrinsics.e(chevron.getChevron_type(), ChevronType.CHEVRON_TYPE_INVALID.INSTANCE)) {
            ChevronType.ADAPTER.encodeWithTag(protoWriter, 1, chevron.getChevron_type());
        }
        if (!Intrinsics.e(chevron.getPosition(), Position.POSITION_INVALID.INSTANCE)) {
            Position.ADAPTER.encodeWithTag(protoWriter, 2, chevron.getPosition());
        }
        if (!Intrinsics.e(chevron.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, chevron.getColor());
        }
        protoWriter.writeBytes(chevron.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Chevron chevron = (Chevron) obj;
        int iE = chevron.unknownFields().e();
        if (!Intrinsics.e(chevron.getChevron_type(), ChevronType.CHEVRON_TYPE_INVALID.INSTANCE)) {
            iE += ChevronType.ADAPTER.encodedSizeWithTag(1, chevron.getChevron_type());
        }
        if (!Intrinsics.e(chevron.getPosition(), Position.POSITION_INVALID.INSTANCE)) {
            iE += Position.ADAPTER.encodedSizeWithTag(2, chevron.getPosition());
        }
        return !Intrinsics.e(chevron.getColor(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, chevron.getColor()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Chevron.a((Chevron) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Chevron chevron = (Chevron) obj;
        reverseProtoWriter.writeBytes(chevron.unknownFields());
        if (!Intrinsics.e(chevron.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, chevron.getColor());
        }
        if (!Intrinsics.e(chevron.getPosition(), Position.POSITION_INVALID.INSTANCE)) {
            Position.ADAPTER.encodeWithTag(reverseProtoWriter, 2, chevron.getPosition());
        }
        if (Intrinsics.e(chevron.getChevron_type(), ChevronType.CHEVRON_TYPE_INVALID.INSTANCE)) {
            return;
        }
        ChevronType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, chevron.getChevron_type());
    }
}
