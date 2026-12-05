package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidgetDinersoneRestaurant;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/StackedWidgetDinersoneRestaurantInfo;", "info", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/StackedWidgetDinersoneRestaurantInfo;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/Cta;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/StackedWidgetDinersoneRestaurantInfo;", "getInfo", "()Lcom/swiggy/presentation/food/v2/StackedWidgetDinersoneRestaurantInfo;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StackedWidgetDinersoneRestaurant extends Message {

    @NotNull
    public static final ProtoAdapter<StackedWidgetDinersoneRestaurant> ADAPTER = new yb(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StackedWidgetDinersoneRestaurant.class), "type.googleapis.com/swiggy.presentation.food.v2.StackedWidgetDinersoneRestaurant", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/stacked_widget_dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidgetDinersoneRestaurantInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final StackedWidgetDinersoneRestaurantInfo info;

    public /* synthetic */ StackedWidgetDinersoneRestaurant(StackedWidgetDinersoneRestaurantInfo stackedWidgetDinersoneRestaurantInfo, Analytics analytics, Cta cta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : stackedWidgetDinersoneRestaurantInfo, (i2 & 2) != 0 ? null : analytics, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StackedWidgetDinersoneRestaurant)) {
            return false;
        }
        StackedWidgetDinersoneRestaurant stackedWidgetDinersoneRestaurant = (StackedWidgetDinersoneRestaurant) obj;
        return Intrinsics.e(unknownFields(), stackedWidgetDinersoneRestaurant.unknownFields()) && Intrinsics.e(this.info, stackedWidgetDinersoneRestaurant.info) && Intrinsics.e(this.analytics, stackedWidgetDinersoneRestaurant.analytics) && Intrinsics.e(this.cta, stackedWidgetDinersoneRestaurant.cta);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final StackedWidgetDinersoneRestaurantInfo getInfo() {
        return this.info;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        StackedWidgetDinersoneRestaurantInfo stackedWidgetDinersoneRestaurantInfo = this.info;
        int iHashCode2 = (iHashCode + (stackedWidgetDinersoneRestaurantInfo != null ? stackedWidgetDinersoneRestaurantInfo.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode3 = (iHashCode2 + (analytics != null ? analytics.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode4 = iHashCode3 + (cta != null ? cta.hashCode() : 0);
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
        StackedWidgetDinersoneRestaurantInfo stackedWidgetDinersoneRestaurantInfo = this.info;
        if (stackedWidgetDinersoneRestaurantInfo != null) {
            arrayList.add("info=" + stackedWidgetDinersoneRestaurantInfo);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "StackedWidgetDinersoneRestaurant{", "}", null, 56);
    }

    public StackedWidgetDinersoneRestaurant() {
        this(null, null, null, null, 15, null);
    }

    public StackedWidgetDinersoneRestaurant(StackedWidgetDinersoneRestaurantInfo stackedWidgetDinersoneRestaurantInfo, Analytics analytics, Cta cta, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.info = stackedWidgetDinersoneRestaurantInfo;
        this.analytics = analytics;
        this.cta = cta;
    }
}
