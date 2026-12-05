package com.swiggy.ordercategoryservice.v1;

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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\f\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u000b\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c¨\u0006\u001d"}, d2 = {"Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "RESTAURANT_CATEGORY_INVALID", "RESTAURANT_CATEGORY_GOURMET", "RESTAURANT_CATEGORY_FASTTRACK", "RESTAURANT_CATEGORY_HOMEMADE", "RESTAURANT_CATEGORY_DROPPT", "RESTAURANT_CATEGORY_BULKORDER", "RESTAURANT_CATEGORY_BULKORDER_SAME_DAY", "RESTAURANT_CATEGORY_HOMESTYLE", "RESTAURANT_CATEGORY_CAFE", "RESTAURANT_CATEGORY_ON_PREMISE_FULFILMENT", "Unrecognized", "Companion", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory$RESTAURANT_CATEGORY_BULKORDER;", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory$RESTAURANT_CATEGORY_BULKORDER_SAME_DAY;", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory$RESTAURANT_CATEGORY_CAFE;", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory$RESTAURANT_CATEGORY_DROPPT;", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory$RESTAURANT_CATEGORY_FASTTRACK;", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory$RESTAURANT_CATEGORY_GOURMET;", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory$RESTAURANT_CATEGORY_HOMEMADE;", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory$RESTAURANT_CATEGORY_HOMESTYLE;", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory$RESTAURANT_CATEGORY_INVALID;", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory$RESTAURANT_CATEGORY_ON_PREMISE_FULFILMENT;", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory$Unrecognized;", "order-category-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class RestaurantCategory implements WireEnum {

    @NotNull
    public static final ProtoAdapter<RestaurantCategory> ADAPTER = new a(q.a(RestaurantCategory.class), Syntax.PROTO_3, RESTAURANT_CATEGORY_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27021a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "order-category-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static RestaurantCategory a(int i2) {
            switch (i2) {
                case 0:
                    return RESTAURANT_CATEGORY_INVALID.INSTANCE;
                case 1:
                    return RESTAURANT_CATEGORY_GOURMET.INSTANCE;
                case 2:
                    return RESTAURANT_CATEGORY_FASTTRACK.INSTANCE;
                case 3:
                    return RESTAURANT_CATEGORY_HOMEMADE.INSTANCE;
                case 4:
                    return RESTAURANT_CATEGORY_DROPPT.INSTANCE;
                case 5:
                    return RESTAURANT_CATEGORY_BULKORDER.INSTANCE;
                case 6:
                    return RESTAURANT_CATEGORY_BULKORDER_SAME_DAY.INSTANCE;
                case 7:
                    return RESTAURANT_CATEGORY_HOMESTYLE.INSTANCE;
                case 8:
                    return RESTAURANT_CATEGORY_CAFE.INSTANCE;
                case 9:
                    return RESTAURANT_CATEGORY_ON_PREMISE_FULFILMENT.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory$RESTAURANT_CATEGORY_BULKORDER;", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory;", "<init>", "()V", "order-category-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RESTAURANT_CATEGORY_BULKORDER extends RestaurantCategory {

        @NotNull
        public static final RESTAURANT_CATEGORY_BULKORDER INSTANCE = new RESTAURANT_CATEGORY_BULKORDER();

        private RESTAURANT_CATEGORY_BULKORDER() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RESTAURANT_CATEGORY_BULKORDER);
        }

        public final int hashCode() {
            return 97280069;
        }

        public final String toString() {
            return "RESTAURANT_CATEGORY_BULKORDER";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory$RESTAURANT_CATEGORY_BULKORDER_SAME_DAY;", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory;", "<init>", "()V", "order-category-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RESTAURANT_CATEGORY_BULKORDER_SAME_DAY extends RestaurantCategory {

        @NotNull
        public static final RESTAURANT_CATEGORY_BULKORDER_SAME_DAY INSTANCE = new RESTAURANT_CATEGORY_BULKORDER_SAME_DAY();

        private RESTAURANT_CATEGORY_BULKORDER_SAME_DAY() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RESTAURANT_CATEGORY_BULKORDER_SAME_DAY);
        }

        public final int hashCode() {
            return -886793507;
        }

        public final String toString() {
            return "RESTAURANT_CATEGORY_BULKORDER_SAME_DAY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory$RESTAURANT_CATEGORY_CAFE;", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory;", "<init>", "()V", "order-category-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RESTAURANT_CATEGORY_CAFE extends RestaurantCategory {

        @NotNull
        public static final RESTAURANT_CATEGORY_CAFE INSTANCE = new RESTAURANT_CATEGORY_CAFE();

        private RESTAURANT_CATEGORY_CAFE() {
            super(8, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RESTAURANT_CATEGORY_CAFE);
        }

        public final int hashCode() {
            return -100874988;
        }

        public final String toString() {
            return "RESTAURANT_CATEGORY_CAFE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory$RESTAURANT_CATEGORY_DROPPT;", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory;", "<init>", "()V", "order-category-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RESTAURANT_CATEGORY_DROPPT extends RestaurantCategory {

        @NotNull
        public static final RESTAURANT_CATEGORY_DROPPT INSTANCE = new RESTAURANT_CATEGORY_DROPPT();

        private RESTAURANT_CATEGORY_DROPPT() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RESTAURANT_CATEGORY_DROPPT);
        }

        public final int hashCode() {
            return 1887994602;
        }

        public final String toString() {
            return "RESTAURANT_CATEGORY_DROPPT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory$RESTAURANT_CATEGORY_FASTTRACK;", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory;", "<init>", "()V", "order-category-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RESTAURANT_CATEGORY_FASTTRACK extends RestaurantCategory {

        @NotNull
        public static final RESTAURANT_CATEGORY_FASTTRACK INSTANCE = new RESTAURANT_CATEGORY_FASTTRACK();

        private RESTAURANT_CATEGORY_FASTTRACK() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RESTAURANT_CATEGORY_FASTTRACK);
        }

        public final int hashCode() {
            return -1154203336;
        }

        public final String toString() {
            return "RESTAURANT_CATEGORY_FASTTRACK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory$RESTAURANT_CATEGORY_GOURMET;", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory;", "<init>", "()V", "order-category-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RESTAURANT_CATEGORY_GOURMET extends RestaurantCategory {

        @NotNull
        public static final RESTAURANT_CATEGORY_GOURMET INSTANCE = new RESTAURANT_CATEGORY_GOURMET();

        private RESTAURANT_CATEGORY_GOURMET() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RESTAURANT_CATEGORY_GOURMET);
        }

        public final int hashCode() {
            return 980511552;
        }

        public final String toString() {
            return "RESTAURANT_CATEGORY_GOURMET";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory$RESTAURANT_CATEGORY_HOMEMADE;", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory;", "<init>", "()V", "order-category-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RESTAURANT_CATEGORY_HOMEMADE extends RestaurantCategory {

        @NotNull
        public static final RESTAURANT_CATEGORY_HOMEMADE INSTANCE = new RESTAURANT_CATEGORY_HOMEMADE();

        private RESTAURANT_CATEGORY_HOMEMADE() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RESTAURANT_CATEGORY_HOMEMADE);
        }

        public final int hashCode() {
            return 1832854123;
        }

        public final String toString() {
            return "RESTAURANT_CATEGORY_HOMEMADE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory$RESTAURANT_CATEGORY_HOMESTYLE;", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory;", "<init>", "()V", "order-category-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RESTAURANT_CATEGORY_HOMESTYLE extends RestaurantCategory {

        @NotNull
        public static final RESTAURANT_CATEGORY_HOMESTYLE INSTANCE = new RESTAURANT_CATEGORY_HOMESTYLE();

        private RESTAURANT_CATEGORY_HOMESTYLE() {
            super(7, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RESTAURANT_CATEGORY_HOMESTYLE);
        }

        public final int hashCode() {
            return 990030587;
        }

        public final String toString() {
            return "RESTAURANT_CATEGORY_HOMESTYLE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory$RESTAURANT_CATEGORY_INVALID;", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory;", "<init>", "()V", "order-category-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RESTAURANT_CATEGORY_INVALID extends RestaurantCategory {

        @NotNull
        public static final RESTAURANT_CATEGORY_INVALID INSTANCE = new RESTAURANT_CATEGORY_INVALID();

        private RESTAURANT_CATEGORY_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RESTAURANT_CATEGORY_INVALID);
        }

        public final int hashCode() {
            return -1567661312;
        }

        public final String toString() {
            return "RESTAURANT_CATEGORY_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory$RESTAURANT_CATEGORY_ON_PREMISE_FULFILMENT;", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory;", "<init>", "()V", "order-category-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RESTAURANT_CATEGORY_ON_PREMISE_FULFILMENT extends RestaurantCategory {

        @NotNull
        public static final RESTAURANT_CATEGORY_ON_PREMISE_FULFILMENT INSTANCE = new RESTAURANT_CATEGORY_ON_PREMISE_FULFILMENT();

        private RESTAURANT_CATEGORY_ON_PREMISE_FULFILMENT() {
            super(9, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RESTAURANT_CATEGORY_ON_PREMISE_FULFILMENT);
        }

        public final int hashCode() {
            return -840324191;
        }

        public final String toString() {
            return "RESTAURANT_CATEGORY_ON_PREMISE_FULFILMENT";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory$Unrecognized;", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory;", "", "value", "<init>", "(I)V", "order-category-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends RestaurantCategory {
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

        @Override // com.swiggy.ordercategoryservice.v1.RestaurantCategory, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27021a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private RestaurantCategory(int i2) {
        this.f27021a = i2;
    }

    @NotNull
    public static final RestaurantCategory fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27021a() {
        return this.f27021a;
    }

    public /* synthetic */ RestaurantCategory(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
