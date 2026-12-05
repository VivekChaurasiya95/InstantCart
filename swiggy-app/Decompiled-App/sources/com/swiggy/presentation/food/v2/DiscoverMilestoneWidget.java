package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u00012Bw\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010,\u001a\u0004\b-\u0010.R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010/\u001a\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/swiggy/presentation/food/v2/DiscoverMilestoneWidget;", "Lcom/squareup/wire/Message;", "", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "", "total_orders_required", "", "Lcom/swiggy/presentation/food/v2/Milestone;", "milestones", "current_state_index", "Lcom/swiggy/presentation/food/v2/Callout;", "callout", "Lcom/swiggy/presentation/food/v2/MileStoneEligibilityCriteria;", "criteria_unlock_next_milestone", "Lcom/swiggy/presentation/food/v2/AnimationType;", "animation_type", "Lcom/swiggy/presentation/food/v2/DiscoverMilestoneWidget$DiscoverMilestoneWidgetViewType;", "view_type", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;JLjava/util/List;JLcom/swiggy/presentation/food/v2/Callout;Lcom/swiggy/presentation/food/v2/MileStoneEligibilityCriteria;Lcom/swiggy/presentation/food/v2/AnimationType;Lcom/swiggy/presentation/food/v2/DiscoverMilestoneWidget$DiscoverMilestoneWidgetViewType;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Ljava/lang/String;", "getWidget_id", "()Ljava/lang/String;", "J", "getTotal_orders_required", "()J", "getCurrent_state_index", "Lcom/swiggy/presentation/food/v2/Callout;", "getCallout", "()Lcom/swiggy/presentation/food/v2/Callout;", "Lcom/swiggy/presentation/food/v2/MileStoneEligibilityCriteria;", "getCriteria_unlock_next_milestone", "()Lcom/swiggy/presentation/food/v2/MileStoneEligibilityCriteria;", "Lcom/swiggy/presentation/food/v2/AnimationType;", "getAnimation_type", "()Lcom/swiggy/presentation/food/v2/AnimationType;", "Lcom/swiggy/presentation/food/v2/DiscoverMilestoneWidget$DiscoverMilestoneWidgetViewType;", "getView_type", "()Lcom/swiggy/presentation/food/v2/DiscoverMilestoneWidget$DiscoverMilestoneWidgetViewType;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/util/List;", "getMilestones", "()Ljava/util/List;", "DiscoverMilestoneWidgetViewType", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DiscoverMilestoneWidget extends Message {

    @NotNull
    public static final ProtoAdapter<DiscoverMilestoneWidget> ADAPTER = new v2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DiscoverMilestoneWidget.class), "type.googleapis.com/swiggy.presentation.food.v2.DiscoverMilestoneWidget", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/discover_milestones.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 10)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.presentation.food.v2.AnimationType#ADAPTER", jsonName = "animationType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final AnimationType animation_type;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Callout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Callout callout;

    @WireField(adapter = "com.swiggy.presentation.food.v2.MileStoneEligibilityCriteria#ADAPTER", jsonName = "criteriaUnlockNextMilestone", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final MileStoneEligibilityCriteria criteria_unlock_next_milestone;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "currentStateIndex", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final long current_state_index;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Milestone#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<Milestone> milestones;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "totalOrdersRequired", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final long total_orders_required;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DiscoverMilestoneWidget$DiscoverMilestoneWidgetViewType#ADAPTER", jsonName = "viewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 9)
    @NotNull
    private final DiscoverMilestoneWidgetViewType view_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String widget_id;

    public DiscoverMilestoneWidget(String str, long j2, List list, long j3, Callout callout, MileStoneEligibilityCriteria mileStoneEligibilityCriteria, AnimationType animationType, DiscoverMilestoneWidgetViewType discoverMilestoneWidgetViewType, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0L : j2, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) == 0 ? j3 : 0L, (i2 & 16) != 0 ? null : callout, (i2 & 32) != 0 ? null : mileStoneEligibilityCriteria, (i2 & 64) != 0 ? AnimationType.ANIMATION_TYPE_INVALID.INSTANCE : animationType, (i2 & 128) != 0 ? DiscoverMilestoneWidgetViewType.DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_INVALID.INSTANCE : discoverMilestoneWidgetViewType, (i2 & 256) == 0 ? analytics : null, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static DiscoverMilestoneWidget a(DiscoverMilestoneWidget discoverMilestoneWidget, List list, Callout callout, MileStoneEligibilityCriteria mileStoneEligibilityCriteria, Analytics analytics, ByteString byteString) {
        String str = discoverMilestoneWidget.widget_id;
        long j2 = discoverMilestoneWidget.total_orders_required;
        long j3 = discoverMilestoneWidget.current_state_index;
        AnimationType animationType = discoverMilestoneWidget.animation_type;
        DiscoverMilestoneWidgetViewType discoverMilestoneWidgetViewType = discoverMilestoneWidget.view_type;
        discoverMilestoneWidget.getClass();
        return new DiscoverMilestoneWidget(str, j2, list, j3, callout, mileStoneEligibilityCriteria, animationType, discoverMilestoneWidgetViewType, analytics, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DiscoverMilestoneWidget)) {
            return false;
        }
        DiscoverMilestoneWidget discoverMilestoneWidget = (DiscoverMilestoneWidget) obj;
        return Intrinsics.e(unknownFields(), discoverMilestoneWidget.unknownFields()) && Intrinsics.e(this.widget_id, discoverMilestoneWidget.widget_id) && this.total_orders_required == discoverMilestoneWidget.total_orders_required && Intrinsics.e(this.milestones, discoverMilestoneWidget.milestones) && this.current_state_index == discoverMilestoneWidget.current_state_index && Intrinsics.e(this.callout, discoverMilestoneWidget.callout) && Intrinsics.e(this.criteria_unlock_next_milestone, discoverMilestoneWidget.criteria_unlock_next_milestone) && Intrinsics.e(this.animation_type, discoverMilestoneWidget.animation_type) && Intrinsics.e(this.view_type, discoverMilestoneWidget.view_type) && Intrinsics.e(this.analytics, discoverMilestoneWidget.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final AnimationType getAnimation_type() {
        return this.animation_type;
    }

    public final Callout getCallout() {
        return this.callout;
    }

    public final MileStoneEligibilityCriteria getCriteria_unlock_next_milestone() {
        return this.criteria_unlock_next_milestone;
    }

    public final long getCurrent_state_index() {
        return this.current_state_index;
    }

    @NotNull
    public final List<Milestone> getMilestones() {
        return this.milestones;
    }

    public final long getTotal_orders_required() {
        return this.total_orders_required;
    }

    @NotNull
    public final DiscoverMilestoneWidgetViewType getView_type() {
        return this.view_type;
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
        int iC = androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.c(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.widget_id), 37, this.total_orders_required), 37, this.milestones), 37, this.current_state_index);
        Callout callout = this.callout;
        int iHashCode = (iC + (callout != null ? callout.hashCode() : 0)) * 37;
        MileStoneEligibilityCriteria mileStoneEligibilityCriteria = this.criteria_unlock_next_milestone;
        int iHashCode2 = (this.view_type.hashCode() + ((this.animation_type.hashCode() + ((iHashCode + (mileStoneEligibilityCriteria != null ? mileStoneEligibilityCriteria.hashCode() : 0)) * 37)) * 37)) * 37;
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
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        com.google.android.gms.internal.ads.a.o(this.total_orders_required, "total_orders_required=", arrayList);
        if (!this.milestones.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("milestones=", arrayList, this.milestones);
        }
        com.google.android.gms.internal.ads.a.o(this.current_state_index, "current_state_index=", arrayList);
        Callout callout = this.callout;
        if (callout != null) {
            arrayList.add("callout=" + callout);
        }
        MileStoneEligibilityCriteria mileStoneEligibilityCriteria = this.criteria_unlock_next_milestone;
        if (mileStoneEligibilityCriteria != null) {
            arrayList.add("criteria_unlock_next_milestone=" + mileStoneEligibilityCriteria);
        }
        arrayList.add("animation_type=" + this.animation_type);
        arrayList.add("view_type=" + this.view_type);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "DiscoverMilestoneWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/DiscoverMilestoneWidget$DiscoverMilestoneWidgetViewType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_INVALID", "DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_HORIZONTAL", "DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_VERTICAL", "DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_IM_HORIZONTAL", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/DiscoverMilestoneWidget$DiscoverMilestoneWidgetViewType$DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_HORIZONTAL;", "Lcom/swiggy/presentation/food/v2/DiscoverMilestoneWidget$DiscoverMilestoneWidgetViewType$DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_IM_HORIZONTAL;", "Lcom/swiggy/presentation/food/v2/DiscoverMilestoneWidget$DiscoverMilestoneWidgetViewType$DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/DiscoverMilestoneWidget$DiscoverMilestoneWidgetViewType$DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_VERTICAL;", "Lcom/swiggy/presentation/food/v2/DiscoverMilestoneWidget$DiscoverMilestoneWidgetViewType$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class DiscoverMilestoneWidgetViewType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<DiscoverMilestoneWidgetViewType> ADAPTER = new w2(kotlin.jvm.internal.q.a(DiscoverMilestoneWidgetViewType.class), Syntax.PROTO_3, DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27090a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/DiscoverMilestoneWidget$DiscoverMilestoneWidgetViewType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/DiscoverMilestoneWidget$DiscoverMilestoneWidgetViewType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static DiscoverMilestoneWidgetViewType a(int i2) {
                if (i2 == 0) {
                    return DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_HORIZONTAL.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_IM_HORIZONTAL.INSTANCE;
                }
                return DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_VERTICAL.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DiscoverMilestoneWidget$DiscoverMilestoneWidgetViewType$DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_HORIZONTAL;", "Lcom/swiggy/presentation/food/v2/DiscoverMilestoneWidget$DiscoverMilestoneWidgetViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_HORIZONTAL extends DiscoverMilestoneWidgetViewType {

            @NotNull
            public static final DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_HORIZONTAL INSTANCE = new DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_HORIZONTAL();

            private DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_HORIZONTAL() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_HORIZONTAL);
            }

            public final int hashCode() {
                return 1090655637;
            }

            public final String toString() {
                return "DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_HORIZONTAL";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DiscoverMilestoneWidget$DiscoverMilestoneWidgetViewType$DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_IM_HORIZONTAL;", "Lcom/swiggy/presentation/food/v2/DiscoverMilestoneWidget$DiscoverMilestoneWidgetViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_IM_HORIZONTAL extends DiscoverMilestoneWidgetViewType {

            @NotNull
            public static final DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_IM_HORIZONTAL INSTANCE = new DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_IM_HORIZONTAL();

            private DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_IM_HORIZONTAL() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_IM_HORIZONTAL);
            }

            public final int hashCode() {
                return 1731790606;
            }

            public final String toString() {
                return "DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_IM_HORIZONTAL";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DiscoverMilestoneWidget$DiscoverMilestoneWidgetViewType$DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/DiscoverMilestoneWidget$DiscoverMilestoneWidgetViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_INVALID extends DiscoverMilestoneWidgetViewType {

            @NotNull
            public static final DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_INVALID INSTANCE = new DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_INVALID();

            private DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_INVALID);
            }

            public final int hashCode() {
                return -749322746;
            }

            public final String toString() {
                return "DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DiscoverMilestoneWidget$DiscoverMilestoneWidgetViewType$DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_VERTICAL;", "Lcom/swiggy/presentation/food/v2/DiscoverMilestoneWidget$DiscoverMilestoneWidgetViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_VERTICAL extends DiscoverMilestoneWidgetViewType {

            @NotNull
            public static final DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_VERTICAL INSTANCE = new DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_VERTICAL();

            private DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_VERTICAL() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_VERTICAL);
            }

            public final int hashCode() {
                return -67134169;
            }

            public final String toString() {
                return "DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_VERTICAL";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/DiscoverMilestoneWidget$DiscoverMilestoneWidgetViewType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/DiscoverMilestoneWidget$DiscoverMilestoneWidgetViewType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends DiscoverMilestoneWidgetViewType {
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

            @Override // com.swiggy.presentation.food.v2.DiscoverMilestoneWidget.DiscoverMilestoneWidgetViewType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27090a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private DiscoverMilestoneWidgetViewType(int i2) {
            this.f27090a = i2;
        }

        @NotNull
        public static final DiscoverMilestoneWidgetViewType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27090a() {
            return this.f27090a;
        }

        public /* synthetic */ DiscoverMilestoneWidgetViewType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public DiscoverMilestoneWidget() {
        this(null, 0L, null, 0L, null, null, null, null, null, null, 1023, null);
    }

    public DiscoverMilestoneWidget(@NotNull String str, long j2, @NotNull List<Milestone> list, long j3, Callout callout, MileStoneEligibilityCriteria mileStoneEligibilityCriteria, @NotNull AnimationType animationType, @NotNull DiscoverMilestoneWidgetViewType discoverMilestoneWidgetViewType, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.widget_id = str;
        this.total_orders_required = j2;
        this.current_state_index = j3;
        this.callout = callout;
        this.criteria_unlock_next_milestone = mileStoneEligibilityCriteria;
        this.animation_type = animationType;
        this.view_type = discoverMilestoneWidgetViewType;
        this.analytics = analytics;
        this.milestones = Internal.immutableCopyOf("milestones", list);
    }
}
