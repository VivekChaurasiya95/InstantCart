package com.swiggy.ugc.rnr.v1;

import androidx.camera.camera2.internal.l;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/ModuleType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "MODULE_TYPE_INVALID", "MODULE_TYPE_RESTAURANT_RATING", "MODULE_TYPE_ITEM_RATING", "MODULE_TYPE_RESTAURANT_REVIEW", "MODULE_TYPE_DELIVERY_RATING", "MODULE_TYPE_SPIN_RATING", "Unrecognized", "Companion", "Lcom/swiggy/ugc/rnr/v1/ModuleType$MODULE_TYPE_DELIVERY_RATING;", "Lcom/swiggy/ugc/rnr/v1/ModuleType$MODULE_TYPE_INVALID;", "Lcom/swiggy/ugc/rnr/v1/ModuleType$MODULE_TYPE_ITEM_RATING;", "Lcom/swiggy/ugc/rnr/v1/ModuleType$MODULE_TYPE_RESTAURANT_RATING;", "Lcom/swiggy/ugc/rnr/v1/ModuleType$MODULE_TYPE_RESTAURANT_REVIEW;", "Lcom/swiggy/ugc/rnr/v1/ModuleType$MODULE_TYPE_SPIN_RATING;", "Lcom/swiggy/ugc/rnr/v1/ModuleType$Unrecognized;", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ModuleType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<ModuleType> ADAPTER = new d(q.a(ModuleType.class), Syntax.PROTO_3, MODULE_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27167a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/ModuleType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/ugc/rnr/v1/ModuleType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static ModuleType a(int i2) {
            if (i2 == 0) {
                return MODULE_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return MODULE_TYPE_RESTAURANT_RATING.INSTANCE;
            }
            if (i2 == 2) {
                return MODULE_TYPE_ITEM_RATING.INSTANCE;
            }
            if (i2 == 3) {
                return MODULE_TYPE_RESTAURANT_REVIEW.INSTANCE;
            }
            if (i2 != 4) {
                return i2 != 5 ? new Unrecognized(i2) : MODULE_TYPE_SPIN_RATING.INSTANCE;
            }
            return MODULE_TYPE_DELIVERY_RATING.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/ModuleType$MODULE_TYPE_DELIVERY_RATING;", "Lcom/swiggy/ugc/rnr/v1/ModuleType;", "<init>", "()V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MODULE_TYPE_DELIVERY_RATING extends ModuleType {

        @NotNull
        public static final MODULE_TYPE_DELIVERY_RATING INSTANCE = new MODULE_TYPE_DELIVERY_RATING();

        private MODULE_TYPE_DELIVERY_RATING() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MODULE_TYPE_DELIVERY_RATING);
        }

        public final int hashCode() {
            return 1193946111;
        }

        public final String toString() {
            return "MODULE_TYPE_DELIVERY_RATING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/ModuleType$MODULE_TYPE_INVALID;", "Lcom/swiggy/ugc/rnr/v1/ModuleType;", "<init>", "()V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MODULE_TYPE_INVALID extends ModuleType {

        @NotNull
        public static final MODULE_TYPE_INVALID INSTANCE = new MODULE_TYPE_INVALID();

        private MODULE_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MODULE_TYPE_INVALID);
        }

        public final int hashCode() {
            return -695839602;
        }

        public final String toString() {
            return "MODULE_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/ModuleType$MODULE_TYPE_ITEM_RATING;", "Lcom/swiggy/ugc/rnr/v1/ModuleType;", "<init>", "()V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MODULE_TYPE_ITEM_RATING extends ModuleType {

        @NotNull
        public static final MODULE_TYPE_ITEM_RATING INSTANCE = new MODULE_TYPE_ITEM_RATING();

        private MODULE_TYPE_ITEM_RATING() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MODULE_TYPE_ITEM_RATING);
        }

        public final int hashCode() {
            return -2026387584;
        }

        public final String toString() {
            return "MODULE_TYPE_ITEM_RATING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/ModuleType$MODULE_TYPE_RESTAURANT_RATING;", "Lcom/swiggy/ugc/rnr/v1/ModuleType;", "<init>", "()V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MODULE_TYPE_RESTAURANT_RATING extends ModuleType {

        @NotNull
        public static final MODULE_TYPE_RESTAURANT_RATING INSTANCE = new MODULE_TYPE_RESTAURANT_RATING();

        private MODULE_TYPE_RESTAURANT_RATING() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MODULE_TYPE_RESTAURANT_RATING);
        }

        public final int hashCode() {
            return -504145194;
        }

        public final String toString() {
            return "MODULE_TYPE_RESTAURANT_RATING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/ModuleType$MODULE_TYPE_RESTAURANT_REVIEW;", "Lcom/swiggy/ugc/rnr/v1/ModuleType;", "<init>", "()V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MODULE_TYPE_RESTAURANT_REVIEW extends ModuleType {

        @NotNull
        public static final MODULE_TYPE_RESTAURANT_REVIEW INSTANCE = new MODULE_TYPE_RESTAURANT_REVIEW();

        private MODULE_TYPE_RESTAURANT_REVIEW() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MODULE_TYPE_RESTAURANT_REVIEW);
        }

        public final int hashCode() {
            return -500391791;
        }

        public final String toString() {
            return "MODULE_TYPE_RESTAURANT_REVIEW";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/ModuleType$MODULE_TYPE_SPIN_RATING;", "Lcom/swiggy/ugc/rnr/v1/ModuleType;", "<init>", "()V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MODULE_TYPE_SPIN_RATING extends ModuleType {

        @NotNull
        public static final MODULE_TYPE_SPIN_RATING INSTANCE = new MODULE_TYPE_SPIN_RATING();

        private MODULE_TYPE_SPIN_RATING() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MODULE_TYPE_SPIN_RATING);
        }

        public final int hashCode() {
            return 1072949105;
        }

        public final String toString() {
            return "MODULE_TYPE_SPIN_RATING";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/ugc/rnr/v1/ModuleType$Unrecognized;", "Lcom/swiggy/ugc/rnr/v1/ModuleType;", "", "value", "<init>", "(I)V", "rnr"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends ModuleType {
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

        @Override // com.swiggy.ugc.rnr.v1.ModuleType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27156a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private ModuleType(int i2) {
        this.f27167a = i2;
    }

    @NotNull
    public static final ModuleType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27156a() {
        return this.f27167a;
    }

    public /* synthetic */ ModuleType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
