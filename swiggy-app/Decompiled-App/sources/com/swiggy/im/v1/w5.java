package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class w5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TopPicksCard.TopPicksInfoCard.TopPicksThemeConfig(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TopPicksCard.TopPicksInfoCard.TopPicksThemeConfig topPicksThemeConfig = (TopPicksCard.TopPicksInfoCard.TopPicksThemeConfig) obj;
        if (!Intrinsics.e(topPicksThemeConfig.getTitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, topPicksThemeConfig.getTitle_color());
        }
        if (!Intrinsics.e(topPicksThemeConfig.getOffer_price_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, topPicksThemeConfig.getOffer_price_color());
        }
        if (!Intrinsics.e(topPicksThemeConfig.getMrp_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, topPicksThemeConfig.getMrp_color());
        }
        protoWriter.writeBytes(topPicksThemeConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TopPicksCard.TopPicksInfoCard.TopPicksThemeConfig topPicksThemeConfig = (TopPicksCard.TopPicksInfoCard.TopPicksThemeConfig) obj;
        int iE = topPicksThemeConfig.unknownFields().e();
        if (!Intrinsics.e(topPicksThemeConfig.getTitle_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, topPicksThemeConfig.getTitle_color());
        }
        if (!Intrinsics.e(topPicksThemeConfig.getOffer_price_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, topPicksThemeConfig.getOffer_price_color());
        }
        return !Intrinsics.e(topPicksThemeConfig.getMrp_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, topPicksThemeConfig.getMrp_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return TopPicksCard.TopPicksInfoCard.TopPicksThemeConfig.a((TopPicksCard.TopPicksInfoCard.TopPicksThemeConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TopPicksCard.TopPicksInfoCard.TopPicksThemeConfig topPicksThemeConfig = (TopPicksCard.TopPicksInfoCard.TopPicksThemeConfig) obj;
        reverseProtoWriter.writeBytes(topPicksThemeConfig.unknownFields());
        if (!Intrinsics.e(topPicksThemeConfig.getMrp_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, topPicksThemeConfig.getMrp_color());
        }
        if (!Intrinsics.e(topPicksThemeConfig.getOffer_price_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, topPicksThemeConfig.getOffer_price_color());
        }
        if (Intrinsics.e(topPicksThemeConfig.getTitle_color(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, topPicksThemeConfig.getTitle_color());
    }
}
