package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class fb extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        WidgetType widgetTypeDecode = WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Cta ctaDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        TextMessage textMessageDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SimilarCartCollection(arrayList, textMessageDecode, ctaDecode, widgetTypeDecode, strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    arrayList.add(Cart.ADAPTER.decode(protoReader));
                    break;
                case 2:
                    textMessageDecode = TextMessage.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    try {
                        widgetTypeDecode = WidgetType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 5:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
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
        SimilarCartCollection similarCartCollection = (SimilarCartCollection) obj;
        Cart.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, similarCartCollection.getSimilar_cart());
        if (similarCartCollection.getCart_comms() != null) {
            TextMessage.ADAPTER.encodeWithTag(protoWriter, 2, similarCartCollection.getCart_comms());
        }
        if (similarCartCollection.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, similarCartCollection.getCta());
        }
        if (!Intrinsics.e(similarCartCollection.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(protoWriter, 4, similarCartCollection.getWidget_type());
        }
        if (!Intrinsics.e(similarCartCollection.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, similarCartCollection.getTheme());
        }
        if (!Intrinsics.e(similarCartCollection.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, similarCartCollection.getCollection_id());
        }
        if (!Intrinsics.e(similarCartCollection.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, similarCartCollection.getTitle());
        }
        protoWriter.writeBytes(similarCartCollection.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SimilarCartCollection similarCartCollection = (SimilarCartCollection) obj;
        int iEncodedSizeWithTag = Cart.ADAPTER.asRepeated().encodedSizeWithTag(1, similarCartCollection.getSimilar_cart()) + similarCartCollection.unknownFields().e();
        if (similarCartCollection.getCart_comms() != null) {
            iEncodedSizeWithTag += TextMessage.ADAPTER.encodedSizeWithTag(2, similarCartCollection.getCart_comms());
        }
        if (similarCartCollection.getCta() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(3, similarCartCollection.getCta());
        }
        if (!Intrinsics.e(similarCartCollection.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += WidgetType.ADAPTER.encodedSizeWithTag(4, similarCartCollection.getWidget_type());
        }
        if (!Intrinsics.e(similarCartCollection.getTheme(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(5, similarCartCollection.getTheme());
        }
        if (!Intrinsics.e(similarCartCollection.getCollection_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(6, similarCartCollection.getCollection_id());
        }
        return !Intrinsics.e(similarCartCollection.getTitle(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(7, similarCartCollection.getTitle()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SimilarCartCollection similarCartCollection = (SimilarCartCollection) obj;
        List listM256redactElements = Internal.m256redactElements(similarCartCollection.getSimilar_cart(), Cart.ADAPTER);
        TextMessage cart_comms = similarCartCollection.getCart_comms();
        TextMessage textMessageRedact = cart_comms != null ? TextMessage.ADAPTER.redact(cart_comms) : null;
        Cta cta = similarCartCollection.getCta();
        return SimilarCartCollection.a(similarCartCollection, listM256redactElements, textMessageRedact, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SimilarCartCollection similarCartCollection = (SimilarCartCollection) obj;
        reverseProtoWriter.writeBytes(similarCartCollection.unknownFields());
        if (!Intrinsics.e(similarCartCollection.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, similarCartCollection.getTitle());
        }
        if (!Intrinsics.e(similarCartCollection.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, similarCartCollection.getCollection_id());
        }
        if (!Intrinsics.e(similarCartCollection.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, similarCartCollection.getTheme());
        }
        if (!Intrinsics.e(similarCartCollection.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 4, similarCartCollection.getWidget_type());
        }
        if (similarCartCollection.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, similarCartCollection.getCta());
        }
        if (similarCartCollection.getCart_comms() != null) {
            TextMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 2, similarCartCollection.getCart_comms());
        }
        Cart.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, similarCartCollection.getSimilar_cart());
    }
}
