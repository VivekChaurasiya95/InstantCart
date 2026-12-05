package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.Layout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        WidgetType.WIDGET_TYPE_INVALID widget_type_invalid = WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        Header.HeaderStyle headerStyleDecode = null;
        Layout.SeparatorConfig.SeparatorStyle separatorStyleDecode = null;
        CategoryGridStyle categoryGridStyleDecode = null;
        WidgetType widgetTypeDecode = widget_type_invalid;
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ComboCollection(strDecode2, strDecode3, arrayList, zBooleanValue, headerStyleDecode, separatorStyleDecode, widgetTypeDecode, categoryGridStyleDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 2:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 3:
                    arrayList.add(ComboEntity.ADAPTER.decode(protoReader));
                    break;
                case 4:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    continue;
                case 5:
                    headerStyleDecode = Header.HeaderStyle.ADAPTER.decode(protoReader);
                    continue;
                case 6:
                    separatorStyleDecode = Layout.SeparatorConfig.SeparatorStyle.ADAPTER.decode(protoReader);
                    continue;
                case 7:
                    try {
                        widgetTypeDecode = WidgetType.ADAPTER.decode(protoReader);
                        continue;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        strDecode2 = strDecode2;
                        strDecode3 = strDecode3;
                    }
                    break;
                case 8:
                    categoryGridStyleDecode = CategoryGridStyle.ADAPTER.decode(protoReader);
                    continue;
                case 9:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
            strDecode2 = strDecode2;
            strDecode3 = strDecode3;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ComboCollection comboCollection = (ComboCollection) obj;
        if (!Intrinsics.e(comboCollection.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, comboCollection.getTitle());
        }
        if (!Intrinsics.e(comboCollection.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, comboCollection.getSubtitle());
        }
        ComboEntity.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, comboCollection.getCombo_entity());
        if (comboCollection.getShow_outside_panel()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(comboCollection.getShow_outside_panel()));
        }
        if (comboCollection.getHeader_style() != null) {
            Header.HeaderStyle.ADAPTER.encodeWithTag(protoWriter, 5, comboCollection.getHeader_style());
        }
        if (comboCollection.getDivider_style() != null) {
            Layout.SeparatorConfig.SeparatorStyle.ADAPTER.encodeWithTag(protoWriter, 6, comboCollection.getDivider_style());
        }
        if (!Intrinsics.e(comboCollection.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(protoWriter, 7, comboCollection.getWidget_type());
        }
        if (comboCollection.getCategory_style() != null) {
            CategoryGridStyle.ADAPTER.encodeWithTag(protoWriter, 8, comboCollection.getCategory_style());
        }
        if (!Intrinsics.e(comboCollection.getScroll_identifier(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, comboCollection.getScroll_identifier());
        }
        protoWriter.writeBytes(comboCollection.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ComboCollection comboCollection = (ComboCollection) obj;
        int iE = comboCollection.unknownFields().e();
        if (!Intrinsics.e(comboCollection.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, comboCollection.getTitle());
        }
        if (!Intrinsics.e(comboCollection.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, comboCollection.getSubtitle());
        }
        int iEncodedSizeWithTag = ComboEntity.ADAPTER.asRepeated().encodedSizeWithTag(3, comboCollection.getCombo_entity()) + iE;
        if (comboCollection.getShow_outside_panel()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(comboCollection.getShow_outside_panel()));
        }
        if (comboCollection.getHeader_style() != null) {
            iEncodedSizeWithTag += Header.HeaderStyle.ADAPTER.encodedSizeWithTag(5, comboCollection.getHeader_style());
        }
        if (comboCollection.getDivider_style() != null) {
            iEncodedSizeWithTag += Layout.SeparatorConfig.SeparatorStyle.ADAPTER.encodedSizeWithTag(6, comboCollection.getDivider_style());
        }
        if (!Intrinsics.e(comboCollection.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += WidgetType.ADAPTER.encodedSizeWithTag(7, comboCollection.getWidget_type());
        }
        if (comboCollection.getCategory_style() != null) {
            iEncodedSizeWithTag += CategoryGridStyle.ADAPTER.encodedSizeWithTag(8, comboCollection.getCategory_style());
        }
        return !Intrinsics.e(comboCollection.getScroll_identifier(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(9, comboCollection.getScroll_identifier()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ComboCollection comboCollection = (ComboCollection) obj;
        List listM256redactElements = Internal.m256redactElements(comboCollection.getCombo_entity(), ComboEntity.ADAPTER);
        Header.HeaderStyle header_style = comboCollection.getHeader_style();
        Header.HeaderStyle headerStyleRedact = header_style != null ? Header.HeaderStyle.ADAPTER.redact(header_style) : null;
        Layout.SeparatorConfig.SeparatorStyle divider_style = comboCollection.getDivider_style();
        Layout.SeparatorConfig.SeparatorStyle separatorStyleRedact = divider_style != null ? Layout.SeparatorConfig.SeparatorStyle.ADAPTER.redact(divider_style) : null;
        CategoryGridStyle category_style = comboCollection.getCategory_style();
        return ComboCollection.a(comboCollection, listM256redactElements, headerStyleRedact, separatorStyleRedact, category_style != null ? CategoryGridStyle.ADAPTER.redact(category_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ComboCollection comboCollection = (ComboCollection) obj;
        reverseProtoWriter.writeBytes(comboCollection.unknownFields());
        if (!Intrinsics.e(comboCollection.getScroll_identifier(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, comboCollection.getScroll_identifier());
        }
        if (comboCollection.getCategory_style() != null) {
            CategoryGridStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 8, comboCollection.getCategory_style());
        }
        if (!Intrinsics.e(comboCollection.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 7, comboCollection.getWidget_type());
        }
        if (comboCollection.getDivider_style() != null) {
            Layout.SeparatorConfig.SeparatorStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 6, comboCollection.getDivider_style());
        }
        if (comboCollection.getHeader_style() != null) {
            Header.HeaderStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 5, comboCollection.getHeader_style());
        }
        if (comboCollection.getShow_outside_panel()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(comboCollection.getShow_outside_panel()));
        }
        ComboEntity.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, comboCollection.getCombo_entity());
        if (!Intrinsics.e(comboCollection.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, comboCollection.getSubtitle());
        }
        if (Intrinsics.e(comboCollection.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, comboCollection.getTitle());
    }
}
