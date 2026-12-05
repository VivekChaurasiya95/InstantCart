package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FYIBannerGroup(strDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(FYIBanner.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FYIBannerGroup fYIBannerGroup = (FYIBannerGroup) obj;
        if (!Intrinsics.e(fYIBannerGroup.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, fYIBannerGroup.getId());
        }
        FYIBanner.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, fYIBannerGroup.getBanners());
        protoWriter.writeBytes(fYIBannerGroup.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FYIBannerGroup fYIBannerGroup = (FYIBannerGroup) obj;
        int iE = fYIBannerGroup.unknownFields().e();
        if (!Intrinsics.e(fYIBannerGroup.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, fYIBannerGroup.getId());
        }
        return FYIBanner.ADAPTER.asRepeated().encodedSizeWithTag(2, fYIBannerGroup.getBanners()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FYIBannerGroup fYIBannerGroup = (FYIBannerGroup) obj;
        return FYIBannerGroup.a(fYIBannerGroup, Internal.m256redactElements(fYIBannerGroup.getBanners(), FYIBanner.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FYIBannerGroup fYIBannerGroup = (FYIBannerGroup) obj;
        reverseProtoWriter.writeBytes(fYIBannerGroup.unknownFields());
        FYIBanner.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, fYIBannerGroup.getBanners());
        if (Intrinsics.e(fYIBannerGroup.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, fYIBannerGroup.getId());
    }
}
