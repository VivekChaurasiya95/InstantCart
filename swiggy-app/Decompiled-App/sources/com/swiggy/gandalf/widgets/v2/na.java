package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class na extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Container.ContainerSize containerSizeDecode = null;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Icon(strDecode, strDecode2, containerSizeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                containerSizeDecode = Container.ContainerSize.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Icon icon = (Icon) obj;
        if (!Intrinsics.e(icon.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, icon.getId());
        }
        if (!Intrinsics.e(icon.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, icon.getColor());
        }
        if (icon.getSize() != null) {
            Container.ContainerSize.ADAPTER.encodeWithTag(protoWriter, 3, icon.getSize());
        }
        protoWriter.writeBytes(icon.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Icon icon = (Icon) obj;
        int iE = icon.unknownFields().e();
        if (!Intrinsics.e(icon.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, icon.getId());
        }
        if (!Intrinsics.e(icon.getColor(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, icon.getColor());
        }
        return icon.getSize() != null ? Container.ContainerSize.ADAPTER.encodedSizeWithTag(3, icon.getSize()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Icon icon = (Icon) obj;
        Container.ContainerSize size = icon.getSize();
        return Icon.a(icon, size != null ? Container.ContainerSize.ADAPTER.redact(size) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Icon icon = (Icon) obj;
        reverseProtoWriter.writeBytes(icon.unknownFields());
        if (icon.getSize() != null) {
            Container.ContainerSize.ADAPTER.encodeWithTag(reverseProtoWriter, 3, icon.getSize());
        }
        if (!Intrinsics.e(icon.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, icon.getColor());
        }
        if (Intrinsics.e(icon.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, icon.getId());
    }
}
