package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButtonVariant;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "FLOATING_PROGRESS_BUTTON_VARIANT_INVALID", "FLOATING_PROGRESS_BUTTON_VARIANT_INSIDE", "FLOATING_PROGRESS_BUTTON_VARIANT_OUTSIDE", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButtonVariant$FLOATING_PROGRESS_BUTTON_VARIANT_INSIDE;", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButtonVariant$FLOATING_PROGRESS_BUTTON_VARIANT_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButtonVariant$FLOATING_PROGRESS_BUTTON_VARIANT_OUTSIDE;", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButtonVariant$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class FloatingProgressButtonVariant implements WireEnum {

    @NotNull
    public static final ProtoAdapter<FloatingProgressButtonVariant> ADAPTER = new c8(kotlin.jvm.internal.q.a(FloatingProgressButtonVariant.class), Syntax.PROTO_3, FLOATING_PROGRESS_BUTTON_VARIANT_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26730a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButtonVariant$FLOATING_PROGRESS_BUTTON_VARIANT_INSIDE;", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButtonVariant;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FLOATING_PROGRESS_BUTTON_VARIANT_INSIDE extends FloatingProgressButtonVariant {

        @NotNull
        public static final FLOATING_PROGRESS_BUTTON_VARIANT_INSIDE INSTANCE = new FLOATING_PROGRESS_BUTTON_VARIANT_INSIDE();

        private FLOATING_PROGRESS_BUTTON_VARIANT_INSIDE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FLOATING_PROGRESS_BUTTON_VARIANT_INSIDE);
        }

        public final int hashCode() {
            return -816023655;
        }

        public final String toString() {
            return "FLOATING_PROGRESS_BUTTON_VARIANT_INSIDE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButtonVariant$FLOATING_PROGRESS_BUTTON_VARIANT_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButtonVariant;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FLOATING_PROGRESS_BUTTON_VARIANT_INVALID extends FloatingProgressButtonVariant {

        @NotNull
        public static final FLOATING_PROGRESS_BUTTON_VARIANT_INVALID INSTANCE = new FLOATING_PROGRESS_BUTTON_VARIANT_INVALID();

        private FLOATING_PROGRESS_BUTTON_VARIANT_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FLOATING_PROGRESS_BUTTON_VARIANT_INVALID);
        }

        public final int hashCode() {
            return 475610586;
        }

        public final String toString() {
            return "FLOATING_PROGRESS_BUTTON_VARIANT_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButtonVariant$FLOATING_PROGRESS_BUTTON_VARIANT_OUTSIDE;", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButtonVariant;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FLOATING_PROGRESS_BUTTON_VARIANT_OUTSIDE extends FloatingProgressButtonVariant {

        @NotNull
        public static final FLOATING_PROGRESS_BUTTON_VARIANT_OUTSIDE INSTANCE = new FLOATING_PROGRESS_BUTTON_VARIANT_OUTSIDE();

        private FLOATING_PROGRESS_BUTTON_VARIANT_OUTSIDE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FLOATING_PROGRESS_BUTTON_VARIANT_OUTSIDE);
        }

        public final int hashCode() {
            return 1704755592;
        }

        public final String toString() {
            return "FLOATING_PROGRESS_BUTTON_VARIANT_OUTSIDE";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButtonVariant$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButtonVariant;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends FloatingProgressButtonVariant {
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

        @Override // com.swiggy.gandalf.widgets.v2.FloatingProgressButtonVariant, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26730a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private FloatingProgressButtonVariant(int i2) {
        this.f26730a = i2;
    }

    @NotNull
    public static final FloatingProgressButtonVariant fromValue(int i2) {
        if (i2 == 0) {
            return FLOATING_PROGRESS_BUTTON_VARIANT_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : FLOATING_PROGRESS_BUTTON_VARIANT_OUTSIDE.INSTANCE;
        }
        return FLOATING_PROGRESS_BUTTON_VARIANT_INSIDE.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26730a() {
        return this.f26730a;
    }

    public /* synthetic */ FloatingProgressButtonVariant(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
