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
public final class pb extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        InlineSuggestionContainer.WidgetType widgetTypeDecode = InlineSuggestionContainer.WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Layout layoutDecode = null;
        String strDecode = "";
        while (true) {
            Layout layout = layoutDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new InlineSuggestionContainer(arrayList, layout, widgetTypeDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag == 1) {
                    arrayList.add(InlineSuggestion.ADAPTER.decode(protoReader));
                } else if (iNextTag != 2) {
                    if (iNextTag == 3) {
                        try {
                            widgetTypeDecode = InlineSuggestionContainer.WidgetType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                    } else if (iNextTag != 4) {
                        protoReader.readUnknownField(iNextTag);
                    } else {
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                    }
                }
            }
            layoutDecode = Layout.ADAPTER.decode(protoReader);
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        InlineSuggestionContainer inlineSuggestionContainer = (InlineSuggestionContainer) obj;
        InlineSuggestion.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, inlineSuggestionContainer.getSuggestions());
        if (inlineSuggestionContainer.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(protoWriter, 2, inlineSuggestionContainer.getLayout());
        }
        if (!Intrinsics.e(inlineSuggestionContainer.getWidget_type(), InlineSuggestionContainer.WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            InlineSuggestionContainer.WidgetType.ADAPTER.encodeWithTag(protoWriter, 3, inlineSuggestionContainer.getWidget_type());
        }
        if (!Intrinsics.e(inlineSuggestionContainer.getLottie_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, inlineSuggestionContainer.getLottie_url());
        }
        protoWriter.writeBytes(inlineSuggestionContainer.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        InlineSuggestionContainer inlineSuggestionContainer = (InlineSuggestionContainer) obj;
        int iEncodedSizeWithTag = InlineSuggestion.ADAPTER.asRepeated().encodedSizeWithTag(1, inlineSuggestionContainer.getSuggestions()) + inlineSuggestionContainer.unknownFields().e();
        if (inlineSuggestionContainer.getLayout() != null) {
            iEncodedSizeWithTag += Layout.ADAPTER.encodedSizeWithTag(2, inlineSuggestionContainer.getLayout());
        }
        if (!Intrinsics.e(inlineSuggestionContainer.getWidget_type(), InlineSuggestionContainer.WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += InlineSuggestionContainer.WidgetType.ADAPTER.encodedSizeWithTag(3, inlineSuggestionContainer.getWidget_type());
        }
        return !Intrinsics.e(inlineSuggestionContainer.getLottie_url(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, inlineSuggestionContainer.getLottie_url()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        InlineSuggestionContainer inlineSuggestionContainer = (InlineSuggestionContainer) obj;
        List listM256redactElements = Internal.m256redactElements(inlineSuggestionContainer.getSuggestions(), InlineSuggestion.ADAPTER);
        Layout layout = inlineSuggestionContainer.getLayout();
        return InlineSuggestionContainer.a(inlineSuggestionContainer, listM256redactElements, layout != null ? Layout.ADAPTER.redact(layout) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        InlineSuggestionContainer inlineSuggestionContainer = (InlineSuggestionContainer) obj;
        reverseProtoWriter.writeBytes(inlineSuggestionContainer.unknownFields());
        if (!Intrinsics.e(inlineSuggestionContainer.getLottie_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, inlineSuggestionContainer.getLottie_url());
        }
        if (!Intrinsics.e(inlineSuggestionContainer.getWidget_type(), InlineSuggestionContainer.WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            InlineSuggestionContainer.WidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, inlineSuggestionContainer.getWidget_type());
        }
        if (inlineSuggestionContainer.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(reverseProtoWriter, 2, inlineSuggestionContainer.getLayout());
        }
        InlineSuggestion.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, inlineSuggestionContainer.getSuggestions());
    }
}
