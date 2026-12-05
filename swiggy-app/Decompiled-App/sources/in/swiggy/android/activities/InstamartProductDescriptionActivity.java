package in.swiggy.android.activities;

import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.fragment.app.q1;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.base.activities.MvvmSwiggyBaseActivity;
import in.swiggy.android.feature.search.srp.improductdescription.InstamartProductDescriptionFragment;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/activities/InstamartProductDescriptionActivity;", "Lin/swiggy/android/base/activities/MvvmSwiggyBaseActivity;", "<init>", "()V", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InstamartProductDescriptionActivity extends MvvmSwiggyBaseActivity {
    public static final /* synthetic */ int B = 0;
    public final Lazy A = LazyKt.lazy(new in.swiggy.android.accounts.servicelines.o(10));

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final in.swiggy.android.mvvm.base.a C0() {
        return (in.swiggy.android.feature.search.instamart.c) this.A.getF87262a();
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final int D0() {
        return in.swiggy.android.t.activity_instamart_product_description;
    }

    @Override // in.swiggy.android.commoninterfaces.b
    public final String l() {
        return in.swiggy.android.constants.h.a("SearchActivity");
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        androidx.activity.u.b(this);
        androidx.databinding.z zVar = this.f57526l;
        zVar.getClass();
        FrameLayout frameLayout = ((in.swiggy.android.databinding.e) zVar).w;
        if (frameLayout != null) {
            q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
            int id = frameLayout.getId();
            InstamartProductDescriptionFragment instamartProductDescriptionFragment = new InstamartProductDescriptionFragment();
            instamartProductDescriptionFragment.setArguments(getIntent().getExtras());
            q1VarBeginTransaction.g(id, instamartProductDescriptionFragment, "ImProductDescriptionFra", 1);
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(false);
        }
    }
}
