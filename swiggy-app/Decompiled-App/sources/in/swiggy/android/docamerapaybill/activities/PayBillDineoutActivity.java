package in.swiggy.android.docamerapaybill.activities;

import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.activity.u;
import androidx.databinding.h;
import androidx.databinding.z;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import androidx.lifecycle.LifecycleOwnerKt;
import dagger.android.support.DaggerAppCompatActivity;
import defpackage.e;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.dls.f;
import in.swiggy.android.docamerapaybill.databinding.a;
import in.swiggy.android.docamerapaybill.fragments.CameraFragment;
import in.swiggy.android.docamerapaybill.fragments.PayBillDineoutFragment;
import in.swiggy.android.utils.f0;
import in.swiggy.android.utils.g0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/docamerapaybill/activities/PayBillDineoutActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "Lin/swiggy/android/utils/g0;", "<init>", "()V", "k/a", "do-camera-paybill"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PayBillDineoutActivity extends DaggerAppCompatActivity implements g0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f45372m = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f45373k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d0 f45374l;

    /* JADX INFO: renamed from: in.swiggy.android.docamerapaybill.activities.PayBillDineoutActivity$onCreate$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    @c(c = "in.swiggy.android.docamerapaybill.activities.PayBillDineoutActivity$onCreate$1", f = "PayBillDineoutActivity.kt", l = {87}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45378a;

        public AnonymousClass1(d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return PayBillDineoutActivity.this.new AnonymousClass1(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f45378a;
            PayBillDineoutActivity payBillDineoutActivity = PayBillDineoutActivity.this;
            if (i2 == 0) {
                l.b(obj);
                this.f45378a = 1;
                if (PayBillDineoutActivity.C0(payBillDineoutActivity, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            CameraFragment cameraFragment = new CameraFragment();
            int i3 = PayBillDineoutActivity.f45372m;
            payBillDineoutActivity.D0(cameraFragment);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object C0(PayBillDineoutActivity payBillDineoutActivity, ContinuationImpl continuationImpl) {
        PayBillDineoutActivity$initializeMlKit$1 payBillDineoutActivity$initializeMlKit$1;
        if (continuationImpl instanceof PayBillDineoutActivity$initializeMlKit$1) {
            payBillDineoutActivity$initializeMlKit$1 = (PayBillDineoutActivity$initializeMlKit$1) continuationImpl;
            int i2 = payBillDineoutActivity$initializeMlKit$1.f45376c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                payBillDineoutActivity$initializeMlKit$1.f45376c = i2 - Integer.MIN_VALUE;
            } else {
                payBillDineoutActivity$initializeMlKit$1 = new PayBillDineoutActivity$initializeMlKit$1(payBillDineoutActivity, continuationImpl);
            }
        } else {
            payBillDineoutActivity$initializeMlKit$1 = new PayBillDineoutActivity$initializeMlKit$1(payBillDineoutActivity, continuationImpl);
        }
        Object obj = payBillDineoutActivity$initializeMlKit$1.f45375a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = payBillDineoutActivity$initializeMlKit$1.f45376c;
        try {
            if (i3 == 0) {
                l.b(obj);
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
                PayBillDineoutActivity$initializeMlKit$2 payBillDineoutActivity$initializeMlKit$2 = new PayBillDineoutActivity$initializeMlKit$2(payBillDineoutActivity, null);
                payBillDineoutActivity$initializeMlKit$1.f45376c = 1;
                if (n.D(dVar, payBillDineoutActivity$initializeMlKit$2, payBillDineoutActivity$initializeMlKit$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
        } catch (Exception e2) {
            w.i("MLKitInit", "Initialization failed", e2);
        }
        return Unit.f87273a;
    }

    public final void D0(BaseFragment baseFragment) {
        baseFragment.setArguments(k.a.s(getIntent().getExtras(), getIntent().getDataString()));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        a aVar = this.f45373k;
        if (aVar == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        if (supportFragmentManager.findFragmentById(aVar.w.getId()) == null) {
            q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
            q1VarBeginTransaction.j(in.swiggy.android.docamerapaybill.c.fragment_holder, baseFragment, null);
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        }
    }

    @Override // in.swiggy.android.utils.g0
    public final void a(int i2, boolean z) {
        f0.b(this, z);
        a aVar = this.f45373k;
        if (aVar == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        View view = aVar.f10142e;
        view.getClass();
        a aVar2 = this.f45373k;
        if (aVar2 == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        View view2 = aVar2.x;
        view2.getClass();
        f0.a(view, view2, i2);
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean zE;
        super.onCreate(bundle);
        u.b(this);
        d0 d0Var = this.f45374l;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        setTheme(d0Var.b());
        z zVarE = h.e(this, in.swiggy.android.docamerapaybill.d.activity_pay_bill_dineout);
        zVarE.getClass();
        this.f45373k = (a) zVarE;
        try {
            Uri uri = Uri.parse(k.a.H(getIntent().getExtras(), getIntent().getDataString()));
            zE = Intrinsics.e(uri.getQueryParameter("subPage"), "DINEOUT_RESTAURANT_SCAN_PAYMENT");
            try {
                List<String> pathSegments = uri.getPathSegments();
                pathSegments.getClass();
            } catch (Exception e2) {
                e = e2;
                w.l("PayBillDineoutActivity", e);
            }
        } catch (Exception e3) {
            e = e3;
            zE = false;
        }
        if (zE) {
            n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3);
            return;
        }
        d0 d0Var2 = this.f45374l;
        if (d0Var2 == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        boolean zI = d0Var2.i();
        TypedArray typedArrayObtainStyledAttributes = getTheme().obtainStyledAttributes(new int[]{f.canvasSecondary});
        typedArrayObtainStyledAttributes.getClass();
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        a(color, zI);
        int i2 = PayBillDineoutFragment.C0;
        D0(_COROUTINE.a.q());
    }
}
