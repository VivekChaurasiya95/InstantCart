package com.swiggy.gandalf.widgets.v2;

import com.google.firebase.analytics.FirebaseAnalytics;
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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BK\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BackgroundLayoutWidget;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/BackgroundElement;", FirebaseAnalytics.Param.ITEMS, "Lcom/swiggy/gandalf/widgets/v2/Layout;", "layout", "", "show_scale_animation", "stop_scale_animation", "show_shimmer_as_loader", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Layout;ZZZLokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "getLayout", "()Lcom/swiggy/gandalf/widgets/v2/Layout;", "Z", "getShow_scale_animation", "()Z", "getStop_scale_animation", "getShow_shimmer_as_loader", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BackgroundLayoutWidget extends Message {

    @NotNull
    public static final ProtoAdapter<BackgroundLayoutWidget> ADAPTER = new l0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BackgroundLayoutWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.BackgroundLayoutWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/background_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BackgroundElement#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<BackgroundElement> items;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Layout layout;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showScaleAnimation", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean show_scale_animation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showShimmerAsLoader", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final boolean show_shimmer_as_loader;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "stopScaleAnimation", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean stop_scale_animation;

    public BackgroundLayoutWidget(List list, Layout layout, boolean z, boolean z2, boolean z3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : layout, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? false : z2, (i2 & 16) != 0 ? false : z3, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static BackgroundLayoutWidget a(BackgroundLayoutWidget backgroundLayoutWidget, List list, Layout layout, ByteString byteString) {
        boolean z = backgroundLayoutWidget.show_scale_animation;
        boolean z2 = backgroundLayoutWidget.stop_scale_animation;
        boolean z3 = backgroundLayoutWidget.show_shimmer_as_loader;
        backgroundLayoutWidget.getClass();
        return new BackgroundLayoutWidget(list, layout, z, z2, z3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BackgroundLayoutWidget)) {
            return false;
        }
        BackgroundLayoutWidget backgroundLayoutWidget = (BackgroundLayoutWidget) obj;
        return Intrinsics.e(unknownFields(), backgroundLayoutWidget.unknownFields()) && Intrinsics.e(this.items, backgroundLayoutWidget.items) && Intrinsics.e(this.layout, backgroundLayoutWidget.layout) && this.show_scale_animation == backgroundLayoutWidget.show_scale_animation && this.stop_scale_animation == backgroundLayoutWidget.stop_scale_animation && this.show_shimmer_as_loader == backgroundLayoutWidget.show_shimmer_as_loader;
    }

    @NotNull
    public final List<BackgroundElement> getItems() {
        return this.items;
    }

    public final Layout getLayout() {
        return this.layout;
    }

    public final boolean getShow_scale_animation() {
        return this.show_scale_animation;
    }

    public final boolean getShow_shimmer_as_loader() {
        return this.show_shimmer_as_loader;
    }

    public final boolean getStop_scale_animation() {
        return this.stop_scale_animation;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.items);
        Layout layout = this.layout;
        int iHashCode = Boolean.hashCode(this.show_shimmer_as_loader) + defpackage.w.c(defpackage.w.c((iD + (layout != null ? layout.hashCode() : 0)) * 37, 37, this.show_scale_animation), 37, this.stop_scale_animation);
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
        if (!this.items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("items=", arrayList, this.items);
        }
        Layout layout = this.layout;
        if (layout != null) {
            arrayList.add("layout=" + layout);
        }
        com.appsflyer.internal.k.y("show_scale_animation=", arrayList, this.show_scale_animation);
        com.appsflyer.internal.k.y("stop_scale_animation=", arrayList, this.stop_scale_animation);
        com.appsflyer.internal.k.y("show_shimmer_as_loader=", arrayList, this.show_shimmer_as_loader);
        return CollectionsKt.b0(arrayList, ", ", "BackgroundLayoutWidget{", "}", null, 56);
    }

    public BackgroundLayoutWidget(@NotNull List<BackgroundElement> list, Layout layout, boolean z, boolean z2, boolean z3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.layout = layout;
        this.show_scale_animation = z;
        this.stop_scale_animation = z2;
        this.show_shimmer_as_loader = z3;
        this.items = Internal.immutableCopyOf(FirebaseAnalytics.Param.ITEMS, list);
    }

    public BackgroundLayoutWidget() {
        this(null, null, false, false, false, null, 63, null);
    }
}
