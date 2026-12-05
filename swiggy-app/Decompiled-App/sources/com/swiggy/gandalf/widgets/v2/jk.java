package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class jk extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FontName fontNameDecode = FontName.FONT_NAME_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        ContainerStyle containerStyleDecode = null;
        float fFloatValue = 0.0f;
        String strDecode = "";
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ReviewSummary.CustomerReviews(strDecode, strDecode2, fontNameDecode, arrayList, containerStyleDecode, fFloatValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    try {
                        fontNameDecode = FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 4:
                    arrayList.add(ReviewSummary.CustomerReviews.CustomerReview.ADAPTER.decode(protoReader));
                    break;
                case 5:
                    containerStyleDecode = ContainerStyle.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ReviewSummary.CustomerReviews customerReviews = (ReviewSummary.CustomerReviews) obj;
        if (!Intrinsics.e(customerReviews.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, customerReviews.getTitle());
        }
        if (!Intrinsics.e(customerReviews.getTitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, customerReviews.getTitle_color());
        }
        if (!Intrinsics.e(customerReviews.getTitle_font(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 3, customerReviews.getTitle_font());
        }
        ReviewSummary.CustomerReviews.CustomerReview.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, customerReviews.getCustomer_review());
        if (customerReviews.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 5, customerReviews.getContainer_style());
        }
        if (!Float.valueOf(customerReviews.getItem_spacing()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 6, Float.valueOf(customerReviews.getItem_spacing()));
        }
        protoWriter.writeBytes(customerReviews.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ReviewSummary.CustomerReviews customerReviews = (ReviewSummary.CustomerReviews) obj;
        int iE = customerReviews.unknownFields().e();
        if (!Intrinsics.e(customerReviews.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, customerReviews.getTitle());
        }
        if (!Intrinsics.e(customerReviews.getTitle_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, customerReviews.getTitle_color());
        }
        if (!Intrinsics.e(customerReviews.getTitle_font(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(3, customerReviews.getTitle_font());
        }
        int iEncodedSizeWithTag = ReviewSummary.CustomerReviews.CustomerReview.ADAPTER.asRepeated().encodedSizeWithTag(4, customerReviews.getCustomer_review()) + iE;
        if (customerReviews.getContainer_style() != null) {
            iEncodedSizeWithTag += ContainerStyle.ADAPTER.encodedSizeWithTag(5, customerReviews.getContainer_style());
        }
        return !Float.valueOf(customerReviews.getItem_spacing()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) ? ProtoAdapter.FLOAT.encodedSizeWithTag(6, Float.valueOf(customerReviews.getItem_spacing())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ReviewSummary.CustomerReviews customerReviews = (ReviewSummary.CustomerReviews) obj;
        List listM256redactElements = Internal.m256redactElements(customerReviews.getCustomer_review(), ReviewSummary.CustomerReviews.CustomerReview.ADAPTER);
        ContainerStyle container_style = customerReviews.getContainer_style();
        return ReviewSummary.CustomerReviews.a(customerReviews, listM256redactElements, container_style != null ? ContainerStyle.ADAPTER.redact(container_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ReviewSummary.CustomerReviews customerReviews = (ReviewSummary.CustomerReviews) obj;
        reverseProtoWriter.writeBytes(customerReviews.unknownFields());
        if (!Float.valueOf(customerReviews.getItem_spacing()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 6, Float.valueOf(customerReviews.getItem_spacing()));
        }
        if (customerReviews.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 5, customerReviews.getContainer_style());
        }
        ReviewSummary.CustomerReviews.CustomerReview.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, customerReviews.getCustomer_review());
        if (!Intrinsics.e(customerReviews.getTitle_font(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 3, customerReviews.getTitle_font());
        }
        if (!Intrinsics.e(customerReviews.getTitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, customerReviews.getTitle_color());
        }
        if (Intrinsics.e(customerReviews.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, customerReviews.getTitle());
    }
}
