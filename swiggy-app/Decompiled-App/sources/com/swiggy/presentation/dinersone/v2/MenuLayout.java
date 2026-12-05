package com.swiggy.presentation.dinersone.v2;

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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/dinersone/v2/MenuLayout;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "MENU_LAYOUT_INVALID", "MENU_LAYOUT_1X1", "MENU_LAYOUT_2X2", "Unrecognized", "Lcom/swiggy/presentation/dinersone/v2/MenuLayout$MENU_LAYOUT_1X1;", "Lcom/swiggy/presentation/dinersone/v2/MenuLayout$MENU_LAYOUT_2X2;", "Lcom/swiggy/presentation/dinersone/v2/MenuLayout$MENU_LAYOUT_INVALID;", "Lcom/swiggy/presentation/dinersone/v2/MenuLayout$Unrecognized;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class MenuLayout implements WireEnum {

    @NotNull
    public static final ProtoAdapter<MenuLayout> ADAPTER = new g(q.a(MenuLayout.class), Syntax.PROTO_3, MENU_LAYOUT_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27069a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v2/MenuLayout$MENU_LAYOUT_1X1;", "Lcom/swiggy/presentation/dinersone/v2/MenuLayout;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MENU_LAYOUT_1X1 extends MenuLayout {

        @NotNull
        public static final MENU_LAYOUT_1X1 INSTANCE = new MENU_LAYOUT_1X1();

        private MENU_LAYOUT_1X1() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MENU_LAYOUT_1X1);
        }

        public final int hashCode() {
            return -1639224778;
        }

        public final String toString() {
            return "MENU_LAYOUT_1X1";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v2/MenuLayout$MENU_LAYOUT_2X2;", "Lcom/swiggy/presentation/dinersone/v2/MenuLayout;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MENU_LAYOUT_2X2 extends MenuLayout {

        @NotNull
        public static final MENU_LAYOUT_2X2 INSTANCE = new MENU_LAYOUT_2X2();

        private MENU_LAYOUT_2X2() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MENU_LAYOUT_2X2);
        }

        public final int hashCode() {
            return -1639223816;
        }

        public final String toString() {
            return "MENU_LAYOUT_2X2";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v2/MenuLayout$MENU_LAYOUT_INVALID;", "Lcom/swiggy/presentation/dinersone/v2/MenuLayout;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MENU_LAYOUT_INVALID extends MenuLayout {

        @NotNull
        public static final MENU_LAYOUT_INVALID INSTANCE = new MENU_LAYOUT_INVALID();

        private MENU_LAYOUT_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MENU_LAYOUT_INVALID);
        }

        public final int hashCode() {
            return 1076662083;
        }

        public final String toString() {
            return "MENU_LAYOUT_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v2/MenuLayout$Unrecognized;", "Lcom/swiggy/presentation/dinersone/v2/MenuLayout;", "", "value", "<init>", "(I)V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends MenuLayout {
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

        @Override // com.swiggy.presentation.dinersone.v2.MenuLayout, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27056a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private MenuLayout(int i2) {
        this.f27069a = i2;
    }

    @NotNull
    public static final MenuLayout fromValue(int i2) {
        if (i2 == 0) {
            return MENU_LAYOUT_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : MENU_LAYOUT_2X2.INSTANCE;
        }
        return MENU_LAYOUT_1X1.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27056a() {
        return this.f27069a;
    }

    public /* synthetic */ MenuLayout(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
