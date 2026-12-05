package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/presentation/food/v2/IconSource;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ICON_SOURCE_INVALID", "ICON_SOURCE_CLOUDINARY", "Unrecognized", "Lcom/swiggy/presentation/food/v2/IconSource$ICON_SOURCE_CLOUDINARY;", "Lcom/swiggy/presentation/food/v2/IconSource$ICON_SOURCE_INVALID;", "Lcom/swiggy/presentation/food/v2/IconSource$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class IconSource implements WireEnum {

    @NotNull
    public static final ProtoAdapter<IconSource> ADAPTER = new f5(kotlin.jvm.internal.q.a(IconSource.class), Syntax.PROTO_3, ICON_SOURCE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27098a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/IconSource$ICON_SOURCE_CLOUDINARY;", "Lcom/swiggy/presentation/food/v2/IconSource;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ICON_SOURCE_CLOUDINARY extends IconSource {

        @NotNull
        public static final ICON_SOURCE_CLOUDINARY INSTANCE = new ICON_SOURCE_CLOUDINARY();

        private ICON_SOURCE_CLOUDINARY() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ICON_SOURCE_CLOUDINARY);
        }

        public final int hashCode() {
            return 404796125;
        }

        public final String toString() {
            return "ICON_SOURCE_CLOUDINARY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/IconSource$ICON_SOURCE_INVALID;", "Lcom/swiggy/presentation/food/v2/IconSource;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ICON_SOURCE_INVALID extends IconSource {

        @NotNull
        public static final ICON_SOURCE_INVALID INSTANCE = new ICON_SOURCE_INVALID();

        private ICON_SOURCE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ICON_SOURCE_INVALID);
        }

        public final int hashCode() {
            return -543270040;
        }

        public final String toString() {
            return "ICON_SOURCE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/IconSource$Unrecognized;", "Lcom/swiggy/presentation/food/v2/IconSource;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends IconSource {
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

        @Override // com.swiggy.presentation.food.v2.IconSource, com.squareup.wire.WireEnum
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

    private IconSource(int i2) {
        this.f27098a = i2;
    }

    @NotNull
    public static final IconSource fromValue(int i2) {
        if (i2 != 0) {
            return i2 != 1 ? new Unrecognized(i2) : ICON_SOURCE_CLOUDINARY.INSTANCE;
        }
        return ICON_SOURCE_INVALID.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27098a() {
        return this.f27098a;
    }

    public /* synthetic */ IconSource(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
