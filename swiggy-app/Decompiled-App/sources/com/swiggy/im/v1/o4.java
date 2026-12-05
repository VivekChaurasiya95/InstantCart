package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.LeftToRightLinearGradient;
import com.swiggy.gandalf.widgets.v2.SearchItem;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class o4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        RetryFeedbackWidget.TextStyleType textStyleTypeDecode = RetryFeedbackWidget.TextStyleType.TEXT_STYLE_TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        LeftToRightLinearGradient leftToRightLinearGradientDecode = null;
        Analytics analyticsDecode = null;
        int iIntValue = 0;
        int iIntValue2 = 0;
        String strDecode = "";
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RetryFeedbackWidget(strDecode, strDecode2, textStyleTypeDecode, leftToRightLinearGradientDecode, iIntValue, iIntValue2, arrayList, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
                        textStyleTypeDecode = RetryFeedbackWidget.TextStyleType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 4:
                    leftToRightLinearGradientDecode = LeftToRightLinearGradient.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 6:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 7:
                    arrayList.add(SearchItem.ADAPTER.decode(protoReader));
                    break;
                case 8:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RetryFeedbackWidget retryFeedbackWidget = (RetryFeedbackWidget) obj;
        if (!Intrinsics.e(retryFeedbackWidget.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, retryFeedbackWidget.getTitle());
        }
        if (!Intrinsics.e(retryFeedbackWidget.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, retryFeedbackWidget.getSub_title());
        }
        if (!Intrinsics.e(retryFeedbackWidget.getText_style_type(), RetryFeedbackWidget.TextStyleType.TEXT_STYLE_TYPE_INVALID.INSTANCE)) {
            RetryFeedbackWidget.TextStyleType.ADAPTER.encodeWithTag(protoWriter, 3, retryFeedbackWidget.getText_style_type());
        }
        if (retryFeedbackWidget.getText_gradient() != null) {
            LeftToRightLinearGradient.ADAPTER.encodeWithTag(protoWriter, 4, retryFeedbackWidget.getText_gradient());
        }
        if (retryFeedbackWidget.getMin_items_in_row() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(retryFeedbackWidget.getMin_items_in_row()));
        }
        if (retryFeedbackWidget.getMax_items_in_row() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(retryFeedbackWidget.getMax_items_in_row()));
        }
        SearchItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 7, retryFeedbackWidget.getSearch_items());
        if (retryFeedbackWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 8, retryFeedbackWidget.getAnalytics());
        }
        protoWriter.writeBytes(retryFeedbackWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RetryFeedbackWidget retryFeedbackWidget = (RetryFeedbackWidget) obj;
        int iE = retryFeedbackWidget.unknownFields().e();
        if (!Intrinsics.e(retryFeedbackWidget.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, retryFeedbackWidget.getTitle());
        }
        if (!Intrinsics.e(retryFeedbackWidget.getSub_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, retryFeedbackWidget.getSub_title());
        }
        if (!Intrinsics.e(retryFeedbackWidget.getText_style_type(), RetryFeedbackWidget.TextStyleType.TEXT_STYLE_TYPE_INVALID.INSTANCE)) {
            iE += RetryFeedbackWidget.TextStyleType.ADAPTER.encodedSizeWithTag(3, retryFeedbackWidget.getText_style_type());
        }
        if (retryFeedbackWidget.getText_gradient() != null) {
            iE += LeftToRightLinearGradient.ADAPTER.encodedSizeWithTag(4, retryFeedbackWidget.getText_gradient());
        }
        if (retryFeedbackWidget.getMin_items_in_row() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(retryFeedbackWidget.getMin_items_in_row()));
        }
        if (retryFeedbackWidget.getMax_items_in_row() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(retryFeedbackWidget.getMax_items_in_row()));
        }
        int iEncodedSizeWithTag = SearchItem.ADAPTER.asRepeated().encodedSizeWithTag(7, retryFeedbackWidget.getSearch_items()) + iE;
        return retryFeedbackWidget.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(8, retryFeedbackWidget.getAnalytics()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RetryFeedbackWidget retryFeedbackWidget = (RetryFeedbackWidget) obj;
        LeftToRightLinearGradient text_gradient = retryFeedbackWidget.getText_gradient();
        LeftToRightLinearGradient leftToRightLinearGradientRedact = text_gradient != null ? LeftToRightLinearGradient.ADAPTER.redact(text_gradient) : null;
        List listM256redactElements = Internal.m256redactElements(retryFeedbackWidget.getSearch_items(), SearchItem.ADAPTER);
        Analytics analytics = retryFeedbackWidget.getAnalytics();
        return RetryFeedbackWidget.a(retryFeedbackWidget, leftToRightLinearGradientRedact, listM256redactElements, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RetryFeedbackWidget retryFeedbackWidget = (RetryFeedbackWidget) obj;
        reverseProtoWriter.writeBytes(retryFeedbackWidget.unknownFields());
        if (retryFeedbackWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 8, retryFeedbackWidget.getAnalytics());
        }
        SearchItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 7, retryFeedbackWidget.getSearch_items());
        if (retryFeedbackWidget.getMax_items_in_row() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(retryFeedbackWidget.getMax_items_in_row()));
        }
        if (retryFeedbackWidget.getMin_items_in_row() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(retryFeedbackWidget.getMin_items_in_row()));
        }
        if (retryFeedbackWidget.getText_gradient() != null) {
            LeftToRightLinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 4, retryFeedbackWidget.getText_gradient());
        }
        if (!Intrinsics.e(retryFeedbackWidget.getText_style_type(), RetryFeedbackWidget.TextStyleType.TEXT_STYLE_TYPE_INVALID.INSTANCE)) {
            RetryFeedbackWidget.TextStyleType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, retryFeedbackWidget.getText_style_type());
        }
        if (!Intrinsics.e(retryFeedbackWidget.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, retryFeedbackWidget.getSub_title());
        }
        if (Intrinsics.e(retryFeedbackWidget.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, retryFeedbackWidget.getTitle());
    }
}
