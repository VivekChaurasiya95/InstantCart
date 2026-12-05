package in.swiggy.android.activities;

import android.os.Bundle;
import in.swiggy.android.base.activities.MvvmSwiggyBaseActivity;
import in.swiggy.android.commonsui.ui.utils.Transition;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/activities/AddressActivityV2;", "Lin/swiggy/android/base/activities/MvvmSwiggyBaseActivity;", "<init>", "()V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AddressActivityV2 extends MvvmSwiggyBaseActivity {
    public static final /* synthetic */ int B = 0;
    public in.swiggy.android.mvvm.viewmodels.account.d A;

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final in.swiggy.android.mvvm.base.a C0() {
        if (this.A == null) {
            if (this.w == null) {
                this.w = new in.swiggy.android.activityservices.impl.a(this);
            }
            androidx.work.impl.model.j jVar = this.w;
            jVar.getClass();
            this.A = new in.swiggy.android.mvvm.viewmodels.account.d((in.swiggy.android.activityservices.impl.a) jVar);
        }
        in.swiggy.android.mvvm.viewmodels.account.d dVar = this.A;
        dVar.getClass();
        return dVar;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final int D0() {
        return in.swiggy.android.commonapp.i.v2_activity_address_layout;
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity
    public final Transition J0() {
        return Transition.RIGHT_IN_RIGHT_OUT;
    }

    @Override // in.swiggy.android.commoninterfaces.b
    public final String l() {
        return in.swiggy.android.constants.h.a("AddressActivityV2");
    }

    @Override // androidx.core.app.ComponentActivity, in.swiggy.android.mvvm.services.m
    public final void l1() {
        super.onBackPressed();
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        androidx.activity.u.b(this);
        androidx.databinding.z zVar = this.f57526l;
        zVar.getClass();
        in.swiggy.android.mvvm.viewmodels.account.d dVar = this.A;
        if (dVar != null) {
            dVar.p4();
        }
    }
}
