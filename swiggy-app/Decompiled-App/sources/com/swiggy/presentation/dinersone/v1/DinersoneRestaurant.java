package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Be\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u000f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010!\u001a\u0004\b\"\u0010#R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DinersoneRestaurant;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/dinersone/v1/DinersoneRestaurantInfo;", "info", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "secondary_cta", "Lcom/swiggy/presentation/dinersone/v1/WidgetType;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, "", "", "collection_tags", "collection_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/dinersone/v1/DinersoneRestaurantInfo;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/presentation/dinersone/v1/WidgetType;Ljava/util/List;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/presentation/dinersone/v1/DinersoneRestaurantInfo;", "getInfo", "()Lcom/swiggy/presentation/dinersone/v1/DinersoneRestaurantInfo;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getSecondary_cta", "Lcom/swiggy/presentation/dinersone/v1/WidgetType;", "getWidget_type", "()Lcom/swiggy/presentation/dinersone/v1/WidgetType;", "Ljava/lang/String;", "getCollection_id", "()Ljava/lang/String;", "Ljava/util/List;", "getCollection_tags", "()Ljava/util/List;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DinersoneRestaurant extends Message {

    @NotNull
    public static final ProtoAdapter<DinersoneRestaurant> ADAPTER = new m0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DinersoneRestaurant.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.DinersoneRestaurant", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "collectionId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String collection_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "collectionTags", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<String> collection_tags;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.DinersoneRestaurantInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final DinersoneRestaurantInfo info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "secondaryCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Cta secondary_cta;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.WidgetType#ADAPTER", jsonName = "widgetType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final WidgetType widget_type;

    public DinersoneRestaurant(DinersoneRestaurantInfo dinersoneRestaurantInfo, Analytics analytics, Cta cta, Cta cta2, WidgetType widgetType, List list, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : dinersoneRestaurantInfo, (i2 & 2) != 0 ? null : analytics, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? null : cta2, (i2 & 16) != 0 ? WidgetType.WIDGET_TYPE_INVALID.INSTANCE : widgetType, (i2 & 32) != 0 ? EmptyList.f87280a : list, (i2 & 64) != 0 ? "" : str, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static DinersoneRestaurant a(DinersoneRestaurant dinersoneRestaurant, DinersoneRestaurantInfo dinersoneRestaurantInfo, Analytics analytics, Cta cta, Cta cta2, ByteString byteString) {
        WidgetType widgetType = dinersoneRestaurant.widget_type;
        List<String> list = dinersoneRestaurant.collection_tags;
        String str = dinersoneRestaurant.collection_id;
        dinersoneRestaurant.getClass();
        return new DinersoneRestaurant(dinersoneRestaurantInfo, analytics, cta, cta2, widgetType, list, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DinersoneRestaurant)) {
            return false;
        }
        DinersoneRestaurant dinersoneRestaurant = (DinersoneRestaurant) obj;
        return Intrinsics.e(unknownFields(), dinersoneRestaurant.unknownFields()) && Intrinsics.e(this.info, dinersoneRestaurant.info) && Intrinsics.e(this.analytics, dinersoneRestaurant.analytics) && Intrinsics.e(this.cta, dinersoneRestaurant.cta) && Intrinsics.e(this.secondary_cta, dinersoneRestaurant.secondary_cta) && Intrinsics.e(this.widget_type, dinersoneRestaurant.widget_type) && Intrinsics.e(this.collection_tags, dinersoneRestaurant.collection_tags) && Intrinsics.e(this.collection_id, dinersoneRestaurant.collection_id);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getCollection_id() {
        return this.collection_id;
    }

    @NotNull
    public final List<String> getCollection_tags() {
        return this.collection_tags;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final DinersoneRestaurantInfo getInfo() {
        return this.info;
    }

    public final Cta getSecondary_cta() {
        return this.secondary_cta;
    }

    @NotNull
    public final WidgetType getWidget_type() {
        return this.widget_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        DinersoneRestaurantInfo dinersoneRestaurantInfo = this.info;
        int iHashCode2 = (iHashCode + (dinersoneRestaurantInfo != null ? dinersoneRestaurantInfo.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode3 = (iHashCode2 + (analytics != null ? analytics.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode4 = (iHashCode3 + (cta != null ? cta.hashCode() : 0)) * 37;
        Cta cta2 = this.secondary_cta;
        int iHashCode5 = this.collection_id.hashCode() + androidx.camera.camera2.internal.l.d((this.widget_type.hashCode() + ((iHashCode4 + (cta2 != null ? cta2.hashCode() : 0)) * 37)) * 37, 37, this.collection_tags);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        DinersoneRestaurantInfo dinersoneRestaurantInfo = this.info;
        if (dinersoneRestaurantInfo != null) {
            arrayList.add("info=" + dinersoneRestaurantInfo);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        Cta cta2 = this.secondary_cta;
        if (cta2 != null) {
            com.appsflyer.internal.k.u("secondary_cta=", cta2, arrayList);
        }
        arrayList.add("widget_type=" + this.widget_type);
        if (!this.collection_tags.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("collection_tags=", Internal.sanitize(this.collection_tags), arrayList);
        }
        com.google.android.gms.internal.ads.a.v("collection_id=", Internal.sanitize(this.collection_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "DinersoneRestaurant{", "}", null, 56);
    }

    public DinersoneRestaurant() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public DinersoneRestaurant(DinersoneRestaurantInfo dinersoneRestaurantInfo, Analytics analytics, Cta cta, Cta cta2, @NotNull WidgetType widgetType, @NotNull List<String> list, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.info = dinersoneRestaurantInfo;
        this.analytics = analytics;
        this.cta = cta;
        this.secondary_cta = cta2;
        this.widget_type = widgetType;
        this.collection_id = str;
        this.collection_tags = Internal.immutableCopyOf("collection_tags", list);
    }
}
