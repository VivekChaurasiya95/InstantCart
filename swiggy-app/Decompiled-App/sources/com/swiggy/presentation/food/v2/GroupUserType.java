package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/GroupUserType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "GROUP_USER_TYPE_INVALID", "GROUP_USER_TYPE_HOST", "GROUP_USER_TYPE_GUEST", "Unrecognized", "Lcom/swiggy/presentation/food/v2/GroupUserType$GROUP_USER_TYPE_GUEST;", "Lcom/swiggy/presentation/food/v2/GroupUserType$GROUP_USER_TYPE_HOST;", "Lcom/swiggy/presentation/food/v2/GroupUserType$GROUP_USER_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/GroupUserType$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class GroupUserType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<GroupUserType> ADAPTER = new x4(kotlin.jvm.internal.q.a(GroupUserType.class), Syntax.PROTO_3, GROUP_USER_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27096a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/GroupUserType$GROUP_USER_TYPE_GUEST;", "Lcom/swiggy/presentation/food/v2/GroupUserType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class GROUP_USER_TYPE_GUEST extends GroupUserType {

        @NotNull
        public static final GROUP_USER_TYPE_GUEST INSTANCE = new GROUP_USER_TYPE_GUEST();

        private GROUP_USER_TYPE_GUEST() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof GROUP_USER_TYPE_GUEST);
        }

        public final int hashCode() {
            return 214199252;
        }

        public final String toString() {
            return "GROUP_USER_TYPE_GUEST";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/GroupUserType$GROUP_USER_TYPE_HOST;", "Lcom/swiggy/presentation/food/v2/GroupUserType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class GROUP_USER_TYPE_HOST extends GroupUserType {

        @NotNull
        public static final GROUP_USER_TYPE_HOST INSTANCE = new GROUP_USER_TYPE_HOST();

        private GROUP_USER_TYPE_HOST() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof GROUP_USER_TYPE_HOST);
        }

        public final int hashCode() {
            return 1530954764;
        }

        public final String toString() {
            return "GROUP_USER_TYPE_HOST";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/GroupUserType$GROUP_USER_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/GroupUserType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class GROUP_USER_TYPE_INVALID extends GroupUserType {

        @NotNull
        public static final GROUP_USER_TYPE_INVALID INSTANCE = new GROUP_USER_TYPE_INVALID();

        private GROUP_USER_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof GROUP_USER_TYPE_INVALID);
        }

        public final int hashCode() {
            return 1276812531;
        }

        public final String toString() {
            return "GROUP_USER_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/GroupUserType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/GroupUserType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends GroupUserType {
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

        @Override // com.swiggy.presentation.food.v2.GroupUserType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27096a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private GroupUserType(int i2) {
        this.f27096a = i2;
    }

    @NotNull
    public static final GroupUserType fromValue(int i2) {
        if (i2 == 0) {
            return GROUP_USER_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : GROUP_USER_TYPE_GUEST.INSTANCE;
        }
        return GROUP_USER_TYPE_HOST.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27096a() {
        return this.f27096a;
    }

    public /* synthetic */ GroupUserType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
