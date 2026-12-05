package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/NavigationViewType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "NAVIGATION_VIEW_TYPE_INVALID", "NAVIGATION_VIEW_TYPE_HORIZONTAL_TABS", "NAVIGATION_VIEW_TYPE_VERTICAL_TABS", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/NavigationViewType$NAVIGATION_VIEW_TYPE_HORIZONTAL_TABS;", "Lcom/swiggy/gandalf/widgets/v2/NavigationViewType$NAVIGATION_VIEW_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/NavigationViewType$NAVIGATION_VIEW_TYPE_VERTICAL_TABS;", "Lcom/swiggy/gandalf/widgets/v2/NavigationViewType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class NavigationViewType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<NavigationViewType> ADAPTER = new bg(kotlin.jvm.internal.q.a(NavigationViewType.class), Syntax.PROTO_3, NAVIGATION_VIEW_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26771a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/NavigationViewType$NAVIGATION_VIEW_TYPE_HORIZONTAL_TABS;", "Lcom/swiggy/gandalf/widgets/v2/NavigationViewType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class NAVIGATION_VIEW_TYPE_HORIZONTAL_TABS extends NavigationViewType {

        @NotNull
        public static final NAVIGATION_VIEW_TYPE_HORIZONTAL_TABS INSTANCE = new NAVIGATION_VIEW_TYPE_HORIZONTAL_TABS();

        private NAVIGATION_VIEW_TYPE_HORIZONTAL_TABS() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NAVIGATION_VIEW_TYPE_HORIZONTAL_TABS);
        }

        public final int hashCode() {
            return -269143973;
        }

        public final String toString() {
            return "NAVIGATION_VIEW_TYPE_HORIZONTAL_TABS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/NavigationViewType$NAVIGATION_VIEW_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/NavigationViewType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class NAVIGATION_VIEW_TYPE_INVALID extends NavigationViewType {

        @NotNull
        public static final NAVIGATION_VIEW_TYPE_INVALID INSTANCE = new NAVIGATION_VIEW_TYPE_INVALID();

        private NAVIGATION_VIEW_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NAVIGATION_VIEW_TYPE_INVALID);
        }

        public final int hashCode() {
            return -542798471;
        }

        public final String toString() {
            return "NAVIGATION_VIEW_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/NavigationViewType$NAVIGATION_VIEW_TYPE_VERTICAL_TABS;", "Lcom/swiggy/gandalf/widgets/v2/NavigationViewType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class NAVIGATION_VIEW_TYPE_VERTICAL_TABS extends NavigationViewType {

        @NotNull
        public static final NAVIGATION_VIEW_TYPE_VERTICAL_TABS INSTANCE = new NAVIGATION_VIEW_TYPE_VERTICAL_TABS();

        private NAVIGATION_VIEW_TYPE_VERTICAL_TABS() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NAVIGATION_VIEW_TYPE_VERTICAL_TABS);
        }

        public final int hashCode() {
            return 15602889;
        }

        public final String toString() {
            return "NAVIGATION_VIEW_TYPE_VERTICAL_TABS";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/NavigationViewType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/NavigationViewType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends NavigationViewType {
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

        @Override // com.swiggy.gandalf.widgets.v2.NavigationViewType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26674a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private NavigationViewType(int i2) {
        this.f26771a = i2;
    }

    @NotNull
    public static final NavigationViewType fromValue(int i2) {
        if (i2 == 0) {
            return NAVIGATION_VIEW_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : NAVIGATION_VIEW_TYPE_VERTICAL_TABS.INSTANCE;
        }
        return NAVIGATION_VIEW_TYPE_HORIZONTAL_TABS.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26674a() {
        return this.f26771a;
    }

    public /* synthetic */ NavigationViewType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
