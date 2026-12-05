package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/ImageView;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "IMAGE_VIEW_INVALID", "IMAGE_VIEW_ENLARGED", "IMAGE_VIEW_COLLAPSED", "Unrecognized", "Lcom/swiggy/presentation/food/v2/ImageView$IMAGE_VIEW_COLLAPSED;", "Lcom/swiggy/presentation/food/v2/ImageView$IMAGE_VIEW_ENLARGED;", "Lcom/swiggy/presentation/food/v2/ImageView$IMAGE_VIEW_INVALID;", "Lcom/swiggy/presentation/food/v2/ImageView$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ImageView implements WireEnum {

    @NotNull
    public static final ProtoAdapter<ImageView> ADAPTER = new k5(kotlin.jvm.internal.q.a(ImageView.class), Syntax.PROTO_3, IMAGE_VIEW_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27100a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/ImageView$IMAGE_VIEW_COLLAPSED;", "Lcom/swiggy/presentation/food/v2/ImageView;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IMAGE_VIEW_COLLAPSED extends ImageView {

        @NotNull
        public static final IMAGE_VIEW_COLLAPSED INSTANCE = new IMAGE_VIEW_COLLAPSED();

        private IMAGE_VIEW_COLLAPSED() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IMAGE_VIEW_COLLAPSED);
        }

        public final int hashCode() {
            return 21416792;
        }

        public final String toString() {
            return "IMAGE_VIEW_COLLAPSED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/ImageView$IMAGE_VIEW_ENLARGED;", "Lcom/swiggy/presentation/food/v2/ImageView;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IMAGE_VIEW_ENLARGED extends ImageView {

        @NotNull
        public static final IMAGE_VIEW_ENLARGED INSTANCE = new IMAGE_VIEW_ENLARGED();

        private IMAGE_VIEW_ENLARGED() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IMAGE_VIEW_ENLARGED);
        }

        public final int hashCode() {
            return 372389169;
        }

        public final String toString() {
            return "IMAGE_VIEW_ENLARGED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/ImageView$IMAGE_VIEW_INVALID;", "Lcom/swiggy/presentation/food/v2/ImageView;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IMAGE_VIEW_INVALID extends ImageView {

        @NotNull
        public static final IMAGE_VIEW_INVALID INSTANCE = new IMAGE_VIEW_INVALID();

        private IMAGE_VIEW_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IMAGE_VIEW_INVALID);
        }

        public final int hashCode() {
            return -1416447176;
        }

        public final String toString() {
            return "IMAGE_VIEW_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/ImageView$Unrecognized;", "Lcom/swiggy/presentation/food/v2/ImageView;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends ImageView {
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

        @Override // com.swiggy.presentation.food.v2.ImageView, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27100a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private ImageView(int i2) {
        this.f27100a = i2;
    }

    @NotNull
    public static final ImageView fromValue(int i2) {
        if (i2 == 0) {
            return IMAGE_VIEW_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : IMAGE_VIEW_COLLAPSED.INSTANCE;
        }
        return IMAGE_VIEW_ENLARGED.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27100a() {
        return this.f27100a;
    }

    public /* synthetic */ ImageView(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
