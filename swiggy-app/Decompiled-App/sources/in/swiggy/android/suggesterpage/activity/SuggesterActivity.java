package in.swiggy.android.suggesterpage.activity;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.activity.m0;
import androidx.activity.o0;
import androidx.activity.u;
import androidx.appcompat.app.v;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.core.view.x0;
import androidx.fragment.app.q1;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.rv.b;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.commonsui.ui.arch.f;
import in.swiggy.android.commonsui.ui.utils.Transition;
import in.swiggy.android.commonsui.utils.o;
import in.swiggy.android.deeplink.interfaces.e;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.suggesterpage.c;
import in.swiggy.android.suggesterpage.fragment.SuggesterFragment;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/suggesterpage/activity/SuggesterActivity;", "Lin/swiggy/android/commonsui/ui/arch/BaseMvvmActivity;", "Lin/swiggy/android/suggesterpage/activity/a;", "Lin/swiggy/android/suggesterpage/databinding/a;", "Lin/swiggy/android/commonsui/bindingadapters/interfaces/a;", "Lin/swiggy/android/deeplink/interfaces/e;", "<init>", "()V", "suggesterpage"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SuggesterActivity extends BaseMvvmActivity<a, in.swiggy.android.suggesterpage.databinding.a> implements in.swiggy.android.commonsui.bindingadapters.interfaces.a, e {
    public static final /* synthetic */ int w = 0;
    public b v;

    public SuggesterActivity() {
        super(c.activity_suggester, q.a(a.class));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity
    public final Transition O0() {
        return Transition.NO_ANIMATION;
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
                    systemService.getClass();
                    InputMethodManager inputMethodManager = (InputMethodManager) systemService;
                    View currentFocus2 = getCurrentFocus();
                    inputMethodManager.hideSoftInputFromWindow(currentFocus2 != null ? currentFocus2.getWindowToken() : null, 0);
                }
            }
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception e2) {
            w.f("SuggesterFragmentViewModel", "onDispatchTouchEvent", e2);
            return false;
        }
    }

    @Override // in.swiggy.android.commonsui.bindingadapters.interfaces.a
    public final b l0() {
        b bVar = this.v;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("viewPool");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        coil3.svg.internal.a.u(this, i2, i3, intent);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        LifecycleOwner lifecycleOwnerFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("SuggesterFragmentViewModel");
        f fVar = lifecycleOwnerFindFragmentByTag instanceof f ? (f) lifecycleOwnerFindFragmentByTag : null;
        if (fVar == null || !fVar.m()) {
            super.onBackPressed();
            finish();
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        com.facebook.appevents.cloudbridge.c m2Var;
        Bundle extras;
        super.onCreate(bundle);
        in.swiggy.android.searchutils.a aVar = SearchEntryPoint.Companion;
        Intent intent = getIntent();
        String string = (intent == null || (extras = intent.getExtras()) == null) ? null : extras.getString("entryPoint");
        if (string == null) {
            string = "";
        }
        aVar.getClass();
        if (in.swiggy.android.searchutils.a.a(string) == SearchEntryPoint.AIP_SEARCH) {
            u.a(this, new o0(0, 0, 1, new m0(0)), new o0(0, 0, 1, new m0(0)));
            if (Build.VERSION.SDK_INT >= 29) {
                getWindow().setNavigationBarContrastEnforced(false);
            }
            Window window = getWindow();
            v vVar = new v(getWindow().getDecorView());
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 35) {
                m2Var = new o2(window, vVar);
            } else if (i2 >= 30) {
                m2Var = new n2(window, vVar);
            } else {
                m2Var = i2 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
            }
            m2Var.Y(true);
            View view = ((in.swiggy.android.suggesterpage.databinding.a) C0()).w;
            view.getClass();
            View view2 = ((in.swiggy.android.suggesterpage.databinding.a) C0()).f10142e;
            o oVar = new o(view, 1);
            WeakHashMap weakHashMap = x0.f10008a;
            androidx.core.view.o0.m(view2, oVar);
            ((in.swiggy.android.suggesterpage.databinding.a) C0()).f10142e.requestApplyInsets();
        } else {
            u.b(this);
        }
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        Bundle extras2 = getIntent().getExtras();
        q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        int id = ((in.swiggy.android.suggesterpage.databinding.a) C0()).x.getId();
        int i3 = SuggesterFragment.c2;
        q1VarBeginTransaction.g(id, in.swiggy.android.discovery.b.B(extras2), "SuggesterFragmentViewModel", 1);
        q1VarBeginTransaction.d("SuggesterFragmentViewModel");
        ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
    }
}
