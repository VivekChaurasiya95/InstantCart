package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class hh extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f26828a;

    public hh(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.gandalf.widgets.v2.PageSectionNavigator", syntax, (Object) null, "swiggy/gandalf/widgets/v2/page_section_navigator.proto");
        this.f26828a = LazyKt.lazy(new com.swiggy.android.dw.schema.properties.a8(21));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        Layout.ContainerStyle containerStyleDecode = null;
        Layout.AutoScrollConfig autoScrollConfigDecode = null;
        Layout.WidgetBorderStyle widgetBorderStyleDecode = null;
        Layout.Theme themeDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PageSectionNavigator(linkedHashMap, containerStyleDecode, autoScrollConfigDecode, widgetBorderStyleDecode, themeDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    linkedHashMap.putAll((Map) ((ProtoAdapter) this.f26828a.getF87262a()).decode(protoReader));
                    break;
                case 2:
                    containerStyleDecode = Layout.ContainerStyle.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    autoScrollConfigDecode = Layout.AutoScrollConfig.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    widgetBorderStyleDecode = Layout.WidgetBorderStyle.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    themeDecode = Layout.Theme.ADAPTER.decode(protoReader);
                    break;
                case 6:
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
        PageSectionNavigator pageSectionNavigator = (PageSectionNavigator) obj;
        ((ProtoAdapter) this.f26828a.getF87262a()).encodeWithTag(protoWriter, 1, pageSectionNavigator.getPage_section_map());
        if (pageSectionNavigator.getContainer_style() != null) {
            Layout.ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 2, pageSectionNavigator.getContainer_style());
        }
        if (pageSectionNavigator.getAuto_scroll_config() != null) {
            Layout.AutoScrollConfig.ADAPTER.encodeWithTag(protoWriter, 3, pageSectionNavigator.getAuto_scroll_config());
        }
        if (pageSectionNavigator.getWidget_border_style() != null) {
            Layout.WidgetBorderStyle.ADAPTER.encodeWithTag(protoWriter, 4, pageSectionNavigator.getWidget_border_style());
        }
        if (pageSectionNavigator.getTheme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(protoWriter, 5, pageSectionNavigator.getTheme());
        }
        if (pageSectionNavigator.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, pageSectionNavigator.getAnalytics());
        }
        protoWriter.writeBytes(pageSectionNavigator.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PageSectionNavigator pageSectionNavigator = (PageSectionNavigator) obj;
        int iEncodedSizeWithTag = ((ProtoAdapter) this.f26828a.getF87262a()).encodedSizeWithTag(1, pageSectionNavigator.getPage_section_map()) + pageSectionNavigator.unknownFields().e();
        if (pageSectionNavigator.getContainer_style() != null) {
            iEncodedSizeWithTag += Layout.ContainerStyle.ADAPTER.encodedSizeWithTag(2, pageSectionNavigator.getContainer_style());
        }
        if (pageSectionNavigator.getAuto_scroll_config() != null) {
            iEncodedSizeWithTag += Layout.AutoScrollConfig.ADAPTER.encodedSizeWithTag(3, pageSectionNavigator.getAuto_scroll_config());
        }
        if (pageSectionNavigator.getWidget_border_style() != null) {
            iEncodedSizeWithTag += Layout.WidgetBorderStyle.ADAPTER.encodedSizeWithTag(4, pageSectionNavigator.getWidget_border_style());
        }
        if (pageSectionNavigator.getTheme() != null) {
            iEncodedSizeWithTag += Layout.Theme.ADAPTER.encodedSizeWithTag(5, pageSectionNavigator.getTheme());
        }
        return pageSectionNavigator.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(6, pageSectionNavigator.getAnalytics()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PageSectionNavigator pageSectionNavigator = (PageSectionNavigator) obj;
        Map mapM257redactElements = Internal.m257redactElements(pageSectionNavigator.getPage_section_map(), Tab.ADAPTER);
        Layout.ContainerStyle container_style = pageSectionNavigator.getContainer_style();
        Layout.ContainerStyle containerStyleRedact = container_style != null ? Layout.ContainerStyle.ADAPTER.redact(container_style) : null;
        Layout.AutoScrollConfig auto_scroll_config = pageSectionNavigator.getAuto_scroll_config();
        Layout.AutoScrollConfig autoScrollConfigRedact = auto_scroll_config != null ? Layout.AutoScrollConfig.ADAPTER.redact(auto_scroll_config) : null;
        Layout.WidgetBorderStyle widget_border_style = pageSectionNavigator.getWidget_border_style();
        Layout.WidgetBorderStyle widgetBorderStyleRedact = widget_border_style != null ? Layout.WidgetBorderStyle.ADAPTER.redact(widget_border_style) : null;
        Layout.Theme theme = pageSectionNavigator.getTheme();
        Layout.Theme themeRedact = theme != null ? Layout.Theme.ADAPTER.redact(theme) : null;
        Analytics analytics = pageSectionNavigator.getAnalytics();
        return new PageSectionNavigator(mapM257redactElements, containerStyleRedact, autoScrollConfigRedact, widgetBorderStyleRedact, themeRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PageSectionNavigator pageSectionNavigator = (PageSectionNavigator) obj;
        reverseProtoWriter.writeBytes(pageSectionNavigator.unknownFields());
        if (pageSectionNavigator.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, pageSectionNavigator.getAnalytics());
        }
        if (pageSectionNavigator.getTheme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(reverseProtoWriter, 5, pageSectionNavigator.getTheme());
        }
        if (pageSectionNavigator.getWidget_border_style() != null) {
            Layout.WidgetBorderStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, pageSectionNavigator.getWidget_border_style());
        }
        if (pageSectionNavigator.getAuto_scroll_config() != null) {
            Layout.AutoScrollConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 3, pageSectionNavigator.getAuto_scroll_config());
        }
        if (pageSectionNavigator.getContainer_style() != null) {
            Layout.ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, pageSectionNavigator.getContainer_style());
        }
        ((ProtoAdapter) this.f26828a.getF87262a()).encodeWithTag(reverseProtoWriter, 1, pageSectionNavigator.getPage_section_map());
    }
}
