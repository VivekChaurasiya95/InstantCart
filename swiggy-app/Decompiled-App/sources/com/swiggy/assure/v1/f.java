package com.swiggy.assure.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        InfoBanner.InfoBannerFrequency infoBannerFrequencyDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new InfoBanner(strDecode, infoBannerFrequencyDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                infoBannerFrequencyDecode = InfoBanner.InfoBannerFrequency.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        InfoBanner infoBanner = (InfoBanner) obj;
        if (!Intrinsics.e(infoBanner.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, infoBanner.getImage_id());
        }
        if (infoBanner.getInfo_banner_frequency() != null) {
            InfoBanner.InfoBannerFrequency.ADAPTER.encodeWithTag(protoWriter, 2, infoBanner.getInfo_banner_frequency());
        }
        protoWriter.writeBytes(infoBanner.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        InfoBanner infoBanner = (InfoBanner) obj;
        int iE = infoBanner.unknownFields().e();
        if (!Intrinsics.e(infoBanner.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, infoBanner.getImage_id());
        }
        return infoBanner.getInfo_banner_frequency() != null ? InfoBanner.InfoBannerFrequency.ADAPTER.encodedSizeWithTag(2, infoBanner.getInfo_banner_frequency()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        InfoBanner infoBanner = (InfoBanner) obj;
        InfoBanner.InfoBannerFrequency info_banner_frequency = infoBanner.getInfo_banner_frequency();
        return InfoBanner.a(infoBanner, info_banner_frequency != null ? InfoBanner.InfoBannerFrequency.ADAPTER.redact(info_banner_frequency) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        InfoBanner infoBanner = (InfoBanner) obj;
        reverseProtoWriter.writeBytes(infoBanner.unknownFields());
        if (infoBanner.getInfo_banner_frequency() != null) {
            InfoBanner.InfoBannerFrequency.ADAPTER.encodeWithTag(reverseProtoWriter, 2, infoBanner.getInfo_banner_frequency());
        }
        if (Intrinsics.e(infoBanner.getImage_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, infoBanner.getImage_id());
    }
}
