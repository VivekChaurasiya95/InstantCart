package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "RATINGS_DISPLAY_PREFERENCE_INVALID", "RATINGS_DISPLAY_PREFERENCE_SHOW_SWIGGY", "RATINGS_DISPLAY_PREFERENCE_SHOW_EXTERNAL", "RATINGS_DISPLAY_PREFERENCE_SHOW_BOTH_SWIGGY_AND_EXTERNAL", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference$RATINGS_DISPLAY_PREFERENCE_INVALID;", "Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference$RATINGS_DISPLAY_PREFERENCE_SHOW_BOTH_SWIGGY_AND_EXTERNAL;", "Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference$RATINGS_DISPLAY_PREFERENCE_SHOW_EXTERNAL;", "Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference$RATINGS_DISPLAY_PREFERENCE_SHOW_SWIGGY;", "Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class RatingsDisplayPreference implements WireEnum {

    @NotNull
    public static final ProtoAdapter<RatingsDisplayPreference> ADAPTER = new h9(kotlin.jvm.internal.q.a(RatingsDisplayPreference.class), Syntax.PROTO_3, RATINGS_DISPLAY_PREFERENCE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27119a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static RatingsDisplayPreference a(int i2) {
            if (i2 == 0) {
                return RATINGS_DISPLAY_PREFERENCE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return RATINGS_DISPLAY_PREFERENCE_SHOW_SWIGGY.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : RATINGS_DISPLAY_PREFERENCE_SHOW_BOTH_SWIGGY_AND_EXTERNAL.INSTANCE;
            }
            return RATINGS_DISPLAY_PREFERENCE_SHOW_EXTERNAL.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference$RATINGS_DISPLAY_PREFERENCE_INVALID;", "Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RATINGS_DISPLAY_PREFERENCE_INVALID extends RatingsDisplayPreference {

        @NotNull
        public static final RATINGS_DISPLAY_PREFERENCE_INVALID INSTANCE = new RATINGS_DISPLAY_PREFERENCE_INVALID();

        private RATINGS_DISPLAY_PREFERENCE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RATINGS_DISPLAY_PREFERENCE_INVALID);
        }

        public final int hashCode() {
            return 1942247703;
        }

        public final String toString() {
            return "RATINGS_DISPLAY_PREFERENCE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference$RATINGS_DISPLAY_PREFERENCE_SHOW_BOTH_SWIGGY_AND_EXTERNAL;", "Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RATINGS_DISPLAY_PREFERENCE_SHOW_BOTH_SWIGGY_AND_EXTERNAL extends RatingsDisplayPreference {

        @NotNull
        public static final RATINGS_DISPLAY_PREFERENCE_SHOW_BOTH_SWIGGY_AND_EXTERNAL INSTANCE = new RATINGS_DISPLAY_PREFERENCE_SHOW_BOTH_SWIGGY_AND_EXTERNAL();

        private RATINGS_DISPLAY_PREFERENCE_SHOW_BOTH_SWIGGY_AND_EXTERNAL() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RATINGS_DISPLAY_PREFERENCE_SHOW_BOTH_SWIGGY_AND_EXTERNAL);
        }

        public final int hashCode() {
            return -1108645566;
        }

        public final String toString() {
            return "RATINGS_DISPLAY_PREFERENCE_SHOW_BOTH_SWIGGY_AND_EXTERNAL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference$RATINGS_DISPLAY_PREFERENCE_SHOW_EXTERNAL;", "Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RATINGS_DISPLAY_PREFERENCE_SHOW_EXTERNAL extends RatingsDisplayPreference {

        @NotNull
        public static final RATINGS_DISPLAY_PREFERENCE_SHOW_EXTERNAL INSTANCE = new RATINGS_DISPLAY_PREFERENCE_SHOW_EXTERNAL();

        private RATINGS_DISPLAY_PREFERENCE_SHOW_EXTERNAL() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RATINGS_DISPLAY_PREFERENCE_SHOW_EXTERNAL);
        }

        public final int hashCode() {
            return -2115622387;
        }

        public final String toString() {
            return "RATINGS_DISPLAY_PREFERENCE_SHOW_EXTERNAL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference$RATINGS_DISPLAY_PREFERENCE_SHOW_SWIGGY;", "Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RATINGS_DISPLAY_PREFERENCE_SHOW_SWIGGY extends RatingsDisplayPreference {

        @NotNull
        public static final RATINGS_DISPLAY_PREFERENCE_SHOW_SWIGGY INSTANCE = new RATINGS_DISPLAY_PREFERENCE_SHOW_SWIGGY();

        private RATINGS_DISPLAY_PREFERENCE_SHOW_SWIGGY() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RATINGS_DISPLAY_PREFERENCE_SHOW_SWIGGY);
        }

        public final int hashCode() {
            return -818284106;
        }

        public final String toString() {
            return "RATINGS_DISPLAY_PREFERENCE_SHOW_SWIGGY";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference$Unrecognized;", "Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends RatingsDisplayPreference {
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

        @Override // com.swiggy.presentation.food.v2.RatingsDisplayPreference, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27120a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private RatingsDisplayPreference(int i2) {
        this.f27119a = i2;
    }

    @NotNull
    public static final RatingsDisplayPreference fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27120a() {
        return this.f27119a;
    }

    public /* synthetic */ RatingsDisplayPreference(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
