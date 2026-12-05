package in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.response.a;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SocialMarkerType;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/cart/updateLocalCart/request/CartSocialMarkerStyle;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class CartSocialMarkerStyle {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy[] f65101e = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new a(6)), null, null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SocialMarkerType f65102a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65104d;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/cart/updateLocalCart/request/CartSocialMarkerStyle$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/cart/updateLocalCart/request/CartSocialMarkerStyle;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return CartSocialMarkerStyle$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ CartSocialMarkerStyle(int i2, SocialMarkerType socialMarkerType, String str, String str2, String str3) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, CartSocialMarkerStyle$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65102a = socialMarkerType;
        this.b = str;
        this.f65103c = str2;
        this.f65104d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CartSocialMarkerStyle)) {
            return false;
        }
        CartSocialMarkerStyle cartSocialMarkerStyle = (CartSocialMarkerStyle) obj;
        return this.f65102a == cartSocialMarkerStyle.f65102a && Intrinsics.e(this.b, cartSocialMarkerStyle.b) && Intrinsics.e(this.f65103c, cartSocialMarkerStyle.f65103c) && Intrinsics.e(this.f65104d, cartSocialMarkerStyle.f65104d);
    }

    public final int hashCode() {
        SocialMarkerType socialMarkerType = this.f65102a;
        int iHashCode = (socialMarkerType == null ? 0 : socialMarkerType.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f65103c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f65104d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CartSocialMarkerStyle(socialMarkerType=");
        sb.append(this.f65102a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", textStyle=");
        return l.w(sb, this.f65103c, ", textColor=", this.f65104d, ")");
    }
}
