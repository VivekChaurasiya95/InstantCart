package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ANIMATION_TYPE_INVALID", "ANIMATION_TYPE_HIDE_SHIMMER", "ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION", "ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION_SCROLL_TO_TOP", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/AnimationType$ANIMATION_TYPE_HIDE_SHIMMER;", "Lcom/swiggy/gandalf/widgets/v2/AnimationType$ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION;", "Lcom/swiggy/gandalf/widgets/v2/AnimationType$ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION_SCROLL_TO_TOP;", "Lcom/swiggy/gandalf/widgets/v2/AnimationType$ANIMATION_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/AnimationType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class AnimationType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<AnimationType> ADAPTER = new y(kotlin.jvm.internal.q.a(AnimationType.class), Syntax.PROTO_3, ANIMATION_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26682a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationType$ANIMATION_TYPE_HIDE_SHIMMER;", "Lcom/swiggy/gandalf/widgets/v2/AnimationType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ANIMATION_TYPE_HIDE_SHIMMER extends AnimationType {

        @NotNull
        public static final ANIMATION_TYPE_HIDE_SHIMMER INSTANCE = new ANIMATION_TYPE_HIDE_SHIMMER();

        private ANIMATION_TYPE_HIDE_SHIMMER() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ANIMATION_TYPE_HIDE_SHIMMER);
        }

        public final int hashCode() {
            return 1538747323;
        }

        public final String toString() {
            return "ANIMATION_TYPE_HIDE_SHIMMER";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationType$ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION;", "Lcom/swiggy/gandalf/widgets/v2/AnimationType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION extends AnimationType {

        @NotNull
        public static final ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION INSTANCE = new ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION();

        private ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION);
        }

        public final int hashCode() {
            return -637409465;
        }

        public final String toString() {
            return "ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationType$ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION_SCROLL_TO_TOP;", "Lcom/swiggy/gandalf/widgets/v2/AnimationType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION_SCROLL_TO_TOP extends AnimationType {

        @NotNull
        public static final ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION_SCROLL_TO_TOP INSTANCE = new ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION_SCROLL_TO_TOP();

        private ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION_SCROLL_TO_TOP() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION_SCROLL_TO_TOP);
        }

        public final int hashCode() {
            return -89813973;
        }

        public final String toString() {
            return "ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION_SCROLL_TO_TOP";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationType$ANIMATION_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/AnimationType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ANIMATION_TYPE_INVALID extends AnimationType {

        @NotNull
        public static final ANIMATION_TYPE_INVALID INSTANCE = new ANIMATION_TYPE_INVALID();

        private ANIMATION_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ANIMATION_TYPE_INVALID);
        }

        public final int hashCode() {
            return 2011742880;
        }

        public final String toString() {
            return "ANIMATION_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/AnimationType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static AnimationType a(int i2) {
            if (i2 == 0) {
                return ANIMATION_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return ANIMATION_TYPE_HIDE_SHIMMER.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION_SCROLL_TO_TOP.INSTANCE;
            }
            return ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimationType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/AnimationType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends AnimationType {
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

        @Override // com.swiggy.gandalf.widgets.v2.AnimationType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26812a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private AnimationType(int i2) {
        this.f26682a = i2;
    }

    @NotNull
    public static final AnimationType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26812a() {
        return this.f26682a;
    }

    public /* synthetic */ AnimationType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
