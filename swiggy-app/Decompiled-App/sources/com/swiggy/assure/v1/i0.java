package com.swiggy.assure.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class i0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Variation.EMIInfo.Tag tagDecode = null;
        Variation.EMIInfo.Banner bannerDecode = null;
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.EMIInfo(tagDecode, bannerDecode, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                tagDecode = Variation.EMIInfo.Tag.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                bannerDecode = Variation.EMIInfo.Banner.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Variation.EMIInfo eMIInfo = (Variation.EMIInfo) obj;
        if (eMIInfo.getTag() != null) {
            Variation.EMIInfo.Tag.ADAPTER.encodeWithTag(protoWriter, 1, eMIInfo.getTag());
        }
        if (eMIInfo.getBanner() != null) {
            Variation.EMIInfo.Banner.ADAPTER.encodeWithTag(protoWriter, 2, eMIInfo.getBanner());
        }
        if (eMIInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, eMIInfo.getCta());
        }
        protoWriter.writeBytes(eMIInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation.EMIInfo eMIInfo = (Variation.EMIInfo) obj;
        int iE = eMIInfo.unknownFields().e();
        if (eMIInfo.getTag() != null) {
            iE += Variation.EMIInfo.Tag.ADAPTER.encodedSizeWithTag(1, eMIInfo.getTag());
        }
        if (eMIInfo.getBanner() != null) {
            iE += Variation.EMIInfo.Banner.ADAPTER.encodedSizeWithTag(2, eMIInfo.getBanner());
        }
        return eMIInfo.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(3, eMIInfo.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Variation.EMIInfo eMIInfo = (Variation.EMIInfo) obj;
        Variation.EMIInfo.Tag tag = eMIInfo.getTag();
        Variation.EMIInfo.Tag tagRedact = tag != null ? Variation.EMIInfo.Tag.ADAPTER.redact(tag) : null;
        Variation.EMIInfo.Banner banner = eMIInfo.getBanner();
        Variation.EMIInfo.Banner bannerRedact = banner != null ? Variation.EMIInfo.Banner.ADAPTER.redact(banner) : null;
        Cta cta = eMIInfo.getCta();
        return new Variation.EMIInfo(tagRedact, bannerRedact, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.EMIInfo eMIInfo = (Variation.EMIInfo) obj;
        reverseProtoWriter.writeBytes(eMIInfo.unknownFields());
        if (eMIInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, eMIInfo.getCta());
        }
        if (eMIInfo.getBanner() != null) {
            Variation.EMIInfo.Banner.ADAPTER.encodeWithTag(reverseProtoWriter, 2, eMIInfo.getBanner());
        }
        if (eMIInfo.getTag() != null) {
            Variation.EMIInfo.Tag.ADAPTER.encodeWithTag(reverseProtoWriter, 1, eMIInfo.getTag());
        }
    }
}
