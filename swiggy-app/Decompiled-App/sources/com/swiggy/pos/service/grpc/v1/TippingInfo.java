package com.swiggy.pos.service.grpc.v1;

import androidx.appcompat.widget.a1;
import com.google.mlkit.vision.barcode.common.Barcode;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0087\u0001\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\r\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b\"\u0010!R\u001a\u0010\u000e\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b#\u0010!R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u0011\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0018\u001a\u0004\b'\u0010\u001aR\u001a\u0010\u0012\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b(\u0010\u001aR\u001a\u0010\u0013\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u001f\u001a\u0004\b)\u0010!R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/TippingInfo;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/pos/service/grpc/v1/TipOptionView;", "tip_options", "", "custom_amount", "tip_for_this_order", "", "prefix_to_amount", "", "default_opt_in", "order_is_tipped", "tip_opt_in_option_showable", "Lcom/swiggy/pos/service/grpc/v1/TipMessages;", "tip_messages", "min_valid_tip_amount", "max_valid_tip_amount", "tip_options_showable", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;FFLjava/lang/String;ZZZLcom/swiggy/pos/service/grpc/v1/TipMessages;FFZLokio/ByteString;)V", "F", "getCustom_amount", "()F", "getTip_for_this_order", "Ljava/lang/String;", "getPrefix_to_amount", "()Ljava/lang/String;", "Z", "getDefault_opt_in", "()Z", "getOrder_is_tipped", "getTip_opt_in_option_showable", "Lcom/swiggy/pos/service/grpc/v1/TipMessages;", "getTip_messages", "()Lcom/swiggy/pos/service/grpc/v1/TipMessages;", "getMin_valid_tip_amount", "getMax_valid_tip_amount", "getTip_options_showable", "Ljava/util/List;", "getTip_options", "()Ljava/util/List;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TippingInfo extends Message {

    @NotNull
    public static final ProtoAdapter<TippingInfo> ADAPTER = new o0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TippingInfo.class), "type.googleapis.com/swiggy.pos.service.grpc.v1.TippingInfo", Syntax.PROTO_3, null, "swiggy/pos/service/grpc/v1/tipping_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "customAmount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final float custom_amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "defaultOptIn", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final boolean default_opt_in;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "maxValidTipAmount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final float max_valid_tip_amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "minValidTipAmount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final float min_valid_tip_amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "orderIsTipped", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean order_is_tipped;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "prefixToAmount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String prefix_to_amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "tipForThisOrder", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final float tip_for_this_order;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.TipMessages#ADAPTER", jsonName = "tipMessages", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final TipMessages tip_messages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "tipOptInOptionShowable", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final boolean tip_opt_in_option_showable;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.TipOptionView#ADAPTER", jsonName = "tipOptions", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<TipOptionView> tip_options;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "tipOptionsShowable", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final boolean tip_options_showable;

    public TippingInfo(List list, float f2, float f3, String str, boolean z, boolean z2, boolean z3, TipMessages tipMessages, float f4, float f5, boolean z4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? 0.0f : f2, (i2 & 4) != 0 ? 0.0f : f3, (i2 & 8) != 0 ? "" : str, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? false : z2, (i2 & 64) != 0 ? false : z3, (i2 & 128) != 0 ? null : tipMessages, (i2 & 256) != 0 ? 0.0f : f4, (i2 & 512) == 0 ? f5 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (i2 & 1024) == 0 ? z4 : false, (i2 & Barcode.FORMAT_PDF417) != 0 ? ByteString.f88811d : byteString);
    }

    public static TippingInfo a(TippingInfo tippingInfo, List list, TipMessages tipMessages, ByteString byteString) {
        float f2 = tippingInfo.custom_amount;
        float f3 = tippingInfo.tip_for_this_order;
        String str = tippingInfo.prefix_to_amount;
        boolean z = tippingInfo.default_opt_in;
        boolean z2 = tippingInfo.order_is_tipped;
        boolean z3 = tippingInfo.tip_opt_in_option_showable;
        float f4 = tippingInfo.min_valid_tip_amount;
        float f5 = tippingInfo.max_valid_tip_amount;
        boolean z4 = tippingInfo.tip_options_showable;
        tippingInfo.getClass();
        return new TippingInfo(list, f2, f3, str, z, z2, z3, tipMessages, f4, f5, z4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TippingInfo)) {
            return false;
        }
        TippingInfo tippingInfo = (TippingInfo) obj;
        return Intrinsics.e(unknownFields(), tippingInfo.unknownFields()) && Intrinsics.e(this.tip_options, tippingInfo.tip_options) && this.custom_amount == tippingInfo.custom_amount && this.tip_for_this_order == tippingInfo.tip_for_this_order && Intrinsics.e(this.prefix_to_amount, tippingInfo.prefix_to_amount) && this.default_opt_in == tippingInfo.default_opt_in && this.order_is_tipped == tippingInfo.order_is_tipped && this.tip_opt_in_option_showable == tippingInfo.tip_opt_in_option_showable && Intrinsics.e(this.tip_messages, tippingInfo.tip_messages) && this.min_valid_tip_amount == tippingInfo.min_valid_tip_amount && this.max_valid_tip_amount == tippingInfo.max_valid_tip_amount && this.tip_options_showable == tippingInfo.tip_options_showable;
    }

    public final float getCustom_amount() {
        return this.custom_amount;
    }

    public final boolean getDefault_opt_in() {
        return this.default_opt_in;
    }

    public final float getMax_valid_tip_amount() {
        return this.max_valid_tip_amount;
    }

    public final float getMin_valid_tip_amount() {
        return this.min_valid_tip_amount;
    }

    public final boolean getOrder_is_tipped() {
        return this.order_is_tipped;
    }

    @NotNull
    public final String getPrefix_to_amount() {
        return this.prefix_to_amount;
    }

    public final float getTip_for_this_order() {
        return this.tip_for_this_order;
    }

    public final TipMessages getTip_messages() {
        return this.tip_messages;
    }

    public final boolean getTip_opt_in_option_showable() {
        return this.tip_opt_in_option_showable;
    }

    @NotNull
    public final List<TipOptionView> getTip_options() {
        return this.tip_options;
    }

    public final boolean getTip_options_showable() {
        return this.tip_options_showable;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.b(a1.c(this.tip_for_this_order, a1.c(this.custom_amount, androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.tip_options), 37), 37), 37, this.prefix_to_amount), 37, this.default_opt_in), 37, this.order_is_tipped), 37, this.tip_opt_in_option_showable);
        TipMessages tipMessages = this.tip_messages;
        int iHashCode = Boolean.hashCode(this.tip_options_showable) + a1.c(this.max_valid_tip_amount, a1.c(this.min_valid_tip_amount, (iC + (tipMessages != null ? tipMessages.hashCode() : 0)) * 37, 37), 37);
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
        if (!this.tip_options.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("tip_options=", arrayList, this.tip_options);
        }
        com.google.android.gms.internal.ads.a.p("custom_amount=", this.custom_amount, arrayList);
        com.google.android.gms.internal.ads.a.p("tip_for_this_order=", this.tip_for_this_order, arrayList);
        com.google.android.gms.internal.ads.a.v("prefix_to_amount=", Internal.sanitize(this.prefix_to_amount), arrayList);
        com.appsflyer.internal.k.y("default_opt_in=", arrayList, this.default_opt_in);
        com.appsflyer.internal.k.y("order_is_tipped=", arrayList, this.order_is_tipped);
        com.appsflyer.internal.k.y("tip_opt_in_option_showable=", arrayList, this.tip_opt_in_option_showable);
        TipMessages tipMessages = this.tip_messages;
        if (tipMessages != null) {
            arrayList.add("tip_messages=" + tipMessages);
        }
        com.google.android.gms.internal.ads.a.p("min_valid_tip_amount=", this.min_valid_tip_amount, arrayList);
        com.google.android.gms.internal.ads.a.p("max_valid_tip_amount=", this.max_valid_tip_amount, arrayList);
        com.appsflyer.internal.k.y("tip_options_showable=", arrayList, this.tip_options_showable);
        return CollectionsKt.b0(arrayList, ", ", "TippingInfo{", "}", null, 56);
    }

    public TippingInfo() {
        this(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 4095, null);
    }

    public TippingInfo(@NotNull List<TipOptionView> list, float f2, float f3, @NotNull String str, boolean z, boolean z2, boolean z3, TipMessages tipMessages, float f4, float f5, boolean z4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.custom_amount = f2;
        this.tip_for_this_order = f3;
        this.prefix_to_amount = str;
        this.default_opt_in = z;
        this.order_is_tipped = z2;
        this.tip_opt_in_option_showable = z3;
        this.tip_messages = tipMessages;
        this.min_valid_tip_amount = f4;
        this.max_valid_tip_amount = f5;
        this.tip_options_showable = z4;
        this.tip_options = Internal.immutableCopyOf("tip_options", list);
    }
}
