package in.swiggy.android.feature.rating.ui;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.databinding.h;
import androidx.databinding.z;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.commonapp.databinding.h6;
import in.swiggy.android.commonapp.i;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.dagger.v3;
import in.swiggy.android.feature.rating.viewmodel.f;
import in.swiggy.android.mvvm.services.k;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/feature/rating/ui/InstamartRatingActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "<init>", "()V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InstamartRatingActivity extends DaggerAppCompatActivity {
    public static final /* synthetic */ int o = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public v3 f49972k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f49973l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public k f49974m;
    public h6 n;

    public InstamartRatingActivity() {
        b bVar = new b(this, q.a(f.class), this);
        Lazy lazy = p.f32020a;
        this.f49973l = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) bVar);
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

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (((f) this.f49973l.getF87262a()).Y3(false)) {
            setResult(-1);
        }
        finish();
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        setTheme(in.swiggy.android.apputils.c.e(6, null, BusinessLine.Instamart));
        super.onCreate(bundle);
        Window window = getWindow();
        k kVar = this.f49974m;
        if (kVar == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        com.facebook.appevents.internal.e.V(window, kVar.a(in.swiggy.android.commonsui.ui.f.white));
        z zVarE = h.e(this, i.rating_screen_layout);
        zVarE.getClass();
        h6 h6Var = (h6) zVarE;
        this.n = h6Var;
        h6Var.J(this);
        h6 h6Var2 = this.n;
        if (h6Var2 == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        Lazy lazy = this.f49973l;
        h6Var2.Z((f) lazy.getF87262a());
        String stringExtra = getIntent().getStringExtra("order_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String[] stringArrayExtra = getIntent().getStringArrayExtra("rating_type");
        String stringExtra2 = getIntent().getStringExtra("rate_source");
        if (stringExtra2 == null) {
            stringExtra2 = "PROFILE_HISTORY";
        }
        final int i2 = 1;
        ((f) lazy.getF87262a()).W3(stringExtra, stringArrayExtra, stringExtra2, true);
        h6 h6Var3 = this.n;
        if (h6Var3 == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        h6Var3.w.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.feature.rating.ui.a
            public final /* synthetic */ InstamartRatingActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                InstamartRatingActivity instamartRatingActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = InstamartRatingActivity.o;
                        Lazy lazy2 = instamartRatingActivity.f49973l;
                        if (((f) lazy2.getF87262a()).t.b) {
                            if (((f) lazy2.getF87262a()).Y3(true)) {
                                instamartRatingActivity.setResult(-1);
                            }
                            instamartRatingActivity.finish();
                        }
                        break;
                    default:
                        int i5 = InstamartRatingActivity.o;
                        Lazy lazy3 = instamartRatingActivity.f49973l;
                        ((f) lazy3.getF87262a()).Z3();
                        if (((f) lazy3.getF87262a()).Y3(false)) {
                            instamartRatingActivity.setResult(-1);
                        }
                        instamartRatingActivity.finish();
                        break;
                }
            }
        });
        h6 h6Var4 = this.n;
        if (h6Var4 == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        final int i3 = 0;
        h6Var4.G.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.feature.rating.ui.a
            public final /* synthetic */ InstamartRatingActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                InstamartRatingActivity instamartRatingActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = InstamartRatingActivity.o;
                        Lazy lazy2 = instamartRatingActivity.f49973l;
                        if (((f) lazy2.getF87262a()).t.b) {
                            if (((f) lazy2.getF87262a()).Y3(true)) {
                                instamartRatingActivity.setResult(-1);
                            }
                            instamartRatingActivity.finish();
                        }
                        break;
                    default:
                        int i6 = InstamartRatingActivity.o;
                        Lazy lazy3 = instamartRatingActivity.f49973l;
                        ((f) lazy3.getF87262a()).Z3();
                        if (((f) lazy3.getF87262a()).Y3(false)) {
                            instamartRatingActivity.setResult(-1);
                        }
                        instamartRatingActivity.finish();
                        break;
                }
            }
        });
    }
}
