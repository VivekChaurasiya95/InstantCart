package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.TextChart;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidgetOfferInfo;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/StackedWidgetOffer;", "offers", "Lcom/swiggy/gandalf/widgets/v2/TextChart;", "term_n_condition", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "", "theme_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/TextChart;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextChart;", "getTerm_n_condition", "()Lcom/swiggy/gandalf/widgets/v2/TextChart;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Ljava/lang/String;", "getTheme_color", "()Ljava/lang/String;", "Ljava/util/List;", "getOffers", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StackedWidgetOfferInfo extends Message {

    @NotNull
    public static final ProtoAdapter<StackedWidgetOfferInfo> ADAPTER = new ec(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StackedWidgetOfferInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.StackedWidgetOfferInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/stacked_widget_dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidgetOffer#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<StackedWidgetOffer> offers;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextChart#ADAPTER", jsonName = "termNCondition", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final TextChart term_n_condition;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "themeColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String theme_color;

    public StackedWidgetOfferInfo(List list, TextChart textChart, Cta cta, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : textChart, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? "" : str, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static StackedWidgetOfferInfo a(StackedWidgetOfferInfo stackedWidgetOfferInfo, List list, TextChart textChart, Cta cta, ByteString byteString) {
        String str = stackedWidgetOfferInfo.theme_color;
        stackedWidgetOfferInfo.getClass();
        return new StackedWidgetOfferInfo(list, textChart, cta, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StackedWidgetOfferInfo)) {
            return false;
        }
        StackedWidgetOfferInfo stackedWidgetOfferInfo = (StackedWidgetOfferInfo) obj;
        return Intrinsics.e(unknownFields(), stackedWidgetOfferInfo.unknownFields()) && Intrinsics.e(this.offers, stackedWidgetOfferInfo.offers) && Intrinsics.e(this.term_n_condition, stackedWidgetOfferInfo.term_n_condition) && Intrinsics.e(this.cta, stackedWidgetOfferInfo.cta) && Intrinsics.e(this.theme_color, stackedWidgetOfferInfo.theme_color);
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final List<StackedWidgetOffer> getOffers() {
        return this.offers;
    }

    public final TextChart getTerm_n_condition() {
        return this.term_n_condition;
    }

    @NotNull
    public final String getTheme_color() {
        return this.theme_color;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.offers);
        TextChart textChart = this.term_n_condition;
        int iHashCode = (iD + (textChart != null ? textChart.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode2 = this.theme_color.hashCode() + ((iHashCode + (cta != null ? cta.hashCode() : 0)) * 37);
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
        if (!this.offers.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("offers=", arrayList, this.offers);
        }
        TextChart textChart = this.term_n_condition;
        if (textChart != null) {
            arrayList.add("term_n_condition=" + textChart);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("theme_color=", Internal.sanitize(this.theme_color), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "StackedWidgetOfferInfo{", "}", null, 56);
    }

    public StackedWidgetOfferInfo(@NotNull List<StackedWidgetOffer> list, TextChart textChart, Cta cta, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.term_n_condition = textChart;
        this.cta = cta;
        this.theme_color = str;
        this.offers = Internal.immutableCopyOf("offers", list);
    }

    public StackedWidgetOfferInfo() {
        this(null, null, null, null, null, 31, null);
    }
}
