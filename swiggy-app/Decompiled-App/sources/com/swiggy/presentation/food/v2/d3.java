package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Label;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Label labelDecode = null;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DishGroupCollectionWithCTA(labelDecode, arrayList, arrayList2, ctaDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                labelDecode = Label.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                arrayList.add(ProtoAdapter.STRING.decode(protoReader));
            } else if (iNextTag == 3) {
                arrayList2.add(DishGroup.ADAPTER.decode(protoReader));
            } else if (iNextTag == 4) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DishGroupCollectionWithCTA dishGroupCollectionWithCTA = (DishGroupCollectionWithCTA) obj;
        if (dishGroupCollectionWithCTA.getTitle() != null) {
            Label.ADAPTER.encodeWithTag(protoWriter, 1, dishGroupCollectionWithCTA.getTitle());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 2, dishGroupCollectionWithCTA.getImages());
        DishGroup.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, dishGroupCollectionWithCTA.getDish_groups());
        if (dishGroupCollectionWithCTA.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, dishGroupCollectionWithCTA.getCta());
        }
        if (dishGroupCollectionWithCTA.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, dishGroupCollectionWithCTA.getAnalytics());
        }
        protoWriter.writeBytes(dishGroupCollectionWithCTA.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DishGroupCollectionWithCTA dishGroupCollectionWithCTA = (DishGroupCollectionWithCTA) obj;
        int iE = dishGroupCollectionWithCTA.unknownFields().e();
        if (dishGroupCollectionWithCTA.getTitle() != null) {
            iE += Label.ADAPTER.encodedSizeWithTag(1, dishGroupCollectionWithCTA.getTitle());
        }
        int iEncodedSizeWithTag = DishGroup.ADAPTER.asRepeated().encodedSizeWithTag(3, dishGroupCollectionWithCTA.getDish_groups()) + ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(2, dishGroupCollectionWithCTA.getImages()) + iE;
        if (dishGroupCollectionWithCTA.getCta() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(4, dishGroupCollectionWithCTA.getCta());
        }
        return dishGroupCollectionWithCTA.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(5, dishGroupCollectionWithCTA.getAnalytics()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DishGroupCollectionWithCTA dishGroupCollectionWithCTA = (DishGroupCollectionWithCTA) obj;
        Label title = dishGroupCollectionWithCTA.getTitle();
        Label labelRedact = title != null ? Label.ADAPTER.redact(title) : null;
        List listM256redactElements = Internal.m256redactElements(dishGroupCollectionWithCTA.getDish_groups(), DishGroup.ADAPTER);
        Cta cta = dishGroupCollectionWithCTA.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = dishGroupCollectionWithCTA.getAnalytics();
        return DishGroupCollectionWithCTA.a(dishGroupCollectionWithCTA, labelRedact, listM256redactElements, ctaRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DishGroupCollectionWithCTA dishGroupCollectionWithCTA = (DishGroupCollectionWithCTA) obj;
        reverseProtoWriter.writeBytes(dishGroupCollectionWithCTA.unknownFields());
        if (dishGroupCollectionWithCTA.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, dishGroupCollectionWithCTA.getAnalytics());
        }
        if (dishGroupCollectionWithCTA.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, dishGroupCollectionWithCTA.getCta());
        }
        DishGroup.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, dishGroupCollectionWithCTA.getDish_groups());
        ProtoAdapter.STRING.asRepeated().encodeWithTag(reverseProtoWriter, 2, dishGroupCollectionWithCTA.getImages());
        if (dishGroupCollectionWithCTA.getTitle() != null) {
            Label.ADAPTER.encodeWithTag(reverseProtoWriter, 1, dishGroupCollectionWithCTA.getTitle());
        }
    }
}
