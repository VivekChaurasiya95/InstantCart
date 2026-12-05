package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/Availability;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "AVAILABILITY_INVALID", "AVAILABILITY_AVAILABLE_TODAY", "AVAILABILITY_AVAILABLE_LATER", "AVAILABILITY_FILLING_FAST", "AVAILABILITY_PRE_BOOK_NOW", "AVAILABILITY_SOLD_FOR_TODAY", "Unrecognized", "Companion", "Lcom/swiggy/presentation/dinersone/v1/Availability$AVAILABILITY_AVAILABLE_LATER;", "Lcom/swiggy/presentation/dinersone/v1/Availability$AVAILABILITY_AVAILABLE_TODAY;", "Lcom/swiggy/presentation/dinersone/v1/Availability$AVAILABILITY_FILLING_FAST;", "Lcom/swiggy/presentation/dinersone/v1/Availability$AVAILABILITY_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/Availability$AVAILABILITY_PRE_BOOK_NOW;", "Lcom/swiggy/presentation/dinersone/v1/Availability$AVAILABILITY_SOLD_FOR_TODAY;", "Lcom/swiggy/presentation/dinersone/v1/Availability$Unrecognized;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class Availability implements WireEnum {

    @NotNull
    public static final ProtoAdapter<Availability> ADAPTER = new d(kotlin.jvm.internal.q.a(Availability.class), Syntax.PROTO_3, AVAILABILITY_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27043a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/Availability$AVAILABILITY_AVAILABLE_LATER;", "Lcom/swiggy/presentation/dinersone/v1/Availability;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class AVAILABILITY_AVAILABLE_LATER extends Availability {

        @NotNull
        public static final AVAILABILITY_AVAILABLE_LATER INSTANCE = new AVAILABILITY_AVAILABLE_LATER();

        private AVAILABILITY_AVAILABLE_LATER() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AVAILABILITY_AVAILABLE_LATER);
        }

        public final int hashCode() {
            return -395670274;
        }

        public final String toString() {
            return "AVAILABILITY_AVAILABLE_LATER";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/Availability$AVAILABILITY_AVAILABLE_TODAY;", "Lcom/swiggy/presentation/dinersone/v1/Availability;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class AVAILABILITY_AVAILABLE_TODAY extends Availability {

        @NotNull
        public static final AVAILABILITY_AVAILABLE_TODAY INSTANCE = new AVAILABILITY_AVAILABLE_TODAY();

        private AVAILABILITY_AVAILABLE_TODAY() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AVAILABILITY_AVAILABLE_TODAY);
        }

        public final int hashCode() {
            return -387880525;
        }

        public final String toString() {
            return "AVAILABILITY_AVAILABLE_TODAY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/Availability$AVAILABILITY_FILLING_FAST;", "Lcom/swiggy/presentation/dinersone/v1/Availability;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class AVAILABILITY_FILLING_FAST extends Availability {

        @NotNull
        public static final AVAILABILITY_FILLING_FAST INSTANCE = new AVAILABILITY_FILLING_FAST();

        private AVAILABILITY_FILLING_FAST() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AVAILABILITY_FILLING_FAST);
        }

        public final int hashCode() {
            return 160721556;
        }

        public final String toString() {
            return "AVAILABILITY_FILLING_FAST";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/Availability$AVAILABILITY_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/Availability;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class AVAILABILITY_INVALID extends Availability {

        @NotNull
        public static final AVAILABILITY_INVALID INSTANCE = new AVAILABILITY_INVALID();

        private AVAILABILITY_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AVAILABILITY_INVALID);
        }

        public final int hashCode() {
            return 1110887807;
        }

        public final String toString() {
            return "AVAILABILITY_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/Availability$AVAILABILITY_PRE_BOOK_NOW;", "Lcom/swiggy/presentation/dinersone/v1/Availability;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class AVAILABILITY_PRE_BOOK_NOW extends Availability {

        @NotNull
        public static final AVAILABILITY_PRE_BOOK_NOW INSTANCE = new AVAILABILITY_PRE_BOOK_NOW();

        private AVAILABILITY_PRE_BOOK_NOW() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AVAILABILITY_PRE_BOOK_NOW);
        }

        public final int hashCode() {
            return 1341639668;
        }

        public final String toString() {
            return "AVAILABILITY_PRE_BOOK_NOW";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/Availability$AVAILABILITY_SOLD_FOR_TODAY;", "Lcom/swiggy/presentation/dinersone/v1/Availability;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class AVAILABILITY_SOLD_FOR_TODAY extends Availability {

        @NotNull
        public static final AVAILABILITY_SOLD_FOR_TODAY INSTANCE = new AVAILABILITY_SOLD_FOR_TODAY();

        private AVAILABILITY_SOLD_FOR_TODAY() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AVAILABILITY_SOLD_FOR_TODAY);
        }

        public final int hashCode() {
            return 1972070840;
        }

        public final String toString() {
            return "AVAILABILITY_SOLD_FOR_TODAY";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/Availability$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/dinersone/v1/Availability;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static Availability a(int i2) {
            if (i2 == 0) {
                return AVAILABILITY_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return AVAILABILITY_AVAILABLE_TODAY.INSTANCE;
            }
            if (i2 == 2) {
                return AVAILABILITY_AVAILABLE_LATER.INSTANCE;
            }
            if (i2 == 3) {
                return AVAILABILITY_FILLING_FAST.INSTANCE;
            }
            if (i2 != 4) {
                return i2 != 5 ? new Unrecognized(i2) : AVAILABILITY_SOLD_FOR_TODAY.INSTANCE;
            }
            return AVAILABILITY_PRE_BOOK_NOW.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/Availability$Unrecognized;", "Lcom/swiggy/presentation/dinersone/v1/Availability;", "", "value", "<init>", "(I)V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends Availability {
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

        @Override // com.swiggy.presentation.dinersone.v1.Availability, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27031a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private Availability(int i2) {
        this.f27043a = i2;
    }

    @NotNull
    public static final Availability fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27031a() {
        return this.f27043a;
    }

    public /* synthetic */ Availability(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
