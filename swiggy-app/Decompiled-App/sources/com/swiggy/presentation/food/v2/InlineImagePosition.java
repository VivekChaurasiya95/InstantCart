package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/InlineImagePosition;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "INLINE_IMAGE_POSITION_INVALID", "INLINE_IMAGE_POSITION_PREFIX", "INLINE_IMAGE_POSITION_SUFFIX", "Unrecognized", "Lcom/swiggy/presentation/food/v2/InlineImagePosition$INLINE_IMAGE_POSITION_INVALID;", "Lcom/swiggy/presentation/food/v2/InlineImagePosition$INLINE_IMAGE_POSITION_PREFIX;", "Lcom/swiggy/presentation/food/v2/InlineImagePosition$INLINE_IMAGE_POSITION_SUFFIX;", "Lcom/swiggy/presentation/food/v2/InlineImagePosition$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class InlineImagePosition implements WireEnum {

    @NotNull
    public static final ProtoAdapter<InlineImagePosition> ADAPTER = new o5(kotlin.jvm.internal.q.a(InlineImagePosition.class), Syntax.PROTO_3, INLINE_IMAGE_POSITION_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27101a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/InlineImagePosition$INLINE_IMAGE_POSITION_INVALID;", "Lcom/swiggy/presentation/food/v2/InlineImagePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INLINE_IMAGE_POSITION_INVALID extends InlineImagePosition {

        @NotNull
        public static final INLINE_IMAGE_POSITION_INVALID INSTANCE = new INLINE_IMAGE_POSITION_INVALID();

        private INLINE_IMAGE_POSITION_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INLINE_IMAGE_POSITION_INVALID);
        }

        public final int hashCode() {
            return 1290069951;
        }

        public final String toString() {
            return "INLINE_IMAGE_POSITION_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/InlineImagePosition$INLINE_IMAGE_POSITION_PREFIX;", "Lcom/swiggy/presentation/food/v2/InlineImagePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INLINE_IMAGE_POSITION_PREFIX extends InlineImagePosition {

        @NotNull
        public static final INLINE_IMAGE_POSITION_PREFIX INSTANCE = new INLINE_IMAGE_POSITION_PREFIX();

        private INLINE_IMAGE_POSITION_PREFIX() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INLINE_IMAGE_POSITION_PREFIX);
        }

        public final int hashCode() {
            return -308977750;
        }

        public final String toString() {
            return "INLINE_IMAGE_POSITION_PREFIX";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/InlineImagePosition$INLINE_IMAGE_POSITION_SUFFIX;", "Lcom/swiggy/presentation/food/v2/InlineImagePosition;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INLINE_IMAGE_POSITION_SUFFIX extends InlineImagePosition {

        @NotNull
        public static final INLINE_IMAGE_POSITION_SUFFIX INSTANCE = new INLINE_IMAGE_POSITION_SUFFIX();

        private INLINE_IMAGE_POSITION_SUFFIX() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INLINE_IMAGE_POSITION_SUFFIX);
        }

        public final int hashCode() {
            return -220289943;
        }

        public final String toString() {
            return "INLINE_IMAGE_POSITION_SUFFIX";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/InlineImagePosition$Unrecognized;", "Lcom/swiggy/presentation/food/v2/InlineImagePosition;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends InlineImagePosition {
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

        @Override // com.swiggy.presentation.food.v2.InlineImagePosition, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27115a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private InlineImagePosition(int i2) {
        this.f27101a = i2;
    }

    @NotNull
    public static final InlineImagePosition fromValue(int i2) {
        if (i2 == 0) {
            return INLINE_IMAGE_POSITION_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : INLINE_IMAGE_POSITION_SUFFIX.INSTANCE;
        }
        return INLINE_IMAGE_POSITION_PREFIX.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27115a() {
        return this.f27101a;
    }

    public /* synthetic */ InlineImagePosition(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
