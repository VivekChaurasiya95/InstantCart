package in.swiggy.android.swiggylynx.plugin.dinersCart.data;

import defpackage.w;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/data/RestaurantMenuConfig;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class RestaurantMenuConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Lazy[] f65270h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DigitalMenuVersion f65271a;
    public final DigitalMenuLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f65272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DigitalMenuTheme f65273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f65274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f65275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LegalDrinkingAgeConfig f65276g;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/data/RestaurantMenuConfig$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/data/RestaurantMenuConfig;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return RestaurantMenuConfig$$serializer.INSTANCE;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f65270h = new Lazy[]{LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(4)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(5)), null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(6)), null, null, null};
    }

    public /* synthetic */ RestaurantMenuConfig(int i2, DigitalMenuVersion digitalMenuVersion, DigitalMenuLayout digitalMenuLayout, boolean z, DigitalMenuTheme digitalMenuTheme, boolean z2, boolean z3, LegalDrinkingAgeConfig legalDrinkingAgeConfig) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, RestaurantMenuConfig$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65271a = digitalMenuVersion;
        this.b = digitalMenuLayout;
        this.f65272c = z;
        this.f65273d = digitalMenuTheme;
        if ((i2 & 16) == 0) {
            this.f65274e = false;
        } else {
            this.f65274e = z2;
        }
        if ((i2 & 32) == 0) {
            this.f65275f = false;
        } else {
            this.f65275f = z3;
        }
        if ((i2 & 64) == 0) {
            this.f65276g = null;
        } else {
            this.f65276g = legalDrinkingAgeConfig;
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DigitalMenuTheme getF65273d() {
        return this.f65273d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RestaurantMenuConfig)) {
            return false;
        }
        RestaurantMenuConfig restaurantMenuConfig = (RestaurantMenuConfig) obj;
        return this.f65271a == restaurantMenuConfig.f65271a && this.b == restaurantMenuConfig.b && this.f65272c == restaurantMenuConfig.f65272c && this.f65273d == restaurantMenuConfig.f65273d && this.f65274e == restaurantMenuConfig.f65274e && this.f65275f == restaurantMenuConfig.f65275f && Intrinsics.e(this.f65276g, restaurantMenuConfig.f65276g);
    }

    public final int hashCode() {
        int iC = w.c(w.c((this.f65273d.hashCode() + w.c((this.b.hashCode() + (this.f65271a.hashCode() * 31)) * 31, 31, this.f65272c)) * 31, 31, this.f65274e), 31, this.f65275f);
        LegalDrinkingAgeConfig legalDrinkingAgeConfig = this.f65276g;
        return iC + (legalDrinkingAgeConfig == null ? 0 : legalDrinkingAgeConfig.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RestaurantMenuConfig(version=");
        sb.append(this.f65271a);
        sb.append(", menuLayout=");
        sb.append(this.b);
        sb.append(", audioEnabled=");
        sb.append(this.f65272c);
        sb.append(", themeInfo=");
        sb.append(this.f65273d);
        sb.append(", isNewPinFlow=");
        com.airbnb.lottie.compose.a.A(sb, this.f65274e, ", isNewPaymentFlow=", this.f65275f, ", legalDrinkingAgeConfig=");
        sb.append(this.f65276g);
        sb.append(")");
        return sb.toString();
    }

    public RestaurantMenuConfig(DigitalMenuVersion digitalMenuVersion, DigitalMenuLayout digitalMenuLayout, DigitalMenuTheme digitalMenuTheme, boolean z, boolean z2, LegalDrinkingAgeConfig legalDrinkingAgeConfig) {
        digitalMenuVersion.getClass();
        digitalMenuLayout.getClass();
        digitalMenuTheme.getClass();
        this.f65271a = digitalMenuVersion;
        this.b = digitalMenuLayout;
        this.f65272c = false;
        this.f65273d = digitalMenuTheme;
        this.f65274e = z;
        this.f65275f = z2;
        this.f65276g = legalDrinkingAgeConfig;
    }
}
