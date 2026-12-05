package zihjx;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.phonepe.intent.sdk.api.B2BPGRequest;
import com.phonepe.intent.sdk.api.PhonePe;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import qwsnv.qwsnv;
import rmqfk.uauho;
import wlgrx.jmbjl;

/* JADX INFO: loaded from: classes8.dex */
public final class irjuc extends ViewModel implements qwsnv {

    /* JADX INFO: renamed from: chmha, reason: collision with root package name */
    public uauho f91198chmha;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public jmjou.jmjou f91200irjuc;

    /* JADX INFO: renamed from: jmjou, reason: collision with root package name */
    public String f91202jmjou;

    /* JADX INFO: renamed from: zihjx, reason: collision with root package name */
    public B2BPGRequest f91207zihjx;

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    @NotNull
    public final Lazy f91199cqqlq = LazyKt.lazy(new C0150irjuc());

    /* JADX INFO: renamed from: rmqfk, reason: collision with root package name */
    @NotNull
    public final Lazy f91205rmqfk = LazyKt.lazy(new chmha());

    /* JADX INFO: renamed from: jmbjl, reason: collision with root package name */
    @NotNull
    public final Lazy f91201jmbjl = LazyKt.lazy(new jmjou());

    /* JADX INFO: renamed from: qwsnv, reason: collision with root package name */
    @NotNull
    public final Lazy f91204qwsnv = LazyKt.lazy(new rmqfk());

    /* JADX INFO: renamed from: wlgrx, reason: collision with root package name */
    @NotNull
    public final Lazy f91206wlgrx = LazyKt.lazy(new cqqlq());

    /* JADX INFO: renamed from: npzhg, reason: collision with root package name */
    @NotNull
    public final MutableLiveData<zihjx.cqqlq> f91203npzhg = new MutableLiveData<>();

    public static final class chmha extends Lambda implements Function0<String> {
        public chmha() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            if (irjuc.this.f91200irjuc == null) {
                return null;
            }
            return (String) jmjou.jmjou.irjuc("com.phonepe.android.sdk.MerchantId");
        }
    }

    public static final class cqqlq extends Lambda implements Function0<krrvc.rmqfk> {
        public cqqlq() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new krrvc.rmqfk((String) irjuc.this.f91205rmqfk.getF87262a(), (String) irjuc.this.f91201jmbjl.getF87262a(), (String) irjuc.this.f91204qwsnv.getF87262a());
        }
    }

    /* JADX INFO: renamed from: zihjx.irjuc$irjuc, reason: collision with other inner class name */
    public static final class C0150irjuc extends Lambda implements Function0<qwsnv.irjuc> {
        public C0150irjuc() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            jmjou.jmjou jmjouVar = irjuc.this.f91200irjuc;
            if (jmjouVar == null) {
                return null;
            }
            return (qwsnv.irjuc) jmjouVar.irjuc(qwsnv.irjuc.class);
        }
    }

    public static final class jmjou extends Lambda implements Function0<String> {
        public jmjou() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            if (irjuc.this.f91200irjuc == null) {
                return null;
            }
            return (String) jmjou.jmjou.irjuc("transactionId");
        }
    }

    public static final class rmqfk extends Lambda implements Function0<String> {
        public rmqfk() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            if (irjuc.this.f91200irjuc == null) {
                return null;
            }
            return (String) jmjou.jmjou.irjuc("merchantUserId");
        }
    }

    @Override // qwsnv.qwsnv
    public final void cqqlq(String str) {
        this.f91203npzhg.setValue(new zihjx.cqqlq.irjuc(new jmbjl((wlgrx.rmqfk) rmqfk.irjuc.fromJsonString(str, this.f91200irjuc, wlgrx.rmqfk.class), new wlgrx.qwsnv(this.f91202jmjou), null, 4)));
    }

    public final void irjuc(String str, String str2, @NotNull String str3) {
        str3.getClass();
        krrvc.rmqfk rmqfkVarIrjuc = irjuc();
        rmqfkVarIrjuc.getClass();
        str3.getClass();
        Map mapG = p0.g(new Pair("intentUri", str), new Pair("targetPackageName", str2), new Pair("failureReason", str3), new Pair(PaymentConstants.MERCHANT_ID_CAMEL, rmqfkVarIrjuc.f88751irjuc), new Pair("merchantTransactionId", rmqfkVarIrjuc.f88750cqqlq), new Pair("merchantUserId", rmqfkVarIrjuc.f88749chmha));
        krrvc.cqqlq cqqlqVar = (krrvc.cqqlq) PhonePe.getObjectFactory().irjuc(krrvc.cqqlq.class);
        rmqfk.qwsnv qwsnvVarIrjuc = cqqlqVar.irjuc("B2B_PG_OPEN_APP_FOR_INTENT_FAILED");
        for (Map.Entry entry : mapG.entrySet()) {
            qwsnvVarIrjuc.irjuc((String) entry.getKey(), entry.getValue());
        }
        cqqlqVar.cqqlq(qwsnvVarIrjuc);
    }

    @Override // qwsnv.qwsnv
    public final void irjuc(String str, int i2) {
        this.f91203npzhg.setValue(new zihjx.cqqlq.irjuc(new jmbjl(null, null, new wlgrx.jmjou(Integer.valueOf(i2), Intrinsics.i(Integer.valueOf(i2), "Something went wrong:")), 3)));
    }

    public final krrvc.rmqfk irjuc() {
        return (krrvc.rmqfk) this.f91206wlgrx.getF87262a();
    }

    public final void irjuc(String str) {
        krrvc.rmqfk rmqfkVarIrjuc = irjuc();
        String str2 = this.f91202jmjou;
        rmqfkVarIrjuc.getClass();
        Map mapG = p0.g(new Pair("message", str), new Pair("targetPackageName", str2), new Pair(PaymentConstants.MERCHANT_ID_CAMEL, rmqfkVarIrjuc.f88751irjuc), new Pair("merchantTransactionId", rmqfkVarIrjuc.f88750cqqlq), new Pair("merchantUserId", rmqfkVarIrjuc.f88749chmha));
        krrvc.cqqlq cqqlqVar = (krrvc.cqqlq) PhonePe.getObjectFactory().irjuc(krrvc.cqqlq.class);
        rmqfk.qwsnv qwsnvVarIrjuc = cqqlqVar.irjuc("B2B_PG_API_CALL_FAILED");
        for (Map.Entry entry : mapG.entrySet()) {
            qwsnvVarIrjuc.irjuc((String) entry.getKey(), entry.getValue());
        }
        cqqlqVar.cqqlq(qwsnvVarIrjuc);
    }
}
