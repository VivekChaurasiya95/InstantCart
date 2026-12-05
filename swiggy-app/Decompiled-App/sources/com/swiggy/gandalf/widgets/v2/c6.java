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
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c6 extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f26821a;

    public c6(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.gandalf.widgets.v2.DynamicWidget", syntax, (Object) null, "swiggy/gandalf/widgets/v2/dynamic_creative_info_card.proto");
        this.f26821a = LazyKt.lazy(new com.swiggy.android.dw.schema.properties.a8(11));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CreativeTemplateLoadType creativeTemplateLoadTypeDecode = CreativeTemplateLoadType.CREATIVE_TEMPLATE_LOAD_TYPE_INVALID.INSTANCE;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        while (true) {
            CreativeTemplateLoadType creativeTemplateLoadType = creativeTemplateLoadTypeDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new DynamicWidget(creativeTemplateLoadType, strDecode, linkedHashMap, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag == 1) {
                    try {
                        creativeTemplateLoadTypeDecode = CreativeTemplateLoadType.ADAPTER.decode(protoReader);
                        break;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                } else if (iNextTag == 2) {
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                } else if (iNextTag == 3) {
                    linkedHashMap.putAll((Map) ((ProtoAdapter) this.f26821a.getF87262a()).decode(protoReader));
                } else if (iNextTag == 4) {
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                } else if (iNextTag != 5) {
                    protoReader.readUnknownField(iNextTag);
                } else {
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DynamicWidget dynamicWidget = (DynamicWidget) obj;
        if (!Intrinsics.e(dynamicWidget.getLoad_type(), CreativeTemplateLoadType.CREATIVE_TEMPLATE_LOAD_TYPE_INVALID.INSTANCE)) {
            CreativeTemplateLoadType.ADAPTER.encodeWithTag(protoWriter, 1, dynamicWidget.getLoad_type());
        }
        if (!Intrinsics.e(dynamicWidget.getCreative_template(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, dynamicWidget.getCreative_template());
        }
        ((ProtoAdapter) this.f26821a.getF87262a()).encodeWithTag(protoWriter, 3, dynamicWidget.getTemplate_values());
        if (!Intrinsics.e(dynamicWidget.getTemplate_schema_version(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, dynamicWidget.getTemplate_schema_version());
        }
        if (!Intrinsics.e(dynamicWidget.getProto_binding_json(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, dynamicWidget.getProto_binding_json());
        }
        protoWriter.writeBytes(dynamicWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DynamicWidget dynamicWidget = (DynamicWidget) obj;
        int iE = dynamicWidget.unknownFields().e();
        if (!Intrinsics.e(dynamicWidget.getLoad_type(), CreativeTemplateLoadType.CREATIVE_TEMPLATE_LOAD_TYPE_INVALID.INSTANCE)) {
            iE += CreativeTemplateLoadType.ADAPTER.encodedSizeWithTag(1, dynamicWidget.getLoad_type());
        }
        if (!Intrinsics.e(dynamicWidget.getCreative_template(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, dynamicWidget.getCreative_template());
        }
        int iEncodedSizeWithTag = ((ProtoAdapter) this.f26821a.getF87262a()).encodedSizeWithTag(3, dynamicWidget.getTemplate_values()) + iE;
        if (!Intrinsics.e(dynamicWidget.getTemplate_schema_version(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(4, dynamicWidget.getTemplate_schema_version());
        }
        return !Intrinsics.e(dynamicWidget.getProto_binding_json(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, dynamicWidget.getProto_binding_json()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DynamicWidget dynamicWidget = (DynamicWidget) obj;
        return DynamicWidget.a(dynamicWidget, Internal.m257redactElements(dynamicWidget.getTemplate_values(), CreativeTemplateValue.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DynamicWidget dynamicWidget = (DynamicWidget) obj;
        reverseProtoWriter.writeBytes(dynamicWidget.unknownFields());
        if (!Intrinsics.e(dynamicWidget.getProto_binding_json(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, dynamicWidget.getProto_binding_json());
        }
        if (!Intrinsics.e(dynamicWidget.getTemplate_schema_version(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, dynamicWidget.getTemplate_schema_version());
        }
        ((ProtoAdapter) this.f26821a.getF87262a()).encodeWithTag(reverseProtoWriter, 3, dynamicWidget.getTemplate_values());
        if (!Intrinsics.e(dynamicWidget.getCreative_template(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, dynamicWidget.getCreative_template());
        }
        if (Intrinsics.e(dynamicWidget.getLoad_type(), CreativeTemplateLoadType.CREATIVE_TEMPLATE_LOAD_TYPE_INVALID.INSTANCE)) {
            return;
        }
        CreativeTemplateLoadType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, dynamicWidget.getLoad_type());
    }
}
