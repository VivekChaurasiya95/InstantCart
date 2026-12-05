package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bo\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\u000f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001a\u001a\u0004\b)\u0010\u001cR \u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010*\u0012\u0004\b,\u0010-\u001a\u0004\b\u0011\u0010+R\u001a\u0010\u0012\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010*\u001a\u0004\b.\u0010+¨\u0006/"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CartCroutonWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "", "creative_id", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "creative_type", "", "aspect_ratio", "", "auto_close_time", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "frequency_capping_info", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "", "is_menu_redirection_disabled", "show_pmm_on_mro_crouton", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/CreativeType;FJLcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;Ljava/lang/String;ZZLokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Ljava/lang/String;", "getCreative_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "getCreative_type", "()Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "F", "getAspect_ratio", "()F", "J", "getAuto_close_time", "()J", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "getFrequency_capping_info", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "getWidget_id", "Z", "()Z", "is_menu_redirection_disabled$annotations", "()V", "getShow_pmm_on_mro_crouton", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CartCroutonWidget extends Message {

    @NotNull
    public static final ProtoAdapter<CartCroutonWidget> ADAPTER = new g3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CartCroutonWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CartCroutonWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/cart_crouton_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Cta action;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "aspectRatio", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final float aspect_ratio;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "autoCloseTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final long auto_close_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "creativeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String creative_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CreativeType#ADAPTER", jsonName = "creativeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final CreativeType creative_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCappingInfo#ADAPTER", jsonName = "frequencyCappingInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final FrequencyCappingInfo frequency_capping_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isMenuRedirectionDisabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final boolean is_menu_redirection_disabled;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showPmmOnMroCrouton", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final boolean show_pmm_on_mro_crouton;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String widget_id;

    public /* synthetic */ CartCroutonWidget(Cta cta, String str, CreativeType creativeType, float f2, long j2, FrequencyCappingInfo frequencyCappingInfo, String str2, boolean z, boolean z2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : cta, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? CreativeType.CREATIVE_TYPE_INVALID.INSTANCE : creativeType, (i2 & 8) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 16) != 0 ? 0L : j2, (i2 & 32) != 0 ? null : frequencyCappingInfo, (i2 & 64) != 0 ? "" : str2, (i2 & 128) != 0 ? false : z, (i2 & 256) != 0 ? false : z2, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static CartCroutonWidget a(CartCroutonWidget cartCroutonWidget, Cta cta, FrequencyCappingInfo frequencyCappingInfo, ByteString byteString) {
        String str = cartCroutonWidget.creative_id;
        CreativeType creativeType = cartCroutonWidget.creative_type;
        float f2 = cartCroutonWidget.aspect_ratio;
        long j2 = cartCroutonWidget.auto_close_time;
        String str2 = cartCroutonWidget.widget_id;
        boolean z = cartCroutonWidget.is_menu_redirection_disabled;
        boolean z2 = cartCroutonWidget.show_pmm_on_mro_crouton;
        cartCroutonWidget.getClass();
        return new CartCroutonWidget(cta, str, creativeType, f2, j2, frequencyCappingInfo, str2, z, z2, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void is_menu_redirection_disabled$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CartCroutonWidget)) {
            return false;
        }
        CartCroutonWidget cartCroutonWidget = (CartCroutonWidget) obj;
        return Intrinsics.e(unknownFields(), cartCroutonWidget.unknownFields()) && Intrinsics.e(this.action, cartCroutonWidget.action) && Intrinsics.e(this.creative_id, cartCroutonWidget.creative_id) && Intrinsics.e(this.creative_type, cartCroutonWidget.creative_type) && this.aspect_ratio == cartCroutonWidget.aspect_ratio && this.auto_close_time == cartCroutonWidget.auto_close_time && Intrinsics.e(this.frequency_capping_info, cartCroutonWidget.frequency_capping_info) && Intrinsics.e(this.widget_id, cartCroutonWidget.widget_id) && this.is_menu_redirection_disabled == cartCroutonWidget.is_menu_redirection_disabled && this.show_pmm_on_mro_crouton == cartCroutonWidget.show_pmm_on_mro_crouton;
    }

    public final Cta getAction() {
        return this.action;
    }

    public final float getAspect_ratio() {
        return this.aspect_ratio;
    }

    public final long getAuto_close_time() {
        return this.auto_close_time;
    }

    @NotNull
    public final String getCreative_id() {
        return this.creative_id;
    }

    @NotNull
    public final CreativeType getCreative_type() {
        return this.creative_type;
    }

    public final FrequencyCappingInfo getFrequency_capping_info() {
        return this.frequency_capping_info;
    }

    public final boolean getShow_pmm_on_mro_crouton() {
        return this.show_pmm_on_mro_crouton;
    }

    @NotNull
    public final String getWidget_id() {
        return this.widget_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Cta cta = this.action;
        int iC = androidx.camera.camera2.internal.l.c(androidx.appcompat.widget.a1.c(this.aspect_ratio, (this.creative_type.hashCode() + defpackage.w.b((iHashCode + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.creative_id)) * 37, 37), 37, this.auto_close_time);
        FrequencyCappingInfo frequencyCappingInfo = this.frequency_capping_info;
        int iHashCode2 = Boolean.hashCode(this.show_pmm_on_mro_crouton) + defpackage.w.c(defpackage.w.b((iC + (frequencyCappingInfo != null ? frequencyCappingInfo.hashCode() : 0)) * 37, 37, this.widget_id), 37, this.is_menu_redirection_disabled);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    /* JADX INFO: renamed from: is_menu_redirection_disabled, reason: from getter */
    public final boolean getIs_menu_redirection_disabled() {
        return this.is_menu_redirection_disabled;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Cta cta = this.action;
        if (cta != null) {
            com.appsflyer.internal.k.u("action=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("creative_id=", Internal.sanitize(this.creative_id), arrayList);
        arrayList.add("creative_type=" + this.creative_type);
        com.google.android.gms.internal.ads.a.p("aspect_ratio=", this.aspect_ratio, arrayList);
        com.google.android.gms.internal.ads.a.o(this.auto_close_time, "auto_close_time=", arrayList);
        FrequencyCappingInfo frequencyCappingInfo = this.frequency_capping_info;
        if (frequencyCappingInfo != null) {
            arrayList.add("frequency_capping_info=" + frequencyCappingInfo);
        }
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        com.appsflyer.internal.k.y("is_menu_redirection_disabled=", arrayList, this.is_menu_redirection_disabled);
        com.appsflyer.internal.k.y("show_pmm_on_mro_crouton=", arrayList, this.show_pmm_on_mro_crouton);
        return CollectionsKt.b0(arrayList, ", ", "CartCroutonWidget{", "}", null, 56);
    }

    public CartCroutonWidget() {
        this(null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0L, null, null, false, false, null, 1023, null);
    }

    public CartCroutonWidget(Cta cta, @NotNull String str, @NotNull CreativeType creativeType, float f2, long j2, FrequencyCappingInfo frequencyCappingInfo, @NotNull String str2, boolean z, boolean z2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.action = cta;
        this.creative_id = str;
        this.creative_type = creativeType;
        this.aspect_ratio = f2;
        this.auto_close_time = j2;
        this.frequency_capping_info = frequencyCappingInfo;
        this.widget_id = str2;
        this.is_menu_redirection_disabled = z;
        this.show_pmm_on_mro_crouton = z2;
    }
}
