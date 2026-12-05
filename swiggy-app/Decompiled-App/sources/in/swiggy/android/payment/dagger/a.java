package in.swiggy.android.payment.dagger;

import android.R;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q1;
import com.google.android.material.snackbar.n;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.fragment.CustomDialog;
import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e;
import in.swiggy.android.payment.f;
import in.swiggy.android.tejas.network.c;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f61745a;
    public n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WeakReference f61746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.commons.utils.a f61747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.apps.swiggy.a f61748e;

    public a(WeakReference weakReference, in.swiggy.android.commons.utils.a aVar, in.swiggy.android.apps.swiggy.a aVar2) {
        this.f61746c = weakReference;
        this.f61747d = aVar;
        this.f61748e = aVar2;
    }

    @Override // in.swiggy.android.tejas.network.c
    public final boolean A() {
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f61746c.get();
        if (appCompatActivity != null && !this.f61745a) {
            this.f61745a = true;
            Fragment fragmentFindFragmentByTag = appCompatActivity.getSupportFragmentManager().findFragmentByTag("sessionExpiredDialogTag");
            if (fragmentFindFragmentByTag != null) {
                q1 q1VarBeginTransaction = appCompatActivity.getSupportFragmentManager().beginTransaction();
                q1VarBeginTransaction.getClass();
                q1VarBeginTransaction.i(fragmentFindFragmentByTag);
                ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                appCompatActivity.getSupportFragmentManager().executePendingTransactions();
            }
            CustomDialog customDialogU = in.swiggy.android.commonapp.navigator.a.u(1, appCompatActivity.getString(f.login_expired), appCompatActivity.getString(f.login_expired_description), null, null, appCompatActivity.getString(in.swiggy.android.commonsui.ui.n.ok), ((d) this.f61747d).a(), BusinessLine.Food);
            try {
                in.swiggy.android.dodineoutwidgets.di.a.M(customDialogU, appCompatActivity.getSupportFragmentManager(), "sessionExpiredDialogTag", false);
                customDialogU.y1(new e(appCompatActivity, this.f61748e, this));
                return true;
            } catch (Exception e2) {
                w.l(appCompatActivity.getLocalClassName(), e2);
            }
        }
        return true;
    }

    @Override // in.swiggy.android.tejas.network.c
    public final boolean S() {
        n nVar;
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f61746c.get();
        if (appCompatActivity != null) {
            try {
                w.e(appCompatActivity.getLocalClassName(), "need to show Network Not available Snack bar");
                if (this.b == null) {
                    this.b = n.l(appCompatActivity.findViewById(R.id.content), in.swiggy.android.commonsui.ui.n.network_not_available_message);
                }
                n nVar2 = this.b;
                if ((nVar2 == null || !nVar2.k()) && (nVar = this.b) != null) {
                    nVar.h();
                }
            } catch (Exception e2) {
                w.e(appCompatActivity.getLocalClassName(), "showNetworkNotAvailable Snack bar: Exception found : " + e2.getMessage());
                e2.printStackTrace();
                return true;
            }
        }
        return true;
    }
}
