package in.swiggy.android.feature.userConsent;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.u;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.f;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.LifecycleOwnerKt;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.databinding.j;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.screenshotcapture.kit.c0;
import in.swiggy.android.t;
import in.swiggy.android.utils.m;
import in.swiggy.android.w;
import in.swiggy.dls.componentkit.snackbar.helpers.e;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/feature/userConsent/UserPhoneNumberConsentActivity;", "Lin/swiggy/android/commonsui/ui/arch/BaseMvvmActivity;", "Lin/swiggy/android/feature/userConsent/viewModel/c;", "Lin/swiggy/android/databinding/j;", "Lin/swiggy/android/base/services/uicomponent/a;", "<init>", "()V", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class UserPhoneNumberConsentActivity extends BaseMvvmActivity<in.swiggy.android.feature.userConsent.viewModel.c, j> implements in.swiggy.android.base.services.uicomponent.a {
    public static final /* synthetic */ int A = 0;
    public dagger.a v;
    public dagger.a w;
    public k x;
    public in.swiggy.android.dochatbot.databinding.b y;
    public e z;

    public UserPhoneNumberConsentActivity() {
        super(t.activity_user_phone_number_consent, q.a(in.swiggy.android.feature.userConsent.viewModel.c.class));
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void C(Intent intent, int i2) {
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void I0() {
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final AppCompatActivity a0() {
        return this;
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void f(int i2) {
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void g0(int i2) {
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void g1(int i2) {
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final Activity getActivity() {
        return this;
    }

    @Override // in.swiggy.android.mvvm.services.h
    /* JADX INFO: renamed from: getContext */
    public final Context getF30397e() {
        return this;
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final View i0() {
        View view = ((j) C0()).f10142e;
        view.getClass();
        return view;
    }

    @Override // androidx.core.app.ComponentActivity, in.swiggy.android.mvvm.services.m
    public final void l1() {
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((in.swiggy.android.feature.userConsent.viewModel.c) D0()).T3();
        u.b(this);
        in.swiggy.android.feature.userConsent.viewModel.c cVar = (in.swiggy.android.feature.userConsent.viewModel.c) D0();
        Bundle extras = getIntent().getExtras();
        cVar.V3(extras != null ? extras.getString("source") : null);
        in.swiggy.android.dochatbot.databinding.b bVar = this.y;
        if (bVar == null) {
            Intrinsics.l("titleBarFeatureFlagProvider");
            throw null;
        }
        boolean zF = bVar.f();
        ((j) C0()).N(PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, Boolean.valueOf(zF));
        int i2 = 3;
        int i3 = 1;
        if (zF) {
            ((j) C0()).A.setTitleBarState(m.b(new a(this, i3), getString(w.home_back_button_content_description)));
        } else {
            ((j) C0()).w.setOnClickListener(new in.swiggy.android.dogallery.ui.a(this, i2));
        }
        n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new UserPhoneNumberConsentActivity$listenForSnackBar$1(this, null), 3);
        ComposeView composeView = ((j) C0()).x;
        composeView.getClass();
        composeView.post(new com.swiggy.android.dw.renderer.view.utils.video.a(composeView, 10));
        composeView.setContent(new f(new in.swiggy.android.dls.compose.filterchip.c(this, 13), true, -374482378));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        String str = in.swiggy.android.analytics.mixpanel.b.f30074a;
        in.swiggy.android.analytics.mixpanel.b.a(((j) C0()).x, "user_phone_consent");
        Set set = c0.f63332a;
        c0.a(((j) C0()).x);
        e eVar = this.z;
        if (eVar != null) {
            eVar.b();
        }
        this.z = null;
        super.onDestroy();
    }

    @Override // androidx.core.app.ComponentActivity, in.swiggy.android.mvvm.services.m
    public final void q0(Intent intent) {
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void c(String str) {
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void G0(int i2, String str) {
    }
}
