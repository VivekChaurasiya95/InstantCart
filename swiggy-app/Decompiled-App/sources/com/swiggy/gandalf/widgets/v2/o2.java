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
public final class o2 extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x002e. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CPPopupWidget.ActionScrollToWidget actionScrollToWidget;
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        CreativeType creativeTypeDecode = CreativeType.CREATIVE_TYPE_INVALID.INSTANCE;
        CPPopupWidget.ActionScrollToWidget.ACTION_SCROLL_TO_WIDGET_INVALID action_scroll_to_widget_invalid = CPPopupWidget.ActionScrollToWidget.ACTION_SCROLL_TO_WIDGET_INVALID.INSTANCE;
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        CPPopupWidget.RenderableInfo renderableInfoDecode = null;
        Cta ctaDecode = null;
        CPPopupWidget.RenderableInfo renderableInfoDecode2 = null;
        TextInfo textInfoDecode = null;
        Shimmer shimmerDecode = null;
        DynamicInfoV2 dynamicInfoV2Decode = null;
        int iIntValue = 0;
        int iIntValue2 = 0;
        String strDecode = "";
        String strDecode2 = strDecode;
        CPPopupWidget.ActionScrollToWidget actionScrollToWidgetDecode = action_scroll_to_widget_invalid;
        while (true) {
            CreativeType creativeType = creativeTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CPPopupWidget.MultiTypeCreative(strDecode, renderableInfoDecode, ctaDecode, arrayList, creativeType, renderableInfoDecode2, actionScrollToWidgetDecode, textInfoDecode, strDecode2, shimmerDecode, iIntValue, iIntValue2, dynamicInfoV2Decode, arrayList2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 2:
                    renderableInfoDecode = CPPopupWidget.RenderableInfo.ADAPTER.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 3:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 4:
                    actionScrollToWidget = actionScrollToWidgetDecode;
                    str = strDecode;
                    str2 = strDecode2;
                    arrayList.add(CPPopupWidget.RenderableInfo.ADAPTER.decode(protoReader));
                    creativeTypeDecode = creativeType;
                    actionScrollToWidgetDecode = actionScrollToWidget;
                    strDecode = str;
                    strDecode2 = str2;
                    break;
                case 5:
                    actionScrollToWidget = actionScrollToWidgetDecode;
                    str = strDecode;
                    str2 = strDecode2;
                    try {
                        creativeTypeDecode = CreativeType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        creativeTypeDecode = creativeType;
                    }
                    actionScrollToWidgetDecode = actionScrollToWidget;
                    strDecode = str;
                    strDecode2 = str2;
                    break;
                case 6:
                    renderableInfoDecode2 = CPPopupWidget.RenderableInfo.ADAPTER.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 7:
                    try {
                        actionScrollToWidgetDecode = CPPopupWidget.ActionScrollToWidget.ADAPTER.decode(protoReader);
                        creativeTypeDecode = creativeType;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        actionScrollToWidget = actionScrollToWidgetDecode;
                        str = strDecode;
                        str2 = strDecode2;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        creativeTypeDecode = creativeType;
                        actionScrollToWidgetDecode = actionScrollToWidget;
                        strDecode = str;
                        strDecode2 = str2;
                    }
                    break;
                case 8:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 9:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 10:
                    shimmerDecode = Shimmer.ADAPTER.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 11:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    creativeTypeDecode = creativeType;
                    break;
                case 12:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    creativeTypeDecode = creativeType;
                    break;
                case 13:
                    dynamicInfoV2Decode = DynamicInfoV2.ADAPTER.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 14:
                    arrayList2.add(DynamicInfoV2.ADAPTER.decode(protoReader));
                    actionScrollToWidget = actionScrollToWidgetDecode;
                    str = strDecode;
                    str2 = strDecode2;
                    creativeTypeDecode = creativeType;
                    actionScrollToWidgetDecode = actionScrollToWidget;
                    strDecode = str;
                    strDecode2 = str2;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    actionScrollToWidget = actionScrollToWidgetDecode;
                    str = strDecode;
                    str2 = strDecode2;
                    creativeTypeDecode = creativeType;
                    actionScrollToWidgetDecode = actionScrollToWidget;
                    strDecode = str;
                    strDecode2 = str2;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CPPopupWidget.MultiTypeCreative multiTypeCreative = (CPPopupWidget.MultiTypeCreative) obj;
        if (!Intrinsics.e(multiTypeCreative.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, multiTypeCreative.getCreative_id());
        }
        if (multiTypeCreative.getGreeting_text() != null) {
            CPPopupWidget.RenderableInfo.ADAPTER.encodeWithTag(protoWriter, 2, multiTypeCreative.getGreeting_text());
        }
        if (multiTypeCreative.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, multiTypeCreative.getAction());
        }
        ProtoAdapter<CPPopupWidget.RenderableInfo> protoAdapter = CPPopupWidget.RenderableInfo.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 4, multiTypeCreative.getRenderable_info());
        if (!Intrinsics.e(multiTypeCreative.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(protoWriter, 5, multiTypeCreative.getCreative_type());
        }
        if (multiTypeCreative.getTop_text() != null) {
            protoAdapter.encodeWithTag(protoWriter, 6, multiTypeCreative.getTop_text());
        }
        if (!Intrinsics.e(multiTypeCreative.getAction_scroll_to_widget(), CPPopupWidget.ActionScrollToWidget.ACTION_SCROLL_TO_WIDGET_INVALID.INSTANCE)) {
            CPPopupWidget.ActionScrollToWidget.ADAPTER.encodeWithTag(protoWriter, 7, multiTypeCreative.getAction_scroll_to_widget());
        }
        if (multiTypeCreative.getTop_text_v2() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 8, multiTypeCreative.getTop_text_v2());
        }
        if (!Intrinsics.e(multiTypeCreative.getBackground_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, multiTypeCreative.getBackground_image());
        }
        if (multiTypeCreative.getShimmer() != null) {
            Shimmer.ADAPTER.encodeWithTag(protoWriter, 10, multiTypeCreative.getShimmer());
        }
        if (multiTypeCreative.getHeight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 11, Integer.valueOf(multiTypeCreative.getHeight()));
        }
        if (multiTypeCreative.getWidth() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 12, Integer.valueOf(multiTypeCreative.getWidth()));
        }
        if (multiTypeCreative.getDynamic_info() != null) {
            DynamicInfoV2.ADAPTER.encodeWithTag(protoWriter, 13, multiTypeCreative.getDynamic_info());
        }
        DynamicInfoV2.ADAPTER.asRepeated().encodeWithTag(protoWriter, 14, multiTypeCreative.getDynamic_info_v2());
        protoWriter.writeBytes(multiTypeCreative.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CPPopupWidget.MultiTypeCreative multiTypeCreative = (CPPopupWidget.MultiTypeCreative) obj;
        int iE = multiTypeCreative.unknownFields().e();
        if (!Intrinsics.e(multiTypeCreative.getCreative_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, multiTypeCreative.getCreative_id());
        }
        if (multiTypeCreative.getGreeting_text() != null) {
            iE += CPPopupWidget.RenderableInfo.ADAPTER.encodedSizeWithTag(2, multiTypeCreative.getGreeting_text());
        }
        if (multiTypeCreative.getAction() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(3, multiTypeCreative.getAction());
        }
        ProtoAdapter<CPPopupWidget.RenderableInfo> protoAdapter = CPPopupWidget.RenderableInfo.ADAPTER;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(4, multiTypeCreative.getRenderable_info()) + iE;
        if (!Intrinsics.e(multiTypeCreative.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += CreativeType.ADAPTER.encodedSizeWithTag(5, multiTypeCreative.getCreative_type());
        }
        if (multiTypeCreative.getTop_text() != null) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(6, multiTypeCreative.getTop_text());
        }
        if (!Intrinsics.e(multiTypeCreative.getAction_scroll_to_widget(), CPPopupWidget.ActionScrollToWidget.ACTION_SCROLL_TO_WIDGET_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += CPPopupWidget.ActionScrollToWidget.ADAPTER.encodedSizeWithTag(7, multiTypeCreative.getAction_scroll_to_widget());
        }
        if (multiTypeCreative.getTop_text_v2() != null) {
            iEncodedSizeWithTag += TextInfo.ADAPTER.encodedSizeWithTag(8, multiTypeCreative.getTop_text_v2());
        }
        if (!Intrinsics.e(multiTypeCreative.getBackground_image(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(9, multiTypeCreative.getBackground_image());
        }
        if (multiTypeCreative.getShimmer() != null) {
            iEncodedSizeWithTag += Shimmer.ADAPTER.encodedSizeWithTag(10, multiTypeCreative.getShimmer());
        }
        if (multiTypeCreative.getHeight() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(11, Integer.valueOf(multiTypeCreative.getHeight()));
        }
        if (multiTypeCreative.getWidth() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(12, Integer.valueOf(multiTypeCreative.getWidth()));
        }
        if (multiTypeCreative.getDynamic_info() != null) {
            iEncodedSizeWithTag += DynamicInfoV2.ADAPTER.encodedSizeWithTag(13, multiTypeCreative.getDynamic_info());
        }
        return DynamicInfoV2.ADAPTER.asRepeated().encodedSizeWithTag(14, multiTypeCreative.getDynamic_info_v2()) + iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CPPopupWidget.MultiTypeCreative multiTypeCreative = (CPPopupWidget.MultiTypeCreative) obj;
        CPPopupWidget.RenderableInfo greeting_text = multiTypeCreative.getGreeting_text();
        CPPopupWidget.RenderableInfo renderableInfoRedact = greeting_text != null ? CPPopupWidget.RenderableInfo.ADAPTER.redact(greeting_text) : null;
        Cta action = multiTypeCreative.getAction();
        Cta ctaRedact = action != null ? Cta.ADAPTER.redact(action) : null;
        List<CPPopupWidget.RenderableInfo> renderable_info = multiTypeCreative.getRenderable_info();
        ProtoAdapter<CPPopupWidget.RenderableInfo> protoAdapter = CPPopupWidget.RenderableInfo.ADAPTER;
        List listM256redactElements = Internal.m256redactElements(renderable_info, protoAdapter);
        CPPopupWidget.RenderableInfo top_text = multiTypeCreative.getTop_text();
        CPPopupWidget.RenderableInfo renderableInfoRedact2 = top_text != null ? protoAdapter.redact(top_text) : null;
        TextInfo top_text_v2 = multiTypeCreative.getTop_text_v2();
        TextInfo textInfoRedact = top_text_v2 != null ? TextInfo.ADAPTER.redact(top_text_v2) : null;
        Shimmer shimmer = multiTypeCreative.getShimmer();
        Shimmer shimmerRedact = shimmer != null ? Shimmer.ADAPTER.redact(shimmer) : null;
        DynamicInfoV2 dynamic_info = multiTypeCreative.getDynamic_info();
        return CPPopupWidget.MultiTypeCreative.a(multiTypeCreative, renderableInfoRedact, ctaRedact, listM256redactElements, renderableInfoRedact2, textInfoRedact, shimmerRedact, dynamic_info != null ? DynamicInfoV2.ADAPTER.redact(dynamic_info) : null, Internal.m256redactElements(multiTypeCreative.getDynamic_info_v2(), DynamicInfoV2.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CPPopupWidget.MultiTypeCreative multiTypeCreative = (CPPopupWidget.MultiTypeCreative) obj;
        reverseProtoWriter.writeBytes(multiTypeCreative.unknownFields());
        ProtoAdapter<DynamicInfoV2> protoAdapter = DynamicInfoV2.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 14, multiTypeCreative.getDynamic_info_v2());
        if (multiTypeCreative.getDynamic_info() != null) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 13, multiTypeCreative.getDynamic_info());
        }
        if (multiTypeCreative.getWidth() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 12, Integer.valueOf(multiTypeCreative.getWidth()));
        }
        if (multiTypeCreative.getHeight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 11, Integer.valueOf(multiTypeCreative.getHeight()));
        }
        if (multiTypeCreative.getShimmer() != null) {
            Shimmer.ADAPTER.encodeWithTag(reverseProtoWriter, 10, multiTypeCreative.getShimmer());
        }
        if (!Intrinsics.e(multiTypeCreative.getBackground_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, multiTypeCreative.getBackground_image());
        }
        if (multiTypeCreative.getTop_text_v2() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 8, multiTypeCreative.getTop_text_v2());
        }
        if (!Intrinsics.e(multiTypeCreative.getAction_scroll_to_widget(), CPPopupWidget.ActionScrollToWidget.ACTION_SCROLL_TO_WIDGET_INVALID.INSTANCE)) {
            CPPopupWidget.ActionScrollToWidget.ADAPTER.encodeWithTag(reverseProtoWriter, 7, multiTypeCreative.getAction_scroll_to_widget());
        }
        if (multiTypeCreative.getTop_text() != null) {
            CPPopupWidget.RenderableInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 6, multiTypeCreative.getTop_text());
        }
        if (!Intrinsics.e(multiTypeCreative.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(reverseProtoWriter, 5, multiTypeCreative.getCreative_type());
        }
        ProtoAdapter<CPPopupWidget.RenderableInfo> protoAdapter2 = CPPopupWidget.RenderableInfo.ADAPTER;
        protoAdapter2.asRepeated().encodeWithTag(reverseProtoWriter, 4, multiTypeCreative.getRenderable_info());
        if (multiTypeCreative.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, multiTypeCreative.getAction());
        }
        if (multiTypeCreative.getGreeting_text() != null) {
            protoAdapter2.encodeWithTag(reverseProtoWriter, 2, multiTypeCreative.getGreeting_text());
        }
        if (Intrinsics.e(multiTypeCreative.getCreative_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, multiTypeCreative.getCreative_id());
    }
}
