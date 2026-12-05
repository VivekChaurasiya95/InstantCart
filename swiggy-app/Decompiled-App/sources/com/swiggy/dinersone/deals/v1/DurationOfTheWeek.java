package com.swiggy.dinersone.deals.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/DurationOfTheWeek;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "DURATION_OF_THE_WEEK_INVALID", "DURATION_OF_THE_WEEK_WEEKEND", "DURATION_OF_THE_WEEK_WEEKDAY", "Unrecognized", "Lcom/swiggy/dinersone/deals/v1/DurationOfTheWeek$DURATION_OF_THE_WEEK_INVALID;", "Lcom/swiggy/dinersone/deals/v1/DurationOfTheWeek$DURATION_OF_THE_WEEK_WEEKDAY;", "Lcom/swiggy/dinersone/deals/v1/DurationOfTheWeek$DURATION_OF_THE_WEEK_WEEKEND;", "Lcom/swiggy/dinersone/deals/v1/DurationOfTheWeek$Unrecognized;", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class DurationOfTheWeek implements WireEnum {

    @NotNull
    public static final ProtoAdapter<DurationOfTheWeek> ADAPTER = new k(kotlin.jvm.internal.q.a(DurationOfTheWeek.class), Syntax.PROTO_3, DURATION_OF_THE_WEEK_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26659a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/DurationOfTheWeek$DURATION_OF_THE_WEEK_INVALID;", "Lcom/swiggy/dinersone/deals/v1/DurationOfTheWeek;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DURATION_OF_THE_WEEK_INVALID extends DurationOfTheWeek {

        @NotNull
        public static final DURATION_OF_THE_WEEK_INVALID INSTANCE = new DURATION_OF_THE_WEEK_INVALID();

        private DURATION_OF_THE_WEEK_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DURATION_OF_THE_WEEK_INVALID);
        }

        public final int hashCode() {
            return -685653723;
        }

        public final String toString() {
            return "DURATION_OF_THE_WEEK_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/DurationOfTheWeek$DURATION_OF_THE_WEEK_WEEKDAY;", "Lcom/swiggy/dinersone/deals/v1/DurationOfTheWeek;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DURATION_OF_THE_WEEK_WEEKDAY extends DurationOfTheWeek {

        @NotNull
        public static final DURATION_OF_THE_WEEK_WEEKDAY INSTANCE = new DURATION_OF_THE_WEEK_WEEKDAY();

        private DURATION_OF_THE_WEEK_WEEKDAY() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DURATION_OF_THE_WEEK_WEEKDAY);
        }

        public final int hashCode() {
            return -1418576298;
        }

        public final String toString() {
            return "DURATION_OF_THE_WEEK_WEEKDAY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/DurationOfTheWeek$DURATION_OF_THE_WEEK_WEEKEND;", "Lcom/swiggy/dinersone/deals/v1/DurationOfTheWeek;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DURATION_OF_THE_WEEK_WEEKEND extends DurationOfTheWeek {

        @NotNull
        public static final DURATION_OF_THE_WEEK_WEEKEND INSTANCE = new DURATION_OF_THE_WEEK_WEEKEND();

        private DURATION_OF_THE_WEEK_WEEKEND() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DURATION_OF_THE_WEEK_WEEKEND);
        }

        public final int hashCode() {
            return -1418574955;
        }

        public final String toString() {
            return "DURATION_OF_THE_WEEK_WEEKEND";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/DurationOfTheWeek$Unrecognized;", "Lcom/swiggy/dinersone/deals/v1/DurationOfTheWeek;", "", "value", "<init>", "(I)V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends DurationOfTheWeek {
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

        @Override // com.swiggy.dinersone.deals.v1.DurationOfTheWeek, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26659a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private DurationOfTheWeek(int i2) {
        this.f26659a = i2;
    }

    @NotNull
    public static final DurationOfTheWeek fromValue(int i2) {
        if (i2 == 0) {
            return DURATION_OF_THE_WEEK_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : DURATION_OF_THE_WEEK_WEEKDAY.INSTANCE;
        }
        return DURATION_OF_THE_WEEK_WEEKEND.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26659a() {
        return this.f26659a;
    }

    public /* synthetic */ DurationOfTheWeek(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
