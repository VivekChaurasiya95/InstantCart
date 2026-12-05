package com.swiggy.presentation.food.v2;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidgetSlotDetail;", "Lcom/squareup/wire/Message;", "", "", "event_type", "", "Lcom/swiggy/presentation/food/v2/StackedWidgetSlot;", "slots", "day", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getEvent_type", "()Ljava/lang/String;", "getDay", "getDescription", "Ljava/util/List;", "getSlots", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StackedWidgetSlotDetail extends Message {

    @NotNull
    public static final ProtoAdapter<StackedWidgetSlotDetail> ADAPTER = new nc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StackedWidgetSlotDetail.class), "type.googleapis.com/swiggy.presentation.food.v2.StackedWidgetSlotDetail", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/stacked_widget_dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String day;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String event_type;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidgetSlot#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<StackedWidgetSlot> slots;

    public StackedWidgetSlotDetail(String str, List list, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static StackedWidgetSlotDetail a(StackedWidgetSlotDetail stackedWidgetSlotDetail, List list, ByteString byteString) {
        String str = stackedWidgetSlotDetail.event_type;
        String str2 = stackedWidgetSlotDetail.day;
        String str3 = stackedWidgetSlotDetail.description;
        stackedWidgetSlotDetail.getClass();
        return new StackedWidgetSlotDetail(str, list, str2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StackedWidgetSlotDetail)) {
            return false;
        }
        StackedWidgetSlotDetail stackedWidgetSlotDetail = (StackedWidgetSlotDetail) obj;
        return Intrinsics.e(unknownFields(), stackedWidgetSlotDetail.unknownFields()) && Intrinsics.e(this.event_type, stackedWidgetSlotDetail.event_type) && Intrinsics.e(this.slots, stackedWidgetSlotDetail.slots) && Intrinsics.e(this.day, stackedWidgetSlotDetail.day) && Intrinsics.e(this.description, stackedWidgetSlotDetail.description);
    }

    @NotNull
    public final String getDay() {
        return this.day;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getEvent_type() {
        return this.event_type;
    }

    @NotNull
    public final List<StackedWidgetSlot> getSlots() {
        return this.slots;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.description.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.d(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.event_type), 37, this.slots), 37, this.day);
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
        com.google.android.gms.internal.ads.a.v("event_type=", Internal.sanitize(this.event_type), arrayList);
        if (!this.slots.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("slots=", arrayList, this.slots);
        }
        com.google.android.gms.internal.ads.a.v("day=", Internal.sanitize(this.day), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "StackedWidgetSlotDetail{", "}", null, 56);
    }

    public StackedWidgetSlotDetail() {
        this(null, null, null, null, null, 31, null);
    }

    public StackedWidgetSlotDetail(@NotNull String str, @NotNull List<StackedWidgetSlot> list, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.event_type = str;
        this.day = str2;
        this.description = str3;
        this.slots = Internal.immutableCopyOf("slots", list);
    }
}
