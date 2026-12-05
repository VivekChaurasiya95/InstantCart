package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.swiggy.gandalf.widgets.v2.Analytics;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dBK\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/swiggy/presentation/food/v2/Milestone;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState;", "state", "Lcom/swiggy/presentation/food/v2/AnimationInfo;", "animation_info", "Lcom/swiggy/presentation/food/v2/Callout;", "callout", "additional_callout", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState;Lcom/swiggy/presentation/food/v2/AnimationInfo;Lcom/swiggy/presentation/food/v2/Callout;Lcom/swiggy/presentation/food/v2/Callout;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState;", "getState", "()Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState;", "Lcom/swiggy/presentation/food/v2/AnimationInfo;", "getAnimation_info", "()Lcom/swiggy/presentation/food/v2/AnimationInfo;", "Lcom/swiggy/presentation/food/v2/Callout;", "getCallout", "()Lcom/swiggy/presentation/food/v2/Callout;", "getAdditional_callout", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "MilestoneState", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Milestone extends Message {

    @NotNull
    public static final ProtoAdapter<Milestone> ADAPTER = new k7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Milestone.class), "type.googleapis.com/swiggy.presentation.food.v2.Milestone", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/discover_milestones.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Callout#ADAPTER", jsonName = "additionalCallout", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Callout additional_callout;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.presentation.food.v2.AnimationInfo#ADAPTER", jsonName = "animationInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final AnimationInfo animation_info;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Callout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Callout callout;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Milestone$MilestoneState#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final MilestoneState state;

    public /* synthetic */ Milestone(MilestoneState milestoneState, AnimationInfo animationInfo, Callout callout, Callout callout2, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? MilestoneState.MILESTONE_STATE_INVALID.INSTANCE : milestoneState, (i2 & 2) != 0 ? null : animationInfo, (i2 & 4) != 0 ? null : callout, (i2 & 8) != 0 ? null : callout2, (i2 & 16) != 0 ? null : analytics, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static Milestone a(Milestone milestone, AnimationInfo animationInfo, Callout callout, Callout callout2, Analytics analytics, ByteString byteString) {
        MilestoneState milestoneState = milestone.state;
        milestone.getClass();
        return new Milestone(milestoneState, animationInfo, callout, callout2, analytics, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Milestone)) {
            return false;
        }
        Milestone milestone = (Milestone) obj;
        return Intrinsics.e(unknownFields(), milestone.unknownFields()) && Intrinsics.e(this.state, milestone.state) && Intrinsics.e(this.animation_info, milestone.animation_info) && Intrinsics.e(this.callout, milestone.callout) && Intrinsics.e(this.additional_callout, milestone.additional_callout) && Intrinsics.e(this.analytics, milestone.analytics);
    }

    public final Callout getAdditional_callout() {
        return this.additional_callout;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final AnimationInfo getAnimation_info() {
        return this.animation_info;
    }

    public final Callout getCallout() {
        return this.callout;
    }

    @NotNull
    public final MilestoneState getState() {
        return this.state;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.state.hashCode() + (unknownFields().hashCode() * 37)) * 37;
        AnimationInfo animationInfo = this.animation_info;
        int iHashCode2 = (iHashCode + (animationInfo != null ? animationInfo.hashCode() : 0)) * 37;
        Callout callout = this.callout;
        int iHashCode3 = (iHashCode2 + (callout != null ? callout.hashCode() : 0)) * 37;
        Callout callout2 = this.additional_callout;
        int iHashCode4 = (iHashCode3 + (callout2 != null ? callout2.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode5 = iHashCode4 + (analytics != null ? analytics.hashCode() : 0);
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
        arrayList.add("state=" + this.state);
        AnimationInfo animationInfo = this.animation_info;
        if (animationInfo != null) {
            arrayList.add("animation_info=" + animationInfo);
        }
        Callout callout = this.callout;
        if (callout != null) {
            arrayList.add("callout=" + callout);
        }
        Callout callout2 = this.additional_callout;
        if (callout2 != null) {
            arrayList.add("additional_callout=" + callout2);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "Milestone{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "MILESTONE_STATE_INVALID", "MILESTONE_STATE_LOCKED", "MILESTONE_STATE_INTERMEDIATE", "MILESTONE_STATE_UNLOCKED", "MILESTONE_STATE_USED", "MILESTONE_STATE_EXPIRED", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState$MILESTONE_STATE_EXPIRED;", "Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState$MILESTONE_STATE_INTERMEDIATE;", "Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState$MILESTONE_STATE_INVALID;", "Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState$MILESTONE_STATE_LOCKED;", "Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState$MILESTONE_STATE_UNLOCKED;", "Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState$MILESTONE_STATE_USED;", "Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class MilestoneState implements WireEnum {

        @NotNull
        public static final ProtoAdapter<MilestoneState> ADAPTER = new l7(kotlin.jvm.internal.q.a(MilestoneState.class), Syntax.PROTO_3, MILESTONE_STATE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27111a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static MilestoneState a(int i2) {
                if (i2 == 0) {
                    return MILESTONE_STATE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return MILESTONE_STATE_LOCKED.INSTANCE;
                }
                if (i2 == 2) {
                    return MILESTONE_STATE_INTERMEDIATE.INSTANCE;
                }
                if (i2 == 3) {
                    return MILESTONE_STATE_UNLOCKED.INSTANCE;
                }
                if (i2 != 4) {
                    return i2 != 5 ? new Unrecognized(i2) : MILESTONE_STATE_EXPIRED.INSTANCE;
                }
                return MILESTONE_STATE_USED.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState$MILESTONE_STATE_EXPIRED;", "Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class MILESTONE_STATE_EXPIRED extends MilestoneState {

            @NotNull
            public static final MILESTONE_STATE_EXPIRED INSTANCE = new MILESTONE_STATE_EXPIRED();

            private MILESTONE_STATE_EXPIRED() {
                super(5, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof MILESTONE_STATE_EXPIRED);
            }

            public final int hashCode() {
                return -349122334;
            }

            public final String toString() {
                return "MILESTONE_STATE_EXPIRED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState$MILESTONE_STATE_INTERMEDIATE;", "Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class MILESTONE_STATE_INTERMEDIATE extends MilestoneState {

            @NotNull
            public static final MILESTONE_STATE_INTERMEDIATE INSTANCE = new MILESTONE_STATE_INTERMEDIATE();

            private MILESTONE_STATE_INTERMEDIATE() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof MILESTONE_STATE_INTERMEDIATE);
            }

            public final int hashCode() {
                return 2133536060;
            }

            public final String toString() {
                return "MILESTONE_STATE_INTERMEDIATE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState$MILESTONE_STATE_INVALID;", "Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class MILESTONE_STATE_INVALID extends MilestoneState {

            @NotNull
            public static final MILESTONE_STATE_INVALID INSTANCE = new MILESTONE_STATE_INVALID();

            private MILESTONE_STATE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof MILESTONE_STATE_INVALID);
            }

            public final int hashCode() {
                return -1375069260;
            }

            public final String toString() {
                return "MILESTONE_STATE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState$MILESTONE_STATE_LOCKED;", "Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class MILESTONE_STATE_LOCKED extends MilestoneState {

            @NotNull
            public static final MILESTONE_STATE_LOCKED INSTANCE = new MILESTONE_STATE_LOCKED();

            private MILESTONE_STATE_LOCKED() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof MILESTONE_STATE_LOCKED);
            }

            public final int hashCode() {
                return -927934067;
            }

            public final String toString() {
                return "MILESTONE_STATE_LOCKED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState$MILESTONE_STATE_UNLOCKED;", "Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class MILESTONE_STATE_UNLOCKED extends MilestoneState {

            @NotNull
            public static final MILESTONE_STATE_UNLOCKED INSTANCE = new MILESTONE_STATE_UNLOCKED();

            private MILESTONE_STATE_UNLOCKED() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof MILESTONE_STATE_UNLOCKED);
            }

            public final int hashCode() {
                return -512214874;
            }

            public final String toString() {
                return "MILESTONE_STATE_UNLOCKED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState$MILESTONE_STATE_USED;", "Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class MILESTONE_STATE_USED extends MilestoneState {

            @NotNull
            public static final MILESTONE_STATE_USED INSTANCE = new MILESTONE_STATE_USED();

            private MILESTONE_STATE_USED() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof MILESTONE_STATE_USED);
            }

            public final int hashCode() {
                return -756000000;
            }

            public final String toString() {
                return "MILESTONE_STATE_USED";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState$Unrecognized;", "Lcom/swiggy/presentation/food/v2/Milestone$MilestoneState;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends MilestoneState {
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

            @Override // com.swiggy.presentation.food.v2.Milestone.MilestoneState, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27111a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private MilestoneState(int i2) {
            this.f27111a = i2;
        }

        @NotNull
        public static final MilestoneState fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27111a() {
            return this.f27111a;
        }

        public /* synthetic */ MilestoneState(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public Milestone() {
        this(null, null, null, null, null, null, 63, null);
    }

    public Milestone(@NotNull MilestoneState milestoneState, AnimationInfo animationInfo, Callout callout, Callout callout2, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.state = milestoneState;
        this.animation_info = animationInfo;
        this.callout = callout;
        this.additional_callout = callout2;
        this.analytics = analytics;
    }
}
