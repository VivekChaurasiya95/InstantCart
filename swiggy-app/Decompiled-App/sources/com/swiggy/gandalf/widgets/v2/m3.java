package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        FloatingProgressButton.StrokeConfig strokeConfigDecode = null;
        FloatingProgressButton.StrokeConfig strokeConfigDecode2 = null;
        ContainerStyle containerStyleDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CategoryParentTypeMapper(arrayList, strokeConfigDecode, strokeConfigDecode2, containerStyleDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(CategoryParentTypeMapper.ParentType.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                strokeConfigDecode = FloatingProgressButton.StrokeConfig.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                strokeConfigDecode2 = FloatingProgressButton.StrokeConfig.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                containerStyleDecode = ContainerStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CategoryParentTypeMapper categoryParentTypeMapper = (CategoryParentTypeMapper) obj;
        CategoryParentTypeMapper.ParentType.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, categoryParentTypeMapper.getParent_types());
        if (categoryParentTypeMapper.getSelected_stroke_config() != null) {
            FloatingProgressButton.StrokeConfig.ADAPTER.encodeWithTag(protoWriter, 2, categoryParentTypeMapper.getSelected_stroke_config());
        }
        if (categoryParentTypeMapper.getUnselected_stroke_config() != null) {
            FloatingProgressButton.StrokeConfig.ADAPTER.encodeWithTag(protoWriter, 3, categoryParentTypeMapper.getUnselected_stroke_config());
        }
        if (categoryParentTypeMapper.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 4, categoryParentTypeMapper.getContainer_style());
        }
        if (categoryParentTypeMapper.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, categoryParentTypeMapper.getAnalytics());
        }
        protoWriter.writeBytes(categoryParentTypeMapper.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CategoryParentTypeMapper categoryParentTypeMapper = (CategoryParentTypeMapper) obj;
        int iEncodedSizeWithTag = CategoryParentTypeMapper.ParentType.ADAPTER.asRepeated().encodedSizeWithTag(1, categoryParentTypeMapper.getParent_types()) + categoryParentTypeMapper.unknownFields().e();
        if (categoryParentTypeMapper.getSelected_stroke_config() != null) {
            iEncodedSizeWithTag += FloatingProgressButton.StrokeConfig.ADAPTER.encodedSizeWithTag(2, categoryParentTypeMapper.getSelected_stroke_config());
        }
        if (categoryParentTypeMapper.getUnselected_stroke_config() != null) {
            iEncodedSizeWithTag += FloatingProgressButton.StrokeConfig.ADAPTER.encodedSizeWithTag(3, categoryParentTypeMapper.getUnselected_stroke_config());
        }
        if (categoryParentTypeMapper.getContainer_style() != null) {
            iEncodedSizeWithTag += ContainerStyle.ADAPTER.encodedSizeWithTag(4, categoryParentTypeMapper.getContainer_style());
        }
        return categoryParentTypeMapper.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(5, categoryParentTypeMapper.getAnalytics()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CategoryParentTypeMapper categoryParentTypeMapper = (CategoryParentTypeMapper) obj;
        List listM256redactElements = Internal.m256redactElements(categoryParentTypeMapper.getParent_types(), CategoryParentTypeMapper.ParentType.ADAPTER);
        FloatingProgressButton.StrokeConfig selected_stroke_config = categoryParentTypeMapper.getSelected_stroke_config();
        FloatingProgressButton.StrokeConfig strokeConfigRedact = selected_stroke_config != null ? FloatingProgressButton.StrokeConfig.ADAPTER.redact(selected_stroke_config) : null;
        FloatingProgressButton.StrokeConfig unselected_stroke_config = categoryParentTypeMapper.getUnselected_stroke_config();
        FloatingProgressButton.StrokeConfig strokeConfigRedact2 = unselected_stroke_config != null ? FloatingProgressButton.StrokeConfig.ADAPTER.redact(unselected_stroke_config) : null;
        ContainerStyle container_style = categoryParentTypeMapper.getContainer_style();
        ContainerStyle containerStyleRedact = container_style != null ? ContainerStyle.ADAPTER.redact(container_style) : null;
        Analytics analytics = categoryParentTypeMapper.getAnalytics();
        return new CategoryParentTypeMapper(listM256redactElements, strokeConfigRedact, strokeConfigRedact2, containerStyleRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CategoryParentTypeMapper categoryParentTypeMapper = (CategoryParentTypeMapper) obj;
        reverseProtoWriter.writeBytes(categoryParentTypeMapper.unknownFields());
        if (categoryParentTypeMapper.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, categoryParentTypeMapper.getAnalytics());
        }
        if (categoryParentTypeMapper.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, categoryParentTypeMapper.getContainer_style());
        }
        if (categoryParentTypeMapper.getUnselected_stroke_config() != null) {
            FloatingProgressButton.StrokeConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 3, categoryParentTypeMapper.getUnselected_stroke_config());
        }
        if (categoryParentTypeMapper.getSelected_stroke_config() != null) {
            FloatingProgressButton.StrokeConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 2, categoryParentTypeMapper.getSelected_stroke_config());
        }
        CategoryParentTypeMapper.ParentType.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, categoryParentTypeMapper.getParent_types());
    }
}
