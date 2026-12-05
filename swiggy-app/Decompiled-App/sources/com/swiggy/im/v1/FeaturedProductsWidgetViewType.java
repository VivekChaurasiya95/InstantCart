package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/im/v1/FeaturedProductsWidgetViewType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INVALID", "FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INSTA_UP", "FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_DYNAMIC_INSTA_UP", "Unrecognized", "Lcom/swiggy/im/v1/FeaturedProductsWidgetViewType$FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_DYNAMIC_INSTA_UP;", "Lcom/swiggy/im/v1/FeaturedProductsWidgetViewType$FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INSTA_UP;", "Lcom/swiggy/im/v1/FeaturedProductsWidgetViewType$FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INVALID;", "Lcom/swiggy/im/v1/FeaturedProductsWidgetViewType$Unrecognized;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class FeaturedProductsWidgetViewType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<FeaturedProductsWidgetViewType> ADAPTER = new o0(kotlin.jvm.internal.q.a(FeaturedProductsWidgetViewType.class), Syntax.PROTO_3, FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26848a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/FeaturedProductsWidgetViewType$FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_DYNAMIC_INSTA_UP;", "Lcom/swiggy/im/v1/FeaturedProductsWidgetViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_DYNAMIC_INSTA_UP extends FeaturedProductsWidgetViewType {

        @NotNull
        public static final FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_DYNAMIC_INSTA_UP INSTANCE = new FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_DYNAMIC_INSTA_UP();

        private FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_DYNAMIC_INSTA_UP() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_DYNAMIC_INSTA_UP);
        }

        public final int hashCode() {
            return -1752778824;
        }

        public final String toString() {
            return "FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_DYNAMIC_INSTA_UP";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/FeaturedProductsWidgetViewType$FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INSTA_UP;", "Lcom/swiggy/im/v1/FeaturedProductsWidgetViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INSTA_UP extends FeaturedProductsWidgetViewType {

        @NotNull
        public static final FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INSTA_UP INSTANCE = new FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INSTA_UP();

        private FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INSTA_UP() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INSTA_UP);
        }

        public final int hashCode() {
            return 1239763096;
        }

        public final String toString() {
            return "FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INSTA_UP";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/FeaturedProductsWidgetViewType$FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INVALID;", "Lcom/swiggy/im/v1/FeaturedProductsWidgetViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INVALID extends FeaturedProductsWidgetViewType {

        @NotNull
        public static final FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INVALID INSTANCE = new FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INVALID();

        private FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INVALID);
        }

        public final int hashCode() {
            return 734943422;
        }

        public final String toString() {
            return "FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/FeaturedProductsWidgetViewType$Unrecognized;", "Lcom/swiggy/im/v1/FeaturedProductsWidgetViewType;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends FeaturedProductsWidgetViewType {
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

        @Override // com.swiggy.im.v1.FeaturedProductsWidgetViewType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26848a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private FeaturedProductsWidgetViewType(int i2) {
        this.f26848a = i2;
    }

    @NotNull
    public static final FeaturedProductsWidgetViewType fromValue(int i2) {
        if (i2 == 0) {
            return FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_DYNAMIC_INSTA_UP.INSTANCE;
        }
        return FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INSTA_UP.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26848a() {
        return this.f26848a;
    }

    public /* synthetic */ FeaturedProductsWidgetViewType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
