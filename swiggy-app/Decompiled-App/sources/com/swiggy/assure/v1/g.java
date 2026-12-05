package com.swiggy.assure.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        FrequencyCapping frequencyCappingDecode = null;
        int iIntValue = 0;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new InfoBanner.InfoBannerFrequency(strDecode, strDecode2, iIntValue, frequencyCappingDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                frequencyCappingDecode = FrequencyCapping.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        InfoBanner.InfoBannerFrequency infoBannerFrequency = (InfoBanner.InfoBannerFrequency) obj;
        if (!Intrinsics.e(infoBannerFrequency.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, infoBannerFrequency.getEntity_id());
        }
        if (!Intrinsics.e(infoBannerFrequency.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, infoBannerFrequency.getEntity_type());
        }
        if (infoBannerFrequency.getCount() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(infoBannerFrequency.getCount()));
        }
        if (infoBannerFrequency.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(protoWriter, 4, infoBannerFrequency.getFrequency_capping());
        }
        protoWriter.writeBytes(infoBannerFrequency.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        InfoBanner.InfoBannerFrequency infoBannerFrequency = (InfoBanner.InfoBannerFrequency) obj;
        int iE = infoBannerFrequency.unknownFields().e();
        if (!Intrinsics.e(infoBannerFrequency.getEntity_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, infoBannerFrequency.getEntity_id());
        }
        if (!Intrinsics.e(infoBannerFrequency.getEntity_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, infoBannerFrequency.getEntity_type());
        }
        if (infoBannerFrequency.getCount() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(infoBannerFrequency.getCount()));
        }
        return infoBannerFrequency.getFrequency_capping() != null ? FrequencyCapping.ADAPTER.encodedSizeWithTag(4, infoBannerFrequency.getFrequency_capping()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        InfoBanner.InfoBannerFrequency infoBannerFrequency = (InfoBanner.InfoBannerFrequency) obj;
        FrequencyCapping frequency_capping = infoBannerFrequency.getFrequency_capping();
        return InfoBanner.InfoBannerFrequency.a(infoBannerFrequency, frequency_capping != null ? FrequencyCapping.ADAPTER.redact(frequency_capping) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        InfoBanner.InfoBannerFrequency infoBannerFrequency = (InfoBanner.InfoBannerFrequency) obj;
        reverseProtoWriter.writeBytes(infoBannerFrequency.unknownFields());
        if (infoBannerFrequency.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(reverseProtoWriter, 4, infoBannerFrequency.getFrequency_capping());
        }
        if (infoBannerFrequency.getCount() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(infoBannerFrequency.getCount()));
        }
        if (!Intrinsics.e(infoBannerFrequency.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, infoBannerFrequency.getEntity_type());
        }
        if (Intrinsics.e(infoBannerFrequency.getEntity_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, infoBannerFrequency.getEntity_id());
    }
}
