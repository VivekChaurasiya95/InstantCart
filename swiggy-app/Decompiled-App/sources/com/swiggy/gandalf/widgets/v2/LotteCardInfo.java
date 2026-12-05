package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002'(Bq\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0015\u001a\u0004\b#\u0010\u0017R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b\u000f\u0010%R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b&\u0010\u0017¨\u0006)"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo;", "Lcom/squareup/wire/Message;", "", "", "id", "lotte_url", "Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo$LotteStyle;", "lotte_style", "thumbnail", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "accessibility", "entity_type", "", "is_frequency_capping_enabled", "lotte_fallback", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo$LotteStyle;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;Ljava/lang/String;ZLjava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getLotte_url", "Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo$LotteStyle;", "getLotte_style", "()Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo$LotteStyle;", "getThumbnail", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getAccessibility", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getEntity_type", "Z", "()Z", "getLotte_fallback", "LotteStyle", "LotteRepeatMode", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LotteCardInfo extends Message {

    @NotNull
    public static final ProtoAdapter<LotteCardInfo> ADAPTER = new ld(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LotteCardInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.LotteCardInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/super_v3.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final ImageInfoLayoutCard.Accessibility accessibility;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String entity_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isFrequencyCappingEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final boolean is_frequency_capping_enabled;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lotteFallback", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String lotte_fallback;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteCardInfo$LotteStyle#ADAPTER", jsonName = "lotteStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final LotteStyle lotte_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lotteUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String lotte_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String thumbnail;

    public /* synthetic */ LotteCardInfo(String str, String str2, LotteStyle lotteStyle, String str3, Analytics analytics, ImageInfoLayoutCard.Accessibility accessibility, String str4, boolean z, String str5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : lotteStyle, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? null : analytics, (i2 & 32) != 0 ? null : accessibility, (i2 & 64) != 0 ? "" : str4, (i2 & 128) != 0 ? false : z, (i2 & 256) != 0 ? "" : str5, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static LotteCardInfo a(LotteCardInfo lotteCardInfo, LotteStyle lotteStyle, Analytics analytics, ImageInfoLayoutCard.Accessibility accessibility, ByteString byteString) {
        String str = lotteCardInfo.id;
        String str2 = lotteCardInfo.lotte_url;
        String str3 = lotteCardInfo.thumbnail;
        String str4 = lotteCardInfo.entity_type;
        boolean z = lotteCardInfo.is_frequency_capping_enabled;
        String str5 = lotteCardInfo.lotte_fallback;
        lotteCardInfo.getClass();
        return new LotteCardInfo(str, str2, lotteStyle, str3, analytics, accessibility, str4, z, str5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LotteCardInfo)) {
            return false;
        }
        LotteCardInfo lotteCardInfo = (LotteCardInfo) obj;
        return Intrinsics.e(unknownFields(), lotteCardInfo.unknownFields()) && Intrinsics.e(this.id, lotteCardInfo.id) && Intrinsics.e(this.lotte_url, lotteCardInfo.lotte_url) && Intrinsics.e(this.lotte_style, lotteCardInfo.lotte_style) && Intrinsics.e(this.thumbnail, lotteCardInfo.thumbnail) && Intrinsics.e(this.analytics, lotteCardInfo.analytics) && Intrinsics.e(this.accessibility, lotteCardInfo.accessibility) && Intrinsics.e(this.entity_type, lotteCardInfo.entity_type) && this.is_frequency_capping_enabled == lotteCardInfo.is_frequency_capping_enabled && Intrinsics.e(this.lotte_fallback, lotteCardInfo.lotte_fallback);
    }

    public final ImageInfoLayoutCard.Accessibility getAccessibility() {
        return this.accessibility;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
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
    public final String getLotte_fallback() {
        return this.lotte_fallback;
    }

    public final LotteStyle getLotte_style() {
        return this.lotte_style;
    }

    @NotNull
    public final String getLotte_url() {
        return this.lotte_url;
    }

    @NotNull
    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.lotte_url);
        LotteStyle lotteStyle = this.lotte_style;
        int iB2 = defpackage.w.b((iB + (lotteStyle != null ? lotteStyle.hashCode() : 0)) * 37, 37, this.thumbnail);
        Analytics analytics = this.analytics;
        int iHashCode = (iB2 + (analytics != null ? analytics.hashCode() : 0)) * 37;
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        int iHashCode2 = this.lotte_fallback.hashCode() + defpackage.w.c(defpackage.w.b((iHashCode + (accessibility != null ? accessibility.hashCode() : 0)) * 37, 37, this.entity_type), 37, this.is_frequency_capping_enabled);
        this.hashCode = iHashCode2;
        return iHashCode2;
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
        com.google.android.gms.internal.ads.a.v("lotte_url=", Internal.sanitize(this.lotte_url), arrayList);
        LotteStyle lotteStyle = this.lotte_style;
        if (lotteStyle != null) {
            arrayList.add("lotte_style=" + lotteStyle);
        }
        com.google.android.gms.internal.ads.a.v("thumbnail=", Internal.sanitize(this.thumbnail), arrayList);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        if (accessibility != null) {
            h.y("accessibility=", accessibility, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("entity_type=", Internal.sanitize(this.entity_type), arrayList);
        com.appsflyer.internal.k.y("is_frequency_capping_enabled=", arrayList, this.is_frequency_capping_enabled);
        com.google.android.gms.internal.ads.a.v("lotte_fallback=", Internal.sanitize(this.lotte_fallback), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "LotteCardInfo{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo$LotteRepeatMode;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "LOTTE_REPEAT_MODE_INVALID", "LOTTE_REPEAT_MODE_REVERSE", "LOTTE_REPEAT_MODE_RESTART", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo$LotteRepeatMode$LOTTE_REPEAT_MODE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo$LotteRepeatMode$LOTTE_REPEAT_MODE_RESTART;", "Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo$LotteRepeatMode$LOTTE_REPEAT_MODE_REVERSE;", "Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo$LotteRepeatMode$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class LotteRepeatMode implements WireEnum {

        @NotNull
        public static final ProtoAdapter<LotteRepeatMode> ADAPTER = new md(kotlin.jvm.internal.q.a(LotteRepeatMode.class), Syntax.PROTO_3, LOTTE_REPEAT_MODE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26760a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo$LotteRepeatMode$LOTTE_REPEAT_MODE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo$LotteRepeatMode;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class LOTTE_REPEAT_MODE_INVALID extends LotteRepeatMode {

            @NotNull
            public static final LOTTE_REPEAT_MODE_INVALID INSTANCE = new LOTTE_REPEAT_MODE_INVALID();

            private LOTTE_REPEAT_MODE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LOTTE_REPEAT_MODE_INVALID);
            }

            public final int hashCode() {
                return 1693311715;
            }

            public final String toString() {
                return "LOTTE_REPEAT_MODE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo$LotteRepeatMode$LOTTE_REPEAT_MODE_RESTART;", "Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo$LotteRepeatMode;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class LOTTE_REPEAT_MODE_RESTART extends LotteRepeatMode {

            @NotNull
            public static final LOTTE_REPEAT_MODE_RESTART INSTANCE = new LOTTE_REPEAT_MODE_RESTART();

            private LOTTE_REPEAT_MODE_RESTART() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LOTTE_REPEAT_MODE_RESTART);
            }

            public final int hashCode() {
                return 831033083;
            }

            public final String toString() {
                return "LOTTE_REPEAT_MODE_RESTART";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo$LotteRepeatMode$LOTTE_REPEAT_MODE_REVERSE;", "Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo$LotteRepeatMode;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class LOTTE_REPEAT_MODE_REVERSE extends LotteRepeatMode {

            @NotNull
            public static final LOTTE_REPEAT_MODE_REVERSE INSTANCE = new LOTTE_REPEAT_MODE_REVERSE();

            private LOTTE_REPEAT_MODE_REVERSE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LOTTE_REPEAT_MODE_REVERSE);
            }

            public final int hashCode() {
                return 833373134;
            }

            public final String toString() {
                return "LOTTE_REPEAT_MODE_REVERSE";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo$LotteRepeatMode$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo$LotteRepeatMode;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends LotteRepeatMode {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.gandalf.widgets.v2.LotteCardInfo.LotteRepeatMode, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26871a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private LotteRepeatMode(int i2) {
            this.f26760a = i2;
        }

        @NotNull
        public static final LotteRepeatMode fromValue(int i2) {
            if (i2 == 0) {
                return LOTTE_REPEAT_MODE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : LOTTE_REPEAT_MODE_RESTART.INSTANCE;
            }
            return LOTTE_REPEAT_MODE_REVERSE.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26871a() {
            return this.f26760a;
        }

        public /* synthetic */ LotteRepeatMode(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo$LotteStyle;", "Lcom/squareup/wire/Message;", "", "", "repeat_count", "Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo$LotteRepeatMode;", "repeat_mode", "Lokio/ByteString;", "unknownFields", "<init>", "(JLcom/swiggy/gandalf/widgets/v2/LotteCardInfo$LotteRepeatMode;Lokio/ByteString;)V", "J", "getRepeat_count", "()J", "Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo$LotteRepeatMode;", "getRepeat_mode", "()Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo$LotteRepeatMode;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class LotteStyle extends Message {

        @NotNull
        public static final ProtoAdapter<LotteStyle> ADAPTER = new nd(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LotteStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.LotteCardInfo.LotteStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/super_v3.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "repeatCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final long repeat_count;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteCardInfo$LotteRepeatMode#ADAPTER", jsonName = "repeatMode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final LotteRepeatMode repeat_mode;

        public /* synthetic */ LotteStyle(long j2, LotteRepeatMode lotteRepeatMode, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? LotteRepeatMode.LOTTE_REPEAT_MODE_INVALID.INSTANCE : lotteRepeatMode, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static LotteStyle a(LotteStyle lotteStyle, ByteString byteString) {
            long j2 = lotteStyle.repeat_count;
            LotteRepeatMode lotteRepeatMode = lotteStyle.repeat_mode;
            lotteStyle.getClass();
            return new LotteStyle(j2, lotteRepeatMode, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof LotteStyle)) {
                return false;
            }
            LotteStyle lotteStyle = (LotteStyle) obj;
            return Intrinsics.e(unknownFields(), lotteStyle.unknownFields()) && this.repeat_count == lotteStyle.repeat_count && Intrinsics.e(this.repeat_mode, lotteStyle.repeat_mode);
        }

        public final long getRepeat_count() {
            return this.repeat_count;
        }

        @NotNull
        public final LotteRepeatMode getRepeat_mode() {
            return this.repeat_mode;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.repeat_mode.hashCode() + androidx.camera.camera2.internal.l.c(unknownFields().hashCode() * 37, 37, this.repeat_count);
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
            com.google.android.gms.internal.ads.a.o(this.repeat_count, "repeat_count=", arrayList);
            arrayList.add("repeat_mode=" + this.repeat_mode);
            return CollectionsKt.b0(arrayList, ", ", "LotteStyle{", "}", null, 56);
        }

        public LotteStyle() {
            this(0L, null, null, 7, null);
        }

        public LotteStyle(long j2, @NotNull LotteRepeatMode lotteRepeatMode, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.repeat_count = j2;
            this.repeat_mode = lotteRepeatMode;
        }
    }

    public LotteCardInfo() {
        this(null, null, null, null, null, null, null, false, null, null, 1023, null);
    }

    public LotteCardInfo(@NotNull String str, @NotNull String str2, LotteStyle lotteStyle, @NotNull String str3, Analytics analytics, ImageInfoLayoutCard.Accessibility accessibility, @NotNull String str4, boolean z, @NotNull String str5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.lotte_url = str2;
        this.lotte_style = lotteStyle;
        this.thumbnail = str3;
        this.analytics = analytics;
        this.accessibility = accessibility;
        this.entity_type = str4;
        this.is_frequency_capping_enabled = z;
        this.lotte_fallback = str5;
    }
}
