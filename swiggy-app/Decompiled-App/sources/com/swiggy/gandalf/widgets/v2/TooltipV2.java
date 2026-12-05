package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B_\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\r\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0016\u001a\u0004\b \u0010\u0018¨\u0006\""}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TooltipV2;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", EntityTileTextContainer.TITLE, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "icon_image", "close_icon", "Lcom/swiggy/gandalf/widgets/v2/TooltipV2$TooltipFrequency;", "frequency", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "header_image", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TooltipV2$TooltipFrequency;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getDescription", "Ljava/lang/String;", "getIcon_image", "()Ljava/lang/String;", "getClose_icon", "Lcom/swiggy/gandalf/widgets/v2/TooltipV2$TooltipFrequency;", "getFrequency", "()Lcom/swiggy/gandalf/widgets/v2/TooltipV2$TooltipFrequency;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getHeader_image", "TooltipFrequency", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TooltipV2 extends Message {

    @NotNull
    public static final ProtoAdapter<TooltipV2> ADAPTER = new vp(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TooltipV2.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TooltipV2", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/tooltipinfo.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "closeIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String close_icon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final TextInfo description;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TooltipV2$TooltipFrequency#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final TooltipFrequency frequency;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "headerImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String header_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String icon_image;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TextInfo title;

    public /* synthetic */ TooltipV2(TextInfo textInfo, TextInfo textInfo2, String str, String str2, TooltipFrequency tooltipFrequency, Analytics analytics, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? null : textInfo2, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? null : tooltipFrequency, (i2 & 32) != 0 ? null : analytics, (i2 & 64) != 0 ? "" : str3, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static TooltipV2 a(TooltipV2 tooltipV2, TextInfo textInfo, TextInfo textInfo2, TooltipFrequency tooltipFrequency, Analytics analytics, ByteString byteString) {
        String str = tooltipV2.icon_image;
        String str2 = tooltipV2.close_icon;
        String str3 = tooltipV2.header_image;
        tooltipV2.getClass();
        return new TooltipV2(textInfo, textInfo2, str, str2, tooltipFrequency, analytics, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TooltipV2)) {
            return false;
        }
        TooltipV2 tooltipV2 = (TooltipV2) obj;
        return Intrinsics.e(unknownFields(), tooltipV2.unknownFields()) && Intrinsics.e(this.title, tooltipV2.title) && Intrinsics.e(this.description, tooltipV2.description) && Intrinsics.e(this.icon_image, tooltipV2.icon_image) && Intrinsics.e(this.close_icon, tooltipV2.close_icon) && Intrinsics.e(this.frequency, tooltipV2.frequency) && Intrinsics.e(this.analytics, tooltipV2.analytics) && Intrinsics.e(this.header_image, tooltipV2.header_image);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getClose_icon() {
        return this.close_icon;
    }

    public final TextInfo getDescription() {
        return this.description;
    }

    public final TooltipFrequency getFrequency() {
        return this.frequency;
    }

    @NotNull
    public final String getHeader_image() {
        return this.header_image;
    }

    @NotNull
    public final String getIcon_image() {
        return this.icon_image;
    }

    public final TextInfo getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TextInfo textInfo = this.title;
        int iHashCode2 = (iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        TextInfo textInfo2 = this.description;
        int iB = defpackage.w.b(defpackage.w.b((iHashCode2 + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37, 37, this.icon_image), 37, this.close_icon);
        TooltipFrequency tooltipFrequency = this.frequency;
        int iHashCode3 = (iB + (tooltipFrequency != null ? tooltipFrequency.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode4 = this.header_image.hashCode() + ((iHashCode3 + (analytics != null ? analytics.hashCode() : 0)) * 37);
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
        TextInfo textInfo = this.title;
        if (textInfo != null) {
            h.z("title=", textInfo, arrayList);
        }
        TextInfo textInfo2 = this.description;
        if (textInfo2 != null) {
            h.z("description=", textInfo2, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("icon_image=", Internal.sanitize(this.icon_image), arrayList);
        com.google.android.gms.internal.ads.a.v("close_icon=", Internal.sanitize(this.close_icon), arrayList);
        TooltipFrequency tooltipFrequency = this.frequency;
        if (tooltipFrequency != null) {
            arrayList.add("frequency=" + tooltipFrequency);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("header_image=", Internal.sanitize(this.header_image), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "TooltipV2{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TooltipV2$TooltipFrequency;", "Lcom/squareup/wire/Message;", "", "", "entity_id", "", "max_count", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "capping_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ILcom/swiggy/gandalf/widgets/v2/FrequencyCapping;Lokio/ByteString;)V", "Ljava/lang/String;", "getEntity_id", "()Ljava/lang/String;", "I", "getMax_count", "()I", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getCapping_info", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class TooltipFrequency extends Message {

        @NotNull
        public static final ProtoAdapter<TooltipFrequency> ADAPTER = new wp(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TooltipFrequency.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TooltipV2.TooltipFrequency", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/tooltipinfo.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCapping#ADAPTER", jsonName = "cappingInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final FrequencyCapping capping_info;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String entity_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", jsonName = "maxCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final int max_count;

        public /* synthetic */ TooltipFrequency(String str, int i2, FrequencyCapping frequencyCapping, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? null : frequencyCapping, (i3 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static TooltipFrequency a(TooltipFrequency tooltipFrequency, FrequencyCapping frequencyCapping, ByteString byteString) {
            String str = tooltipFrequency.entity_id;
            int i2 = tooltipFrequency.max_count;
            tooltipFrequency.getClass();
            return new TooltipFrequency(str, i2, frequencyCapping, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof TooltipFrequency)) {
                return false;
            }
            TooltipFrequency tooltipFrequency = (TooltipFrequency) obj;
            return Intrinsics.e(unknownFields(), tooltipFrequency.unknownFields()) && Intrinsics.e(this.entity_id, tooltipFrequency.entity_id) && this.max_count == tooltipFrequency.max_count && Intrinsics.e(this.capping_info, tooltipFrequency.capping_info);
        }

        public final FrequencyCapping getCapping_info() {
            return this.capping_info;
        }

        @NotNull
        public final String getEntity_id() {
            return this.entity_id;
        }

        public final int getMax_count() {
            return this.max_count;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = androidx.camera.camera2.internal.l.b(this.max_count, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.entity_id), 37);
            FrequencyCapping frequencyCapping = this.capping_info;
            int iHashCode = iB + (frequencyCapping != null ? frequencyCapping.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("entity_id=", Internal.sanitize(this.entity_id), arrayList);
            com.appsflyer.internal.k.q(this.max_count, "max_count=", arrayList);
            FrequencyCapping frequencyCapping = this.capping_info;
            if (frequencyCapping != null) {
                com.appsflyer.internal.k.v("capping_info=", frequencyCapping, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "TooltipFrequency{", "}", null, 56);
        }

        public TooltipFrequency() {
            this(null, 0, null, null, 15, null);
        }

        public TooltipFrequency(@NotNull String str, int i2, FrequencyCapping frequencyCapping, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.entity_id = str;
            this.max_count = i2;
            this.capping_info = frequencyCapping;
        }
    }

    public TooltipV2() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public TooltipV2(TextInfo textInfo, TextInfo textInfo2, @NotNull String str, @NotNull String str2, TooltipFrequency tooltipFrequency, Analytics analytics, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = textInfo;
        this.description = textInfo2;
        this.icon_image = str;
        this.close_icon = str2;
        this.frequency = tooltipFrequency;
        this.analytics = analytics;
        this.header_image = str3;
    }
}
