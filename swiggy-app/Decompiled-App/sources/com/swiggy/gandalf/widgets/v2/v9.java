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
public final class v9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new HalfCardInfo(strDecode, strDecode4, strDecode2, ctaDecode, analyticsDecode, arrayList, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    arrayList.add(ActionableInfoItem.ADAPTER.decode(protoReader));
                    break;
                case 7:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        HalfCardInfo halfCardInfo = (HalfCardInfo) obj;
        if (!Intrinsics.e(halfCardInfo.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, halfCardInfo.getIcon());
        }
        if (!Intrinsics.e(halfCardInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, halfCardInfo.getTitle());
        }
        if (!Intrinsics.e(halfCardInfo.getBody(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, halfCardInfo.getBody());
        }
        if (halfCardInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, halfCardInfo.getCta());
        }
        if (halfCardInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, halfCardInfo.getAnalytics());
        }
        ActionableInfoItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, halfCardInfo.getItems());
        if (!Intrinsics.e(halfCardInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, halfCardInfo.getId());
        }
        protoWriter.writeBytes(halfCardInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        HalfCardInfo halfCardInfo = (HalfCardInfo) obj;
        int iE = halfCardInfo.unknownFields().e();
        if (!Intrinsics.e(halfCardInfo.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, halfCardInfo.getIcon());
        }
        if (!Intrinsics.e(halfCardInfo.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, halfCardInfo.getTitle());
        }
        if (!Intrinsics.e(halfCardInfo.getBody(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, halfCardInfo.getBody());
        }
        if (halfCardInfo.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(4, halfCardInfo.getCta());
        }
        if (halfCardInfo.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(5, halfCardInfo.getAnalytics());
        }
        int iEncodedSizeWithTag = ActionableInfoItem.ADAPTER.asRepeated().encodedSizeWithTag(6, halfCardInfo.getItems()) + iE;
        return !Intrinsics.e(halfCardInfo.getId(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(7, halfCardInfo.getId()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        HalfCardInfo halfCardInfo = (HalfCardInfo) obj;
        Cta cta = halfCardInfo.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = halfCardInfo.getAnalytics();
        return HalfCardInfo.a(halfCardInfo, ctaRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, Internal.m256redactElements(halfCardInfo.getItems(), ActionableInfoItem.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        HalfCardInfo halfCardInfo = (HalfCardInfo) obj;
        reverseProtoWriter.writeBytes(halfCardInfo.unknownFields());
        if (!Intrinsics.e(halfCardInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, halfCardInfo.getId());
        }
        ActionableInfoItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 6, halfCardInfo.getItems());
        if (halfCardInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, halfCardInfo.getAnalytics());
        }
        if (halfCardInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, halfCardInfo.getCta());
        }
        if (!Intrinsics.e(halfCardInfo.getBody(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, halfCardInfo.getBody());
        }
        if (!Intrinsics.e(halfCardInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, halfCardInfo.getTitle());
        }
        if (Intrinsics.e(halfCardInfo.getIcon(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, halfCardInfo.getIcon());
    }
}
