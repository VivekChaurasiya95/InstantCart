package in.swiggy.android.swiggylynx.plugin.decx_chat;

import androidx.appcompat.widget.a1;
import com.swiggy.lynx.model.request.f;
import defpackage.w;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.response.a;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/decx_chat/UpdateAddressRequestPayload;", "Lcom/swiggy/lynx/model/request/f;", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class UpdateAddressRequestPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Lazy[] f65227h = {null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new a(23))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65228a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f65229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f65230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f65231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f65232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final OrderType f65233g;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/decx_chat/UpdateAddressRequestPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/decx_chat/UpdateAddressRequestPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return UpdateAddressRequestPayload$$serializer.INSTANCE;
        }
    }

    public UpdateAddressRequestPayload(int i2, String str, String str2, double d2, double d3, boolean z, String str3, OrderType orderType) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, UpdateAddressRequestPayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65228a = str;
        this.b = str2;
        this.f65229c = d2;
        this.f65230d = d3;
        if ((i2 & 16) == 0) {
            this.f65231e = false;
        } else {
            this.f65231e = z;
        }
        if ((i2 & 32) == 0) {
            this.f65232f = "";
        } else {
            this.f65232f = str3;
        }
        if ((i2 & 64) == 0) {
            this.f65233g = OrderType.Food;
        } else {
            this.f65233g = orderType;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateAddressRequestPayload)) {
            return false;
        }
        UpdateAddressRequestPayload updateAddressRequestPayload = (UpdateAddressRequestPayload) obj;
        return Intrinsics.e(this.f65228a, updateAddressRequestPayload.f65228a) && Intrinsics.e(this.b, updateAddressRequestPayload.b) && Double.compare(this.f65229c, updateAddressRequestPayload.f65229c) == 0 && Double.compare(this.f65230d, updateAddressRequestPayload.f65230d) == 0 && this.f65231e == updateAddressRequestPayload.f65231e && Intrinsics.e(this.f65232f, updateAddressRequestPayload.f65232f) && this.f65233g == updateAddressRequestPayload.f65233g;
    }

    public final int hashCode() {
        return this.f65233g.hashCode() + w.b(w.c(a1.b(this.f65230d, a1.b(this.f65229c, w.b(this.f65228a.hashCode() * 31, 31, this.b), 31), 31), 31, this.f65231e), 31, this.f65232f);
    }

    public final String toString() {
        StringBuilder sbW = w.w("UpdateAddressRequestPayload(orderId=", this.f65228a, ", addressId=", this.b, ", latitude=");
        sbW.append(this.f65229c);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbW, ", longitude=", this.f65230d, ", isDeAssigned=");
        androidx.compose.ui.unit.a.B(sbW, this.f65231e, ", screenName=", this.f65232f, ", orderType=");
        sbW.append(this.f65233g);
        sbW.append(")");
        return sbW.toString();
    }
}
