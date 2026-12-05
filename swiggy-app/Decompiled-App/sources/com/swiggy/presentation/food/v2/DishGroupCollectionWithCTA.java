package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Label;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BU\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishGroupCollectionWithCTA;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Label;", EntityTileTextContainer.TITLE, "", "", "images", "Lcom/swiggy/presentation/food/v2/DishGroup;", "dish_groups", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Label;Ljava/util/List;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Label;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/Label;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/util/List;", "getImages", "()Ljava/util/List;", "getDish_groups", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DishGroupCollectionWithCTA extends Message {

    @NotNull
    public static final ProtoAdapter<DishGroupCollectionWithCTA> ADAPTER = new d3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DishGroupCollectionWithCTA.class), "type.googleapis.com/swiggy.presentation.food.v2.DishGroupCollectionWithCTA", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish_group_collection_cta.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DishGroup#ADAPTER", jsonName = "dishGroups", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<DishGroup> dish_groups;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<String> images;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Label#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Label title;

    public DishGroupCollectionWithCTA(Label label, List list, List list2, Cta cta, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : label, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? EmptyList.f87280a : list2, (i2 & 8) != 0 ? null : cta, (i2 & 16) != 0 ? null : analytics, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static DishGroupCollectionWithCTA a(DishGroupCollectionWithCTA dishGroupCollectionWithCTA, Label label, List list, Cta cta, Analytics analytics, ByteString byteString) {
        List<String> list2 = dishGroupCollectionWithCTA.images;
        dishGroupCollectionWithCTA.getClass();
        return new DishGroupCollectionWithCTA(label, list2, list, cta, analytics, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DishGroupCollectionWithCTA)) {
            return false;
        }
        DishGroupCollectionWithCTA dishGroupCollectionWithCTA = (DishGroupCollectionWithCTA) obj;
        return Intrinsics.e(unknownFields(), dishGroupCollectionWithCTA.unknownFields()) && Intrinsics.e(this.title, dishGroupCollectionWithCTA.title) && Intrinsics.e(this.images, dishGroupCollectionWithCTA.images) && Intrinsics.e(this.dish_groups, dishGroupCollectionWithCTA.dish_groups) && Intrinsics.e(this.cta, dishGroupCollectionWithCTA.cta) && Intrinsics.e(this.analytics, dishGroupCollectionWithCTA.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final List<DishGroup> getDish_groups() {
        return this.dish_groups;
    }

    @NotNull
    public final List<String> getImages() {
        return this.images;
    }

    public final Label getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Label label = this.title;
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((iHashCode + (label != null ? label.hashCode() : 0)) * 37, 37, this.images), 37, this.dish_groups);
        Cta cta = this.cta;
        int iHashCode2 = (iD + (cta != null ? cta.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode3 = iHashCode2 + (analytics != null ? analytics.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Label label = this.title;
        if (label != null) {
            arrayList.add("title=" + label);
        }
        if (!this.images.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("images=", Internal.sanitize(this.images), arrayList);
        }
        if (!this.dish_groups.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("dish_groups=", arrayList, this.dish_groups);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "DishGroupCollectionWithCTA{", "}", null, 56);
    }

    public DishGroupCollectionWithCTA(Label label, @NotNull List<String> list, @NotNull List<DishGroup> list2, Cta cta, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = label;
        this.cta = cta;
        this.analytics = analytics;
        this.images = Internal.immutableCopyOf("images", list);
        this.dish_groups = Internal.immutableCopyOf("dish_groups", list2);
    }

    public DishGroupCollectionWithCTA() {
        this(null, null, null, null, null, null, 63, null);
    }
}
