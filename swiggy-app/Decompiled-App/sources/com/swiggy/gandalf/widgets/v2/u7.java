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
public final class u7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FloatingCTAWidget.FABWidgetAlignment fABWidgetAlignmentDecode = FloatingCTAWidget.FABWidgetAlignment.FAB_WIDGET_ALIGNMENT_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        FloatingCTAWidget.Icon iconDecode = null;
        ContainerStyle containerStyleDecode = null;
        ImageInfoLayoutCard.Accessibility accessibilityDecode = null;
        Analytics analyticsDecode = null;
        String strDecode = "";
        while (true) {
            FloatingCTAWidget.FABWidgetAlignment fABWidgetAlignment = fABWidgetAlignmentDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new FloatingCTAWidget(strDecode, iconDecode, containerStyleDecode, accessibilityDecode, analyticsDecode, fABWidgetAlignment, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                switch (iNextTag) {
                    case 1:
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        iconDecode = FloatingCTAWidget.Icon.ADAPTER.decode(protoReader);
                        break;
                    case 3:
                        containerStyleDecode = ContainerStyle.ADAPTER.decode(protoReader);
                        break;
                    case 4:
                        accessibilityDecode = ImageInfoLayoutCard.Accessibility.ADAPTER.decode(protoReader);
                        break;
                    case 5:
                        analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                        break;
                    case 6:
                        try {
                            fABWidgetAlignmentDecode = FloatingCTAWidget.FABWidgetAlignment.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                        break;
                    default:
                        protoReader.readUnknownField(iNextTag);
                        break;
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FloatingCTAWidget floatingCTAWidget = (FloatingCTAWidget) obj;
        if (!Intrinsics.e(floatingCTAWidget.getFab_label(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, floatingCTAWidget.getFab_label());
        }
        if (floatingCTAWidget.getFab_icon() != null) {
            FloatingCTAWidget.Icon.ADAPTER.encodeWithTag(protoWriter, 2, floatingCTAWidget.getFab_icon());
        }
        if (floatingCTAWidget.getFab_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 3, floatingCTAWidget.getFab_style());
        }
        if (floatingCTAWidget.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(protoWriter, 4, floatingCTAWidget.getAccessibility());
        }
        if (floatingCTAWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, floatingCTAWidget.getAnalytics());
        }
        if (!Intrinsics.e(floatingCTAWidget.getAlignment(), FloatingCTAWidget.FABWidgetAlignment.FAB_WIDGET_ALIGNMENT_INVALID.INSTANCE)) {
            FloatingCTAWidget.FABWidgetAlignment.ADAPTER.encodeWithTag(protoWriter, 6, floatingCTAWidget.getAlignment());
        }
        protoWriter.writeBytes(floatingCTAWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FloatingCTAWidget floatingCTAWidget = (FloatingCTAWidget) obj;
        int iE = floatingCTAWidget.unknownFields().e();
        if (!Intrinsics.e(floatingCTAWidget.getFab_label(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, floatingCTAWidget.getFab_label());
        }
        if (floatingCTAWidget.getFab_icon() != null) {
            iE += FloatingCTAWidget.Icon.ADAPTER.encodedSizeWithTag(2, floatingCTAWidget.getFab_icon());
        }
        if (floatingCTAWidget.getFab_style() != null) {
            iE += ContainerStyle.ADAPTER.encodedSizeWithTag(3, floatingCTAWidget.getFab_style());
        }
        if (floatingCTAWidget.getAccessibility() != null) {
            iE += ImageInfoLayoutCard.Accessibility.ADAPTER.encodedSizeWithTag(4, floatingCTAWidget.getAccessibility());
        }
        if (floatingCTAWidget.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(5, floatingCTAWidget.getAnalytics());
        }
        return !Intrinsics.e(floatingCTAWidget.getAlignment(), FloatingCTAWidget.FABWidgetAlignment.FAB_WIDGET_ALIGNMENT_INVALID.INSTANCE) ? FloatingCTAWidget.FABWidgetAlignment.ADAPTER.encodedSizeWithTag(6, floatingCTAWidget.getAlignment()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FloatingCTAWidget floatingCTAWidget = (FloatingCTAWidget) obj;
        FloatingCTAWidget.Icon fab_icon = floatingCTAWidget.getFab_icon();
        FloatingCTAWidget.Icon iconRedact = fab_icon != null ? FloatingCTAWidget.Icon.ADAPTER.redact(fab_icon) : null;
        ContainerStyle fab_style = floatingCTAWidget.getFab_style();
        ContainerStyle containerStyleRedact = fab_style != null ? ContainerStyle.ADAPTER.redact(fab_style) : null;
        ImageInfoLayoutCard.Accessibility accessibility = floatingCTAWidget.getAccessibility();
        ImageInfoLayoutCard.Accessibility accessibilityRedact = accessibility != null ? ImageInfoLayoutCard.Accessibility.ADAPTER.redact(accessibility) : null;
        Analytics analytics = floatingCTAWidget.getAnalytics();
        return FloatingCTAWidget.a(floatingCTAWidget, iconRedact, containerStyleRedact, accessibilityRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FloatingCTAWidget floatingCTAWidget = (FloatingCTAWidget) obj;
        reverseProtoWriter.writeBytes(floatingCTAWidget.unknownFields());
        if (!Intrinsics.e(floatingCTAWidget.getAlignment(), FloatingCTAWidget.FABWidgetAlignment.FAB_WIDGET_ALIGNMENT_INVALID.INSTANCE)) {
            FloatingCTAWidget.FABWidgetAlignment.ADAPTER.encodeWithTag(reverseProtoWriter, 6, floatingCTAWidget.getAlignment());
        }
        if (floatingCTAWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, floatingCTAWidget.getAnalytics());
        }
        if (floatingCTAWidget.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 4, floatingCTAWidget.getAccessibility());
        }
        if (floatingCTAWidget.getFab_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, floatingCTAWidget.getFab_style());
        }
        if (floatingCTAWidget.getFab_icon() != null) {
            FloatingCTAWidget.Icon.ADAPTER.encodeWithTag(reverseProtoWriter, 2, floatingCTAWidget.getFab_icon());
        }
        if (Intrinsics.e(floatingCTAWidget.getFab_label(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, floatingCTAWidget.getFab_label());
    }
}
