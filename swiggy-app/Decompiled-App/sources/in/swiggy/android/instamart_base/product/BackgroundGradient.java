package in.swiggy.android.instamart_base.product;

import android.graphics.drawable.GradientDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.instamart.config.s;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 12\u00020\u00012\u00020\u0002:\u000221B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB5\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001eJ\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b!\u0010\"J*\u0010#\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b'\u0010\u0019J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b+\u0010,R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\b0\u0010\"¨\u00063"}, d2 = {"Lin/swiggy/android/instamart_base/product/BackgroundGradient;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "", "colors", "Landroid/graphics/drawable/GradientDrawable$Orientation;", "gradientDirection", "<init>", "(Ljava/util/List;Landroid/graphics/drawable/GradientDrawable$Orientation;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/util/List;Landroid/graphics/drawable/GradientDrawable$Orientation;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/BackgroundGradient;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/util/List;", "component2", "()Landroid/graphics/drawable/GradientDrawable$Orientation;", "copy", "(Ljava/util/List;Landroid/graphics/drawable/GradientDrawable$Orientation;)Lin/swiggy/android/instamart_base/product/BackgroundGradient;", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getColors", "Landroid/graphics/drawable/GradientDrawable$Orientation;", "getGradientDirection", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class BackgroundGradient implements Serializable, Parcelable {

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers;

    @NotNull
    private final List<String> colors;

    @NotNull
    private final GradientDrawable.Orientation gradientDirection;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<BackgroundGradient> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/BackgroundGradient$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/BackgroundGradient;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return BackgroundGradient$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<BackgroundGradient> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BackgroundGradient createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new BackgroundGradient(parcel.createStringArrayList(), GradientDrawable.Orientation.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BackgroundGradient[] newArray(int i2) {
            return new BackgroundGradient[i2];
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(10)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(11))};
    }

    public /* synthetic */ BackgroundGradient(int i2, List list, GradientDrawable.Orientation orientation, u1 u1Var) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, BackgroundGradient$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.colors = list;
        this.gradientDirection = orientation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(z1.f88597a, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer _childSerializers$_anonymous_$0() {
        GradientDrawable.Orientation[] orientationArrValues = GradientDrawable.Orientation.values();
        orientationArrValues.getClass();
        return new b0("android.graphics.drawable.GradientDrawable.Orientation", orientationArrValues);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BackgroundGradient copy$default(BackgroundGradient backgroundGradient, List list, GradientDrawable.Orientation orientation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = backgroundGradient.colors;
        }
        if ((i2 & 2) != 0) {
            orientation = backgroundGradient.gradientDirection;
        }
        return backgroundGradient.copy(list, orientation);
    }

    public static final /* synthetic */ void write$Self$instamart_base(BackgroundGradient self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.C(serialDesc, 0, lazyArr[0].getF87262a(), self.colors);
        output.C(serialDesc, 1, lazyArr[1].getF87262a(), self.gradientDirection);
    }

    @NotNull
    public final List<String> component1() {
        return this.colors;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GradientDrawable.Orientation getGradientDirection() {
        return this.gradientDirection;
    }

    @NotNull
    public final BackgroundGradient copy(@NotNull List<String> colors, @NotNull GradientDrawable.Orientation gradientDirection) {
        colors.getClass();
        gradientDirection.getClass();
        return new BackgroundGradient(colors, gradientDirection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackgroundGradient)) {
            return false;
        }
        BackgroundGradient backgroundGradient = (BackgroundGradient) other;
        return Intrinsics.e(this.colors, backgroundGradient.colors) && this.gradientDirection == backgroundGradient.gradientDirection;
    }

    @NotNull
    public final List<String> getColors() {
        return this.colors;
    }

    @NotNull
    public final GradientDrawable.Orientation getGradientDirection() {
        return this.gradientDirection;
    }

    public int hashCode() {
        return this.gradientDirection.hashCode() + (this.colors.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "BackgroundGradient(colors=" + this.colors + ", gradientDirection=" + this.gradientDirection + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeStringList(this.colors);
        dest.writeString(this.gradientDirection.name());
    }

    public BackgroundGradient(@NotNull List<String> list, @NotNull GradientDrawable.Orientation orientation) {
        list.getClass();
        orientation.getClass();
        this.colors = list;
        this.gradientDirection = orientation;
    }
}
