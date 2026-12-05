package com.swiggy.presentation.stores.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        StoreInfo storeInfoDecode = null;
        Analytics analyticsDecode = null;
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Store(storeInfoDecode, analyticsDecode, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                storeInfoDecode = StoreInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Store store = (Store) obj;
        if (store.getInfo() != null) {
            StoreInfo.ADAPTER.encodeWithTag(protoWriter, 1, store.getInfo());
        }
        if (store.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 2, store.getAnalytics());
        }
        if (store.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, store.getCta());
        }
        protoWriter.writeBytes(store.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Store store = (Store) obj;
        int iE = store.unknownFields().e();
        if (store.getInfo() != null) {
            iE += StoreInfo.ADAPTER.encodedSizeWithTag(1, store.getInfo());
        }
        if (store.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(2, store.getAnalytics());
        }
        return store.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(3, store.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Store store = (Store) obj;
        StoreInfo info = store.getInfo();
        StoreInfo storeInfoRedact = info != null ? StoreInfo.ADAPTER.redact(info) : null;
        Analytics analytics = store.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        Cta cta = store.getCta();
        return new Store(storeInfoRedact, analyticsRedact, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Store store = (Store) obj;
        reverseProtoWriter.writeBytes(store.unknownFields());
        if (store.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, store.getCta());
        }
        if (store.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 2, store.getAnalytics());
        }
        if (store.getInfo() != null) {
            StoreInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, store.getInfo());
        }
    }
}
