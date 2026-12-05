package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class kk extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FontName fontNameDecode = FontName.FONT_NAME_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        ContainerStyle containerStyleDecode = null;
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ReviewSummary.CustomerReviews.CustomerReview(strDecode2, iIntValue, strDecode3, strDecode, fontNameDecode, containerStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 3:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    try {
                        fontNameDecode = FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 6:
                    containerStyleDecode = ContainerStyle.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ReviewSummary.CustomerReviews.CustomerReview customerReview = (ReviewSummary.CustomerReviews.CustomerReview) obj;
        if (!Intrinsics.e(customerReview.getUser_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, customerReview.getUser_name());
        }
        if (customerReview.getRating() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(customerReview.getRating()));
        }
        if (!Intrinsics.e(customerReview.getContent(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, customerReview.getContent());
        }
        if (!Intrinsics.e(customerReview.getContent_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, customerReview.getContent_color());
        }
        if (!Intrinsics.e(customerReview.getContent_font(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 5, customerReview.getContent_font());
        }
        if (customerReview.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 6, customerReview.getContainer_style());
        }
        protoWriter.writeBytes(customerReview.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ReviewSummary.CustomerReviews.CustomerReview customerReview = (ReviewSummary.CustomerReviews.CustomerReview) obj;
        int iE = customerReview.unknownFields().e();
        if (!Intrinsics.e(customerReview.getUser_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, customerReview.getUser_name());
        }
        if (customerReview.getRating() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(customerReview.getRating()));
        }
        if (!Intrinsics.e(customerReview.getContent(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, customerReview.getContent());
        }
        if (!Intrinsics.e(customerReview.getContent_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, customerReview.getContent_color());
        }
        if (!Intrinsics.e(customerReview.getContent_font(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(5, customerReview.getContent_font());
        }
        return customerReview.getContainer_style() != null ? ContainerStyle.ADAPTER.encodedSizeWithTag(6, customerReview.getContainer_style()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ReviewSummary.CustomerReviews.CustomerReview customerReview = (ReviewSummary.CustomerReviews.CustomerReview) obj;
        ContainerStyle container_style = customerReview.getContainer_style();
        return ReviewSummary.CustomerReviews.CustomerReview.a(customerReview, container_style != null ? ContainerStyle.ADAPTER.redact(container_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ReviewSummary.CustomerReviews.CustomerReview customerReview = (ReviewSummary.CustomerReviews.CustomerReview) obj;
        reverseProtoWriter.writeBytes(customerReview.unknownFields());
        if (customerReview.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 6, customerReview.getContainer_style());
        }
        if (!Intrinsics.e(customerReview.getContent_font(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 5, customerReview.getContent_font());
        }
        if (!Intrinsics.e(customerReview.getContent_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, customerReview.getContent_color());
        }
        if (!Intrinsics.e(customerReview.getContent(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, customerReview.getContent());
        }
        if (customerReview.getRating() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(customerReview.getRating()));
        }
        if (Intrinsics.e(customerReview.getUser_name(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, customerReview.getUser_name());
    }
}
