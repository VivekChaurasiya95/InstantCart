package in.swiggy.android.swiggylynx.plugins.payment.paymentcoreplugin.paymentpending;

import in.swiggy.android.swiggylynx.plugin.payment.upiplugin.isupiavailable.a;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugins/payment/paymentcoreplugin/paymentpending/PendingPaymentRequestParams;", "", "Companion", "$serializer", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class PendingPaymentRequestParams {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Lazy[] f65902g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65903a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f65905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f65906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f65907f;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugins/payment/paymentcoreplugin/paymentpending/PendingPaymentRequestParams$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugins/payment/paymentcoreplugin/paymentpending/PendingPaymentRequestParams;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return PendingPaymentRequestParams$$serializer.INSTANCE;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f65902g = new Lazy[]{null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(16)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(17)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(18))};
    }

    public /* synthetic */ PendingPaymentRequestParams(int i2, String str, String str2, String str3, Map map, Map map2, Map map3) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, PendingPaymentRequestParams$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65903a = str;
        this.b = str2;
        this.f65904c = str3;
        this.f65905d = map;
        if ((i2 & 16) == 0) {
            this.f65906e = p0.c();
        } else {
            this.f65906e = map2;
        }
        if ((i2 & 32) == 0) {
            this.f65907f = p0.c();
        } else {
            this.f65907f = map3;
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Map getF65907f() {
        return this.f65907f;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getF65904c() {
        return this.f65904c;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Map getF65905d() {
        return this.f65905d;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getF65903a() {
        return this.f65903a;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Map getF65906e() {
        return this.f65906e;
    }
}
