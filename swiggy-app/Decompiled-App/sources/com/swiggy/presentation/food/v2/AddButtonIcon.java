package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/AddButtonIcon;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ADD_BUTTON_ICON_INVALID", "ADD_BUTTON_ICON_QUICK_CHECKOUT", "ADD_BUTTON_ICON_ADD_BUTTON", "ADD_BUTTON_ICON_OPTIONS", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/AddButtonIcon$ADD_BUTTON_ICON_ADD_BUTTON;", "Lcom/swiggy/presentation/food/v2/AddButtonIcon$ADD_BUTTON_ICON_INVALID;", "Lcom/swiggy/presentation/food/v2/AddButtonIcon$ADD_BUTTON_ICON_OPTIONS;", "Lcom/swiggy/presentation/food/v2/AddButtonIcon$ADD_BUTTON_ICON_QUICK_CHECKOUT;", "Lcom/swiggy/presentation/food/v2/AddButtonIcon$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class AddButtonIcon implements WireEnum {

    @NotNull
    public static final ProtoAdapter<AddButtonIcon> ADAPTER = new c(kotlin.jvm.internal.q.a(AddButtonIcon.class), Syntax.PROTO_3, ADD_BUTTON_ICON_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27073a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/AddButtonIcon$ADD_BUTTON_ICON_ADD_BUTTON;", "Lcom/swiggy/presentation/food/v2/AddButtonIcon;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADD_BUTTON_ICON_ADD_BUTTON extends AddButtonIcon {

        @NotNull
        public static final ADD_BUTTON_ICON_ADD_BUTTON INSTANCE = new ADD_BUTTON_ICON_ADD_BUTTON();

        private ADD_BUTTON_ICON_ADD_BUTTON() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADD_BUTTON_ICON_ADD_BUTTON);
        }

        public final int hashCode() {
            return 28676210;
        }

        public final String toString() {
            return "ADD_BUTTON_ICON_ADD_BUTTON";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/AddButtonIcon$ADD_BUTTON_ICON_INVALID;", "Lcom/swiggy/presentation/food/v2/AddButtonIcon;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADD_BUTTON_ICON_INVALID extends AddButtonIcon {

        @NotNull
        public static final ADD_BUTTON_ICON_INVALID INSTANCE = new ADD_BUTTON_ICON_INVALID();

        private ADD_BUTTON_ICON_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADD_BUTTON_ICON_INVALID);
        }

        public final int hashCode() {
            return -745992875;
        }

        public final String toString() {
            return "ADD_BUTTON_ICON_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/AddButtonIcon$ADD_BUTTON_ICON_OPTIONS;", "Lcom/swiggy/presentation/food/v2/AddButtonIcon;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADD_BUTTON_ICON_OPTIONS extends AddButtonIcon {

        @NotNull
        public static final ADD_BUTTON_ICON_OPTIONS INSTANCE = new ADD_BUTTON_ICON_OPTIONS();

        private ADD_BUTTON_ICON_OPTIONS() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADD_BUTTON_ICON_OPTIONS);
        }

        public final int hashCode() {
            return 339714556;
        }

        public final String toString() {
            return "ADD_BUTTON_ICON_OPTIONS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/AddButtonIcon$ADD_BUTTON_ICON_QUICK_CHECKOUT;", "Lcom/swiggy/presentation/food/v2/AddButtonIcon;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADD_BUTTON_ICON_QUICK_CHECKOUT extends AddButtonIcon {

        @NotNull
        public static final ADD_BUTTON_ICON_QUICK_CHECKOUT INSTANCE = new ADD_BUTTON_ICON_QUICK_CHECKOUT();

        private ADD_BUTTON_ICON_QUICK_CHECKOUT() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADD_BUTTON_ICON_QUICK_CHECKOUT);
        }

        public final int hashCode() {
            return -743236038;
        }

        public final String toString() {
            return "ADD_BUTTON_ICON_QUICK_CHECKOUT";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/AddButtonIcon$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/AddButtonIcon;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static AddButtonIcon a(int i2) {
            if (i2 == 0) {
                return ADD_BUTTON_ICON_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return ADD_BUTTON_ICON_QUICK_CHECKOUT.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : ADD_BUTTON_ICON_OPTIONS.INSTANCE;
            }
            return ADD_BUTTON_ICON_ADD_BUTTON.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/AddButtonIcon$Unrecognized;", "Lcom/swiggy/presentation/food/v2/AddButtonIcon;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends AddButtonIcon {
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

        @Override // com.swiggy.presentation.food.v2.AddButtonIcon, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27073a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private AddButtonIcon(int i2) {
        this.f27073a = i2;
    }

    @NotNull
    public static final AddButtonIcon fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27073a() {
        return this.f27073a;
    }

    public /* synthetic */ AddButtonIcon(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
