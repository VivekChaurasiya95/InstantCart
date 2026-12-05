package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ActionCard(strDecode, ctaDecode, analyticsDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(ActionCardItem.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ActionCard actionCard = (ActionCard) obj;
        if (!Intrinsics.e(actionCard.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, actionCard.getImage_id());
        }
        if (actionCard.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 2, actionCard.getCta());
        }
        if (actionCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 3, actionCard.getAnalytics());
        }
        ActionCardItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, actionCard.getItems());
        protoWriter.writeBytes(actionCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ActionCard actionCard = (ActionCard) obj;
        int iE = actionCard.unknownFields().e();
        if (!Intrinsics.e(actionCard.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, actionCard.getImage_id());
        }
        if (actionCard.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(2, actionCard.getCta());
        }
        if (actionCard.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(3, actionCard.getAnalytics());
        }
        return ActionCardItem.ADAPTER.asRepeated().encodedSizeWithTag(4, actionCard.getItems()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ActionCard actionCard = (ActionCard) obj;
        Cta cta = actionCard.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = actionCard.getAnalytics();
        return ActionCard.a(actionCard, ctaRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, Internal.m256redactElements(actionCard.getItems(), ActionCardItem.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ActionCard actionCard = (ActionCard) obj;
        reverseProtoWriter.writeBytes(actionCard.unknownFields());
        ActionCardItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, actionCard.getItems());
        if (actionCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 3, actionCard.getAnalytics());
        }
        if (actionCard.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 2, actionCard.getCta());
        }
        if (Intrinsics.e(actionCard.getImage_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, actionCard.getImage_id());
    }
}
