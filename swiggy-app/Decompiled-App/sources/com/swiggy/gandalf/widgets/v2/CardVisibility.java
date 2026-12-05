package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CardVisibility;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "CARD_VISIBILITY_INVALID", "CARD_VISIBILITY_VISIBLE", "CARD_VISIBILITY_NOT_VISIBLE", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/CardVisibility$CARD_VISIBILITY_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/CardVisibility$CARD_VISIBILITY_NOT_VISIBLE;", "Lcom/swiggy/gandalf/widgets/v2/CardVisibility$CARD_VISIBILITY_VISIBLE;", "Lcom/swiggy/gandalf/widgets/v2/CardVisibility$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class CardVisibility implements WireEnum {

    @NotNull
    public static final ProtoAdapter<CardVisibility> ADAPTER = new e3(kotlin.jvm.internal.q.a(CardVisibility.class), Syntax.PROTO_3, CARD_VISIBILITY_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26699a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CardVisibility$CARD_VISIBILITY_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/CardVisibility;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CARD_VISIBILITY_INVALID extends CardVisibility {

        @NotNull
        public static final CARD_VISIBILITY_INVALID INSTANCE = new CARD_VISIBILITY_INVALID();

        private CARD_VISIBILITY_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CARD_VISIBILITY_INVALID);
        }

        public final int hashCode() {
            return -2061762672;
        }

        public final String toString() {
            return "CARD_VISIBILITY_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CardVisibility$CARD_VISIBILITY_NOT_VISIBLE;", "Lcom/swiggy/gandalf/widgets/v2/CardVisibility;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CARD_VISIBILITY_NOT_VISIBLE extends CardVisibility {

        @NotNull
        public static final CARD_VISIBILITY_NOT_VISIBLE INSTANCE = new CARD_VISIBILITY_NOT_VISIBLE();

        private CARD_VISIBILITY_NOT_VISIBLE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CARD_VISIBILITY_NOT_VISIBLE);
        }

        public final int hashCode() {
            return -2088702977;
        }

        public final String toString() {
            return "CARD_VISIBILITY_NOT_VISIBLE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CardVisibility$CARD_VISIBILITY_VISIBLE;", "Lcom/swiggy/gandalf/widgets/v2/CardVisibility;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CARD_VISIBILITY_VISIBLE extends CardVisibility {

        @NotNull
        public static final CARD_VISIBILITY_VISIBLE INSTANCE = new CARD_VISIBILITY_VISIBLE();

        private CARD_VISIBILITY_VISIBLE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CARD_VISIBILITY_VISIBLE);
        }

        public final int hashCode() {
            return 740163083;
        }

        public final String toString() {
            return "CARD_VISIBILITY_VISIBLE";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CardVisibility$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/CardVisibility;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends CardVisibility {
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

        @Override // com.swiggy.gandalf.widgets.v2.CardVisibility, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26716a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private CardVisibility(int i2) {
        this.f26699a = i2;
    }

    @NotNull
    public static final CardVisibility fromValue(int i2) {
        if (i2 == 0) {
            return CARD_VISIBILITY_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : CARD_VISIBILITY_NOT_VISIBLE.INSTANCE;
        }
        return CARD_VISIBILITY_VISIBLE.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getB() {
        return this.f26699a;
    }

    public /* synthetic */ CardVisibility(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
