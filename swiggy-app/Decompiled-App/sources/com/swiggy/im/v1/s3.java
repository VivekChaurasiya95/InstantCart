package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        LinearGradient linearGradientDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PreBookDetailsCard.Background(strDecode, linearGradientDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PreBookDetailsCard.Background background = (PreBookDetailsCard.Background) obj;
        if (!Intrinsics.e(background.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, background.getImage_id());
        }
        if (background.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 2, background.getGradient());
        }
        protoWriter.writeBytes(background.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PreBookDetailsCard.Background background = (PreBookDetailsCard.Background) obj;
        int iE = background.unknownFields().e();
        if (!Intrinsics.e(background.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, background.getImage_id());
        }
        return background.getGradient() != null ? LinearGradient.ADAPTER.encodedSizeWithTag(2, background.getGradient()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PreBookDetailsCard.Background background = (PreBookDetailsCard.Background) obj;
        LinearGradient gradient = background.getGradient();
        return PreBookDetailsCard.Background.a(background, gradient != null ? LinearGradient.ADAPTER.redact(gradient) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PreBookDetailsCard.Background background = (PreBookDetailsCard.Background) obj;
        reverseProtoWriter.writeBytes(background.unknownFields());
        if (background.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 2, background.getGradient());
        }
        if (Intrinsics.e(background.getImage_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, background.getImage_id());
    }
}
