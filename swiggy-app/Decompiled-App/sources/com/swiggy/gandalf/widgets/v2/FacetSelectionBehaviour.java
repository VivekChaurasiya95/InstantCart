package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetSelectionBehaviour;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "FACET_SELECTION_BEHAVIOUR_INVALID", "FACET_SELECTION_BEHAVIOUR_DESELECTIONS_DISABLED_ON_SELECTED_FACET", "FACET_SELECTION_BEHAVIOUR_DEFAULT", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/FacetSelectionBehaviour$FACET_SELECTION_BEHAVIOUR_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/FacetSelectionBehaviour$FACET_SELECTION_BEHAVIOUR_DESELECTIONS_DISABLED_ON_SELECTED_FACET;", "Lcom/swiggy/gandalf/widgets/v2/FacetSelectionBehaviour$FACET_SELECTION_BEHAVIOUR_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FacetSelectionBehaviour$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class FacetSelectionBehaviour implements WireEnum {

    @NotNull
    public static final ProtoAdapter<FacetSelectionBehaviour> ADAPTER = new u6(kotlin.jvm.internal.q.a(FacetSelectionBehaviour.class), Syntax.PROTO_3, FACET_SELECTION_BEHAVIOUR_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26720a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetSelectionBehaviour$FACET_SELECTION_BEHAVIOUR_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/FacetSelectionBehaviour;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FACET_SELECTION_BEHAVIOUR_DEFAULT extends FacetSelectionBehaviour {

        @NotNull
        public static final FACET_SELECTION_BEHAVIOUR_DEFAULT INSTANCE = new FACET_SELECTION_BEHAVIOUR_DEFAULT();

        private FACET_SELECTION_BEHAVIOUR_DEFAULT() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FACET_SELECTION_BEHAVIOUR_DEFAULT);
        }

        public final int hashCode() {
            return 1152328475;
        }

        public final String toString() {
            return "FACET_SELECTION_BEHAVIOUR_DEFAULT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetSelectionBehaviour$FACET_SELECTION_BEHAVIOUR_DESELECTIONS_DISABLED_ON_SELECTED_FACET;", "Lcom/swiggy/gandalf/widgets/v2/FacetSelectionBehaviour;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FACET_SELECTION_BEHAVIOUR_DESELECTIONS_DISABLED_ON_SELECTED_FACET extends FacetSelectionBehaviour {

        @NotNull
        public static final FACET_SELECTION_BEHAVIOUR_DESELECTIONS_DISABLED_ON_SELECTED_FACET INSTANCE = new FACET_SELECTION_BEHAVIOUR_DESELECTIONS_DISABLED_ON_SELECTED_FACET();

        private FACET_SELECTION_BEHAVIOUR_DESELECTIONS_DISABLED_ON_SELECTED_FACET() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FACET_SELECTION_BEHAVIOUR_DESELECTIONS_DISABLED_ON_SELECTED_FACET);
        }

        public final int hashCode() {
            return -628729279;
        }

        public final String toString() {
            return "FACET_SELECTION_BEHAVIOUR_DESELECTIONS_DISABLED_ON_SELECTED_FACET";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetSelectionBehaviour$FACET_SELECTION_BEHAVIOUR_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FacetSelectionBehaviour;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FACET_SELECTION_BEHAVIOUR_INVALID extends FacetSelectionBehaviour {

        @NotNull
        public static final FACET_SELECTION_BEHAVIOUR_INVALID INSTANCE = new FACET_SELECTION_BEHAVIOUR_INVALID();

        private FACET_SELECTION_BEHAVIOUR_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FACET_SELECTION_BEHAVIOUR_INVALID);
        }

        public final int hashCode() {
            return 1567309521;
        }

        public final String toString() {
            return "FACET_SELECTION_BEHAVIOUR_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetSelectionBehaviour$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/FacetSelectionBehaviour;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends FacetSelectionBehaviour {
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

        @Override // com.swiggy.gandalf.widgets.v2.FacetSelectionBehaviour, com.squareup.wire.WireEnum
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

    private FacetSelectionBehaviour(int i2) {
        this.f26720a = i2;
    }

    @NotNull
    public static final FacetSelectionBehaviour fromValue(int i2) {
        if (i2 == 0) {
            return FACET_SELECTION_BEHAVIOUR_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : FACET_SELECTION_BEHAVIOUR_DEFAULT.INSTANCE;
        }
        return FACET_SELECTION_BEHAVIOUR_DESELECTIONS_DISABLED_ON_SELECTED_FACET.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26720a() {
        return this.f26720a;
    }

    public /* synthetic */ FacetSelectionBehaviour(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
