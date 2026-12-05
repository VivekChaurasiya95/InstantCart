package in.swiggy.android.mvvm.aarch;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.l;
import androidx.databinding.z;
import androidx.work.impl.model.p;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.mvvm.aarch.a;
import in.swiggy.android.mvvm.utils.h;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/mvvm/aarch/MvvmActivity;", "Lin/swiggy/android/mvvm/aarch/a;", "VM", "Landroidx/databinding/z;", "VB", "Ldagger/android/support/DaggerAppCompatActivity;", "mvvm"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class MvvmActivity<VM extends a, VB extends z> extends DaggerAppCompatActivity {
    public static final /* synthetic */ k[] n;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public javax.inject.a f57505k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final kotlin.properties.d f57506l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f57507m;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MvvmActivity.class, CLConstants.CRED_TYPE_BINDING, "getBinding()Landroidx/databinding/ViewDataBinding;", 0);
        q.f87457a.getClass();
        n = new k[]{propertyReference1Impl};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MvvmActivity(int i2, kotlin.jvm.internal.f fVar) {
        kotlin.properties.d eVar;
        super(i2);
        getSavedStateRegistry().c("androidx:appcompat", new androidx.appcompat.app.k(this));
        addOnContextAvailableListener(new l(this));
        n[0].getClass();
        in.swiggy.android.mvvm.utils.g gVar = new in.swiggy.android.mvvm.utils.g(this);
        if (gVar instanceof h) {
            eVar = new in.swiggy.android.mvvm.utils.a(((h) gVar).f57958a, null);
        } else {
            if (!(gVar instanceof in.swiggy.android.mvvm.utils.g)) {
                p.j();
                throw null;
            }
            eVar = new androidx.work.impl.model.e(gVar.f57957a);
        }
        this.f57506l = eVar;
        BaseMvvmActivity baseMvvmActivity = (BaseMvvmActivity) this;
        b bVar = new b(baseMvvmActivity, fVar, baseMvvmActivity);
        Lazy lazy = in.swiggy.android.commons.utils.p.f32020a;
        this.f57507m = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) bVar);
    }

    public final z C0() {
        return (z) this.f57506l.getValue(this, n[0]);
    }

    public final a D0() {
        return (a) this.f57507m.getF87262a();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        D0().K3(i2, i3, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (isTaskRoot() && getSupportFragmentManager().getBackStackEntryCount() == 0) {
            finishAfterTransition();
        } else {
            super.onBackPressed();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        View currentFocus = getCurrentFocus();
        if (currentFocus != null) {
            currentFocus.clearFocus();
        }
        super.onDestroy();
        D0().onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        D0().O3();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        super.onRequestPermissionsResult(i2, strArr, iArr);
        D0().getClass();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        D0().P3();
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        D0().Q3();
    }
}
