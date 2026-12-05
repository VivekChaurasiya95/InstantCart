package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FYIBannerType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "FYI_BANNER_TYPE_INVALID", "FYI_BANNER_TYPE_OFFER_BUNDLE", "FYI_BANNER_TYPE_SWIGGY_LITE", "FYI_BANNER_TYPE_CHURN_MANAGEMENT", "FYI_BANNER_TYPE_SWIGGY_ONE_FLAGSHIP", "FYI_BANNER_TYPE_ORDER_TRACKING", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/FYIBannerType$FYI_BANNER_TYPE_CHURN_MANAGEMENT;", "Lcom/swiggy/gandalf/widgets/v2/FYIBannerType$FYI_BANNER_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FYIBannerType$FYI_BANNER_TYPE_OFFER_BUNDLE;", "Lcom/swiggy/gandalf/widgets/v2/FYIBannerType$FYI_BANNER_TYPE_ORDER_TRACKING;", "Lcom/swiggy/gandalf/widgets/v2/FYIBannerType$FYI_BANNER_TYPE_SWIGGY_LITE;", "Lcom/swiggy/gandalf/widgets/v2/FYIBannerType$FYI_BANNER_TYPE_SWIGGY_ONE_FLAGSHIP;", "Lcom/swiggy/gandalf/widgets/v2/FYIBannerType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class FYIBannerType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<FYIBannerType> ADAPTER = new s6(kotlin.jvm.internal.q.a(FYIBannerType.class), Syntax.PROTO_3, FYI_BANNER_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26718a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FYIBannerType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/FYIBannerType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static FYIBannerType a(int i2) {
            if (i2 == 0) {
                return FYI_BANNER_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return FYI_BANNER_TYPE_OFFER_BUNDLE.INSTANCE;
            }
            if (i2 == 2) {
                return FYI_BANNER_TYPE_SWIGGY_LITE.INSTANCE;
            }
            if (i2 == 3) {
                return FYI_BANNER_TYPE_CHURN_MANAGEMENT.INSTANCE;
            }
            if (i2 != 4) {
                return i2 != 5 ? new Unrecognized(i2) : FYI_BANNER_TYPE_ORDER_TRACKING.INSTANCE;
            }
            return FYI_BANNER_TYPE_SWIGGY_ONE_FLAGSHIP.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FYIBannerType$FYI_BANNER_TYPE_CHURN_MANAGEMENT;", "Lcom/swiggy/gandalf/widgets/v2/FYIBannerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FYI_BANNER_TYPE_CHURN_MANAGEMENT extends FYIBannerType {

        @NotNull
        public static final FYI_BANNER_TYPE_CHURN_MANAGEMENT INSTANCE = new FYI_BANNER_TYPE_CHURN_MANAGEMENT();

        private FYI_BANNER_TYPE_CHURN_MANAGEMENT() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FYI_BANNER_TYPE_CHURN_MANAGEMENT);
        }

        public final int hashCode() {
            return -339946362;
        }

        public final String toString() {
            return "FYI_BANNER_TYPE_CHURN_MANAGEMENT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FYIBannerType$FYI_BANNER_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FYIBannerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FYI_BANNER_TYPE_INVALID extends FYIBannerType {

        @NotNull
        public static final FYI_BANNER_TYPE_INVALID INSTANCE = new FYI_BANNER_TYPE_INVALID();

        private FYI_BANNER_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FYI_BANNER_TYPE_INVALID);
        }

        public final int hashCode() {
            return 2117563111;
        }

        public final String toString() {
            return "FYI_BANNER_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FYIBannerType$FYI_BANNER_TYPE_OFFER_BUNDLE;", "Lcom/swiggy/gandalf/widgets/v2/FYIBannerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FYI_BANNER_TYPE_OFFER_BUNDLE extends FYIBannerType {

        @NotNull
        public static final FYI_BANNER_TYPE_OFFER_BUNDLE INSTANCE = new FYI_BANNER_TYPE_OFFER_BUNDLE();

        private FYI_BANNER_TYPE_OFFER_BUNDLE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FYI_BANNER_TYPE_OFFER_BUNDLE);
        }

        public final int hashCode() {
            return 1858533589;
        }

        public final String toString() {
            return "FYI_BANNER_TYPE_OFFER_BUNDLE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FYIBannerType$FYI_BANNER_TYPE_ORDER_TRACKING;", "Lcom/swiggy/gandalf/widgets/v2/FYIBannerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FYI_BANNER_TYPE_ORDER_TRACKING extends FYIBannerType {

        @NotNull
        public static final FYI_BANNER_TYPE_ORDER_TRACKING INSTANCE = new FYI_BANNER_TYPE_ORDER_TRACKING();

        private FYI_BANNER_TYPE_ORDER_TRACKING() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FYI_BANNER_TYPE_ORDER_TRACKING);
        }

        public final int hashCode() {
            return -1869472360;
        }

        public final String toString() {
            return "FYI_BANNER_TYPE_ORDER_TRACKING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FYIBannerType$FYI_BANNER_TYPE_SWIGGY_LITE;", "Lcom/swiggy/gandalf/widgets/v2/FYIBannerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FYI_BANNER_TYPE_SWIGGY_LITE extends FYIBannerType {

        @NotNull
        public static final FYI_BANNER_TYPE_SWIGGY_LITE INSTANCE = new FYI_BANNER_TYPE_SWIGGY_LITE();

        private FYI_BANNER_TYPE_SWIGGY_LITE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FYI_BANNER_TYPE_SWIGGY_LITE);
        }

        public final int hashCode() {
            return 1101368361;
        }

        public final String toString() {
            return "FYI_BANNER_TYPE_SWIGGY_LITE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FYIBannerType$FYI_BANNER_TYPE_SWIGGY_ONE_FLAGSHIP;", "Lcom/swiggy/gandalf/widgets/v2/FYIBannerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FYI_BANNER_TYPE_SWIGGY_ONE_FLAGSHIP extends FYIBannerType {

        @NotNull
        public static final FYI_BANNER_TYPE_SWIGGY_ONE_FLAGSHIP INSTANCE = new FYI_BANNER_TYPE_SWIGGY_ONE_FLAGSHIP();

        private FYI_BANNER_TYPE_SWIGGY_ONE_FLAGSHIP() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FYI_BANNER_TYPE_SWIGGY_ONE_FLAGSHIP);
        }

        public final int hashCode() {
            return 1164417532;
        }

        public final String toString() {
            return "FYI_BANNER_TYPE_SWIGGY_ONE_FLAGSHIP";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FYIBannerType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/FYIBannerType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends FYIBannerType {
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

        @Override // com.swiggy.gandalf.widgets.v2.FYIBannerType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27080a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private FYIBannerType(int i2) {
        this.f26718a = i2;
    }

    @NotNull
    public static final FYIBannerType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27080a() {
        return this.f26718a;
    }

    public /* synthetic */ FYIBannerType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
