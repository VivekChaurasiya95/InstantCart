package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class wm extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        TextBoxV2.TextStyle textStyleDecode = null;
        TextBoxV2.TextStyle textStyleDecode2 = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StatusCard.TwoTextCard(strDecode, textStyleDecode, strDecode3, textStyleDecode2, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                textStyleDecode = TextBoxV2.TextStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                textStyleDecode2 = TextBoxV2.TextStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StatusCard.TwoTextCard twoTextCard = (StatusCard.TwoTextCard) obj;
        if (!Intrinsics.e(twoTextCard.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, twoTextCard.getTitle());
        }
        if (twoTextCard.getTitle_styling() != null) {
            TextBoxV2.TextStyle.ADAPTER.encodeWithTag(protoWriter, 2, twoTextCard.getTitle_styling());
        }
        if (!Intrinsics.e(twoTextCard.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, twoTextCard.getSub_title());
        }
        if (twoTextCard.getSub_title_styling() != null) {
            TextBoxV2.TextStyle.ADAPTER.encodeWithTag(protoWriter, 4, twoTextCard.getSub_title_styling());
        }
        if (!Intrinsics.e(twoTextCard.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, twoTextCard.getBackground_color());
        }
        protoWriter.writeBytes(twoTextCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StatusCard.TwoTextCard twoTextCard = (StatusCard.TwoTextCard) obj;
        int iE = twoTextCard.unknownFields().e();
        if (!Intrinsics.e(twoTextCard.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, twoTextCard.getTitle());
        }
        if (twoTextCard.getTitle_styling() != null) {
            iE += TextBoxV2.TextStyle.ADAPTER.encodedSizeWithTag(2, twoTextCard.getTitle_styling());
        }
        if (!Intrinsics.e(twoTextCard.getSub_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, twoTextCard.getSub_title());
        }
        if (twoTextCard.getSub_title_styling() != null) {
            iE += TextBoxV2.TextStyle.ADAPTER.encodedSizeWithTag(4, twoTextCard.getSub_title_styling());
        }
        return !Intrinsics.e(twoTextCard.getBackground_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, twoTextCard.getBackground_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StatusCard.TwoTextCard twoTextCard = (StatusCard.TwoTextCard) obj;
        TextBoxV2.TextStyle title_styling = twoTextCard.getTitle_styling();
        TextBoxV2.TextStyle textStyleRedact = title_styling != null ? TextBoxV2.TextStyle.ADAPTER.redact(title_styling) : null;
        TextBoxV2.TextStyle sub_title_styling = twoTextCard.getSub_title_styling();
        return StatusCard.TwoTextCard.a(twoTextCard, textStyleRedact, sub_title_styling != null ? TextBoxV2.TextStyle.ADAPTER.redact(sub_title_styling) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StatusCard.TwoTextCard twoTextCard = (StatusCard.TwoTextCard) obj;
        reverseProtoWriter.writeBytes(twoTextCard.unknownFields());
        if (!Intrinsics.e(twoTextCard.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, twoTextCard.getBackground_color());
        }
        if (twoTextCard.getSub_title_styling() != null) {
            TextBoxV2.TextStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, twoTextCard.getSub_title_styling());
        }
        if (!Intrinsics.e(twoTextCard.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, twoTextCard.getSub_title());
        }
        if (twoTextCard.getTitle_styling() != null) {
            TextBoxV2.TextStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, twoTextCard.getTitle_styling());
        }
        if (Intrinsics.e(twoTextCard.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, twoTextCard.getTitle());
    }
}
