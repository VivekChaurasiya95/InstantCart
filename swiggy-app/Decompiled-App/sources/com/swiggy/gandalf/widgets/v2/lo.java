package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class lo extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        CornerRadius cornerRadiusDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        BorderStyle borderStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Tag.TagItem(textInfoDecode, strDecode, strDecode2, borderStyleDecode, cornerRadiusDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                borderStyleDecode = BorderStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                cornerRadiusDecode = CornerRadius.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Tag.TagItem tagItem = (Tag.TagItem) obj;
        if (tagItem.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, tagItem.getTitle());
        }
        if (!Intrinsics.e(tagItem.getLogo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, tagItem.getLogo());
        }
        if (!Intrinsics.e(tagItem.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, tagItem.getBackground_color());
        }
        if (tagItem.getBorder() != null) {
            BorderStyle.ADAPTER.encodeWithTag(protoWriter, 4, tagItem.getBorder());
        }
        if (tagItem.getCorner_radius() != null) {
            CornerRadius.ADAPTER.encodeWithTag(protoWriter, 5, tagItem.getCorner_radius());
        }
        protoWriter.writeBytes(tagItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Tag.TagItem tagItem = (Tag.TagItem) obj;
        int iE = tagItem.unknownFields().e();
        if (tagItem.getTitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, tagItem.getTitle());
        }
        if (!Intrinsics.e(tagItem.getLogo(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, tagItem.getLogo());
        }
        if (!Intrinsics.e(tagItem.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, tagItem.getBackground_color());
        }
        if (tagItem.getBorder() != null) {
            iE += BorderStyle.ADAPTER.encodedSizeWithTag(4, tagItem.getBorder());
        }
        return tagItem.getCorner_radius() != null ? CornerRadius.ADAPTER.encodedSizeWithTag(5, tagItem.getCorner_radius()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Tag.TagItem tagItem = (Tag.TagItem) obj;
        TextInfo title = tagItem.getTitle();
        TextInfo textInfoRedact = title != null ? TextInfo.ADAPTER.redact(title) : null;
        BorderStyle border = tagItem.getBorder();
        BorderStyle borderStyleRedact = border != null ? BorderStyle.ADAPTER.redact(border) : null;
        CornerRadius corner_radius = tagItem.getCorner_radius();
        return Tag.TagItem.a(tagItem, textInfoRedact, borderStyleRedact, corner_radius != null ? CornerRadius.ADAPTER.redact(corner_radius) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Tag.TagItem tagItem = (Tag.TagItem) obj;
        reverseProtoWriter.writeBytes(tagItem.unknownFields());
        if (tagItem.getCorner_radius() != null) {
            CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 5, tagItem.getCorner_radius());
        }
        if (tagItem.getBorder() != null) {
            BorderStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, tagItem.getBorder());
        }
        if (!Intrinsics.e(tagItem.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, tagItem.getBackground_color());
        }
        if (!Intrinsics.e(tagItem.getLogo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, tagItem.getLogo());
        }
        if (tagItem.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, tagItem.getTitle());
        }
    }
}
