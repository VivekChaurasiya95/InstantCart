package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\b\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ViewType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "VIEW_TYPE_INVALID", "VIEW_TYPE_TABBED_UI", "VIEW_TYPE_SQUARE_WITH_TICK", "VIEW_TYPE_CIRCLE_WITH_TICK", "VIEW_TYPE_SQUARE_WITH_CHECKED", "VIEW_TYPE_GEN_AI_UI", "VIEW_TYPE_TABBED_UI_V2", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/ViewType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/ViewType$VIEW_TYPE_CIRCLE_WITH_TICK;", "Lcom/swiggy/gandalf/widgets/v2/ViewType$VIEW_TYPE_GEN_AI_UI;", "Lcom/swiggy/gandalf/widgets/v2/ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/ViewType$VIEW_TYPE_SQUARE_WITH_CHECKED;", "Lcom/swiggy/gandalf/widgets/v2/ViewType$VIEW_TYPE_SQUARE_WITH_TICK;", "Lcom/swiggy/gandalf/widgets/v2/ViewType$VIEW_TYPE_TABBED_UI;", "Lcom/swiggy/gandalf/widgets/v2/ViewType$VIEW_TYPE_TABBED_UI_V2;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ViewType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<ViewType> ADAPTER = new xq(kotlin.jvm.internal.q.a(ViewType.class), Syntax.PROTO_3, VIEW_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26817a;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ViewType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/ViewType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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

        @Override // com.swiggy.gandalf.widgets.v2.ViewType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26786a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ViewType$VIEW_TYPE_CIRCLE_WITH_TICK;", "Lcom/swiggy/gandalf/widgets/v2/ViewType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class VIEW_TYPE_CIRCLE_WITH_TICK extends ViewType {

        @NotNull
        public static final VIEW_TYPE_CIRCLE_WITH_TICK INSTANCE = new VIEW_TYPE_CIRCLE_WITH_TICK();

        private VIEW_TYPE_CIRCLE_WITH_TICK() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof VIEW_TYPE_CIRCLE_WITH_TICK);
        }

        public final int hashCode() {
            return 1136255934;
        }

        public final String toString() {
            return "VIEW_TYPE_CIRCLE_WITH_TICK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ViewType$VIEW_TYPE_GEN_AI_UI;", "Lcom/swiggy/gandalf/widgets/v2/ViewType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class VIEW_TYPE_GEN_AI_UI extends ViewType {

        @NotNull
        public static final VIEW_TYPE_GEN_AI_UI INSTANCE = new VIEW_TYPE_GEN_AI_UI();

        private VIEW_TYPE_GEN_AI_UI() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof VIEW_TYPE_GEN_AI_UI);
        }

        public final int hashCode() {
            return 1453107493;
        }

        public final String toString() {
            return "VIEW_TYPE_GEN_AI_UI";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/ViewType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
            return 623928576;
        }

        public final String toString() {
            return "VIEW_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ViewType$VIEW_TYPE_SQUARE_WITH_CHECKED;", "Lcom/swiggy/gandalf/widgets/v2/ViewType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class VIEW_TYPE_SQUARE_WITH_CHECKED extends ViewType {

        @NotNull
        public static final VIEW_TYPE_SQUARE_WITH_CHECKED INSTANCE = new VIEW_TYPE_SQUARE_WITH_CHECKED();

        private VIEW_TYPE_SQUARE_WITH_CHECKED() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof VIEW_TYPE_SQUARE_WITH_CHECKED);
        }

        public final int hashCode() {
            return 561777305;
        }

        public final String toString() {
            return "VIEW_TYPE_SQUARE_WITH_CHECKED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ViewType$VIEW_TYPE_SQUARE_WITH_TICK;", "Lcom/swiggy/gandalf/widgets/v2/ViewType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class VIEW_TYPE_SQUARE_WITH_TICK extends ViewType {

        @NotNull
        public static final VIEW_TYPE_SQUARE_WITH_TICK INSTANCE = new VIEW_TYPE_SQUARE_WITH_TICK();

        private VIEW_TYPE_SQUARE_WITH_TICK() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof VIEW_TYPE_SQUARE_WITH_TICK);
        }

        public final int hashCode() {
            return 577782731;
        }

        public final String toString() {
            return "VIEW_TYPE_SQUARE_WITH_TICK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ViewType$VIEW_TYPE_TABBED_UI;", "Lcom/swiggy/gandalf/widgets/v2/ViewType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class VIEW_TYPE_TABBED_UI extends ViewType {

        @NotNull
        public static final VIEW_TYPE_TABBED_UI INSTANCE = new VIEW_TYPE_TABBED_UI();

        private VIEW_TYPE_TABBED_UI() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof VIEW_TYPE_TABBED_UI);
        }

        public final int hashCode() {
            return -1837080624;
        }

        public final String toString() {
            return "VIEW_TYPE_TABBED_UI";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ViewType$VIEW_TYPE_TABBED_UI_V2;", "Lcom/swiggy/gandalf/widgets/v2/ViewType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class VIEW_TYPE_TABBED_UI_V2 extends ViewType {

        @NotNull
        public static final VIEW_TYPE_TABBED_UI_V2 INSTANCE = new VIEW_TYPE_TABBED_UI_V2();

        private VIEW_TYPE_TABBED_UI_V2() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof VIEW_TYPE_TABBED_UI_V2);
        }

        public final int hashCode() {
            return -1995489941;
        }

        public final String toString() {
            return "VIEW_TYPE_TABBED_UI_V2";
        }
    }

    private ViewType(int i2) {
        this.f26817a = i2;
    }

    @NotNull
    public static final ViewType fromValue(int i2) {
        switch (i2) {
            case 0:
                return VIEW_TYPE_INVALID.INSTANCE;
            case 1:
                return VIEW_TYPE_TABBED_UI.INSTANCE;
            case 2:
                return VIEW_TYPE_SQUARE_WITH_TICK.INSTANCE;
            case 3:
                return VIEW_TYPE_CIRCLE_WITH_TICK.INSTANCE;
            case 4:
                return VIEW_TYPE_SQUARE_WITH_CHECKED.INSTANCE;
            case 5:
                return VIEW_TYPE_GEN_AI_UI.INSTANCE;
            case 6:
                return VIEW_TYPE_TABBED_UI_V2.INSTANCE;
            default:
                return new Unrecognized(i2);
        }
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26786a() {
        return this.f26817a;
    }

    public /* synthetic */ ViewType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
