package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/ViewType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "VIEW_TYPE_INVALID", "VIEW_TYPE_SMALL", "VIEW_TYPE_LARGE", "Unrecognized", "Lcom/swiggy/presentation/food/v2/ViewType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/ViewType$VIEW_TYPE_LARGE;", "Lcom/swiggy/presentation/food/v2/ViewType$VIEW_TYPE_SMALL;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ViewType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<ViewType> ADAPTER = new be(kotlin.jvm.internal.q.a(ViewType.class), Syntax.PROTO_3, VIEW_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27133a;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/ViewType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/ViewType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends ViewType {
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

        @Override // com.swiggy.presentation.food.v2.ViewType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27133a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/ViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class VIEW_TYPE_INVALID extends ViewType {

        @NotNull
        public static final VIEW_TYPE_INVALID INSTANCE = new VIEW_TYPE_INVALID();

        private VIEW_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof VIEW_TYPE_INVALID);
        }

        public final int hashCode() {
            return 1315271974;
        }

        public final String toString() {
            return "VIEW_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/ViewType$VIEW_TYPE_LARGE;", "Lcom/swiggy/presentation/food/v2/ViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class VIEW_TYPE_LARGE extends ViewType {

        @NotNull
        public static final VIEW_TYPE_LARGE INSTANCE = new VIEW_TYPE_LARGE();

        private VIEW_TYPE_LARGE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof VIEW_TYPE_LARGE);
        }

        public final int hashCode() {
            return 142295594;
        }

        public final String toString() {
            return "VIEW_TYPE_LARGE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/ViewType$VIEW_TYPE_SMALL;", "Lcom/swiggy/presentation/food/v2/ViewType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class VIEW_TYPE_SMALL extends ViewType {

        @NotNull
        public static final VIEW_TYPE_SMALL INSTANCE = new VIEW_TYPE_SMALL();

        private VIEW_TYPE_SMALL() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof VIEW_TYPE_SMALL);
        }

        public final int hashCode() {
            return 149101558;
        }

        public final String toString() {
            return "VIEW_TYPE_SMALL";
        }
    }

    private ViewType(int i2) {
        this.f27133a = i2;
    }

    @NotNull
    public static final ViewType fromValue(int i2) {
        if (i2 == 0) {
            return VIEW_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : VIEW_TYPE_LARGE.INSTANCE;
        }
        return VIEW_TYPE_SMALL.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27133a() {
        return this.f27133a;
    }

    public /* synthetic */ ViewType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
