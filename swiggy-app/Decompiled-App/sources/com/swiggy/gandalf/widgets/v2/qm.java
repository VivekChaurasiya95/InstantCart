package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class qm extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Cta ctaDecode = null;
        boolean zBooleanValue = false;
        int iIntValue = 0;
        int iIntValue2 = 0;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StatusCard.LoaderCard(ctaDecode, zBooleanValue, iIntValue, iIntValue2, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 3) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 4) {
                iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StatusCard.LoaderCard loaderCard = (StatusCard.LoaderCard) obj;
        if (loaderCard.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 1, loaderCard.getCta());
        }
        if (loaderCard.getShow_loader()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(loaderCard.getShow_loader()));
        }
        if (loaderCard.getLoader_current_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(loaderCard.getLoader_current_value()));
        }
        if (loaderCard.getLoader_max_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(loaderCard.getLoader_max_value()));
        }
        if (loaderCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, loaderCard.getAnalytics());
        }
        protoWriter.writeBytes(loaderCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StatusCard.LoaderCard loaderCard = (StatusCard.LoaderCard) obj;
        int iE = loaderCard.unknownFields().e();
        if (loaderCard.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(1, loaderCard.getCta());
        }
        if (loaderCard.getShow_loader()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(loaderCard.getShow_loader()));
        }
        if (loaderCard.getLoader_current_value() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(loaderCard.getLoader_current_value()));
        }
        if (loaderCard.getLoader_max_value() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(loaderCard.getLoader_max_value()));
        }
        return loaderCard.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(5, loaderCard.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StatusCard.LoaderCard loaderCard = (StatusCard.LoaderCard) obj;
        Cta cta = loaderCard.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = loaderCard.getAnalytics();
        return StatusCard.LoaderCard.a(loaderCard, ctaRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StatusCard.LoaderCard loaderCard = (StatusCard.LoaderCard) obj;
        reverseProtoWriter.writeBytes(loaderCard.unknownFields());
        if (loaderCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, loaderCard.getAnalytics());
        }
        if (loaderCard.getLoader_max_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(loaderCard.getLoader_max_value()));
        }
        if (loaderCard.getLoader_current_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(loaderCard.getLoader_current_value()));
        }
        if (loaderCard.getShow_loader()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(loaderCard.getShow_loader()));
        }
        if (loaderCard.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 1, loaderCard.getCta());
        }
    }
}
