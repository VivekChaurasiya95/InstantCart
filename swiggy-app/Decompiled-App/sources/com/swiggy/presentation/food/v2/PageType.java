package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/presentation/food/v2/PageType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "PAGE_TYPE_INVALID", "PAGE_TYPE_HOME", "PAGE_TYPE_FOOD", "PAGE_TYPE_LANDING", "PAGE_TYPE_SEARCH", "PAGE_TYPE_COLLECTION", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/PageType$PAGE_TYPE_COLLECTION;", "Lcom/swiggy/presentation/food/v2/PageType$PAGE_TYPE_FOOD;", "Lcom/swiggy/presentation/food/v2/PageType$PAGE_TYPE_HOME;", "Lcom/swiggy/presentation/food/v2/PageType$PAGE_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/PageType$PAGE_TYPE_LANDING;", "Lcom/swiggy/presentation/food/v2/PageType$PAGE_TYPE_SEARCH;", "Lcom/swiggy/presentation/food/v2/PageType$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class PageType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<PageType> ADAPTER = new j8(kotlin.jvm.internal.q.a(PageType.class), Syntax.PROTO_3, PAGE_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27115a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/PageType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/PageType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static PageType a(int i2) {
            if (i2 == 0) {
                return PAGE_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return PAGE_TYPE_HOME.INSTANCE;
            }
            if (i2 == 2) {
                return PAGE_TYPE_FOOD.INSTANCE;
            }
            if (i2 == 3) {
                return PAGE_TYPE_LANDING.INSTANCE;
            }
            if (i2 != 4) {
                return i2 != 5 ? new Unrecognized(i2) : PAGE_TYPE_COLLECTION.INSTANCE;
            }
            return PAGE_TYPE_SEARCH.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/PageType$PAGE_TYPE_COLLECTION;", "Lcom/swiggy/presentation/food/v2/PageType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PAGE_TYPE_COLLECTION extends PageType {

        @NotNull
        public static final PAGE_TYPE_COLLECTION INSTANCE = new PAGE_TYPE_COLLECTION();

        private PAGE_TYPE_COLLECTION() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PAGE_TYPE_COLLECTION);
        }

        public final int hashCode() {
            return -349637585;
        }

        public final String toString() {
            return "PAGE_TYPE_COLLECTION";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/PageType$PAGE_TYPE_FOOD;", "Lcom/swiggy/presentation/food/v2/PageType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PAGE_TYPE_FOOD extends PageType {

        @NotNull
        public static final PAGE_TYPE_FOOD INSTANCE = new PAGE_TYPE_FOOD();

        private PAGE_TYPE_FOOD() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PAGE_TYPE_FOOD);
        }

        public final int hashCode() {
            return -397599057;
        }

        public final String toString() {
            return "PAGE_TYPE_FOOD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/PageType$PAGE_TYPE_HOME;", "Lcom/swiggy/presentation/food/v2/PageType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PAGE_TYPE_HOME extends PageType {

        @NotNull
        public static final PAGE_TYPE_HOME INSTANCE = new PAGE_TYPE_HOME();

        private PAGE_TYPE_HOME() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PAGE_TYPE_HOME);
        }

        public final int hashCode() {
            return -397539536;
        }

        public final String toString() {
            return "PAGE_TYPE_HOME";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/PageType$PAGE_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/PageType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PAGE_TYPE_INVALID extends PageType {

        @NotNull
        public static final PAGE_TYPE_INVALID INSTANCE = new PAGE_TYPE_INVALID();

        private PAGE_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PAGE_TYPE_INVALID);
        }

        public final int hashCode() {
            return -1008339482;
        }

        public final String toString() {
            return "PAGE_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/PageType$PAGE_TYPE_LANDING;", "Lcom/swiggy/presentation/food/v2/PageType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PAGE_TYPE_LANDING extends PageType {

        @NotNull
        public static final PAGE_TYPE_LANDING INSTANCE = new PAGE_TYPE_LANDING();

        private PAGE_TYPE_LANDING() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PAGE_TYPE_LANDING);
        }

        public final int hashCode() {
            return 1274691078;
        }

        public final String toString() {
            return "PAGE_TYPE_LANDING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/PageType$PAGE_TYPE_SEARCH;", "Lcom/swiggy/presentation/food/v2/PageType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PAGE_TYPE_SEARCH extends PageType {

        @NotNull
        public static final PAGE_TYPE_SEARCH INSTANCE = new PAGE_TYPE_SEARCH();

        private PAGE_TYPE_SEARCH() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PAGE_TYPE_SEARCH);
        }

        public final int hashCode() {
            return 521937849;
        }

        public final String toString() {
            return "PAGE_TYPE_SEARCH";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/PageType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/PageType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends PageType {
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

        @Override // com.swiggy.presentation.food.v2.PageType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27097a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private PageType(int i2) {
        this.f27115a = i2;
    }

    @NotNull
    public static final PageType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27097a() {
        return this.f27115a;
    }

    public /* synthetic */ PageType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
