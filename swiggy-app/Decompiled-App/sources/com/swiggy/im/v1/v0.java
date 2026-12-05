package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        InfoCard.ViewType viewTypeDecode = InfoCard.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        Analytics analyticsDecode = null;
        InfoCard.Styling stylingDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new InfoCard(strDecode, strDecode2, zBooleanValue, viewTypeDecode, analyticsDecode, arrayList, stylingDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
                    try {
                        viewTypeDecode = InfoCard.ViewType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 5:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    arrayList.add(InfoCard.ADAPTER.decode(protoReader));
                    break;
                case 7:
                    stylingDecode = InfoCard.Styling.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        InfoCard infoCard = (InfoCard) obj;
        if (!Intrinsics.e(infoCard.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, infoCard.getTitle());
        }
        if (!Intrinsics.e(infoCard.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, infoCard.getDescription());
        }
        if (infoCard.getExpand()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(infoCard.getExpand()));
        }
        if (!Intrinsics.e(infoCard.getView_type(), InfoCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            InfoCard.ViewType.ADAPTER.encodeWithTag(protoWriter, 4, infoCard.getView_type());
        }
        if (infoCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, infoCard.getAnalytics());
        }
        InfoCard.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, infoCard.getAdditional_info());
        if (infoCard.getStyling() != null) {
            InfoCard.Styling.ADAPTER.encodeWithTag(protoWriter, 7, infoCard.getStyling());
        }
        protoWriter.writeBytes(infoCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        InfoCard infoCard = (InfoCard) obj;
        int iE = infoCard.unknownFields().e();
        if (!Intrinsics.e(infoCard.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, infoCard.getTitle());
        }
        if (!Intrinsics.e(infoCard.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, infoCard.getDescription());
        }
        if (infoCard.getExpand()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(infoCard.getExpand()));
        }
        if (!Intrinsics.e(infoCard.getView_type(), InfoCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            iE += InfoCard.ViewType.ADAPTER.encodedSizeWithTag(4, infoCard.getView_type());
        }
        if (infoCard.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(5, infoCard.getAnalytics());
        }
        int iEncodedSizeWithTag = InfoCard.ADAPTER.asRepeated().encodedSizeWithTag(6, infoCard.getAdditional_info()) + iE;
        return infoCard.getStyling() != null ? InfoCard.Styling.ADAPTER.encodedSizeWithTag(7, infoCard.getStyling()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        InfoCard infoCard = (InfoCard) obj;
        Analytics analytics = infoCard.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        List listM256redactElements = Internal.m256redactElements(infoCard.getAdditional_info(), InfoCard.ADAPTER);
        InfoCard.Styling styling = infoCard.getStyling();
        return InfoCard.a(infoCard, analyticsRedact, listM256redactElements, styling != null ? InfoCard.Styling.ADAPTER.redact(styling) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        InfoCard infoCard = (InfoCard) obj;
        reverseProtoWriter.writeBytes(infoCard.unknownFields());
        if (infoCard.getStyling() != null) {
            InfoCard.Styling.ADAPTER.encodeWithTag(reverseProtoWriter, 7, infoCard.getStyling());
        }
        InfoCard.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 6, infoCard.getAdditional_info());
        if (infoCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, infoCard.getAnalytics());
        }
        if (!Intrinsics.e(infoCard.getView_type(), InfoCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            InfoCard.ViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 4, infoCard.getView_type());
        }
        if (infoCard.getExpand()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(infoCard.getExpand()));
        }
        if (!Intrinsics.e(infoCard.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, infoCard.getDescription());
        }
        if (Intrinsics.e(infoCard.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, infoCard.getTitle());
    }
}
