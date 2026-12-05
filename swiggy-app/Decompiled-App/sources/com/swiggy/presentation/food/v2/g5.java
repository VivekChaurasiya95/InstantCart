package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Padding;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        ImageBadges.RelativeSize relativeSizeDecode = null;
        Padding paddingDecode = null;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ImageBadges(strDecode, strDecode2, relativeSizeDecode, paddingDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                relativeSizeDecode = ImageBadges.RelativeSize.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                paddingDecode = Padding.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ImageBadges imageBadges = (ImageBadges) obj;
        if (!Intrinsics.e(imageBadges.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, imageBadges.getName());
        }
        if (!Intrinsics.e(imageBadges.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, imageBadges.getImage_id());
        }
        if (imageBadges.getSize() != null) {
            ImageBadges.RelativeSize.ADAPTER.encodeWithTag(protoWriter, 3, imageBadges.getSize());
        }
        if (imageBadges.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 4, imageBadges.getPadding());
        }
        protoWriter.writeBytes(imageBadges.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ImageBadges imageBadges = (ImageBadges) obj;
        int iE = imageBadges.unknownFields().e();
        if (!Intrinsics.e(imageBadges.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, imageBadges.getName());
        }
        if (!Intrinsics.e(imageBadges.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, imageBadges.getImage_id());
        }
        if (imageBadges.getSize() != null) {
            iE += ImageBadges.RelativeSize.ADAPTER.encodedSizeWithTag(3, imageBadges.getSize());
        }
        return imageBadges.getPadding() != null ? Padding.ADAPTER.encodedSizeWithTag(4, imageBadges.getPadding()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ImageBadges imageBadges = (ImageBadges) obj;
        ImageBadges.RelativeSize size = imageBadges.getSize();
        ImageBadges.RelativeSize relativeSizeRedact = size != null ? ImageBadges.RelativeSize.ADAPTER.redact(size) : null;
        Padding padding = imageBadges.getPadding();
        return ImageBadges.a(imageBadges, relativeSizeRedact, padding != null ? Padding.ADAPTER.redact(padding) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ImageBadges imageBadges = (ImageBadges) obj;
        reverseProtoWriter.writeBytes(imageBadges.unknownFields());
        if (imageBadges.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 4, imageBadges.getPadding());
        }
        if (imageBadges.getSize() != null) {
            ImageBadges.RelativeSize.ADAPTER.encodeWithTag(reverseProtoWriter, 3, imageBadges.getSize());
        }
        if (!Intrinsics.e(imageBadges.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, imageBadges.getImage_id());
        }
        if (Intrinsics.e(imageBadges.getName(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, imageBadges.getName());
    }
}
