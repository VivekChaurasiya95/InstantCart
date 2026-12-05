package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class gl extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SearchItem(strDecode, strDecode2, zBooleanValue, ctaDecode, analyticsDecode, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 4:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 6:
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
        SearchItem searchItem = (SearchItem) obj;
        if (!Intrinsics.e(searchItem.getQuery(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, searchItem.getQuery());
        }
        if (!Intrinsics.e(searchItem.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, searchItem.getType());
        }
        if (searchItem.getPromoted()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(searchItem.getPromoted()));
        }
        if (searchItem.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, searchItem.getCta());
        }
        if (searchItem.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, searchItem.getAnalytics());
        }
        if (!Intrinsics.e(searchItem.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, searchItem.getIcon());
        }
        protoWriter.writeBytes(searchItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SearchItem searchItem = (SearchItem) obj;
        int iE = searchItem.unknownFields().e();
        if (!Intrinsics.e(searchItem.getQuery(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, searchItem.getQuery());
        }
        if (!Intrinsics.e(searchItem.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, searchItem.getType());
        }
        if (searchItem.getPromoted()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(searchItem.getPromoted()));
        }
        if (searchItem.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(4, searchItem.getCta());
        }
        if (searchItem.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(5, searchItem.getAnalytics());
        }
        return !Intrinsics.e(searchItem.getIcon(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(6, searchItem.getIcon()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SearchItem searchItem = (SearchItem) obj;
        Cta cta = searchItem.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = searchItem.getAnalytics();
        return SearchItem.a(searchItem, ctaRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SearchItem searchItem = (SearchItem) obj;
        reverseProtoWriter.writeBytes(searchItem.unknownFields());
        if (!Intrinsics.e(searchItem.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, searchItem.getIcon());
        }
        if (searchItem.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, searchItem.getAnalytics());
        }
        if (searchItem.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, searchItem.getCta());
        }
        if (searchItem.getPromoted()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(searchItem.getPromoted()));
        }
        if (!Intrinsics.e(searchItem.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, searchItem.getType());
        }
        if (Intrinsics.e(searchItem.getQuery(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, searchItem.getQuery());
    }
}
