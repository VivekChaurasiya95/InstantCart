package in.swiggy.android.nux.services;

import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.Keep;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.api.Status;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mvvm.services.m;
import in.swiggy.android.nux.activities.SignUpActivityV2;
import in.swiggy.android.nux.databinding.n;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.schedulers.f;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/nux/services/LoginSignupServices;", "Lin/swiggy/android/logincommon/service/a;", "", "", "peekHeight", "", "setNewPeekHeight", "(I)V", "nux"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LoginSignupServices extends in.swiggy.android.logincommon.service.a {
    public static final /* synthetic */ int A = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.base.services.uicomponent.a f60999l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final io.reactivex.disposables.a f61000m;
    public LambdaSubscriber n;
    public LoginSignupServices$registerSMSRetrieverUserConsentAPI$1 o;
    public final Context p;
    public BottomSheetBehavior q;
    public boolean r;
    public String s;
    public n t;
    public boolean u;
    public float v;
    public d w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginSignupServices(in.swiggy.android.base.services.uicomponent.a aVar) {
        super(aVar);
        aVar.getClass();
        this.f60999l = aVar;
        this.f61000m = new io.reactivex.disposables.a();
        this.p = aVar.getActivity().getApplicationContext();
        this.s = "LoginControllerViewModelLogin";
        this.x = LazyKt.lazy(new a(this, 1));
        this.y = LazyKt.lazy(new a(this, 3));
        this.z = LazyKt.lazy(new a(this, 4));
    }

    @Keep
    private final void setNewPeekHeight(int peekHeight) {
        BottomSheetBehavior bottomSheetBehavior = this.q;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.I(peekHeight);
        }
    }

    public final double M() {
        return Intrinsics.e(this.s, "LoginControllerViewModelLoginFromAccount") ? 1.35d : 1.8d;
    }

    public final int N() {
        return (int) (((double) ((((Number) this.x.getF87262a()).intValue() - ((Number) this.y.getF87262a()).intValue()) - ((Number) this.z.getF87262a()).intValue())) * 0.67d);
    }

    public final void O(String str, String str2, String str3, boolean z) {
        new Handler(Looper.getMainLooper()).postDelayed(new c(this, 1), 500L);
        int i2 = SignUpActivityV2.F;
        in.swiggy.android.base.services.uicomponent.a aVar = this.f60999l;
        aVar.getClass();
        Intent intent = new Intent(aVar.getActivity(), (Class<?>) SignUpActivityV2.class);
        intent.putExtra("userPhoneNumber", str);
        intent.putExtra("userName", str2);
        intent.putExtra("userEmail", str3);
        intent.putExtra("isSignupPoweredViaTruecaller", z);
        aVar.startActivity(intent);
    }

    public final void P() {
        ((m) this.f12629a).l1();
    }

    public final void R(long j2, Function0 function0) {
        try {
            View viewI0 = this.f60999l.i0();
            if (viewI0 != null) {
                viewI0.postDelayed(new androidx.compose.foundation.text.contextmenu.internal.c(8, function0), j2);
            }
        } catch (Exception e2) {
            w.l("LoginSignupServices", e2);
        }
    }

    public final void S(int i2, String str) {
        ((m) this.f12629a).G0(i2, str);
    }

    public final void T(String str) {
        this.f60999l.G0(0, str);
    }

    public final void U() {
        LambdaSubscriber lambdaSubscriber = this.n;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
        V();
    }

    public final void V() {
        in.swiggy.android.base.services.uicomponent.a aVar = this.f60999l;
        try {
            if (this.o == null || aVar.getActivity() == null || !this.r) {
                return;
            }
            aVar.getActivity().unregisterReceiver(this.o);
            this.o = null;
            this.r = false;
        } catch (Exception e2) {
            w.l("LoginSignupServices", e2);
            this.r = false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [in.swiggy.android.nux.services.LoginSignupServices$registerSMSRetrieverUserConsentAPI$1] */
    public final void W(Function1 function1) {
        IntentFilter intentFilter = new IntentFilter("com.google.android.gms.auth.api.phone.SMS_RETRIEVED");
        V();
        this.o = new BroadcastReceiver() { // from class: in.swiggy.android.nux.services.LoginSignupServices$registerSMSRetrieverUserConsentAPI$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                Bundle extras;
                context.getClass();
                intent.getClass();
                if (!"com.google.android.gms.auth.api.phone.SMS_RETRIEVED".equals(intent.getAction()) || (extras = intent.getExtras()) == null) {
                    return;
                }
                Status status = (Status) extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS");
                Integer numValueOf = status != null ? Integer.valueOf(status.f20591a) : null;
                LoginSignupServices loginSignupServices = this.f61001a;
                if (numValueOf == null || numValueOf.intValue() != 0) {
                    if (numValueOf != null && numValueOf.intValue() == 15) {
                        loginSignupServices.V();
                        w.l("LoginSignupServices", new Exception("mSmsRetrievedReceiver Timeout"));
                        return;
                    }
                    return;
                }
                Intent intent2 = (Intent) extras.getParcelable("com.google.android.gms.auth.api.phone.EXTRA_CONSENT_INTENT");
                try {
                    in.swiggy.android.base.services.uicomponent.a aVar = loginSignupServices.f60999l;
                    if (intent2 != null && aVar != 0) {
                        if (aVar instanceof Fragment) {
                            ((Fragment) aVar).startActivityForResult(intent2, 150);
                        } else if (aVar.getActivity() != null) {
                            aVar.getActivity().startActivityForResult(intent2, 150);
                        }
                    }
                } catch (ActivityNotFoundException e2) {
                    w.l("LoginSignupServices", e2);
                }
                loginSignupServices.V();
            }
        };
        in.swiggy.android.base.services.uicomponent.a aVar = this.f60999l;
        if (aVar.getActivity() != null) {
            androidx.compose.ui.graphics.b.n(aVar.getActivity(), this.o, intentFilter, 2);
            this.r = true;
        }
        io.reactivex.disposables.b bVarL = io.reactivex.d.g(30000L, 30000L, TimeUnit.SECONDS, f.f86927c).l(new in.swiggy.android.menupage.provider.c(new b(this, 0), 26), new in.swiggy.android.menupage.provider.c(new in.swiggy.android.mxn.feature.reels.analytics.a(20), 27));
        this.n = (LambdaSubscriber) bVarL;
        this.f61000m.b(bVarL);
    }
}
