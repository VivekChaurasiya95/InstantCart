package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SubCategoryIcon;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "SUB_CATEGORY_ICON_INVALID", "SUB_CATEGORY_ICON_NONE", "SUB_CATEGORY_ICON_ARROW", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/SubCategoryIcon$SUB_CATEGORY_ICON_ARROW;", "Lcom/swiggy/gandalf/widgets/v2/SubCategoryIcon$SUB_CATEGORY_ICON_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/SubCategoryIcon$SUB_CATEGORY_ICON_NONE;", "Lcom/swiggy/gandalf/widgets/v2/SubCategoryIcon$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class SubCategoryIcon implements WireEnum {

    @NotNull
    public static final ProtoAdapter<SubCategoryIcon> ADAPTER = new en(kotlin.jvm.internal.q.a(SubCategoryIcon.class), Syntax.PROTO_3, SUB_CATEGORY_ICON_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26799a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SubCategoryIcon$SUB_CATEGORY_ICON_ARROW;", "Lcom/swiggy/gandalf/widgets/v2/SubCategoryIcon;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUB_CATEGORY_ICON_ARROW extends SubCategoryIcon {

        @NotNull
        public static final SUB_CATEGORY_ICON_ARROW INSTANCE = new SUB_CATEGORY_ICON_ARROW();

        private SUB_CATEGORY_ICON_ARROW() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUB_CATEGORY_ICON_ARROW);
        }

        public final int hashCode() {
            return 1522696779;
        }

        public final String toString() {
            return "SUB_CATEGORY_ICON_ARROW";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SubCategoryIcon$SUB_CATEGORY_ICON_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/SubCategoryIcon;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUB_CATEGORY_ICON_INVALID extends SubCategoryIcon {

        @NotNull
        public static final SUB_CATEGORY_ICON_INVALID INSTANCE = new SUB_CATEGORY_ICON_INVALID();

        private SUB_CATEGORY_ICON_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUB_CATEGORY_ICON_INVALID);
        }

        public final int hashCode() {
            return 1421571001;
        }

        public final String toString() {
            return "SUB_CATEGORY_ICON_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SubCategoryIcon$SUB_CATEGORY_ICON_NONE;", "Lcom/swiggy/gandalf/widgets/v2/SubCategoryIcon;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SUB_CATEGORY_ICON_NONE extends SubCategoryIcon {

        @NotNull
        public static final SUB_CATEGORY_ICON_NONE INSTANCE = new SUB_CATEGORY_ICON_NONE();

        private SUB_CATEGORY_ICON_NONE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SUB_CATEGORY_ICON_NONE);
        }

        public final int hashCode() {
            return -89043818;
        }

        public final String toString() {
            return "SUB_CATEGORY_ICON_NONE";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SubCategoryIcon$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/SubCategoryIcon;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends SubCategoryIcon {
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

        @Override // com.swiggy.gandalf.widgets.v2.SubCategoryIcon, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26798a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private SubCategoryIcon(int i2) {
        this.f26799a = i2;
    }

    @NotNull
    public static final SubCategoryIcon fromValue(int i2) {
        if (i2 == 0) {
            return SUB_CATEGORY_ICON_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : SUB_CATEGORY_ICON_ARROW.INSTANCE;
        }
        return SUB_CATEGORY_ICON_NONE.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26798a() {
        return this.f26799a;
    }

    public /* synthetic */ SubCategoryIcon(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
