package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetBehaviour;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "FACET_BEHAVIOUR_INVALID", "FACET_BEHAVIOUR_NEW_PAGE", "FACET_BEHAVIOUR_HALFCARD", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/FacetBehaviour$FACET_BEHAVIOUR_HALFCARD;", "Lcom/swiggy/gandalf/widgets/v2/FacetBehaviour$FACET_BEHAVIOUR_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FacetBehaviour$FACET_BEHAVIOUR_NEW_PAGE;", "Lcom/swiggy/gandalf/widgets/v2/FacetBehaviour$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class FacetBehaviour implements WireEnum {

    @NotNull
    public static final ProtoAdapter<FacetBehaviour> ADAPTER = new t6(kotlin.jvm.internal.q.a(FacetBehaviour.class), Syntax.PROTO_3, FACET_BEHAVIOUR_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26719a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetBehaviour$FACET_BEHAVIOUR_HALFCARD;", "Lcom/swiggy/gandalf/widgets/v2/FacetBehaviour;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FACET_BEHAVIOUR_HALFCARD extends FacetBehaviour {

        @NotNull
        public static final FACET_BEHAVIOUR_HALFCARD INSTANCE = new FACET_BEHAVIOUR_HALFCARD();

        private FACET_BEHAVIOUR_HALFCARD() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FACET_BEHAVIOUR_HALFCARD);
        }

        public final int hashCode() {
            return 1578665810;
        }

        public final String toString() {
            return "FACET_BEHAVIOUR_HALFCARD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetBehaviour$FACET_BEHAVIOUR_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FacetBehaviour;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FACET_BEHAVIOUR_INVALID extends FacetBehaviour {

        @NotNull
        public static final FACET_BEHAVIOUR_INVALID INSTANCE = new FACET_BEHAVIOUR_INVALID();

        private FACET_BEHAVIOUR_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FACET_BEHAVIOUR_INVALID);
        }

        public final int hashCode() {
            return 2012439144;
        }

        public final String toString() {
            return "FACET_BEHAVIOUR_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetBehaviour$FACET_BEHAVIOUR_NEW_PAGE;", "Lcom/swiggy/gandalf/widgets/v2/FacetBehaviour;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FACET_BEHAVIOUR_NEW_PAGE extends FacetBehaviour {

        @NotNull
        public static final FACET_BEHAVIOUR_NEW_PAGE INSTANCE = new FACET_BEHAVIOUR_NEW_PAGE();

        private FACET_BEHAVIOUR_NEW_PAGE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FACET_BEHAVIOUR_NEW_PAGE);
        }

        public final int hashCode() {
            return -1255931011;
        }

        public final String toString() {
            return "FACET_BEHAVIOUR_NEW_PAGE";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetBehaviour$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/FacetBehaviour;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends FacetBehaviour {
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

        @Override // com.swiggy.gandalf.widgets.v2.FacetBehaviour, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26742a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private FacetBehaviour(int i2) {
        this.f26719a = i2;
    }

    @NotNull
    public static final FacetBehaviour fromValue(int i2) {
        if (i2 == 0) {
            return FACET_BEHAVIOUR_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : FACET_BEHAVIOUR_HALFCARD.INSTANCE;
        }
        return FACET_BEHAVIOUR_NEW_PAGE.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26742a() {
        return this.f26719a;
    }

    public /* synthetic */ FacetBehaviour(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
