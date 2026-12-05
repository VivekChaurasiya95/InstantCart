package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001e\u001fBQ\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CategoryParentTypeMapper;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/CategoryParentTypeMapper$ParentType;", "parent_types", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$StrokeConfig;", "selected_stroke_config", "unselected_stroke_config", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "container_style", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$StrokeConfig;Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$StrokeConfig;Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$StrokeConfig;", "getSelected_stroke_config", "()Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$StrokeConfig;", "getUnselected_stroke_config", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "getContainer_style", "()Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/util/List;", "getParent_types", "()Ljava/util/List;", "ParentType", "CategoryInfo", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CategoryParentTypeMapper extends Message {

    @NotNull
    public static final ProtoAdapter<CategoryParentTypeMapper> ADAPTER = new m3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CategoryParentTypeMapper.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CategoryParentTypeMapper", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/category_parent_type_mapper.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerStyle#ADAPTER", jsonName = "containerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final ContainerStyle container_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CategoryParentTypeMapper$ParentType#ADAPTER", jsonName = "parentTypes", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<ParentType> parent_types;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FloatingProgressButton$StrokeConfig#ADAPTER", jsonName = "selectedStrokeConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final FloatingProgressButton.StrokeConfig selected_stroke_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FloatingProgressButton$StrokeConfig#ADAPTER", jsonName = "unselectedStrokeConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final FloatingProgressButton.StrokeConfig unselected_stroke_config;

    public CategoryParentTypeMapper(List list, FloatingProgressButton.StrokeConfig strokeConfig, FloatingProgressButton.StrokeConfig strokeConfig2, ContainerStyle containerStyle, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : strokeConfig, (i2 & 4) != 0 ? null : strokeConfig2, (i2 & 8) != 0 ? null : containerStyle, (i2 & 16) != 0 ? null : analytics, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CategoryParentTypeMapper)) {
            return false;
        }
        CategoryParentTypeMapper categoryParentTypeMapper = (CategoryParentTypeMapper) obj;
        return Intrinsics.e(unknownFields(), categoryParentTypeMapper.unknownFields()) && Intrinsics.e(this.parent_types, categoryParentTypeMapper.parent_types) && Intrinsics.e(this.selected_stroke_config, categoryParentTypeMapper.selected_stroke_config) && Intrinsics.e(this.unselected_stroke_config, categoryParentTypeMapper.unselected_stroke_config) && Intrinsics.e(this.container_style, categoryParentTypeMapper.container_style) && Intrinsics.e(this.analytics, categoryParentTypeMapper.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final ContainerStyle getContainer_style() {
        return this.container_style;
    }

    @NotNull
    public final List<ParentType> getParent_types() {
        return this.parent_types;
    }

    public final FloatingProgressButton.StrokeConfig getSelected_stroke_config() {
        return this.selected_stroke_config;
    }

    public final FloatingProgressButton.StrokeConfig getUnselected_stroke_config() {
        return this.unselected_stroke_config;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.parent_types);
        FloatingProgressButton.StrokeConfig strokeConfig = this.selected_stroke_config;
        int iHashCode = (iD + (strokeConfig != null ? strokeConfig.hashCode() : 0)) * 37;
        FloatingProgressButton.StrokeConfig strokeConfig2 = this.unselected_stroke_config;
        int iHashCode2 = (iHashCode + (strokeConfig2 != null ? strokeConfig2.hashCode() : 0)) * 37;
        ContainerStyle containerStyle = this.container_style;
        int iHashCode3 = (iHashCode2 + (containerStyle != null ? containerStyle.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode4 = iHashCode3 + (analytics != null ? analytics.hashCode() : 0);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (!this.parent_types.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("parent_types=", arrayList, this.parent_types);
        }
        FloatingProgressButton.StrokeConfig strokeConfig = this.selected_stroke_config;
        if (strokeConfig != null) {
            arrayList.add("selected_stroke_config=" + strokeConfig);
        }
        FloatingProgressButton.StrokeConfig strokeConfig2 = this.unselected_stroke_config;
        if (strokeConfig2 != null) {
            arrayList.add("unselected_stroke_config=" + strokeConfig2);
        }
        ContainerStyle containerStyle = this.container_style;
        if (containerStyle != null) {
            com.swiggy.assure.v1.x0.x("container_style=", containerStyle, arrayList);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "CategoryParentTypeMapper{", "}", null, 56);
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BS\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CategoryParentTypeMapper$CategoryInfo;", "Lcom/squareup/wire/Message;", "", "", "id", "parent_id", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "name", "image_url", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getParent_id", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getName", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getImage_url", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class CategoryInfo extends Message {

        @NotNull
        public static final ProtoAdapter<CategoryInfo> ADAPTER = new l3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CategoryInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CategoryParentTypeMapper.CategoryInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/category_parent_type_mapper.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final Analytics analytics;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final Cta cta;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String image_url;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final TextInfo name;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "parentId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String parent_id;

        public /* synthetic */ CategoryInfo(String str, String str2, TextInfo textInfo, String str3, Cta cta, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : textInfo, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? null : analytics, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
        }

        public static CategoryInfo a(CategoryInfo categoryInfo, TextInfo textInfo, Cta cta, Analytics analytics, ByteString byteString) {
            String str = categoryInfo.id;
            String str2 = categoryInfo.parent_id;
            String str3 = categoryInfo.image_url;
            categoryInfo.getClass();
            return new CategoryInfo(str, str2, textInfo, str3, cta, analytics, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CategoryInfo)) {
                return false;
            }
            CategoryInfo categoryInfo = (CategoryInfo) obj;
            return Intrinsics.e(unknownFields(), categoryInfo.unknownFields()) && Intrinsics.e(this.id, categoryInfo.id) && Intrinsics.e(this.parent_id, categoryInfo.parent_id) && Intrinsics.e(this.name, categoryInfo.name) && Intrinsics.e(this.image_url, categoryInfo.image_url) && Intrinsics.e(this.cta, categoryInfo.cta) && Intrinsics.e(this.analytics, categoryInfo.analytics);
        }

        public final Analytics getAnalytics() {
            return this.analytics;
        }

        public final Cta getCta() {
            return this.cta;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getImage_url() {
            return this.image_url;
        }

        public final TextInfo getName() {
            return this.name;
        }

        @NotNull
        public final String getParent_id() {
            return this.parent_id;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.parent_id);
            TextInfo textInfo = this.name;
            int iB2 = defpackage.w.b((iB + (textInfo != null ? textInfo.hashCode() : 0)) * 37, 37, this.image_url);
            Cta cta = this.cta;
            int iHashCode = (iB2 + (cta != null ? cta.hashCode() : 0)) * 37;
            Analytics analytics = this.analytics;
            int iHashCode2 = iHashCode + (analytics != null ? analytics.hashCode() : 0);
            this.hashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
            com.google.android.gms.internal.ads.a.v("parent_id=", Internal.sanitize(this.parent_id), arrayList);
            TextInfo textInfo = this.name;
            if (textInfo != null) {
                h.z("name=", textInfo, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("image_url=", Internal.sanitize(this.image_url), arrayList);
            Cta cta = this.cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("cta=", cta, arrayList);
            }
            Analytics analytics = this.analytics;
            if (analytics != null) {
                com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "CategoryInfo{", "}", null, 56);
        }

        public CategoryInfo() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        public CategoryInfo(@NotNull String str, @NotNull String str2, TextInfo textInfo, @NotNull String str3, Cta cta, Analytics analytics, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.id = str;
            this.parent_id = str2;
            this.name = textInfo;
            this.image_url = str3;
            this.cta = cta;
            this.analytics = analytics;
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CategoryParentTypeMapper$ParentType;", "Lcom/squareup/wire/Message;", "", "", "id", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "name", "", "Lcom/swiggy/gandalf/widgets/v2/CategoryParentTypeMapper$CategoryInfo;", in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.CATEGORIES_XP_KEY, "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getName", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/util/List;", "getCategories", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ParentType extends Message {

        @NotNull
        public static final ProtoAdapter<ParentType> ADAPTER = new n3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ParentType.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CategoryParentTypeMapper.ParentType", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/category_parent_type_mapper.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final Analytics analytics;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CategoryParentTypeMapper$CategoryInfo#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
        @NotNull
        private final List<CategoryInfo> categories;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final Cta cta;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String id;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final TextInfo name;

        public ParentType(String str, TextInfo textInfo, List list, Cta cta, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : textInfo, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? null : cta, (i2 & 16) != 0 ? null : analytics, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
        }

        public static ParentType a(ParentType parentType, TextInfo textInfo, List list, Cta cta, Analytics analytics, ByteString byteString) {
            String str = parentType.id;
            parentType.getClass();
            return new ParentType(str, textInfo, list, cta, analytics, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ParentType)) {
                return false;
            }
            ParentType parentType = (ParentType) obj;
            return Intrinsics.e(unknownFields(), parentType.unknownFields()) && Intrinsics.e(this.id, parentType.id) && Intrinsics.e(this.name, parentType.name) && Intrinsics.e(this.categories, parentType.categories) && Intrinsics.e(this.cta, parentType.cta) && Intrinsics.e(this.analytics, parentType.analytics);
        }

        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        public final List<CategoryInfo> getCategories() {
            return this.categories;
        }

        public final Cta getCta() {
            return this.cta;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        public final TextInfo getName() {
            return this.name;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id);
            TextInfo textInfo = this.name;
            int iD = androidx.camera.camera2.internal.l.d((iB + (textInfo != null ? textInfo.hashCode() : 0)) * 37, 37, this.categories);
            Cta cta = this.cta;
            int iHashCode = (iD + (cta != null ? cta.hashCode() : 0)) * 37;
            Analytics analytics = this.analytics;
            int iHashCode2 = iHashCode + (analytics != null ? analytics.hashCode() : 0);
            this.hashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
            TextInfo textInfo = this.name;
            if (textInfo != null) {
                h.z("name=", textInfo, arrayList);
            }
            if (!this.categories.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("categories=", arrayList, this.categories);
            }
            Cta cta = this.cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("cta=", cta, arrayList);
            }
            Analytics analytics = this.analytics;
            if (analytics != null) {
                com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "ParentType{", "}", null, 56);
        }

        public ParentType() {
            this(null, null, null, null, null, null, 63, null);
        }

        public ParentType(@NotNull String str, TextInfo textInfo, @NotNull List<CategoryInfo> list, Cta cta, Analytics analytics, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.id = str;
            this.name = textInfo;
            this.cta = cta;
            this.analytics = analytics;
            this.categories = Internal.immutableCopyOf(in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.CATEGORIES_XP_KEY, list);
        }
    }

    public CategoryParentTypeMapper(@NotNull List<ParentType> list, FloatingProgressButton.StrokeConfig strokeConfig, FloatingProgressButton.StrokeConfig strokeConfig2, ContainerStyle containerStyle, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.selected_stroke_config = strokeConfig;
        this.unselected_stroke_config = strokeConfig2;
        this.container_style = containerStyle;
        this.analytics = analytics;
        this.parent_types = Internal.immutableCopyOf("parent_types", list);
    }

    public CategoryParentTypeMapper() {
        this(null, null, null, null, null, null, 63, null);
    }
}
