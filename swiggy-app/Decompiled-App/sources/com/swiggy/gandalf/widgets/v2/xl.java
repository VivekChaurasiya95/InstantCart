package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class xl extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Spacing(strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Spacing spacing = (Spacing) obj;
        if (!Intrinsics.e(spacing.getTop(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, spacing.getTop());
        }
        if (!Intrinsics.e(spacing.getBottom(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, spacing.getBottom());
        }
        if (!Intrinsics.e(spacing.getLeft(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, spacing.getLeft());
        }
        if (!Intrinsics.e(spacing.getRight(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, spacing.getRight());
        }
        protoWriter.writeBytes(spacing.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Spacing spacing = (Spacing) obj;
        int iE = spacing.unknownFields().e();
        if (!Intrinsics.e(spacing.getTop(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, spacing.getTop());
        }
        if (!Intrinsics.e(spacing.getBottom(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, spacing.getBottom());
        }
        if (!Intrinsics.e(spacing.getLeft(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, spacing.getLeft());
        }
        return !Intrinsics.e(spacing.getRight(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, spacing.getRight()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Spacing.a((Spacing) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Spacing spacing = (Spacing) obj;
        reverseProtoWriter.writeBytes(spacing.unknownFields());
        if (!Intrinsics.e(spacing.getRight(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, spacing.getRight());
        }
        if (!Intrinsics.e(spacing.getLeft(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, spacing.getLeft());
        }
        if (!Intrinsics.e(spacing.getBottom(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, spacing.getBottom());
        }
        if (Intrinsics.e(spacing.getTop(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, spacing.getTop());
    }
}
