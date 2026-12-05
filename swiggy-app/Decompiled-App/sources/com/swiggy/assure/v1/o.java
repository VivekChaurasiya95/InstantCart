package com.swiggy.assure.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        LinearGradient linearGradientDecode = null;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MultiCategoryCard.Background(strDecode, linearGradientDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MultiCategoryCard.Background background = (MultiCategoryCard.Background) obj;
        if (!Intrinsics.e(background.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, background.getImage_id());
        }
        if (background.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 4, background.getGradient());
        }
        if (!Intrinsics.e(background.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, background.getColor());
        }
        protoWriter.writeBytes(background.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MultiCategoryCard.Background background = (MultiCategoryCard.Background) obj;
        int iE = background.unknownFields().e();
        if (!Intrinsics.e(background.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, background.getImage_id());
        }
        if (background.getGradient() != null) {
            iE += LinearGradient.ADAPTER.encodedSizeWithTag(4, background.getGradient());
        }
        return !Intrinsics.e(background.getColor(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, background.getColor()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MultiCategoryCard.Background background = (MultiCategoryCard.Background) obj;
        LinearGradient gradient = background.getGradient();
        return MultiCategoryCard.Background.a(background, gradient != null ? LinearGradient.ADAPTER.redact(gradient) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MultiCategoryCard.Background background = (MultiCategoryCard.Background) obj;
        reverseProtoWriter.writeBytes(background.unknownFields());
        if (!Intrinsics.e(background.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, background.getColor());
        }
        if (background.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 4, background.getGradient());
        }
        if (Intrinsics.e(background.getImage_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, background.getImage_id());
    }
}
