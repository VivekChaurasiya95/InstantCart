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
public final class qa extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        IconStyle.Type typeDecode = IconStyle.Type.TYPE_INVALID.INSTANCE;
        IconStyle.Position positionDecode = IconStyle.Position.POSITION_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Margin marginDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new IconStyle(typeDecode, positionDecode, marginDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    typeDecode = IconStyle.Type.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                try {
                    positionDecode = IconStyle.Position.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                }
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                marginDecode = Margin.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        IconStyle iconStyle = (IconStyle) obj;
        if (!Intrinsics.e(iconStyle.getType(), IconStyle.Type.TYPE_INVALID.INSTANCE)) {
            IconStyle.Type.ADAPTER.encodeWithTag(protoWriter, 1, iconStyle.getType());
        }
        if (!Intrinsics.e(iconStyle.getPosition(), IconStyle.Position.POSITION_INVALID.INSTANCE)) {
            IconStyle.Position.ADAPTER.encodeWithTag(protoWriter, 2, iconStyle.getPosition());
        }
        if (iconStyle.getMargin() != null) {
            Margin.ADAPTER.encodeWithTag(protoWriter, 3, iconStyle.getMargin());
        }
        protoWriter.writeBytes(iconStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        IconStyle iconStyle = (IconStyle) obj;
        int iE = iconStyle.unknownFields().e();
        if (!Intrinsics.e(iconStyle.getType(), IconStyle.Type.TYPE_INVALID.INSTANCE)) {
            iE += IconStyle.Type.ADAPTER.encodedSizeWithTag(1, iconStyle.getType());
        }
        if (!Intrinsics.e(iconStyle.getPosition(), IconStyle.Position.POSITION_INVALID.INSTANCE)) {
            iE += IconStyle.Position.ADAPTER.encodedSizeWithTag(2, iconStyle.getPosition());
        }
        return iconStyle.getMargin() != null ? Margin.ADAPTER.encodedSizeWithTag(3, iconStyle.getMargin()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        IconStyle iconStyle = (IconStyle) obj;
        Margin margin = iconStyle.getMargin();
        return IconStyle.a(iconStyle, margin != null ? Margin.ADAPTER.redact(margin) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        IconStyle iconStyle = (IconStyle) obj;
        reverseProtoWriter.writeBytes(iconStyle.unknownFields());
        if (iconStyle.getMargin() != null) {
            Margin.ADAPTER.encodeWithTag(reverseProtoWriter, 3, iconStyle.getMargin());
        }
        if (!Intrinsics.e(iconStyle.getPosition(), IconStyle.Position.POSITION_INVALID.INSTANCE)) {
            IconStyle.Position.ADAPTER.encodeWithTag(reverseProtoWriter, 2, iconStyle.getPosition());
        }
        if (Intrinsics.e(iconStyle.getType(), IconStyle.Type.TYPE_INVALID.INSTANCE)) {
            return;
        }
        IconStyle.Type.ADAPTER.encodeWithTag(reverseProtoWriter, 1, iconStyle.getType());
    }
}
