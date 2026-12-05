package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0012\u0013B-\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BannerCardInfoWithStyle;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/BannerCardInfoWithStyle$BannerCardInfo;", "info", "Lcom/swiggy/gandalf/widgets/v2/BannerStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/BannerStyle;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/BannerStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/BannerStyle;", "Ljava/util/List;", "getInfo", "()Ljava/util/List;", "BannerCardInfo", "Accessibility", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BannerCardInfoWithStyle extends Message {

    @NotNull
    public static final ProtoAdapter<BannerCardInfoWithStyle> ADAPTER = new s0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BannerCardInfoWithStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.BannerCardInfoWithStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/banner_card_info_with_style.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BannerCardInfoWithStyle$BannerCardInfo#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<BannerCardInfo> info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BannerStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 3)
    private final BannerStyle style;

    public BannerCardInfoWithStyle(List list, BannerStyle bannerStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : bannerStyle, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BannerCardInfoWithStyle)) {
            return false;
        }
        BannerCardInfoWithStyle bannerCardInfoWithStyle = (BannerCardInfoWithStyle) obj;
        return Intrinsics.e(unknownFields(), bannerCardInfoWithStyle.unknownFields()) && Intrinsics.e(this.info, bannerCardInfoWithStyle.info) && Intrinsics.e(this.style, bannerCardInfoWithStyle.style);
    }

    @NotNull
    public final List<BannerCardInfo> getInfo() {
        return this.info;
    }

    public final BannerStyle getStyle() {
        return this.style;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.info);
        BannerStyle bannerStyle = this.style;
        int iHashCode = iD + (bannerStyle != null ? bannerStyle.hashCode() : 0);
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
        if (!this.info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("info=", arrayList, this.info);
        }
        BannerStyle bannerStyle = this.style;
        if (bannerStyle != null) {
            arrayList.add("style=" + bannerStyle);
        }
        return CollectionsKt.b0(arrayList, ", ", "BannerCardInfoWithStyle{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BannerCardInfoWithStyle$Accessibility;", "Lcom/squareup/wire/Message;", "", "", "alt_text", "alt_text_cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getAlt_text", "()Ljava/lang/String;", "getAlt_text_cta", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Accessibility extends Message {

        @NotNull
        public static final ProtoAdapter<Accessibility> ADAPTER = new q0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Accessibility.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.BannerCardInfoWithStyle.Accessibility", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/banner_card_info_with_style.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "altText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String alt_text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "altTextCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String alt_text_cta;

        public /* synthetic */ Accessibility(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static Accessibility a(Accessibility accessibility, ByteString byteString) {
            String str = accessibility.alt_text;
            String str2 = accessibility.alt_text_cta;
            accessibility.getClass();
            return new Accessibility(str, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Accessibility)) {
                return false;
            }
            Accessibility accessibility = (Accessibility) obj;
            return Intrinsics.e(unknownFields(), accessibility.unknownFields()) && Intrinsics.e(this.alt_text, accessibility.alt_text) && Intrinsics.e(this.alt_text_cta, accessibility.alt_text_cta);
        }

        @NotNull
        public final String getAlt_text() {
            return this.alt_text;
        }

        @NotNull
        public final String getAlt_text_cta() {
            return this.alt_text_cta;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.alt_text_cta.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.alt_text);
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
            com.google.android.gms.internal.ads.a.v("alt_text=", Internal.sanitize(this.alt_text), arrayList);
            com.google.android.gms.internal.ads.a.v("alt_text_cta=", Internal.sanitize(this.alt_text_cta), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Accessibility{", "}", null, 56);
        }

        public Accessibility() {
            this(null, null, null, 7, null);
        }

        public Accessibility(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.alt_text = str;
            this.alt_text_cta = str2;
        }
    }

    public BannerCardInfoWithStyle(@NotNull List<BannerCardInfo> list, BannerStyle bannerStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.style = bannerStyle;
        this.info = Internal.immutableCopyOf("info", list);
    }

    public BannerCardInfoWithStyle() {
        this(null, null, null, 7, null);
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001By\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b\n\u0010 R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b%\u0010&R\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010'\u0012\u0004\b*\u0010+\u001a\u0004\b(\u0010)R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010,\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BannerCardInfoWithStyle$BannerCardInfo;", "Lcom/squareup/wire/Message;", "", "", "id", "image_id", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "entity_type", "", "is_frequency_capping_enabled", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/BannerCardInfoWithStyle$Accessibility;", "accessibility", "Lcom/swiggy/gandalf/widgets/v2/DynamicInfo;", "dynamic_info", "", "dynamic_info_v2", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;ZLcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/BannerCardInfoWithStyle$Accessibility;Lcom/swiggy/gandalf/widgets/v2/DynamicInfo;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getImage_id", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getEntity_type", "Z", "()Z", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/BannerCardInfoWithStyle$Accessibility;", "getAccessibility", "()Lcom/swiggy/gandalf/widgets/v2/BannerCardInfoWithStyle$Accessibility;", "Lcom/swiggy/gandalf/widgets/v2/DynamicInfo;", "getDynamic_info", "()Lcom/swiggy/gandalf/widgets/v2/DynamicInfo;", "getDynamic_info$annotations", "()V", "Ljava/util/List;", "getDynamic_info_v2", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class BannerCardInfo extends Message {

        @NotNull
        public static final ProtoAdapter<BannerCardInfo> ADAPTER = new r0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BannerCardInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.BannerCardInfoWithStyle.BannerCardInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/banner_card_info_with_style.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BannerCardInfoWithStyle$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        private final Accessibility accessibility;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final Cta action;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final Analytics analytics;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DynamicInfo#ADAPTER", jsonName = "dynamicInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        private final DynamicInfo dynamic_info;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DynamicInfo#ADAPTER", jsonName = "dynamicInfoV2", label = WireField.Label.REPEATED, schemaIndex = 8, tag = 9)
        @NotNull
        private final List<DynamicInfo> dynamic_info_v2;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String entity_type;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String image_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isFrequencyCappingEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final boolean is_frequency_capping_enabled;

        public BannerCardInfo(String str, String str2, Cta cta, String str3, boolean z, Analytics analytics, Accessibility accessibility, DynamicInfo dynamicInfo, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? null : analytics, (i2 & 64) != 0 ? null : accessibility, (i2 & 128) != 0 ? null : dynamicInfo, (i2 & 256) != 0 ? EmptyList.f87280a : list, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
        }

        public static BannerCardInfo a(BannerCardInfo bannerCardInfo, Cta cta, Analytics analytics, Accessibility accessibility, DynamicInfo dynamicInfo, List list, ByteString byteString) {
            String str = bannerCardInfo.id;
            String str2 = bannerCardInfo.image_id;
            String str3 = bannerCardInfo.entity_type;
            boolean z = bannerCardInfo.is_frequency_capping_enabled;
            bannerCardInfo.getClass();
            return new BannerCardInfo(str, str2, cta, str3, z, analytics, accessibility, dynamicInfo, list, byteString);
        }

        @kotlin.d
        public static /* synthetic */ void getDynamic_info$annotations() {
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof BannerCardInfo)) {
                return false;
            }
            BannerCardInfo bannerCardInfo = (BannerCardInfo) obj;
            return Intrinsics.e(unknownFields(), bannerCardInfo.unknownFields()) && Intrinsics.e(this.id, bannerCardInfo.id) && Intrinsics.e(this.image_id, bannerCardInfo.image_id) && Intrinsics.e(this.action, bannerCardInfo.action) && Intrinsics.e(this.entity_type, bannerCardInfo.entity_type) && this.is_frequency_capping_enabled == bannerCardInfo.is_frequency_capping_enabled && Intrinsics.e(this.analytics, bannerCardInfo.analytics) && Intrinsics.e(this.accessibility, bannerCardInfo.accessibility) && Intrinsics.e(this.dynamic_info, bannerCardInfo.dynamic_info) && Intrinsics.e(this.dynamic_info_v2, bannerCardInfo.dynamic_info_v2);
        }

        public final Accessibility getAccessibility() {
            return this.accessibility;
        }

        public final Cta getAction() {
            return this.action;
        }

        public final Analytics getAnalytics() {
            return this.analytics;
        }

        public final DynamicInfo getDynamic_info() {
            return this.dynamic_info;
        }

        @NotNull
        public final List<DynamicInfo> getDynamic_info_v2() {
            return this.dynamic_info_v2;
        }

        @NotNull
        public final String getEntity_type() {
            return this.entity_type;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getImage_id() {
            return this.image_id;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.image_id);
            Cta cta = this.action;
            int iC = defpackage.w.c(defpackage.w.b((iB + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.entity_type), 37, this.is_frequency_capping_enabled);
            Analytics analytics = this.analytics;
            int iHashCode = (iC + (analytics != null ? analytics.hashCode() : 0)) * 37;
            Accessibility accessibility = this.accessibility;
            int iHashCode2 = (iHashCode + (accessibility != null ? accessibility.hashCode() : 0)) * 37;
            DynamicInfo dynamicInfo = this.dynamic_info;
            int iHashCode3 = this.dynamic_info_v2.hashCode() + ((iHashCode2 + (dynamicInfo != null ? dynamicInfo.hashCode() : 0)) * 37);
            this.hashCode = iHashCode3;
            return iHashCode3;
        }

        /* JADX INFO: renamed from: is_frequency_capping_enabled, reason: from getter */
        public final boolean getIs_frequency_capping_enabled() {
            return this.is_frequency_capping_enabled;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
            com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
            Cta cta = this.action;
            if (cta != null) {
                com.appsflyer.internal.k.u("action=", cta, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("entity_type=", Internal.sanitize(this.entity_type), arrayList);
            com.appsflyer.internal.k.y("is_frequency_capping_enabled=", arrayList, this.is_frequency_capping_enabled);
            Analytics analytics = this.analytics;
            if (analytics != null) {
                com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
            }
            Accessibility accessibility = this.accessibility;
            if (accessibility != null) {
                arrayList.add("accessibility=" + accessibility);
            }
            DynamicInfo dynamicInfo = this.dynamic_info;
            if (dynamicInfo != null) {
                arrayList.add("dynamic_info=" + dynamicInfo);
            }
            if (!this.dynamic_info_v2.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("dynamic_info_v2=", arrayList, this.dynamic_info_v2);
            }
            return CollectionsKt.b0(arrayList, ", ", "BannerCardInfo{", "}", null, 56);
        }

        public BannerCardInfo() {
            this(null, null, null, null, false, null, null, null, null, null, 1023, null);
        }

        public BannerCardInfo(@NotNull String str, @NotNull String str2, Cta cta, @NotNull String str3, boolean z, Analytics analytics, Accessibility accessibility, DynamicInfo dynamicInfo, @NotNull List<DynamicInfo> list, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.id = str;
            this.image_id = str2;
            this.action = cta;
            this.entity_type = str3;
            this.is_frequency_capping_enabled = z;
            this.analytics = analytics;
            this.accessibility = accessibility;
            this.dynamic_info = dynamicInfo;
            this.dynamic_info_v2 = Internal.immutableCopyOf("dynamic_info_v2", list);
        }
    }
}
