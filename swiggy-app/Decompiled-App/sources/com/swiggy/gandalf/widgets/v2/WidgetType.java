package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u000b\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\n\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/WidgetType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "WIDGET_TYPE_INVALID", "WIDGET_TYPE_RECENT_SEARCHES", "WIDGET_TYPE_TRENDING_SEARCHES", "WIDGET_TYPE_PREDICTED_SEARCHES", "WIDGET_TYPE_FREQUENT_SEARCHES", "WIDGET_TYPE_SCROLLABLE_RECENT_SEARCHES", "WIDGET_TYPE_GRADIENT_SEARCHES", "WIDGET_TYPE_GRADIENT_SEARCHES_V2", "WIDGET_TYPE_RECENT_AND_TRENDING", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/WidgetType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/WidgetType$WIDGET_TYPE_FREQUENT_SEARCHES;", "Lcom/swiggy/gandalf/widgets/v2/WidgetType$WIDGET_TYPE_GRADIENT_SEARCHES;", "Lcom/swiggy/gandalf/widgets/v2/WidgetType$WIDGET_TYPE_GRADIENT_SEARCHES_V2;", "Lcom/swiggy/gandalf/widgets/v2/WidgetType$WIDGET_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/WidgetType$WIDGET_TYPE_PREDICTED_SEARCHES;", "Lcom/swiggy/gandalf/widgets/v2/WidgetType$WIDGET_TYPE_RECENT_AND_TRENDING;", "Lcom/swiggy/gandalf/widgets/v2/WidgetType$WIDGET_TYPE_RECENT_SEARCHES;", "Lcom/swiggy/gandalf/widgets/v2/WidgetType$WIDGET_TYPE_SCROLLABLE_RECENT_SEARCHES;", "Lcom/swiggy/gandalf/widgets/v2/WidgetType$WIDGET_TYPE_TRENDING_SEARCHES;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class WidgetType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<WidgetType> ADAPTER = new dr(kotlin.jvm.internal.q.a(WidgetType.class), Syntax.PROTO_3, WIDGET_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26819a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/WidgetType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/WidgetType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static WidgetType a(int i2) {
            switch (i2) {
                case 0:
                    return WIDGET_TYPE_INVALID.INSTANCE;
                case 1:
                    return WIDGET_TYPE_RECENT_SEARCHES.INSTANCE;
                case 2:
                    return WIDGET_TYPE_TRENDING_SEARCHES.INSTANCE;
                case 3:
                    return WIDGET_TYPE_PREDICTED_SEARCHES.INSTANCE;
                case 4:
                    return WIDGET_TYPE_FREQUENT_SEARCHES.INSTANCE;
                case 5:
                    return WIDGET_TYPE_SCROLLABLE_RECENT_SEARCHES.INSTANCE;
                case 6:
                    return WIDGET_TYPE_GRADIENT_SEARCHES.INSTANCE;
                case 7:
                    return WIDGET_TYPE_GRADIENT_SEARCHES_V2.INSTANCE;
                case 8:
                    return WIDGET_TYPE_RECENT_AND_TRENDING.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/WidgetType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/WidgetType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends WidgetType {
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

        @Override // com.swiggy.gandalf.widgets.v2.WidgetType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getB() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/WidgetType$WIDGET_TYPE_FREQUENT_SEARCHES;", "Lcom/swiggy/gandalf/widgets/v2/WidgetType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_FREQUENT_SEARCHES extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_FREQUENT_SEARCHES INSTANCE = new WIDGET_TYPE_FREQUENT_SEARCHES();

        private WIDGET_TYPE_FREQUENT_SEARCHES() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_FREQUENT_SEARCHES);
        }

        public final int hashCode() {
            return -1162185168;
        }

        public final String toString() {
            return "WIDGET_TYPE_FREQUENT_SEARCHES";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/WidgetType$WIDGET_TYPE_GRADIENT_SEARCHES;", "Lcom/swiggy/gandalf/widgets/v2/WidgetType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_GRADIENT_SEARCHES extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_GRADIENT_SEARCHES INSTANCE = new WIDGET_TYPE_GRADIENT_SEARCHES();

        private WIDGET_TYPE_GRADIENT_SEARCHES() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_GRADIENT_SEARCHES);
        }

        public final int hashCode() {
            return -40951794;
        }

        public final String toString() {
            return "WIDGET_TYPE_GRADIENT_SEARCHES";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/WidgetType$WIDGET_TYPE_GRADIENT_SEARCHES_V2;", "Lcom/swiggy/gandalf/widgets/v2/WidgetType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_GRADIENT_SEARCHES_V2 extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_GRADIENT_SEARCHES_V2 INSTANCE = new WIDGET_TYPE_GRADIENT_SEARCHES_V2();

        private WIDGET_TYPE_GRADIENT_SEARCHES_V2() {
            super(7, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_GRADIENT_SEARCHES_V2);
        }

        public final int hashCode() {
            return -224088979;
        }

        public final String toString() {
            return "WIDGET_TYPE_GRADIENT_SEARCHES_V2";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/WidgetType$WIDGET_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/WidgetType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_INVALID extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_INVALID INSTANCE = new WIDGET_TYPE_INVALID();

        private WIDGET_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_INVALID);
        }

        public final int hashCode() {
            return -148517728;
        }

        public final String toString() {
            return "WIDGET_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/WidgetType$WIDGET_TYPE_PREDICTED_SEARCHES;", "Lcom/swiggy/gandalf/widgets/v2/WidgetType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_PREDICTED_SEARCHES extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_PREDICTED_SEARCHES INSTANCE = new WIDGET_TYPE_PREDICTED_SEARCHES();

        private WIDGET_TYPE_PREDICTED_SEARCHES() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_PREDICTED_SEARCHES);
        }

        public final int hashCode() {
            return 1353256756;
        }

        public final String toString() {
            return "WIDGET_TYPE_PREDICTED_SEARCHES";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/WidgetType$WIDGET_TYPE_RECENT_AND_TRENDING;", "Lcom/swiggy/gandalf/widgets/v2/WidgetType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_RECENT_AND_TRENDING extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_RECENT_AND_TRENDING INSTANCE = new WIDGET_TYPE_RECENT_AND_TRENDING();

        private WIDGET_TYPE_RECENT_AND_TRENDING() {
            super(8, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_RECENT_AND_TRENDING);
        }

        public final int hashCode() {
            return 181173082;
        }

        public final String toString() {
            return "WIDGET_TYPE_RECENT_AND_TRENDING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/WidgetType$WIDGET_TYPE_RECENT_SEARCHES;", "Lcom/swiggy/gandalf/widgets/v2/WidgetType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_RECENT_SEARCHES extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_RECENT_SEARCHES INSTANCE = new WIDGET_TYPE_RECENT_SEARCHES();

        private WIDGET_TYPE_RECENT_SEARCHES() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_RECENT_SEARCHES);
        }

        public final int hashCode() {
            return -2011333757;
        }

        public final String toString() {
            return "WIDGET_TYPE_RECENT_SEARCHES";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/WidgetType$WIDGET_TYPE_SCROLLABLE_RECENT_SEARCHES;", "Lcom/swiggy/gandalf/widgets/v2/WidgetType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_SCROLLABLE_RECENT_SEARCHES extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_SCROLLABLE_RECENT_SEARCHES INSTANCE = new WIDGET_TYPE_SCROLLABLE_RECENT_SEARCHES();

        private WIDGET_TYPE_SCROLLABLE_RECENT_SEARCHES() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_SCROLLABLE_RECENT_SEARCHES);
        }

        public final int hashCode() {
            return 1038133689;
        }

        public final String toString() {
            return "WIDGET_TYPE_SCROLLABLE_RECENT_SEARCHES";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/WidgetType$WIDGET_TYPE_TRENDING_SEARCHES;", "Lcom/swiggy/gandalf/widgets/v2/WidgetType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_TRENDING_SEARCHES extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_TRENDING_SEARCHES INSTANCE = new WIDGET_TYPE_TRENDING_SEARCHES();

        private WIDGET_TYPE_TRENDING_SEARCHES() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_TRENDING_SEARCHES);
        }

        public final int hashCode() {
            return 1589880249;
        }

        public final String toString() {
            return "WIDGET_TYPE_TRENDING_SEARCHES";
        }
    }

    private WidgetType(int i2) {
        this.f26819a = i2;
    }

    @NotNull
    public static final WidgetType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26670a() {
        return this.f26819a;
    }

    public /* synthetic */ WidgetType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
