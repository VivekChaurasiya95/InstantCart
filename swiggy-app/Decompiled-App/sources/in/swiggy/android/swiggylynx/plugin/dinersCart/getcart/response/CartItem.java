package in.swiggy.android.swiggylynx.plugin.dinersCart.getcart.response;

import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/getcart/response/CartItem;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class CartItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65283a;
    public final CartItemMeta b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f65284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f65285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f65286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f65287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f65288g;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/getcart/response/CartItem$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/getcart/response/CartItem;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return CartItem$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ CartItem(int i2, String str, CartItemMeta cartItemMeta, int i3, int i4, int i5, boolean z, String str2) {
        if (95 != (i2 & 95)) {
            a2.b(i2, 95, CartItem$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65283a = str;
        this.b = cartItemMeta;
        this.f65284c = i3;
        this.f65285d = i4;
        this.f65286e = i5;
        if ((i2 & 32) == 0) {
            this.f65287f = false;
        } else {
            this.f65287f = z;
        }
        this.f65288g = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CartItem)) {
            return false;
        }
        CartItem cartItem = (CartItem) obj;
        return Intrinsics.e(this.f65283a, cartItem.f65283a) && Intrinsics.e(this.b, cartItem.b) && this.f65284c == cartItem.f65284c && this.f65285d == cartItem.f65285d && this.f65286e == cartItem.f65286e && this.f65287f == cartItem.f65287f && Intrinsics.e(this.f65288g, cartItem.f65288g);
    }

    public final int hashCode() {
        return this.f65288g.hashCode() + w.c(l.b(this.f65286e, l.b(this.f65285d, l.b(this.f65284c, l.b(this.b.f65289a, this.f65283a.hashCode() * 31, 31), 31), 31), 31), 31, this.f65287f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CartItem(itemId=");
        sb.append(this.f65283a);
        sb.append(", meta=");
        sb.append(this.b);
        sb.append(", quantity=");
        l.B(this.f65284c, this.f65285d, ", min=", ", max=", sb);
        h.B(sb, this.f65286e, ", outOfStock=", this.f65287f, ", serviceLine=");
        return l.v(sb, this.f65288g, ")");
    }
}
