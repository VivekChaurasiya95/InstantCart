package in.swiggy.android.dogallery.ui;

import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.databinding.z;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import com.facebook.appevents.iap.t;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.utils.f0;
import in.swiggy.android.utils.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/dogallery/ui/DineoutMenuActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "Lin/swiggy/android/utils/g0;", "<init>", "()V", "do-gallery"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutMenuActivity extends DaggerAppCompatActivity implements g0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.dogallery.databinding.b f47079k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d0 f47080l;

    @Override // in.swiggy.android.utils.g0
    public final void a(int i2, boolean z) {
        f0.b(this, z);
        in.swiggy.android.dogallery.databinding.b bVar = this.f47079k;
        if (bVar == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        View view = bVar.f10142e;
        view.getClass();
        in.swiggy.android.dogallery.databinding.b bVar2 = this.f47079k;
        if (bVar2 == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        View view2 = bVar2.x;
        view2.getClass();
        f0.a(view, view2, i2);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (motionEvent.getAction() == 1) {
            View currentFocus = getCurrentFocus();
            if (currentFocus instanceof EditText) {
                Rect rect = new Rect();
                EditText editText = (EditText) currentFocus;
                editText.getGlobalVisibleRect(rect);
                if (!rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                    editText.clearFocus();
                    Object systemService = getSystemService("input_method");
                    InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                    if (inputMethodManager != null) {
                        inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
                    }
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 28) {
            getWindow().setNavigationBarDividerColor(-16777216);
        }
        d0 d0Var = this.f47080l;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        setTheme(d0Var.b());
        z zVarE = androidx.databinding.h.e(this, in.swiggy.android.dogallery.f.activity_dineout_menu);
        zVarE.getClass();
        this.f47079k = (in.swiggy.android.dogallery.databinding.b) zVarE;
        int i2 = DineoutMenuFragment.A1;
        DineoutMenuFragment dineoutMenuFragmentA = t.A();
        dineoutMenuFragmentA.setArguments(getIntent().getExtras());
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        in.swiggy.android.dogallery.databinding.b bVar = this.f47079k;
        if (bVar == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        if (supportFragmentManager.findFragmentById(bVar.w.getId()) == null) {
            q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
            q1VarBeginTransaction.j(in.swiggy.android.dogallery.e.fragment_holder, dineoutMenuFragmentA, null);
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        }
    }
}
