package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R&\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/DynamicWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/CreativeTemplateLoadType;", "load_type", "", "creative_template", "", "Lcom/swiggy/gandalf/widgets/v2/CreativeTemplateValue;", "template_values", "template_schema_version", "proto_binding_json", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/CreativeTemplateLoadType;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/CreativeTemplateLoadType;", "getLoad_type", "()Lcom/swiggy/gandalf/widgets/v2/CreativeTemplateLoadType;", "Ljava/lang/String;", "getCreative_template", "()Ljava/lang/String;", "getTemplate_schema_version", "getProto_binding_json", "Ljava/util/Map;", "getTemplate_values", "()Ljava/util/Map;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DynamicWidget extends Message {

    @NotNull
    public static final ProtoAdapter<DynamicWidget> ADAPTER = new c6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DynamicWidget.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "creativeTemplate", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String creative_template;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CreativeTemplateLoadType#ADAPTER", jsonName = "loadType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final CreativeTemplateLoadType load_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "protoBindingJson", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String proto_binding_json;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "templateSchemaVersion", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String template_schema_version;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CreativeTemplateValue#ADAPTER", jsonName = "templateValues", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 2, tag = 3)
    @NotNull
    private final Map<String, CreativeTemplateValue> template_values;

    public /* synthetic */ DynamicWidget(CreativeTemplateLoadType creativeTemplateLoadType, String str, Map map, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? CreativeTemplateLoadType.CREATIVE_TEMPLATE_LOAD_TYPE_INVALID.INSTANCE : creativeTemplateLoadType, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? kotlin.collections.p0.c() : map, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static DynamicWidget a(DynamicWidget dynamicWidget, Map map, ByteString byteString) {
        CreativeTemplateLoadType creativeTemplateLoadType = dynamicWidget.load_type;
        String str = dynamicWidget.creative_template;
        String str2 = dynamicWidget.template_schema_version;
        String str3 = dynamicWidget.proto_binding_json;
        dynamicWidget.getClass();
        return new DynamicWidget(creativeTemplateLoadType, str, map, str2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DynamicWidget)) {
            return false;
        }
        DynamicWidget dynamicWidget = (DynamicWidget) obj;
        return Intrinsics.e(unknownFields(), dynamicWidget.unknownFields()) && Intrinsics.e(this.load_type, dynamicWidget.load_type) && Intrinsics.e(this.creative_template, dynamicWidget.creative_template) && Intrinsics.e(this.template_values, dynamicWidget.template_values) && Intrinsics.e(this.template_schema_version, dynamicWidget.template_schema_version) && Intrinsics.e(this.proto_binding_json, dynamicWidget.proto_binding_json);
    }

    @NotNull
    public final String getCreative_template() {
        return this.creative_template;
    }

    @NotNull
    public final CreativeTemplateLoadType getLoad_type() {
        return this.load_type;
    }

    @NotNull
    public final String getProto_binding_json() {
        return this.proto_binding_json;
    }

    @NotNull
    public final String getTemplate_schema_version() {
        return this.template_schema_version;
    }

    @NotNull
    public final Map<String, CreativeTemplateValue> getTemplate_values() {
        return this.template_values;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.proto_binding_json.hashCode() + defpackage.w.b(androidx.activity.a.d(this.template_values, defpackage.w.b((this.load_type.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37, this.creative_template), 37), 37, this.template_schema_version);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("load_type=" + this.load_type);
        com.google.android.gms.internal.ads.a.v("creative_template=", Internal.sanitize(this.creative_template), arrayList);
        if (!this.template_values.isEmpty()) {
            com.swiggy.assure.v1.x0.A("template_values=", this.template_values, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("template_schema_version=", Internal.sanitize(this.template_schema_version), arrayList);
        com.google.android.gms.internal.ads.a.v("proto_binding_json=", Internal.sanitize(this.proto_binding_json), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "DynamicWidget{", "}", null, 56);
    }

    public DynamicWidget() {
        this(null, null, null, null, null, null, 63, null);
    }

    public DynamicWidget(@NotNull CreativeTemplateLoadType creativeTemplateLoadType, @NotNull String str, @NotNull Map<String, CreativeTemplateValue> map, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.load_type = creativeTemplateLoadType;
        this.creative_template = str;
        this.template_schema_version = str2;
        this.proto_binding_json = str3;
        this.template_values = Internal.immutableCopyOf("template_values", map);
    }
}
