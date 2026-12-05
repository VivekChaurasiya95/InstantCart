package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CtaBehaviour;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "CTA_BEHAVIOUR_INVALID", "CTA_BEHAVIOUR_ON_SCROLL", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/CtaBehaviour$CTA_BEHAVIOUR_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/CtaBehaviour$CTA_BEHAVIOUR_ON_SCROLL;", "Lcom/swiggy/gandalf/widgets/v2/CtaBehaviour$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class CtaBehaviour implements WireEnum {

    @NotNull
    public static final ProtoAdapter<CtaBehaviour> ADAPTER = new j5(kotlin.jvm.internal.q.a(CtaBehaviour.class), Syntax.PROTO_3, CTA_BEHAVIOUR_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26710a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CtaBehaviour$CTA_BEHAVIOUR_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/CtaBehaviour;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CTA_BEHAVIOUR_INVALID extends CtaBehaviour {

        @NotNull
        public static final CTA_BEHAVIOUR_INVALID INSTANCE = new CTA_BEHAVIOUR_INVALID();

        private CTA_BEHAVIOUR_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CTA_BEHAVIOUR_INVALID);
        }

        public final int hashCode() {
            return 1780407944;
        }

        public final String toString() {
            return "CTA_BEHAVIOUR_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CtaBehaviour$CTA_BEHAVIOUR_ON_SCROLL;", "Lcom/swiggy/gandalf/widgets/v2/CtaBehaviour;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CTA_BEHAVIOUR_ON_SCROLL extends CtaBehaviour {

        @NotNull
        public static final CTA_BEHAVIOUR_ON_SCROLL INSTANCE = new CTA_BEHAVIOUR_ON_SCROLL();

        private CTA_BEHAVIOUR_ON_SCROLL() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CTA_BEHAVIOUR_ON_SCROLL);
        }

        public final int hashCode() {
            return -774849122;
        }

        public final String toString() {
            return "CTA_BEHAVIOUR_ON_SCROLL";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CtaBehaviour$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/CtaBehaviour;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends CtaBehaviour {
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

        @Override // com.swiggy.gandalf.widgets.v2.CtaBehaviour, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26739a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private CtaBehaviour(int i2) {
        this.f26710a = i2;
    }

    @NotNull
    public static final CtaBehaviour fromValue(int i2) {
        if (i2 != 0) {
            return i2 != 1 ? new Unrecognized(i2) : CTA_BEHAVIOUR_ON_SCROLL.INSTANCE;
        }
        return CTA_BEHAVIOUR_INVALID.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26739a() {
        return this.f26710a;
    }

    public /* synthetic */ CtaBehaviour(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
