package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        BannerStyle bannerStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BannerCardInfoWithStyle(arrayList, bannerStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(BannerCardInfoWithStyle.BannerCardInfo.ADAPTER.decode(protoReader));
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                bannerStyleDecode = BannerStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BannerCardInfoWithStyle bannerCardInfoWithStyle = (BannerCardInfoWithStyle) obj;
        BannerCardInfoWithStyle.BannerCardInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, bannerCardInfoWithStyle.getInfo());
        if (bannerCardInfoWithStyle.getStyle() != null) {
            BannerStyle.ADAPTER.encodeWithTag(protoWriter, 3, bannerCardInfoWithStyle.getStyle());
        }
        protoWriter.writeBytes(bannerCardInfoWithStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BannerCardInfoWithStyle bannerCardInfoWithStyle = (BannerCardInfoWithStyle) obj;
        int iEncodedSizeWithTag = BannerCardInfoWithStyle.BannerCardInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, bannerCardInfoWithStyle.getInfo()) + bannerCardInfoWithStyle.unknownFields().e();
        return bannerCardInfoWithStyle.getStyle() != null ? BannerStyle.ADAPTER.encodedSizeWithTag(3, bannerCardInfoWithStyle.getStyle()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BannerCardInfoWithStyle bannerCardInfoWithStyle = (BannerCardInfoWithStyle) obj;
        List listM256redactElements = Internal.m256redactElements(bannerCardInfoWithStyle.getInfo(), BannerCardInfoWithStyle.BannerCardInfo.ADAPTER);
        BannerStyle style = bannerCardInfoWithStyle.getStyle();
        return new BannerCardInfoWithStyle(listM256redactElements, style != null ? BannerStyle.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BannerCardInfoWithStyle bannerCardInfoWithStyle = (BannerCardInfoWithStyle) obj;
        reverseProtoWriter.writeBytes(bannerCardInfoWithStyle.unknownFields());
        if (bannerCardInfoWithStyle.getStyle() != null) {
            BannerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, bannerCardInfoWithStyle.getStyle());
        }
        BannerCardInfoWithStyle.BannerCardInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, bannerCardInfoWithStyle.getInfo());
    }
}
