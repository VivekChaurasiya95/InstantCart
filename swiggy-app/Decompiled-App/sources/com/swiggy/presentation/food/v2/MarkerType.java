package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/MarkerType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "MARKER_TYPE_INVALID", "MARKER_TYPE_FAVOURITE", "MARKER_TYPE_HIGHLY_RATED", "MARKER_TYPE_EARN_BENEFIT", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/MarkerType$MARKER_TYPE_EARN_BENEFIT;", "Lcom/swiggy/presentation/food/v2/MarkerType$MARKER_TYPE_FAVOURITE;", "Lcom/swiggy/presentation/food/v2/MarkerType$MARKER_TYPE_HIGHLY_RATED;", "Lcom/swiggy/presentation/food/v2/MarkerType$MARKER_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/MarkerType$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class MarkerType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<MarkerType> ADAPTER = new n6(kotlin.jvm.internal.q.a(MarkerType.class), Syntax.PROTO_3, MARKER_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27107a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/MarkerType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/MarkerType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static MarkerType a(int i2) {
            if (i2 == 0) {
                return MARKER_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return MARKER_TYPE_FAVOURITE.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : MARKER_TYPE_EARN_BENEFIT.INSTANCE;
            }
            return MARKER_TYPE_HIGHLY_RATED.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/MarkerType$MARKER_TYPE_EARN_BENEFIT;", "Lcom/swiggy/presentation/food/v2/MarkerType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MARKER_TYPE_EARN_BENEFIT extends MarkerType {

        @NotNull
        public static final MARKER_TYPE_EARN_BENEFIT INSTANCE = new MARKER_TYPE_EARN_BENEFIT();

        private MARKER_TYPE_EARN_BENEFIT() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MARKER_TYPE_EARN_BENEFIT);
        }

        public final int hashCode() {
            return 1342269121;
        }

        public final String toString() {
            return "MARKER_TYPE_EARN_BENEFIT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/MarkerType$MARKER_TYPE_FAVOURITE;", "Lcom/swiggy/presentation/food/v2/MarkerType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MARKER_TYPE_FAVOURITE extends MarkerType {

        @NotNull
        public static final MARKER_TYPE_FAVOURITE INSTANCE = new MARKER_TYPE_FAVOURITE();

        private MARKER_TYPE_FAVOURITE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MARKER_TYPE_FAVOURITE);
        }

        public final int hashCode() {
            return -608683400;
        }

        public final String toString() {
            return "MARKER_TYPE_FAVOURITE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/MarkerType$MARKER_TYPE_HIGHLY_RATED;", "Lcom/swiggy/presentation/food/v2/MarkerType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MARKER_TYPE_HIGHLY_RATED extends MarkerType {

        @NotNull
        public static final MARKER_TYPE_HIGHLY_RATED INSTANCE = new MARKER_TYPE_HIGHLY_RATED();

        private MARKER_TYPE_HIGHLY_RATED() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MARKER_TYPE_HIGHLY_RATED);
        }

        public final int hashCode() {
            return 1292318085;
        }

        public final String toString() {
            return "MARKER_TYPE_HIGHLY_RATED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/MarkerType$MARKER_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/MarkerType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MARKER_TYPE_INVALID extends MarkerType {

        @NotNull
        public static final MARKER_TYPE_INVALID INSTANCE = new MARKER_TYPE_INVALID();

        private MARKER_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MARKER_TYPE_INVALID);
        }

        public final int hashCode() {
            return 387823494;
        }

        public final String toString() {
            return "MARKER_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/MarkerType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/MarkerType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends MarkerType {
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

        @Override // com.swiggy.presentation.food.v2.MarkerType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27115a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private MarkerType(int i2) {
        this.f27107a = i2;
    }

    @NotNull
    public static final MarkerType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27115a() {
        return this.f27107a;
    }

    public /* synthetic */ MarkerType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
