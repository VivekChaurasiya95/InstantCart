package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BÝ\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0005\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b$\u0010 R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b%\u0010 R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b&\u0010 R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001e\u001a\u0004\b'\u0010 R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010(\u001a\u0004\b+\u0010*R\u001a\u0010\u0014\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b/\u0010 R\u001a\u0010\u0016\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u001e\u001a\u0004\b0\u0010 R\u001a\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b1\u0010 R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00102\u001a\u0004\b3\u00104R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b5\u00104R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b6\u00104R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00102\u001a\u0004\b7\u00104R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u00102\u001a\u0004\b8\u00104¨\u00069"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopupConfig;", "Lcom/squareup/wire/Message;", "", "", "collapse_text", "", "six_expand_text", "consecutive_six_hit_expand_text", "match_hours_expand_text", "time_up_expand_text", "", "animation_duration", "anchor_asset_id", "bottom_strip_asset_id", "slide_out_strip_asset_id", "close_icon_id", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "expanded_text_style", "collapse_text_style", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "anchor_asset_media_type", "overlay_image_id", "timer_text_color", "timer_text_shadow_color", "Lcom/swiggy/gandalf/widgets/v2/DynamicInfoV2;", "dynamic_info_v2", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/CreativeType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getCollapse_text", "()Ljava/lang/String;", "J", "getAnimation_duration", "()J", "getAnchor_asset_id", "getBottom_strip_asset_id", "getSlide_out_strip_asset_id", "getClose_icon_id", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getExpanded_text_style", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getCollapse_text_style", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "getAnchor_asset_media_type", "()Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "getOverlay_image_id", "getTimer_text_color", "getTimer_text_shadow_color", "Ljava/util/List;", "getSix_expand_text", "()Ljava/util/List;", "getConsecutive_six_hit_expand_text", "getMatch_hours_expand_text", "getTime_up_expand_text", "getDynamic_info_v2", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PopupConfig extends Message {

    @NotNull
    public static final ProtoAdapter<PopupConfig> ADAPTER = new ii(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PopupConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.PopupConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/ipl_floaty_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "anchorAssetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String anchor_asset_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CreativeType#ADAPTER", jsonName = "anchorAssetMediaType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final CreativeType anchor_asset_media_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "animationDuration", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final long animation_duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bottomStripAssetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String bottom_strip_asset_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "closeIconId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String close_icon_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "collapseText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String collapse_text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "collapseTextStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final TextInfo collapse_text_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "consecutiveSixHitExpandText", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<String> consecutive_six_hit_expand_text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DynamicInfoV2#ADAPTER", jsonName = "dynamicInfoV2", label = WireField.Label.REPEATED, schemaIndex = 16, tag = 17)
    @NotNull
    private final List<DynamicInfoV2> dynamic_info_v2;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "expandedTextStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final TextInfo expanded_text_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "matchHoursExpandText", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<String> match_hours_expand_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "overlayImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final String overlay_image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "sixExpandText", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<String> six_expand_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "slideOutStripAssetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String slide_out_strip_asset_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "timeUpExpandText", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<String> time_up_expand_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "timerTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    @NotNull
    private final String timer_text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "timerTextShadowColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    @NotNull
    private final String timer_text_shadow_color;

    public PopupConfig(String str, List list, List list2, List list3, List list4, long j2, String str2, String str3, String str4, String str5, TextInfo textInfo, TextInfo textInfo2, CreativeType creativeType, String str6, String str7, String str8, List list5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? EmptyList.f87280a : list2, (i2 & 8) != 0 ? EmptyList.f87280a : list3, (i2 & 16) != 0 ? EmptyList.f87280a : list4, (i2 & 32) != 0 ? 0L : j2, (i2 & 64) != 0 ? "" : str2, (i2 & 128) != 0 ? "" : str3, (i2 & 256) != 0 ? "" : str4, (i2 & 512) != 0 ? "" : str5, (i2 & 1024) != 0 ? null : textInfo, (i2 & Barcode.FORMAT_PDF417) == 0 ? textInfo2 : null, (i2 & 4096) != 0 ? CreativeType.CREATIVE_TYPE_INVALID.INSTANCE : creativeType, (i2 & 8192) != 0 ? "" : str6, (i2 & 16384) != 0 ? "" : str7, (i2 & MessageValidator.MAX_MESSAGE_LEN) == 0 ? str8 : "", (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? EmptyList.f87280a : list5, (i2 & 131072) != 0 ? ByteString.f88811d : byteString);
    }

    public static PopupConfig a(PopupConfig popupConfig, TextInfo textInfo, TextInfo textInfo2, List list, ByteString byteString) {
        String str = popupConfig.collapse_text;
        List<String> list2 = popupConfig.six_expand_text;
        List<String> list3 = popupConfig.consecutive_six_hit_expand_text;
        List<String> list4 = popupConfig.match_hours_expand_text;
        List<String> list5 = popupConfig.time_up_expand_text;
        long j2 = popupConfig.animation_duration;
        String str2 = popupConfig.anchor_asset_id;
        String str3 = popupConfig.bottom_strip_asset_id;
        String str4 = popupConfig.slide_out_strip_asset_id;
        String str5 = popupConfig.close_icon_id;
        CreativeType creativeType = popupConfig.anchor_asset_media_type;
        String str6 = popupConfig.overlay_image_id;
        String str7 = popupConfig.timer_text_color;
        String str8 = popupConfig.timer_text_shadow_color;
        popupConfig.getClass();
        return new PopupConfig(str, list2, list3, list4, list5, j2, str2, str3, str4, str5, textInfo, textInfo2, creativeType, str6, str7, str8, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PopupConfig)) {
            return false;
        }
        PopupConfig popupConfig = (PopupConfig) obj;
        return Intrinsics.e(unknownFields(), popupConfig.unknownFields()) && Intrinsics.e(this.collapse_text, popupConfig.collapse_text) && Intrinsics.e(this.six_expand_text, popupConfig.six_expand_text) && Intrinsics.e(this.consecutive_six_hit_expand_text, popupConfig.consecutive_six_hit_expand_text) && Intrinsics.e(this.match_hours_expand_text, popupConfig.match_hours_expand_text) && Intrinsics.e(this.time_up_expand_text, popupConfig.time_up_expand_text) && this.animation_duration == popupConfig.animation_duration && Intrinsics.e(this.anchor_asset_id, popupConfig.anchor_asset_id) && Intrinsics.e(this.bottom_strip_asset_id, popupConfig.bottom_strip_asset_id) && Intrinsics.e(this.slide_out_strip_asset_id, popupConfig.slide_out_strip_asset_id) && Intrinsics.e(this.close_icon_id, popupConfig.close_icon_id) && Intrinsics.e(this.expanded_text_style, popupConfig.expanded_text_style) && Intrinsics.e(this.collapse_text_style, popupConfig.collapse_text_style) && Intrinsics.e(this.anchor_asset_media_type, popupConfig.anchor_asset_media_type) && Intrinsics.e(this.overlay_image_id, popupConfig.overlay_image_id) && Intrinsics.e(this.timer_text_color, popupConfig.timer_text_color) && Intrinsics.e(this.timer_text_shadow_color, popupConfig.timer_text_shadow_color) && Intrinsics.e(this.dynamic_info_v2, popupConfig.dynamic_info_v2);
    }

    @NotNull
    public final String getAnchor_asset_id() {
        return this.anchor_asset_id;
    }

    @NotNull
    public final CreativeType getAnchor_asset_media_type() {
        return this.anchor_asset_media_type;
    }

    public final long getAnimation_duration() {
        return this.animation_duration;
    }

    @NotNull
    public final String getBottom_strip_asset_id() {
        return this.bottom_strip_asset_id;
    }

    @NotNull
    public final String getClose_icon_id() {
        return this.close_icon_id;
    }

    @NotNull
    public final String getCollapse_text() {
        return this.collapse_text;
    }

    public final TextInfo getCollapse_text_style() {
        return this.collapse_text_style;
    }

    @NotNull
    public final List<String> getConsecutive_six_hit_expand_text() {
        return this.consecutive_six_hit_expand_text;
    }

    @NotNull
    public final List<DynamicInfoV2> getDynamic_info_v2() {
        return this.dynamic_info_v2;
    }

    public final TextInfo getExpanded_text_style() {
        return this.expanded_text_style;
    }

    @NotNull
    public final List<String> getMatch_hours_expand_text() {
        return this.match_hours_expand_text;
    }

    @NotNull
    public final String getOverlay_image_id() {
        return this.overlay_image_id;
    }

    @NotNull
    public final List<String> getSix_expand_text() {
        return this.six_expand_text;
    }

    @NotNull
    public final String getSlide_out_strip_asset_id() {
        return this.slide_out_strip_asset_id;
    }

    @NotNull
    public final List<String> getTime_up_expand_text() {
        return this.time_up_expand_text;
    }

    @NotNull
    public final String getTimer_text_color() {
        return this.timer_text_color;
    }

    @NotNull
    public final String getTimer_text_shadow_color() {
        return this.timer_text_shadow_color;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.collapse_text), 37, this.six_expand_text), 37, this.consecutive_six_hit_expand_text), 37, this.match_hours_expand_text), 37, this.time_up_expand_text), 37, this.animation_duration), 37, this.anchor_asset_id), 37, this.bottom_strip_asset_id), 37, this.slide_out_strip_asset_id), 37, this.close_icon_id);
        TextInfo textInfo = this.expanded_text_style;
        int iHashCode = (iB + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        TextInfo textInfo2 = this.collapse_text_style;
        int iHashCode2 = this.dynamic_info_v2.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b((this.anchor_asset_media_type.hashCode() + ((iHashCode + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37)) * 37, 37, this.overlay_image_id), 37, this.timer_text_color), 37, this.timer_text_shadow_color);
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
        com.google.android.gms.internal.ads.a.v("collapse_text=", Internal.sanitize(this.collapse_text), arrayList);
        if (!this.six_expand_text.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("six_expand_text=", Internal.sanitize(this.six_expand_text), arrayList);
        }
        if (!this.consecutive_six_hit_expand_text.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("consecutive_six_hit_expand_text=", Internal.sanitize(this.consecutive_six_hit_expand_text), arrayList);
        }
        if (!this.match_hours_expand_text.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("match_hours_expand_text=", Internal.sanitize(this.match_hours_expand_text), arrayList);
        }
        if (!this.time_up_expand_text.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("time_up_expand_text=", Internal.sanitize(this.time_up_expand_text), arrayList);
        }
        com.google.android.gms.internal.ads.a.o(this.animation_duration, "animation_duration=", arrayList);
        com.google.android.gms.internal.ads.a.v("anchor_asset_id=", Internal.sanitize(this.anchor_asset_id), arrayList);
        com.google.android.gms.internal.ads.a.v("bottom_strip_asset_id=", Internal.sanitize(this.bottom_strip_asset_id), arrayList);
        com.google.android.gms.internal.ads.a.v("slide_out_strip_asset_id=", Internal.sanitize(this.slide_out_strip_asset_id), arrayList);
        com.google.android.gms.internal.ads.a.v("close_icon_id=", Internal.sanitize(this.close_icon_id), arrayList);
        TextInfo textInfo = this.expanded_text_style;
        if (textInfo != null) {
            h.z("expanded_text_style=", textInfo, arrayList);
        }
        TextInfo textInfo2 = this.collapse_text_style;
        if (textInfo2 != null) {
            h.z("collapse_text_style=", textInfo2, arrayList);
        }
        arrayList.add("anchor_asset_media_type=" + this.anchor_asset_media_type);
        com.google.android.gms.internal.ads.a.v("overlay_image_id=", Internal.sanitize(this.overlay_image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("timer_text_color=", Internal.sanitize(this.timer_text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("timer_text_shadow_color=", Internal.sanitize(this.timer_text_shadow_color), arrayList);
        if (!this.dynamic_info_v2.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("dynamic_info_v2=", arrayList, this.dynamic_info_v2);
        }
        return CollectionsKt.b0(arrayList, ", ", "PopupConfig{", "}", null, 56);
    }

    public PopupConfig() {
        this(null, null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
    }

    public PopupConfig(@NotNull String str, @NotNull List<String> list, @NotNull List<String> list2, @NotNull List<String> list3, @NotNull List<String> list4, long j2, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, TextInfo textInfo, TextInfo textInfo2, @NotNull CreativeType creativeType, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull List<DynamicInfoV2> list5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.collapse_text = str;
        this.animation_duration = j2;
        this.anchor_asset_id = str2;
        this.bottom_strip_asset_id = str3;
        this.slide_out_strip_asset_id = str4;
        this.close_icon_id = str5;
        this.expanded_text_style = textInfo;
        this.collapse_text_style = textInfo2;
        this.anchor_asset_media_type = creativeType;
        this.overlay_image_id = str6;
        this.timer_text_color = str7;
        this.timer_text_shadow_color = str8;
        this.six_expand_text = Internal.immutableCopyOf("six_expand_text", list);
        this.consecutive_six_hit_expand_text = Internal.immutableCopyOf("consecutive_six_hit_expand_text", list2);
        this.match_hours_expand_text = Internal.immutableCopyOf("match_hours_expand_text", list3);
        this.time_up_expand_text = Internal.immutableCopyOf("time_up_expand_text", list4);
        this.dynamic_info_v2 = Internal.immutableCopyOf("dynamic_info_v2", list5);
    }
}
