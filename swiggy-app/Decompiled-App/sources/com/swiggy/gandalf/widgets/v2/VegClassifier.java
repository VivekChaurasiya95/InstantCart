package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "VEG_CLASSIFIER_INVALID", "VEG_CLASSIFIER_VEG", "VEG_CLASSIFIER_NONVEG", "VEG_CLASSIFIER_EGG", "VEG_CLASSIFIER_NOT_APPLICABLE", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier$VEG_CLASSIFIER_EGG;", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier$VEG_CLASSIFIER_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier$VEG_CLASSIFIER_NONVEG;", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier$VEG_CLASSIFIER_NOT_APPLICABLE;", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier$VEG_CLASSIFIER_VEG;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class VegClassifier implements WireEnum {

    @NotNull
    public static final ProtoAdapter<VegClassifier> ADAPTER = new kq(kotlin.jvm.internal.q.a(VegClassifier.class), Syntax.PROTO_3, VEG_CLASSIFIER_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26813a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VegClassifier$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static VegClassifier a(int i2) {
            if (i2 == 0) {
                return VEG_CLASSIFIER_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return VEG_CLASSIFIER_VEG.INSTANCE;
            }
            if (i2 == 2) {
                return VEG_CLASSIFIER_NONVEG.INSTANCE;
            }
            if (i2 != 3) {
                return i2 != 4 ? new Unrecognized(i2) : VEG_CLASSIFIER_NOT_APPLICABLE.INSTANCE;
            }
            return VEG_CLASSIFIER_EGG.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VegClassifier$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends VegClassifier {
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

        @Override // com.swiggy.gandalf.widgets.v2.VegClassifier, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26696a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VegClassifier$VEG_CLASSIFIER_EGG;", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class VEG_CLASSIFIER_EGG extends VegClassifier {

        @NotNull
        public static final VEG_CLASSIFIER_EGG INSTANCE = new VEG_CLASSIFIER_EGG();

        private VEG_CLASSIFIER_EGG() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof VEG_CLASSIFIER_EGG);
        }

        public final int hashCode() {
            return 1581026022;
        }

        public final String toString() {
            return "VEG_CLASSIFIER_EGG";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VegClassifier$VEG_CLASSIFIER_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class VEG_CLASSIFIER_INVALID extends VegClassifier {

        @NotNull
        public static final VEG_CLASSIFIER_INVALID INSTANCE = new VEG_CLASSIFIER_INVALID();

        private VEG_CLASSIFIER_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof VEG_CLASSIFIER_INVALID);
        }

        public final int hashCode() {
            return 1712165976;
        }

        public final String toString() {
            return "VEG_CLASSIFIER_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VegClassifier$VEG_CLASSIFIER_NONVEG;", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class VEG_CLASSIFIER_NONVEG extends VegClassifier {

        @NotNull
        public static final VEG_CLASSIFIER_NONVEG INSTANCE = new VEG_CLASSIFIER_NONVEG();

        private VEG_CLASSIFIER_NONVEG() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof VEG_CLASSIFIER_NONVEG);
        }

        public final int hashCode() {
            return 2000197386;
        }

        public final String toString() {
            return "VEG_CLASSIFIER_NONVEG";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VegClassifier$VEG_CLASSIFIER_NOT_APPLICABLE;", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class VEG_CLASSIFIER_NOT_APPLICABLE extends VegClassifier {

        @NotNull
        public static final VEG_CLASSIFIER_NOT_APPLICABLE INSTANCE = new VEG_CLASSIFIER_NOT_APPLICABLE();

        private VEG_CLASSIFIER_NOT_APPLICABLE() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof VEG_CLASSIFIER_NOT_APPLICABLE);
        }

        public final int hashCode() {
            return 1642876682;
        }

        public final String toString() {
            return "VEG_CLASSIFIER_NOT_APPLICABLE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VegClassifier$VEG_CLASSIFIER_VEG;", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class VEG_CLASSIFIER_VEG extends VegClassifier {

        @NotNull
        public static final VEG_CLASSIFIER_VEG INSTANCE = new VEG_CLASSIFIER_VEG();

        private VEG_CLASSIFIER_VEG() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof VEG_CLASSIFIER_VEG);
        }

        public final int hashCode() {
            return 1581042297;
        }

        public final String toString() {
            return "VEG_CLASSIFIER_VEG";
        }
    }

    private VegClassifier(int i2) {
        this.f26813a = i2;
    }

    @NotNull
    public static final VegClassifier fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26696a() {
        return this.f26813a;
    }

    public /* synthetic */ VegClassifier(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
