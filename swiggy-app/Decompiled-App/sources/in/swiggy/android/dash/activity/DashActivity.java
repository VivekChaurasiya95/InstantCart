package in.swiggy.android.dash.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.u;
import androidx.databinding.z;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.commonsui.ui.fragment.j;
import in.swiggy.android.dash.h;
import in.swiggy.android.dash.i;
import in.swiggy.android.dash.view.Transition;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/dash/activity/DashActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "Lin/swiggy/android/payment/behaviour/a;", "<init>", "()V", "in/swiggy/android/widget/instamart/item/kit/marker/c", "dash"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DashActivity extends DaggerAppCompatActivity implements in.swiggy.android.payment.behaviour.a {
    public static final /* synthetic */ int n = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b f40719k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Transition f40720l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Transition f40721m;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        String stringExtra;
        Fragment fragmentFindFragmentById;
        Bundle arguments;
        super.onActivityResult(i2, i3, intent);
        if (i2 == 1992 && i3 == -1) {
            if (intent == null || (stringExtra = intent.getStringExtra("expandRefund")) == null) {
                stringExtra = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
            }
            if (!stringExtra.equals("true") || (fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(h.container)) == null || (arguments = fragmentFindFragmentById.getArguments()) == null) {
                return;
            }
            arguments.putBoolean("REFUNDS", true);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        LifecycleOwner lifecycleOwnerFindFragmentById = getSupportFragmentManager().findFragmentById(h.container);
        if (lifecycleOwnerFindFragmentById instanceof j) {
            if (((j) lifecycleOwnerFindFragmentById).onBackPress()) {
                return;
            }
            if (getSupportFragmentManager().getBackStackEntryCount() > 1) {
                getSupportFragmentManager().popBackStack();
                return;
            }
        } else if (getSupportFragmentManager().getBackStackEntryCount() > 1) {
            getSupportFragmentManager().popBackStack();
            return;
        }
        finish();
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        u.b(this);
        z zVarE = androidx.databinding.h.e(this, i.activity_dash);
        zVarE.getClass();
        in.swiggy.android.dash.databinding.a aVar = (in.swiggy.android.dash.databinding.a) zVarE;
        b bVar = this.f40719k;
        if (bVar == null) {
            Intrinsics.l("dashActivityViewModel");
            throw null;
        }
        aVar.N(225, bVar);
        b bVar2 = this.f40719k;
        if (bVar2 == null) {
            Intrinsics.l("dashActivityViewModel");
            throw null;
        }
        bVar2.a();
        Transition transition = this.f40720l;
        if (transition == null) {
            Intrinsics.l("enterTransition");
            throw null;
        }
        overridePendingTransition(transition.getF41368a(), transition.getB());
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        init(applicationContext);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (isFinishing()) {
            Transition transition = this.f40721m;
            if (transition != null) {
                overridePendingTransition(transition.getF41368a(), transition.getB());
            } else {
                Intrinsics.l("exitTransition");
                throw null;
            }
        }
    }
}
