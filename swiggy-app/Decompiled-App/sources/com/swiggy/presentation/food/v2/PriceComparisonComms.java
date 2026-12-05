package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BI\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0007\u0010\u0012R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\n\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u0016\u0010\u0012R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/swiggy/presentation/food/v2/PriceComparisonComms;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/PriceComparisonCommElement;", "coms", "", "is_animation_enabled", "", "lottie_text", "show_reinforcement_lottie", "", "savings", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;ZLjava/lang/String;ZFLokio/ByteString;)V", "Z", "()Z", "Ljava/lang/String;", "getLottie_text", "()Ljava/lang/String;", "getShow_reinforcement_lottie", "F", "getSavings", "()F", "Ljava/util/List;", "getComs", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PriceComparisonComms extends Message {

    @NotNull
    public static final ProtoAdapter<PriceComparisonComms> ADAPTER = new a9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PriceComparisonComms.class), "type.googleapis.com/swiggy.presentation.food.v2.PriceComparisonComms", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/price_comparison_coms.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.PriceComparisonCommElement#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<PriceComparisonCommElement> coms;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isAnimationEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean is_animation_enabled;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lottieText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String lottie_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final float savings;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showReinforcementLottie", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean show_reinforcement_lottie;

    public PriceComparisonComms(List list, boolean z, String str, boolean z2, float f2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? false : z2, (i2 & 16) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static PriceComparisonComms a(PriceComparisonComms priceComparisonComms, List list, ByteString byteString) {
        boolean z = priceComparisonComms.is_animation_enabled;
        String str = priceComparisonComms.lottie_text;
        boolean z2 = priceComparisonComms.show_reinforcement_lottie;
        float f2 = priceComparisonComms.savings;
        priceComparisonComms.getClass();
        return new PriceComparisonComms(list, z, str, z2, f2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PriceComparisonComms)) {
            return false;
        }
        PriceComparisonComms priceComparisonComms = (PriceComparisonComms) obj;
        return Intrinsics.e(unknownFields(), priceComparisonComms.unknownFields()) && Intrinsics.e(this.coms, priceComparisonComms.coms) && this.is_animation_enabled == priceComparisonComms.is_animation_enabled && Intrinsics.e(this.lottie_text, priceComparisonComms.lottie_text) && this.show_reinforcement_lottie == priceComparisonComms.show_reinforcement_lottie && this.savings == priceComparisonComms.savings;
    }

    @NotNull
    public final List<PriceComparisonCommElement> getComs() {
        return this.coms;
    }

    @NotNull
    public final String getLottie_text() {
        return this.lottie_text;
    }

    public final float getSavings() {
        return this.savings;
    }

    public final boolean getShow_reinforcement_lottie() {
        return this.show_reinforcement_lottie;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Float.hashCode(this.savings) + defpackage.w.c(defpackage.w.b(defpackage.w.c(androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.coms), 37, this.is_animation_enabled), 37, this.lottie_text), 37, this.show_reinforcement_lottie);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_animation_enabled, reason: from getter */
    public final boolean getIs_animation_enabled() {
        return this.is_animation_enabled;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (!this.coms.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("coms=", arrayList, this.coms);
        }
        com.appsflyer.internal.k.y("is_animation_enabled=", arrayList, this.is_animation_enabled);
        com.google.android.gms.internal.ads.a.v("lottie_text=", Internal.sanitize(this.lottie_text), arrayList);
        com.appsflyer.internal.k.y("show_reinforcement_lottie=", arrayList, this.show_reinforcement_lottie);
        com.google.android.gms.internal.ads.a.p("savings=", this.savings, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "PriceComparisonComms{", "}", null, 56);
    }

    public PriceComparisonComms(@NotNull List<PriceComparisonCommElement> list, boolean z, @NotNull String str, boolean z2, float f2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.is_animation_enabled = z;
        this.lottie_text = str;
        this.show_reinforcement_lottie = z2;
        this.savings = f2;
        this.coms = Internal.immutableCopyOf("coms", list);
    }

    public PriceComparisonComms() {
        this(null, false, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 63, null);
    }
}
