package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Style;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        Style styleDecode = null;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RestaurantHighlights.TextIcon(strDecode, strDecode2, textInfoDecode, textInfoDecode2, styleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                styleDecode = Style.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RestaurantHighlights.TextIcon textIcon = (RestaurantHighlights.TextIcon) obj;
        if (!Intrinsics.e(textIcon.getInfo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, textIcon.getInfo());
        }
        if (!Intrinsics.e(textIcon.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, textIcon.getIcon());
        }
        if (textIcon.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 3, textIcon.getTitle());
        }
        if (textIcon.getSubtitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 4, textIcon.getSubtitle());
        }
        if (textIcon.getIcon_dimension() != null) {
            Style.ADAPTER.encodeWithTag(protoWriter, 5, textIcon.getIcon_dimension());
        }
        protoWriter.writeBytes(textIcon.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantHighlights.TextIcon textIcon = (RestaurantHighlights.TextIcon) obj;
        int iE = textIcon.unknownFields().e();
        if (!Intrinsics.e(textIcon.getInfo(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, textIcon.getInfo());
        }
        if (!Intrinsics.e(textIcon.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, textIcon.getIcon());
        }
        if (textIcon.getTitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(3, textIcon.getTitle());
        }
        if (textIcon.getSubtitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(4, textIcon.getSubtitle());
        }
        return textIcon.getIcon_dimension() != null ? Style.ADAPTER.encodedSizeWithTag(5, textIcon.getIcon_dimension()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RestaurantHighlights.TextIcon textIcon = (RestaurantHighlights.TextIcon) obj;
        TextInfo title = textIcon.getTitle();
        TextInfo textInfoRedact = title != null ? TextInfo.ADAPTER.redact(title) : null;
        TextInfo subtitle = textIcon.getSubtitle();
        TextInfo textInfoRedact2 = subtitle != null ? TextInfo.ADAPTER.redact(subtitle) : null;
        Style icon_dimension = textIcon.getIcon_dimension();
        return RestaurantHighlights.TextIcon.a(textIcon, textInfoRedact, textInfoRedact2, icon_dimension != null ? Style.ADAPTER.redact(icon_dimension) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantHighlights.TextIcon textIcon = (RestaurantHighlights.TextIcon) obj;
        reverseProtoWriter.writeBytes(textIcon.unknownFields());
        if (textIcon.getIcon_dimension() != null) {
            Style.ADAPTER.encodeWithTag(reverseProtoWriter, 5, textIcon.getIcon_dimension());
        }
        if (textIcon.getSubtitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, textIcon.getSubtitle());
        }
        if (textIcon.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, textIcon.getTitle());
        }
        if (!Intrinsics.e(textIcon.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, textIcon.getIcon());
        }
        if (Intrinsics.e(textIcon.getInfo(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, textIcon.getInfo());
    }
}
