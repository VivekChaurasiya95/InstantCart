package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ScrollAnchorBehaviourType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "SCROLL_ANCHOR_BEHAVIOUR_TYPE_INVALID", "SCROLL_ANCHOR_BEHAVIOUR_TYPE_MEAL", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchorBehaviourType$SCROLL_ANCHOR_BEHAVIOUR_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchorBehaviourType$SCROLL_ANCHOR_BEHAVIOUR_TYPE_MEAL;", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchorBehaviourType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ScrollAnchorBehaviourType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<ScrollAnchorBehaviourType> ADAPTER = new yk(kotlin.jvm.internal.q.a(ScrollAnchorBehaviourType.class), Syntax.PROTO_3, SCROLL_ANCHOR_BEHAVIOUR_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26793a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ScrollAnchorBehaviourType$SCROLL_ANCHOR_BEHAVIOUR_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchorBehaviourType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SCROLL_ANCHOR_BEHAVIOUR_TYPE_INVALID extends ScrollAnchorBehaviourType {

        @NotNull
        public static final SCROLL_ANCHOR_BEHAVIOUR_TYPE_INVALID INSTANCE = new SCROLL_ANCHOR_BEHAVIOUR_TYPE_INVALID();

        private SCROLL_ANCHOR_BEHAVIOUR_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SCROLL_ANCHOR_BEHAVIOUR_TYPE_INVALID);
        }

        public final int hashCode() {
            return 231833992;
        }

        public final String toString() {
            return "SCROLL_ANCHOR_BEHAVIOUR_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ScrollAnchorBehaviourType$SCROLL_ANCHOR_BEHAVIOUR_TYPE_MEAL;", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchorBehaviourType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SCROLL_ANCHOR_BEHAVIOUR_TYPE_MEAL extends ScrollAnchorBehaviourType {

        @NotNull
        public static final SCROLL_ANCHOR_BEHAVIOUR_TYPE_MEAL INSTANCE = new SCROLL_ANCHOR_BEHAVIOUR_TYPE_MEAL();

        private SCROLL_ANCHOR_BEHAVIOUR_TYPE_MEAL() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SCROLL_ANCHOR_BEHAVIOUR_TYPE_MEAL);
        }

        public final int hashCode() {
            return -1695609422;
        }

        public final String toString() {
            return "SCROLL_ANCHOR_BEHAVIOUR_TYPE_MEAL";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ScrollAnchorBehaviourType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchorBehaviourType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends ScrollAnchorBehaviourType {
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

        @Override // com.swiggy.gandalf.widgets.v2.ScrollAnchorBehaviourType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26720a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private ScrollAnchorBehaviourType(int i2) {
        this.f26793a = i2;
    }

    @NotNull
    public static final ScrollAnchorBehaviourType fromValue(int i2) {
        if (i2 != 0) {
            return i2 != 1 ? new Unrecognized(i2) : SCROLL_ANCHOR_BEHAVIOUR_TYPE_MEAL.INSTANCE;
        }
        return SCROLL_ANCHOR_BEHAVIOUR_TYPE_INVALID.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26720a() {
        return this.f26793a;
    }

    public /* synthetic */ ScrollAnchorBehaviourType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
