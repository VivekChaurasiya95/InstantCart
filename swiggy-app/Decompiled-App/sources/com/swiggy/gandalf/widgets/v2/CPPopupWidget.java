package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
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
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b5\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\tKLMNOPQRSBµ\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d\u0012\b\b\u0002\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b$\u0010%R \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010&\u0012\u0004\b)\u0010*\u001a\u0004\b'\u0010(R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010.\u001a\u0004\b/\u00100R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b1\u0010%R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00102\u001a\u0004\b3\u00104R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00105\u001a\u0004\b6\u00107R\u001a\u0010\u0014\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00108\u001a\u0004\b9\u0010:R\u001a\u0010\u0016\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010;\u001a\u0004\b<\u0010=R\u001a\u0010\u0018\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010\u0019\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010>\u001a\u0004\bA\u0010@R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010\u001c\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010>\u001a\u0004\b\u001c\u0010@R\u001a\u0010\u001e\u001a\u00020\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010E\u001a\u0004\bF\u0010GR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010H\u001a\u0004\bI\u0010J¨\u0006T"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget;", "Lcom/squareup/wire/Message;", "", "", "id", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition;", "position", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "scroll_config", "", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$MultiTypeCreative;", "info", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CPPopupFrequencyCapping;", "cp_popup_frequency_capping", "background_colour", "", "auto_close_time", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BLInfo;", "bl_info", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType;", "banner_type", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize;", "card_size", "", "disabled_business_line_check", "disabled_frequency_capping", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CrossButtonInfo;", "cross_button_info", "is_sticky", "", "aspect_ratio", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition;Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CPPopupFrequencyCapping;Ljava/lang/String;ILcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BLInfo;Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType;Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize;ZZLcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CrossButtonInfo;ZFLokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition;", "getPosition", "()Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition;", "getPosition$annotations", "()V", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "getScroll_config", "()Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CPPopupFrequencyCapping;", "getCp_popup_frequency_capping", "()Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CPPopupFrequencyCapping;", "getBackground_colour", "I", "getAuto_close_time", "()I", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BLInfo;", "getBl_info", "()Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BLInfo;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType;", "getBanner_type", "()Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize;", "getCard_size", "()Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize;", "Z", "getDisabled_business_line_check", "()Z", "getDisabled_frequency_capping", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CrossButtonInfo;", "getCross_button_info", "()Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CrossButtonInfo;", "F", "getAspect_ratio", "()F", "Ljava/util/List;", "getInfo", "()Ljava/util/List;", "MultiTypeCreative", "RenderableInfo", "TextStyle", "BLInfo", "CPPopupFrequencyCapping", "CrossButtonInfo", "BannerType", "ActionScrollToWidget", "CardSize", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CPPopupWidget extends Message {

    @NotNull
    public static final ProtoAdapter<CPPopupWidget> ADAPTER = new m2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CPPopupWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CPPopupWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/cp_popup.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "aspectRatio", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final float aspect_ratio;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "autoCloseTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final int auto_close_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String background_colour;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CPPopupWidget$BannerType#ADAPTER", jsonName = "bannerType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final BannerType banner_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CPPopupWidget$BLInfo#ADAPTER", jsonName = "blInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final BLInfo bl_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CPPopupWidget$CardSize#ADAPTER", jsonName = "cardSize", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final CardSize card_size;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CPPopupWidget$CPPopupFrequencyCapping#ADAPTER", jsonName = "cpPopupFrequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final CPPopupFrequencyCapping cp_popup_frequency_capping;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CPPopupWidget$CrossButtonInfo#ADAPTER", jsonName = "crossButtonInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final CrossButtonInfo cross_button_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "disabledBusinessLineCheck", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final boolean disabled_business_line_check;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "disabledFrequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final boolean disabled_frequency_capping;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CPPopupWidget$MultiTypeCreative#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<MultiTypeCreative> info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isSticky", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final boolean is_sticky;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PopUpWidget$CrossButtonPosition#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final PopUpWidget.CrossButtonPosition position;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$AutoScrollConfig#ADAPTER", jsonName = "scrollConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Layout.AutoScrollConfig scroll_config;

    public CPPopupWidget(String str, PopUpWidget.CrossButtonPosition crossButtonPosition, Layout.AutoScrollConfig autoScrollConfig, List list, CPPopupFrequencyCapping cPPopupFrequencyCapping, String str2, int i2, BLInfo bLInfo, BannerType bannerType, CardSize cardSize, boolean z, boolean z2, CrossButtonInfo crossButtonInfo, boolean z3, float f2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_INVALID.INSTANCE : crossButtonPosition, (i3 & 4) != 0 ? null : autoScrollConfig, (i3 & 8) != 0 ? EmptyList.f87280a : list, (i3 & 16) != 0 ? null : cPPopupFrequencyCapping, (i3 & 32) == 0 ? str2 : "", (i3 & 64) != 0 ? 0 : i2, (i3 & 128) != 0 ? null : bLInfo, (i3 & 256) != 0 ? BannerType.BANNER_TYPE_INVALID.INSTANCE : bannerType, (i3 & 512) != 0 ? CardSize.CARD_SIZE_INVALID.INSTANCE : cardSize, (i3 & 1024) != 0 ? false : z, (i3 & Barcode.FORMAT_PDF417) != 0 ? false : z2, (i3 & 4096) == 0 ? crossButtonInfo : null, (i3 & 8192) == 0 ? z3 : false, (i3 & 16384) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i3 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? ByteString.f88811d : byteString);
    }

    public static CPPopupWidget a(CPPopupWidget cPPopupWidget, Layout.AutoScrollConfig autoScrollConfig, List list, CPPopupFrequencyCapping cPPopupFrequencyCapping, BLInfo bLInfo, CrossButtonInfo crossButtonInfo, ByteString byteString) {
        String str = cPPopupWidget.id;
        PopUpWidget.CrossButtonPosition crossButtonPosition = cPPopupWidget.position;
        String str2 = cPPopupWidget.background_colour;
        int i2 = cPPopupWidget.auto_close_time;
        BannerType bannerType = cPPopupWidget.banner_type;
        CardSize cardSize = cPPopupWidget.card_size;
        boolean z = cPPopupWidget.disabled_business_line_check;
        boolean z2 = cPPopupWidget.disabled_frequency_capping;
        boolean z3 = cPPopupWidget.is_sticky;
        float f2 = cPPopupWidget.aspect_ratio;
        cPPopupWidget.getClass();
        return new CPPopupWidget(str, crossButtonPosition, autoScrollConfig, list, cPPopupFrequencyCapping, str2, i2, bLInfo, bannerType, cardSize, z, z2, crossButtonInfo, z3, f2, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getPosition$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CPPopupWidget)) {
            return false;
        }
        CPPopupWidget cPPopupWidget = (CPPopupWidget) obj;
        return Intrinsics.e(unknownFields(), cPPopupWidget.unknownFields()) && Intrinsics.e(this.id, cPPopupWidget.id) && Intrinsics.e(this.position, cPPopupWidget.position) && Intrinsics.e(this.scroll_config, cPPopupWidget.scroll_config) && Intrinsics.e(this.info, cPPopupWidget.info) && Intrinsics.e(this.cp_popup_frequency_capping, cPPopupWidget.cp_popup_frequency_capping) && Intrinsics.e(this.background_colour, cPPopupWidget.background_colour) && this.auto_close_time == cPPopupWidget.auto_close_time && Intrinsics.e(this.bl_info, cPPopupWidget.bl_info) && Intrinsics.e(this.banner_type, cPPopupWidget.banner_type) && Intrinsics.e(this.card_size, cPPopupWidget.card_size) && this.disabled_business_line_check == cPPopupWidget.disabled_business_line_check && this.disabled_frequency_capping == cPPopupWidget.disabled_frequency_capping && Intrinsics.e(this.cross_button_info, cPPopupWidget.cross_button_info) && this.is_sticky == cPPopupWidget.is_sticky && this.aspect_ratio == cPPopupWidget.aspect_ratio;
    }

    public final float getAspect_ratio() {
        return this.aspect_ratio;
    }

    public final int getAuto_close_time() {
        return this.auto_close_time;
    }

    @NotNull
    public final String getBackground_colour() {
        return this.background_colour;
    }

    @NotNull
    public final BannerType getBanner_type() {
        return this.banner_type;
    }

    public final BLInfo getBl_info() {
        return this.bl_info;
    }

    @NotNull
    public final CardSize getCard_size() {
        return this.card_size;
    }

    public final CPPopupFrequencyCapping getCp_popup_frequency_capping() {
        return this.cp_popup_frequency_capping;
    }

    public final CrossButtonInfo getCross_button_info() {
        return this.cross_button_info;
    }

    public final boolean getDisabled_business_line_check() {
        return this.disabled_business_line_check;
    }

    public final boolean getDisabled_frequency_capping() {
        return this.disabled_frequency_capping;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<MultiTypeCreative> getInfo() {
        return this.info;
    }

    @NotNull
    public final PopUpWidget.CrossButtonPosition getPosition() {
        return this.position;
    }

    public final Layout.AutoScrollConfig getScroll_config() {
        return this.scroll_config;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.position.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id)) * 37;
        Layout.AutoScrollConfig autoScrollConfig = this.scroll_config;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode + (autoScrollConfig != null ? autoScrollConfig.hashCode() : 0)) * 37, 37, this.info);
        CPPopupFrequencyCapping cPPopupFrequencyCapping = this.cp_popup_frequency_capping;
        int iB = androidx.camera.camera2.internal.l.b(this.auto_close_time, defpackage.w.b((iD + (cPPopupFrequencyCapping != null ? cPPopupFrequencyCapping.hashCode() : 0)) * 37, 37, this.background_colour), 37);
        BLInfo bLInfo = this.bl_info;
        int iC = defpackage.w.c(defpackage.w.c((this.card_size.hashCode() + ((this.banner_type.hashCode() + ((iB + (bLInfo != null ? bLInfo.hashCode() : 0)) * 37)) * 37)) * 37, 37, this.disabled_business_line_check), 37, this.disabled_frequency_capping);
        CrossButtonInfo crossButtonInfo = this.cross_button_info;
        int iHashCode2 = Float.hashCode(this.aspect_ratio) + defpackage.w.c((iC + (crossButtonInfo != null ? crossButtonInfo.hashCode() : 0)) * 37, 37, this.is_sticky);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    /* JADX INFO: renamed from: is_sticky, reason: from getter */
    public final boolean getIs_sticky() {
        return this.is_sticky;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        arrayList.add("position=" + this.position);
        Layout.AutoScrollConfig autoScrollConfig = this.scroll_config;
        if (autoScrollConfig != null) {
            arrayList.add("scroll_config=" + autoScrollConfig);
        }
        if (!this.info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("info=", arrayList, this.info);
        }
        CPPopupFrequencyCapping cPPopupFrequencyCapping = this.cp_popup_frequency_capping;
        if (cPPopupFrequencyCapping != null) {
            arrayList.add("cp_popup_frequency_capping=" + cPPopupFrequencyCapping);
        }
        com.google.android.gms.internal.ads.a.v("background_colour=", Internal.sanitize(this.background_colour), arrayList);
        com.appsflyer.internal.k.q(this.auto_close_time, "auto_close_time=", arrayList);
        BLInfo bLInfo = this.bl_info;
        if (bLInfo != null) {
            arrayList.add("bl_info=" + bLInfo);
        }
        arrayList.add("banner_type=" + this.banner_type);
        arrayList.add("card_size=" + this.card_size);
        com.appsflyer.internal.k.y("disabled_business_line_check=", arrayList, this.disabled_business_line_check);
        com.appsflyer.internal.k.y("disabled_frequency_capping=", arrayList, this.disabled_frequency_capping);
        CrossButtonInfo crossButtonInfo = this.cross_button_info;
        if (crossButtonInfo != null) {
            arrayList.add("cross_button_info=" + crossButtonInfo);
        }
        com.appsflyer.internal.k.y("is_sticky=", arrayList, this.is_sticky);
        com.google.android.gms.internal.ads.a.p("aspect_ratio=", this.aspect_ratio, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "CPPopupWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$ActionScrollToWidget;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ACTION_SCROLL_TO_WIDGET_INVALID", "ACTION_SCROLL_TO_WIDGET_HABIT_FORMING", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$ActionScrollToWidget$ACTION_SCROLL_TO_WIDGET_HABIT_FORMING;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$ActionScrollToWidget$ACTION_SCROLL_TO_WIDGET_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$ActionScrollToWidget$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class ActionScrollToWidget implements WireEnum {

        @NotNull
        public static final ProtoAdapter<ActionScrollToWidget> ADAPTER = new h2(kotlin.jvm.internal.q.a(ActionScrollToWidget.class), Syntax.PROTO_3, ACTION_SCROLL_TO_WIDGET_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26694a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$ActionScrollToWidget$ACTION_SCROLL_TO_WIDGET_HABIT_FORMING;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$ActionScrollToWidget;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ACTION_SCROLL_TO_WIDGET_HABIT_FORMING extends ActionScrollToWidget {

            @NotNull
            public static final ACTION_SCROLL_TO_WIDGET_HABIT_FORMING INSTANCE = new ACTION_SCROLL_TO_WIDGET_HABIT_FORMING();

            private ACTION_SCROLL_TO_WIDGET_HABIT_FORMING() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ACTION_SCROLL_TO_WIDGET_HABIT_FORMING);
            }

            public final int hashCode() {
                return -682784011;
            }

            public final String toString() {
                return "ACTION_SCROLL_TO_WIDGET_HABIT_FORMING";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$ActionScrollToWidget$ACTION_SCROLL_TO_WIDGET_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$ActionScrollToWidget;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ACTION_SCROLL_TO_WIDGET_INVALID extends ActionScrollToWidget {

            @NotNull
            public static final ACTION_SCROLL_TO_WIDGET_INVALID INSTANCE = new ACTION_SCROLL_TO_WIDGET_INVALID();

            private ACTION_SCROLL_TO_WIDGET_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ACTION_SCROLL_TO_WIDGET_INVALID);
            }

            public final int hashCode() {
                return 1359285689;
            }

            public final String toString() {
                return "ACTION_SCROLL_TO_WIDGET_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$ActionScrollToWidget$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$ActionScrollToWidget;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends ActionScrollToWidget {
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

            @Override // com.swiggy.gandalf.widgets.v2.CPPopupWidget.ActionScrollToWidget, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26696a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private ActionScrollToWidget(int i2) {
            this.f26694a = i2;
        }

        @NotNull
        public static final ActionScrollToWidget fromValue(int i2) {
            if (i2 != 0) {
                return i2 != 1 ? new Unrecognized(i2) : ACTION_SCROLL_TO_WIDGET_HABIT_FORMING.INSTANCE;
            }
            return ACTION_SCROLL_TO_WIDGET_INVALID.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26696a() {
            return this.f26694a;
        }

        public /* synthetic */ ActionScrollToWidget(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\n\u0006\u0007\b\t\n\u000b\f\r\u000e\u000fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\t\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "BANNER_TYPE_INVALID", "BANNER_TYPE_DEFAULT", "BANNER_TYPE_OFFER_BUNDLE", "BANNER_TYPE_SWIGGY_LITE", "BANNER_TYPE_CHURN_MANAGEMENT", "BANNER_TYPE_HABIT_FORMING", "BANNER_TYPE_BG_LOTTIE", "BANNER_TYPE_BG_IMAGE", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType$BANNER_TYPE_BG_IMAGE;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType$BANNER_TYPE_BG_LOTTIE;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType$BANNER_TYPE_CHURN_MANAGEMENT;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType$BANNER_TYPE_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType$BANNER_TYPE_HABIT_FORMING;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType$BANNER_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType$BANNER_TYPE_OFFER_BUNDLE;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType$BANNER_TYPE_SWIGGY_LITE;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class BannerType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<BannerType> ADAPTER = new j2(kotlin.jvm.internal.q.a(BannerType.class), Syntax.PROTO_3, BANNER_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26695a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType$BANNER_TYPE_BG_IMAGE;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BANNER_TYPE_BG_IMAGE extends BannerType {

            @NotNull
            public static final BANNER_TYPE_BG_IMAGE INSTANCE = new BANNER_TYPE_BG_IMAGE();

            private BANNER_TYPE_BG_IMAGE() {
                super(7, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BANNER_TYPE_BG_IMAGE);
            }

            public final int hashCode() {
                return -71721779;
            }

            public final String toString() {
                return "BANNER_TYPE_BG_IMAGE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType$BANNER_TYPE_BG_LOTTIE;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BANNER_TYPE_BG_LOTTIE extends BannerType {

            @NotNull
            public static final BANNER_TYPE_BG_LOTTIE INSTANCE = new BANNER_TYPE_BG_LOTTIE();

            private BANNER_TYPE_BG_LOTTIE() {
                super(6, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BANNER_TYPE_BG_LOTTIE);
            }

            public final int hashCode() {
                return -2135061939;
            }

            public final String toString() {
                return "BANNER_TYPE_BG_LOTTIE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType$BANNER_TYPE_CHURN_MANAGEMENT;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BANNER_TYPE_CHURN_MANAGEMENT extends BannerType {

            @NotNull
            public static final BANNER_TYPE_CHURN_MANAGEMENT INSTANCE = new BANNER_TYPE_CHURN_MANAGEMENT();

            private BANNER_TYPE_CHURN_MANAGEMENT() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BANNER_TYPE_CHURN_MANAGEMENT);
            }

            public final int hashCode() {
                return -505949278;
            }

            public final String toString() {
                return "BANNER_TYPE_CHURN_MANAGEMENT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType$BANNER_TYPE_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BANNER_TYPE_DEFAULT extends BannerType {

            @NotNull
            public static final BANNER_TYPE_DEFAULT INSTANCE = new BANNER_TYPE_DEFAULT();

            private BANNER_TYPE_DEFAULT() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BANNER_TYPE_DEFAULT);
            }

            public final int hashCode() {
                return 1692117141;
            }

            public final String toString() {
                return "BANNER_TYPE_DEFAULT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType$BANNER_TYPE_HABIT_FORMING;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BANNER_TYPE_HABIT_FORMING extends BannerType {

            @NotNull
            public static final BANNER_TYPE_HABIT_FORMING INSTANCE = new BANNER_TYPE_HABIT_FORMING();

            private BANNER_TYPE_HABIT_FORMING() {
                super(5, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BANNER_TYPE_HABIT_FORMING);
            }

            public final int hashCode() {
                return -1479701497;
            }

            public final String toString() {
                return "BANNER_TYPE_HABIT_FORMING";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType$BANNER_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BANNER_TYPE_INVALID extends BannerType {

            @NotNull
            public static final BANNER_TYPE_INVALID INSTANCE = new BANNER_TYPE_INVALID();

            private BANNER_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BANNER_TYPE_INVALID);
            }

            public final int hashCode() {
                return 2107098187;
            }

            public final String toString() {
                return "BANNER_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType$BANNER_TYPE_OFFER_BUNDLE;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BANNER_TYPE_OFFER_BUNDLE extends BannerType {

            @NotNull
            public static final BANNER_TYPE_OFFER_BUNDLE INSTANCE = new BANNER_TYPE_OFFER_BUNDLE();

            private BANNER_TYPE_OFFER_BUNDLE() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BANNER_TYPE_OFFER_BUNDLE);
            }

            public final int hashCode() {
                return -292166159;
            }

            public final String toString() {
                return "BANNER_TYPE_OFFER_BUNDLE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType$BANNER_TYPE_SWIGGY_LITE;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BANNER_TYPE_SWIGGY_LITE extends BannerType {

            @NotNull
            public static final BANNER_TYPE_SWIGGY_LITE INSTANCE = new BANNER_TYPE_SWIGGY_LITE();

            private BANNER_TYPE_SWIGGY_LITE() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BANNER_TYPE_SWIGGY_LITE);
            }

            public final int hashCode() {
                return 200706957;
            }

            public final String toString() {
                return "BANNER_TYPE_SWIGGY_LITE";
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static BannerType a(int i2) {
                switch (i2) {
                    case 0:
                        return BANNER_TYPE_INVALID.INSTANCE;
                    case 1:
                        return BANNER_TYPE_DEFAULT.INSTANCE;
                    case 2:
                        return BANNER_TYPE_OFFER_BUNDLE.INSTANCE;
                    case 3:
                        return BANNER_TYPE_SWIGGY_LITE.INSTANCE;
                    case 4:
                        return BANNER_TYPE_CHURN_MANAGEMENT.INSTANCE;
                    case 5:
                        return BANNER_TYPE_HABIT_FORMING.INSTANCE;
                    case 6:
                        return BANNER_TYPE_BG_LOTTIE.INSTANCE;
                    case 7:
                        return BANNER_TYPE_BG_IMAGE.INSTANCE;
                    default:
                        return new Unrecognized(i2);
                }
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BannerType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends BannerType {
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

            @Override // com.swiggy.gandalf.widgets.v2.CPPopupWidget.BannerType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26696a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private BannerType(int i2) {
            this.f26695a = i2;
        }

        @NotNull
        public static final BannerType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26696a() {
            return this.f26695a;
        }

        public /* synthetic */ BannerType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "CARD_SIZE_INVALID", "CARD_SIZE_DEFAULT", "CARD_SIZE_SMALL", "CARD_SIZE_MEDIUM", "CARD_SIZE_LARGE", "CARD_SIZE_EXTRA_SMALL", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize$CARD_SIZE_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize$CARD_SIZE_EXTRA_SMALL;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize$CARD_SIZE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize$CARD_SIZE_LARGE;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize$CARD_SIZE_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize$CARD_SIZE_SMALL;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class CardSize implements WireEnum {

        @NotNull
        public static final ProtoAdapter<CardSize> ADAPTER = new l2(kotlin.jvm.internal.q.a(CardSize.class), Syntax.PROTO_3, CARD_SIZE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26696a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize$CARD_SIZE_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CARD_SIZE_DEFAULT extends CardSize {

            @NotNull
            public static final CARD_SIZE_DEFAULT INSTANCE = new CARD_SIZE_DEFAULT();

            private CARD_SIZE_DEFAULT() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CARD_SIZE_DEFAULT);
            }

            public final int hashCode() {
                return -379811869;
            }

            public final String toString() {
                return "CARD_SIZE_DEFAULT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize$CARD_SIZE_EXTRA_SMALL;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CARD_SIZE_EXTRA_SMALL extends CardSize {

            @NotNull
            public static final CARD_SIZE_EXTRA_SMALL INSTANCE = new CARD_SIZE_EXTRA_SMALL();

            private CARD_SIZE_EXTRA_SMALL() {
                super(5, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CARD_SIZE_EXTRA_SMALL);
            }

            public final int hashCode() {
                return 214916250;
            }

            public final String toString() {
                return "CARD_SIZE_EXTRA_SMALL";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize$CARD_SIZE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CARD_SIZE_INVALID extends CardSize {

            @NotNull
            public static final CARD_SIZE_INVALID INSTANCE = new CARD_SIZE_INVALID();

            private CARD_SIZE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CARD_SIZE_INVALID);
            }

            public final int hashCode() {
                return 35169177;
            }

            public final String toString() {
                return "CARD_SIZE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize$CARD_SIZE_LARGE;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CARD_SIZE_LARGE extends CardSize {

            @NotNull
            public static final CARD_SIZE_LARGE INSTANCE = new CARD_SIZE_LARGE();

            private CARD_SIZE_LARGE() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CARD_SIZE_LARGE);
            }

            public final int hashCode() {
                return -1812106915;
            }

            public final String toString() {
                return "CARD_SIZE_LARGE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize$CARD_SIZE_MEDIUM;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CARD_SIZE_MEDIUM extends CardSize {

            @NotNull
            public static final CARD_SIZE_MEDIUM INSTANCE = new CARD_SIZE_MEDIUM();

            private CARD_SIZE_MEDIUM() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CARD_SIZE_MEDIUM);
            }

            public final int hashCode() {
                return -308830861;
            }

            public final String toString() {
                return "CARD_SIZE_MEDIUM";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize$CARD_SIZE_SMALL;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CARD_SIZE_SMALL extends CardSize {

            @NotNull
            public static final CARD_SIZE_SMALL INSTANCE = new CARD_SIZE_SMALL();

            private CARD_SIZE_SMALL() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CARD_SIZE_SMALL);
            }

            public final int hashCode() {
                return -1805300951;
            }

            public final String toString() {
                return "CARD_SIZE_SMALL";
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static CardSize a(int i2) {
                if (i2 == 0) {
                    return CARD_SIZE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return CARD_SIZE_DEFAULT.INSTANCE;
                }
                if (i2 == 2) {
                    return CARD_SIZE_SMALL.INSTANCE;
                }
                if (i2 == 3) {
                    return CARD_SIZE_MEDIUM.INSTANCE;
                }
                if (i2 != 4) {
                    return i2 != 5 ? new Unrecognized(i2) : CARD_SIZE_EXTRA_SMALL.INSTANCE;
                }
                return CARD_SIZE_LARGE.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CardSize;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends CardSize {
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

            @Override // com.swiggy.gandalf.widgets.v2.CPPopupWidget.CardSize, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26696a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private CardSize(int i2) {
            this.f26696a = i2;
        }

        @NotNull
        public static final CardSize fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26696a() {
            return this.f26696a;
        }

        public /* synthetic */ CardSize(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$TextStyle;", "Lcom/squareup/wire/Message;", "", "", "text_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText_color", "()Ljava/lang/String;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class TextStyle extends Message {

        @NotNull
        public static final ProtoAdapter<TextStyle> ADAPTER = new q2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TextStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CPPopupWidget.TextStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/cp_popup.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String text_color;

        public /* synthetic */ TextStyle(String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public static TextStyle a(TextStyle textStyle, ByteString byteString) {
            String str = textStyle.text_color;
            textStyle.getClass();
            return new TextStyle(str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof TextStyle)) {
                return false;
            }
            TextStyle textStyle = (TextStyle) obj;
            return Intrinsics.e(unknownFields(), textStyle.unknownFields()) && Intrinsics.e(this.text_color, textStyle.text_color);
        }

        @NotNull
        public final String getText_color() {
            return this.text_color;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.text_color.hashCode() + (unknownFields().hashCode() * 37);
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
            com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "TextStyle{", "}", null, 56);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public TextStyle() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public TextStyle(@NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text_color = str;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CPPopupFrequencyCapping;", "Lcom/squareup/wire/Message;", "", "", "frequency", "duration_days", "Lokio/ByteString;", "unknownFields", "<init>", "(IILokio/ByteString;)V", "I", "getFrequency", "()I", "getDuration_days", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class CPPopupFrequencyCapping extends Message {

        @NotNull
        public static final ProtoAdapter<CPPopupFrequencyCapping> ADAPTER = new k2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CPPopupFrequencyCapping.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CPPopupWidget.CPPopupFrequencyCapping", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/cp_popup.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "durationDays", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final int duration_days;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final int frequency;

        public /* synthetic */ CPPopupFrequencyCapping(int i2, int i3, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3, (i4 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static CPPopupFrequencyCapping a(CPPopupFrequencyCapping cPPopupFrequencyCapping, ByteString byteString) {
            int i2 = cPPopupFrequencyCapping.frequency;
            int i3 = cPPopupFrequencyCapping.duration_days;
            cPPopupFrequencyCapping.getClass();
            return new CPPopupFrequencyCapping(i2, i3, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CPPopupFrequencyCapping)) {
                return false;
            }
            CPPopupFrequencyCapping cPPopupFrequencyCapping = (CPPopupFrequencyCapping) obj;
            return Intrinsics.e(unknownFields(), cPPopupFrequencyCapping.unknownFields()) && this.frequency == cPPopupFrequencyCapping.frequency && this.duration_days == cPPopupFrequencyCapping.duration_days;
        }

        public final int getDuration_days() {
            return this.duration_days;
        }

        public final int getFrequency() {
            return this.frequency;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = Integer.hashCode(this.duration_days) + androidx.camera.camera2.internal.l.b(this.frequency, unknownFields().hashCode() * 37, 37);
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
            com.appsflyer.internal.k.q(this.frequency, "frequency=", arrayList);
            com.appsflyer.internal.k.q(this.duration_days, "duration_days=", arrayList);
            return CollectionsKt.b0(arrayList, ", ", "CPPopupFrequencyCapping{", "}", null, 56);
        }

        public CPPopupFrequencyCapping() {
            this(0, 0, null, 7, null);
        }

        public CPPopupFrequencyCapping(int i2, int i3, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.frequency = i2;
            this.duration_days = i3;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$RenderableInfo;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$TextStyle;", "text_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$TextStyle;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$TextStyle;", "getText_style", "()Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$TextStyle;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class RenderableInfo extends Message {

        @NotNull
        public static final ProtoAdapter<RenderableInfo> ADAPTER = new p2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RenderableInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CPPopupWidget.RenderableInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/cp_popup.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String text;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CPPopupWidget$TextStyle#ADAPTER", jsonName = "textStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final TextStyle text_style;

        public /* synthetic */ RenderableInfo(String str, TextStyle textStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : textStyle, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static RenderableInfo a(RenderableInfo renderableInfo, TextStyle textStyle, ByteString byteString) {
            String str = renderableInfo.text;
            renderableInfo.getClass();
            return new RenderableInfo(str, textStyle, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RenderableInfo)) {
                return false;
            }
            RenderableInfo renderableInfo = (RenderableInfo) obj;
            return Intrinsics.e(unknownFields(), renderableInfo.unknownFields()) && Intrinsics.e(this.text, renderableInfo.text) && Intrinsics.e(this.text_style, renderableInfo.text_style);
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        public final TextStyle getText_style() {
            return this.text_style;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text);
            TextStyle textStyle = this.text_style;
            int iHashCode = iB + (textStyle != null ? textStyle.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
            TextStyle textStyle = this.text_style;
            if (textStyle != null) {
                arrayList.add("text_style=" + textStyle);
            }
            return CollectionsKt.b0(arrayList, ", ", "RenderableInfo{", "}", null, 56);
        }

        public RenderableInfo() {
            this(null, null, null, 7, null);
        }

        public RenderableInfo(@NotNull String str, TextStyle textStyle, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text = str;
            this.text_style = textStyle;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$BLInfo;", "Lcom/squareup/wire/Message;", "", "", "bl_id", "icon_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getBl_id", "()Ljava/lang/String;", "getIcon_id", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class BLInfo extends Message {

        @NotNull
        public static final ProtoAdapter<BLInfo> ADAPTER = new i2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BLInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CPPopupWidget.BLInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/cp_popup.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "blId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String bl_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String icon_id;

        public /* synthetic */ BLInfo(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static BLInfo a(BLInfo bLInfo, ByteString byteString) {
            String str = bLInfo.bl_id;
            String str2 = bLInfo.icon_id;
            bLInfo.getClass();
            return new BLInfo(str, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof BLInfo)) {
                return false;
            }
            BLInfo bLInfo = (BLInfo) obj;
            return Intrinsics.e(unknownFields(), bLInfo.unknownFields()) && Intrinsics.e(this.bl_id, bLInfo.bl_id) && Intrinsics.e(this.icon_id, bLInfo.icon_id);
        }

        @NotNull
        public final String getBl_id() {
            return this.bl_id;
        }

        @NotNull
        public final String getIcon_id() {
            return this.icon_id;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.icon_id.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.bl_id);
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
            com.google.android.gms.internal.ads.a.v("bl_id=", Internal.sanitize(this.bl_id), arrayList);
            com.google.android.gms.internal.ads.a.v("icon_id=", Internal.sanitize(this.icon_id), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "BLInfo{", "}", null, 56);
        }

        public BLInfo() {
            this(null, null, null, 7, null);
        }

        public BLInfo(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.bl_id = str;
            this.icon_id = str2;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BE\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$CrossButtonInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition;", "position", "", "creative_id", "", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "Lcom/swiggy/gandalf/widgets/v2/Padding;", "padding", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition;Ljava/lang/String;IILcom/swiggy/gandalf/widgets/v2/Padding;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition;", "getPosition", "()Lcom/swiggy/gandalf/widgets/v2/PopUpWidget$CrossButtonPosition;", "Ljava/lang/String;", "getCreative_id", "()Ljava/lang/String;", "I", "getWidth", "()I", "getHeight", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getPadding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class CrossButtonInfo extends Message {

        @NotNull
        public static final ProtoAdapter<CrossButtonInfo> ADAPTER = new n2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CrossButtonInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CPPopupWidget.CrossButtonInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/cp_popup.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "creativeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String creative_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final int height;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final Padding padding;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PopUpWidget$CrossButtonPosition#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final PopUpWidget.CrossButtonPosition position;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final int width;

        public /* synthetic */ CrossButtonInfo(PopUpWidget.CrossButtonPosition crossButtonPosition, String str, int i2, int i3, Padding padding, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_INVALID.INSTANCE : crossButtonPosition, (i4 & 2) != 0 ? "" : str, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3, (i4 & 16) != 0 ? null : padding, (i4 & 32) != 0 ? ByteString.f88811d : byteString);
        }

        public static CrossButtonInfo a(CrossButtonInfo crossButtonInfo, Padding padding, ByteString byteString) {
            PopUpWidget.CrossButtonPosition crossButtonPosition = crossButtonInfo.position;
            String str = crossButtonInfo.creative_id;
            int i2 = crossButtonInfo.width;
            int i3 = crossButtonInfo.height;
            crossButtonInfo.getClass();
            return new CrossButtonInfo(crossButtonPosition, str, i2, i3, padding, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CrossButtonInfo)) {
                return false;
            }
            CrossButtonInfo crossButtonInfo = (CrossButtonInfo) obj;
            return Intrinsics.e(unknownFields(), crossButtonInfo.unknownFields()) && Intrinsics.e(this.position, crossButtonInfo.position) && Intrinsics.e(this.creative_id, crossButtonInfo.creative_id) && this.width == crossButtonInfo.width && this.height == crossButtonInfo.height && Intrinsics.e(this.padding, crossButtonInfo.padding);
        }

        @NotNull
        public final String getCreative_id() {
            return this.creative_id;
        }

        public final int getHeight() {
            return this.height;
        }

        public final Padding getPadding() {
            return this.padding;
        }

        @NotNull
        public final PopUpWidget.CrossButtonPosition getPosition() {
            return this.position;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = androidx.camera.camera2.internal.l.b(this.height, androidx.camera.camera2.internal.l.b(this.width, defpackage.w.b((this.position.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37, this.creative_id), 37), 37);
            Padding padding = this.padding;
            int iHashCode = iB + (padding != null ? padding.hashCode() : 0);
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
            arrayList.add("position=" + this.position);
            com.google.android.gms.internal.ads.a.v("creative_id=", Internal.sanitize(this.creative_id), arrayList);
            com.appsflyer.internal.k.q(this.width, "width=", arrayList);
            com.appsflyer.internal.k.q(this.height, "height=", arrayList);
            Padding padding = this.padding;
            if (padding != null) {
                com.swiggy.assure.v1.x0.z("padding=", padding, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "CrossButtonInfo{", "}", null, 56);
        }

        public CrossButtonInfo() {
            this(null, null, 0, 0, null, null, 63, null);
        }

        public CrossButtonInfo(@NotNull PopUpWidget.CrossButtonPosition crossButtonPosition, @NotNull String str, int i2, int i3, Padding padding, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.position = crossButtonPosition;
            this.creative_id = str;
            this.width = i2;
            this.height = i3;
            this.padding = padding;
        }
    }

    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b)\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bµ\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\t\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b)\u0010*R\"\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\"\u0012\u0004\b,\u0010-\u001a\u0004\b+\u0010$R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010.\u001a\u0004\b/\u00100R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00101\u001a\u0004\b2\u00103R\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001f\u001a\u0004\b4\u0010!R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00105\u001a\u0004\b6\u00107R\u001a\u0010\u0016\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00108\u001a\u0004\b9\u0010:R\u001a\u0010\u0017\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00108\u001a\u0004\b;\u0010:R\"\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010<\u0012\u0004\b?\u0010-\u001a\u0004\b=\u0010>R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010@\u001a\u0004\bA\u0010BR \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010@\u001a\u0004\bC\u0010B¨\u0006D"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$MultiTypeCreative;", "Lcom/squareup/wire/Message;", "", "", "creative_id", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$RenderableInfo;", "greeting_text", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "", "renderable_info", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "creative_type", "top_text", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$ActionScrollToWidget;", "action_scroll_to_widget", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "top_text_v2", "background_image", "Lcom/swiggy/gandalf/widgets/v2/Shimmer;", "shimmer", "", ComposeSessionReplayConstants.CSS.HEIGHT, ComposeSessionReplayConstants.CSS.WIDTH, "Lcom/swiggy/gandalf/widgets/v2/DynamicInfoV2;", "dynamic_info", "dynamic_info_v2", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$RenderableInfo;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/CreativeType;Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$RenderableInfo;Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$ActionScrollToWidget;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Shimmer;IILcom/swiggy/gandalf/widgets/v2/DynamicInfoV2;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getCreative_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$RenderableInfo;", "getGreeting_text", "()Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$RenderableInfo;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "getCreative_type", "()Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "getTop_text", "getTop_text$annotations", "()V", "Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$ActionScrollToWidget;", "getAction_scroll_to_widget", "()Lcom/swiggy/gandalf/widgets/v2/CPPopupWidget$ActionScrollToWidget;", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTop_text_v2", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getBackground_image", "Lcom/swiggy/gandalf/widgets/v2/Shimmer;", "getShimmer", "()Lcom/swiggy/gandalf/widgets/v2/Shimmer;", "I", "getHeight", "()I", "getWidth", "Lcom/swiggy/gandalf/widgets/v2/DynamicInfoV2;", "getDynamic_info", "()Lcom/swiggy/gandalf/widgets/v2/DynamicInfoV2;", "getDynamic_info$annotations", "Ljava/util/List;", "getRenderable_info", "()Ljava/util/List;", "getDynamic_info_v2", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class MultiTypeCreative extends Message {

        @NotNull
        public static final ProtoAdapter<MultiTypeCreative> ADAPTER = new o2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MultiTypeCreative.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CPPopupWidget.MultiTypeCreative", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/cp_popup.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final Cta action;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CPPopupWidget$ActionScrollToWidget#ADAPTER", jsonName = "actionScrollToWidget", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        @NotNull
        private final ActionScrollToWidget action_scroll_to_widget;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
        @NotNull
        private final String background_image;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "creativeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String creative_id;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CreativeType#ADAPTER", jsonName = "creativeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final CreativeType creative_type;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DynamicInfoV2#ADAPTER", jsonName = "dynamicInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
        private final DynamicInfoV2 dynamic_info;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DynamicInfoV2#ADAPTER", jsonName = "dynamicInfoV2", label = WireField.Label.REPEATED, schemaIndex = 13, tag = 14)
        @NotNull
        private final List<DynamicInfoV2> dynamic_info_v2;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CPPopupWidget$RenderableInfo#ADAPTER", jsonName = "greetingText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final RenderableInfo greeting_text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
        private final int height;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CPPopupWidget$RenderableInfo#ADAPTER", jsonName = "renderableInfo", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
        @NotNull
        private final List<RenderableInfo> renderable_info;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Shimmer#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
        private final Shimmer shimmer;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CPPopupWidget$RenderableInfo#ADAPTER", jsonName = "topText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final RenderableInfo top_text;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "topTextV2", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        private final TextInfo top_text_v2;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
        private final int width;

        public MultiTypeCreative(String str, RenderableInfo renderableInfo, Cta cta, List list, CreativeType creativeType, RenderableInfo renderableInfo2, ActionScrollToWidget actionScrollToWidget, TextInfo textInfo, String str2, Shimmer shimmer, int i2, int i3, DynamicInfoV2 dynamicInfoV2, List list2, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? null : renderableInfo, (i4 & 4) != 0 ? null : cta, (i4 & 8) != 0 ? EmptyList.f87280a : list, (i4 & 16) != 0 ? CreativeType.CREATIVE_TYPE_INVALID.INSTANCE : creativeType, (i4 & 32) != 0 ? null : renderableInfo2, (i4 & 64) != 0 ? ActionScrollToWidget.ACTION_SCROLL_TO_WIDGET_INVALID.INSTANCE : actionScrollToWidget, (i4 & 128) != 0 ? null : textInfo, (i4 & 256) == 0 ? str2 : "", (i4 & 512) != 0 ? null : shimmer, (i4 & 1024) != 0 ? 0 : i2, (i4 & Barcode.FORMAT_PDF417) == 0 ? i3 : 0, (i4 & 4096) == 0 ? dynamicInfoV2 : null, (i4 & 8192) != 0 ? EmptyList.f87280a : list2, (i4 & 16384) != 0 ? ByteString.f88811d : byteString);
        }

        public static MultiTypeCreative a(MultiTypeCreative multiTypeCreative, RenderableInfo renderableInfo, Cta cta, List list, RenderableInfo renderableInfo2, TextInfo textInfo, Shimmer shimmer, DynamicInfoV2 dynamicInfoV2, List list2, ByteString byteString) {
            String str = multiTypeCreative.creative_id;
            CreativeType creativeType = multiTypeCreative.creative_type;
            ActionScrollToWidget actionScrollToWidget = multiTypeCreative.action_scroll_to_widget;
            String str2 = multiTypeCreative.background_image;
            int i2 = multiTypeCreative.height;
            int i3 = multiTypeCreative.width;
            multiTypeCreative.getClass();
            return new MultiTypeCreative(str, renderableInfo, cta, list, creativeType, renderableInfo2, actionScrollToWidget, textInfo, str2, shimmer, i2, i3, dynamicInfoV2, list2, byteString);
        }

        @kotlin.d
        public static /* synthetic */ void getDynamic_info$annotations() {
        }

        @kotlin.d
        public static /* synthetic */ void getTop_text$annotations() {
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MultiTypeCreative)) {
                return false;
            }
            MultiTypeCreative multiTypeCreative = (MultiTypeCreative) obj;
            return Intrinsics.e(unknownFields(), multiTypeCreative.unknownFields()) && Intrinsics.e(this.creative_id, multiTypeCreative.creative_id) && Intrinsics.e(this.greeting_text, multiTypeCreative.greeting_text) && Intrinsics.e(this.action, multiTypeCreative.action) && Intrinsics.e(this.renderable_info, multiTypeCreative.renderable_info) && Intrinsics.e(this.creative_type, multiTypeCreative.creative_type) && Intrinsics.e(this.top_text, multiTypeCreative.top_text) && Intrinsics.e(this.action_scroll_to_widget, multiTypeCreative.action_scroll_to_widget) && Intrinsics.e(this.top_text_v2, multiTypeCreative.top_text_v2) && Intrinsics.e(this.background_image, multiTypeCreative.background_image) && Intrinsics.e(this.shimmer, multiTypeCreative.shimmer) && this.height == multiTypeCreative.height && this.width == multiTypeCreative.width && Intrinsics.e(this.dynamic_info, multiTypeCreative.dynamic_info) && Intrinsics.e(this.dynamic_info_v2, multiTypeCreative.dynamic_info_v2);
        }

        public final Cta getAction() {
            return this.action;
        }

        @NotNull
        public final ActionScrollToWidget getAction_scroll_to_widget() {
            return this.action_scroll_to_widget;
        }

        @NotNull
        public final String getBackground_image() {
            return this.background_image;
        }

        @NotNull
        public final String getCreative_id() {
            return this.creative_id;
        }

        @NotNull
        public final CreativeType getCreative_type() {
            return this.creative_type;
        }

        public final DynamicInfoV2 getDynamic_info() {
            return this.dynamic_info;
        }

        @NotNull
        public final List<DynamicInfoV2> getDynamic_info_v2() {
            return this.dynamic_info_v2;
        }

        public final RenderableInfo getGreeting_text() {
            return this.greeting_text;
        }

        public final int getHeight() {
            return this.height;
        }

        @NotNull
        public final List<RenderableInfo> getRenderable_info() {
            return this.renderable_info;
        }

        public final Shimmer getShimmer() {
            return this.shimmer;
        }

        public final RenderableInfo getTop_text() {
            return this.top_text;
        }

        public final TextInfo getTop_text_v2() {
            return this.top_text_v2;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.creative_id);
            RenderableInfo renderableInfo = this.greeting_text;
            int iHashCode = (iB + (renderableInfo != null ? renderableInfo.hashCode() : 0)) * 37;
            Cta cta = this.action;
            int iHashCode2 = (this.creative_type.hashCode() + androidx.camera.camera2.internal.l.d((iHashCode + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.renderable_info)) * 37;
            RenderableInfo renderableInfo2 = this.top_text;
            int iHashCode3 = (this.action_scroll_to_widget.hashCode() + ((iHashCode2 + (renderableInfo2 != null ? renderableInfo2.hashCode() : 0)) * 37)) * 37;
            TextInfo textInfo = this.top_text_v2;
            int iB2 = defpackage.w.b((iHashCode3 + (textInfo != null ? textInfo.hashCode() : 0)) * 37, 37, this.background_image);
            Shimmer shimmer = this.shimmer;
            int iB3 = androidx.camera.camera2.internal.l.b(this.width, androidx.camera.camera2.internal.l.b(this.height, (iB2 + (shimmer != null ? shimmer.hashCode() : 0)) * 37, 37), 37);
            DynamicInfoV2 dynamicInfoV2 = this.dynamic_info;
            int iHashCode4 = this.dynamic_info_v2.hashCode() + ((iB3 + (dynamicInfoV2 != null ? dynamicInfoV2.hashCode() : 0)) * 37);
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
            com.google.android.gms.internal.ads.a.v("creative_id=", Internal.sanitize(this.creative_id), arrayList);
            RenderableInfo renderableInfo = this.greeting_text;
            if (renderableInfo != null) {
                arrayList.add("greeting_text=" + renderableInfo);
            }
            Cta cta = this.action;
            if (cta != null) {
                com.appsflyer.internal.k.u("action=", cta, arrayList);
            }
            if (!this.renderable_info.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("renderable_info=", arrayList, this.renderable_info);
            }
            arrayList.add("creative_type=" + this.creative_type);
            RenderableInfo renderableInfo2 = this.top_text;
            if (renderableInfo2 != null) {
                arrayList.add("top_text=" + renderableInfo2);
            }
            arrayList.add("action_scroll_to_widget=" + this.action_scroll_to_widget);
            TextInfo textInfo = this.top_text_v2;
            if (textInfo != null) {
                h.z("top_text_v2=", textInfo, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("background_image=", Internal.sanitize(this.background_image), arrayList);
            Shimmer shimmer = this.shimmer;
            if (shimmer != null) {
                arrayList.add("shimmer=" + shimmer);
            }
            com.appsflyer.internal.k.q(this.height, "height=", arrayList);
            com.appsflyer.internal.k.q(this.width, "width=", arrayList);
            DynamicInfoV2 dynamicInfoV2 = this.dynamic_info;
            if (dynamicInfoV2 != null) {
                arrayList.add("dynamic_info=" + dynamicInfoV2);
            }
            if (!this.dynamic_info_v2.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("dynamic_info_v2=", arrayList, this.dynamic_info_v2);
            }
            return CollectionsKt.b0(arrayList, ", ", "MultiTypeCreative{", "}", null, 56);
        }

        public MultiTypeCreative() {
            this(null, null, null, null, null, null, null, null, null, null, 0, 0, null, null, null, 32767, null);
        }

        public MultiTypeCreative(@NotNull String str, RenderableInfo renderableInfo, Cta cta, @NotNull List<RenderableInfo> list, @NotNull CreativeType creativeType, RenderableInfo renderableInfo2, @NotNull ActionScrollToWidget actionScrollToWidget, TextInfo textInfo, @NotNull String str2, Shimmer shimmer, int i2, int i3, DynamicInfoV2 dynamicInfoV2, @NotNull List<DynamicInfoV2> list2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.creative_id = str;
            this.greeting_text = renderableInfo;
            this.action = cta;
            this.creative_type = creativeType;
            this.top_text = renderableInfo2;
            this.action_scroll_to_widget = actionScrollToWidget;
            this.top_text_v2 = textInfo;
            this.background_image = str2;
            this.shimmer = shimmer;
            this.height = i2;
            this.width = i3;
            this.dynamic_info = dynamicInfoV2;
            this.renderable_info = Internal.immutableCopyOf("renderable_info", list);
            this.dynamic_info_v2 = Internal.immutableCopyOf("dynamic_info_v2", list2);
        }
    }

    public CPPopupWidget() {
        this(null, null, null, null, null, null, 0, null, null, null, false, false, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, null);
    }

    public CPPopupWidget(@NotNull String str, @NotNull PopUpWidget.CrossButtonPosition crossButtonPosition, Layout.AutoScrollConfig autoScrollConfig, @NotNull List<MultiTypeCreative> list, CPPopupFrequencyCapping cPPopupFrequencyCapping, @NotNull String str2, int i2, BLInfo bLInfo, @NotNull BannerType bannerType, @NotNull CardSize cardSize, boolean z, boolean z2, CrossButtonInfo crossButtonInfo, boolean z3, float f2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.position = crossButtonPosition;
        this.scroll_config = autoScrollConfig;
        this.cp_popup_frequency_capping = cPPopupFrequencyCapping;
        this.background_colour = str2;
        this.auto_close_time = i2;
        this.bl_info = bLInfo;
        this.banner_type = bannerType;
        this.card_size = cardSize;
        this.disabled_business_line_check = z;
        this.disabled_frequency_capping = z2;
        this.cross_button_info = crossButtonInfo;
        this.is_sticky = z3;
        this.aspect_ratio = f2;
        this.info = Internal.immutableCopyOf("info", list);
    }
}
