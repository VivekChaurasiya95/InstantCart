package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GradientType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "GRADIENT_TYPE_INVALID", "GRADIENT_TYPE_TOP", "GRADIENT_TYPE_BOTTOM", "GRADIENT_TYPE_OVERALL", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/GradientType$GRADIENT_TYPE_BOTTOM;", "Lcom/swiggy/gandalf/widgets/v2/GradientType$GRADIENT_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/GradientType$GRADIENT_TYPE_OVERALL;", "Lcom/swiggy/gandalf/widgets/v2/GradientType$GRADIENT_TYPE_TOP;", "Lcom/swiggy/gandalf/widgets/v2/GradientType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class GradientType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<GradientType> ADAPTER = new l9(kotlin.jvm.internal.q.a(GradientType.class), Syntax.PROTO_3, GRADIENT_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26736a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GradientType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/GradientType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static GradientType a(int i2) {
            if (i2 == 0) {
                return GRADIENT_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return GRADIENT_TYPE_TOP.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : GRADIENT_TYPE_OVERALL.INSTANCE;
            }
            return GRADIENT_TYPE_BOTTOM.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GradientType$GRADIENT_TYPE_BOTTOM;", "Lcom/swiggy/gandalf/widgets/v2/GradientType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class GRADIENT_TYPE_BOTTOM extends GradientType {

        @NotNull
        public static final GRADIENT_TYPE_BOTTOM INSTANCE = new GRADIENT_TYPE_BOTTOM();

        private GRADIENT_TYPE_BOTTOM() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof GRADIENT_TYPE_BOTTOM);
        }

        public final int hashCode() {
            return 320762690;
        }

        public final String toString() {
            return "GRADIENT_TYPE_BOTTOM";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GradientType$GRADIENT_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/GradientType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class GRADIENT_TYPE_INVALID extends GradientType {

        @NotNull
        public static final GRADIENT_TYPE_INVALID INSTANCE = new GRADIENT_TYPE_INVALID();

        private GRADIENT_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof GRADIENT_TYPE_INVALID);
        }

        public final int hashCode() {
            return -1051051104;
        }

        public final String toString() {
            return "GRADIENT_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GradientType$GRADIENT_TYPE_OVERALL;", "Lcom/swiggy/gandalf/widgets/v2/GradientType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class GRADIENT_TYPE_OVERALL extends GradientType {

        @NotNull
        public static final GRADIENT_TYPE_OVERALL INSTANCE = new GRADIENT_TYPE_OVERALL();

        private GRADIENT_TYPE_OVERALL() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof GRADIENT_TYPE_OVERALL);
        }

        public final int hashCode() {
            return 192833014;
        }

        public final String toString() {
            return "GRADIENT_TYPE_OVERALL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GradientType$GRADIENT_TYPE_TOP;", "Lcom/swiggy/gandalf/widgets/v2/GradientType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class GRADIENT_TYPE_TOP extends GradientType {

        @NotNull
        public static final GRADIENT_TYPE_TOP INSTANCE = new GRADIENT_TYPE_TOP();

        private GRADIENT_TYPE_TOP() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof GRADIENT_TYPE_TOP);
        }

        public final int hashCode() {
            return 1347440510;
        }

        public final String toString() {
            return "GRADIENT_TYPE_TOP";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GradientType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/GradientType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends GradientType {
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

        @Override // com.swiggy.gandalf.widgets.v2.GradientType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26736a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private GradientType(int i2) {
        this.f26736a = i2;
    }

    @NotNull
    public static final GradientType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26736a() {
        return this.f26736a;
    }

    public /* synthetic */ GradientType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
