package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/MenuPageDisplayType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "MENU_PAGE_DISPLAY_TYPE_INVALID", "MENU_PAGE_DISPLAY_TYPE_DEFAULT", "MENU_PAGE_DISPLAY_TYPE_HOMESTYLE", "MENU_PAGE_DISPLAY_TYPE_CAFE", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/MenuPageDisplayType$MENU_PAGE_DISPLAY_TYPE_CAFE;", "Lcom/swiggy/presentation/food/v2/MenuPageDisplayType$MENU_PAGE_DISPLAY_TYPE_DEFAULT;", "Lcom/swiggy/presentation/food/v2/MenuPageDisplayType$MENU_PAGE_DISPLAY_TYPE_HOMESTYLE;", "Lcom/swiggy/presentation/food/v2/MenuPageDisplayType$MENU_PAGE_DISPLAY_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/MenuPageDisplayType$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class MenuPageDisplayType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<MenuPageDisplayType> ADAPTER = new e7(kotlin.jvm.internal.q.a(MenuPageDisplayType.class), Syntax.PROTO_3, MENU_PAGE_DISPLAY_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27110a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/MenuPageDisplayType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/MenuPageDisplayType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static MenuPageDisplayType a(int i2) {
            if (i2 == 0) {
                return MENU_PAGE_DISPLAY_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return MENU_PAGE_DISPLAY_TYPE_DEFAULT.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : MENU_PAGE_DISPLAY_TYPE_CAFE.INSTANCE;
            }
            return MENU_PAGE_DISPLAY_TYPE_HOMESTYLE.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/MenuPageDisplayType$MENU_PAGE_DISPLAY_TYPE_CAFE;", "Lcom/swiggy/presentation/food/v2/MenuPageDisplayType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MENU_PAGE_DISPLAY_TYPE_CAFE extends MenuPageDisplayType {

        @NotNull
        public static final MENU_PAGE_DISPLAY_TYPE_CAFE INSTANCE = new MENU_PAGE_DISPLAY_TYPE_CAFE();

        private MENU_PAGE_DISPLAY_TYPE_CAFE() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MENU_PAGE_DISPLAY_TYPE_CAFE);
        }

        public final int hashCode() {
            return -1310297076;
        }

        public final String toString() {
            return "MENU_PAGE_DISPLAY_TYPE_CAFE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/MenuPageDisplayType$MENU_PAGE_DISPLAY_TYPE_DEFAULT;", "Lcom/swiggy/presentation/food/v2/MenuPageDisplayType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MENU_PAGE_DISPLAY_TYPE_DEFAULT extends MenuPageDisplayType {

        @NotNull
        public static final MENU_PAGE_DISPLAY_TYPE_DEFAULT INSTANCE = new MENU_PAGE_DISPLAY_TYPE_DEFAULT();

        private MENU_PAGE_DISPLAY_TYPE_DEFAULT() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MENU_PAGE_DISPLAY_TYPE_DEFAULT);
        }

        public final int hashCode() {
            return -1395419822;
        }

        public final String toString() {
            return "MENU_PAGE_DISPLAY_TYPE_DEFAULT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/MenuPageDisplayType$MENU_PAGE_DISPLAY_TYPE_HOMESTYLE;", "Lcom/swiggy/presentation/food/v2/MenuPageDisplayType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MENU_PAGE_DISPLAY_TYPE_HOMESTYLE extends MenuPageDisplayType {

        @NotNull
        public static final MENU_PAGE_DISPLAY_TYPE_HOMESTYLE INSTANCE = new MENU_PAGE_DISPLAY_TYPE_HOMESTYLE();

        private MENU_PAGE_DISPLAY_TYPE_HOMESTYLE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MENU_PAGE_DISPLAY_TYPE_HOMESTYLE);
        }

        public final int hashCode() {
            return -1624795389;
        }

        public final String toString() {
            return "MENU_PAGE_DISPLAY_TYPE_HOMESTYLE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/MenuPageDisplayType$MENU_PAGE_DISPLAY_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/MenuPageDisplayType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MENU_PAGE_DISPLAY_TYPE_INVALID extends MenuPageDisplayType {

        @NotNull
        public static final MENU_PAGE_DISPLAY_TYPE_INVALID INSTANCE = new MENU_PAGE_DISPLAY_TYPE_INVALID();

        private MENU_PAGE_DISPLAY_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MENU_PAGE_DISPLAY_TYPE_INVALID);
        }

        public final int hashCode() {
            return -980438776;
        }

        public final String toString() {
            return "MENU_PAGE_DISPLAY_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/MenuPageDisplayType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/MenuPageDisplayType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends MenuPageDisplayType {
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

        @Override // com.swiggy.presentation.food.v2.MenuPageDisplayType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27098a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private MenuPageDisplayType(int i2) {
        this.f27110a = i2;
    }

    @NotNull
    public static final MenuPageDisplayType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27098a() {
        return this.f27110a;
    }

    public /* synthetic */ MenuPageDisplayType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
