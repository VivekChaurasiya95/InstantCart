package in.swiggy.android.activities;

import android.os.Bundle;
import in.swiggy.android.base.activities.MvvmSwiggyBaseActivity;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/activities/SettingsUpdateActivity;", "Lin/swiggy/android/base/activities/MvvmSwiggyBaseActivity;", "Ldagger/android/d;", "<init>", "()V", "com/facebook/appevents/iap/t", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SettingsUpdateActivity extends MvvmSwiggyBaseActivity {
    public static final /* synthetic */ int E = 0;
    public in.swiggy.android.commons.utils.a A;
    public in.swiggy.android.mvvm.services.k B;
    public final Lazy C = LazyKt.lazy(new in.swiggy.android.accounts.servicelines.o(11));
    public boolean D;

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final in.swiggy.android.mvvm.base.a C0() {
        return (in.swiggy.android.mvvm.viewmodels.g0) this.C.getF87262a();
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final int D0() {
        return in.swiggy.android.commonapp.i.activity_settings_update;
    }

    @Override // in.swiggy.android.commoninterfaces.b
    public final String l() {
        return "settings_update";
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(in.swiggy.android.commonapp.i.activity_settings_update);
        Bundle extras = getIntent().getExtras();
        this.D = extras != null ? extras.getBoolean("key_should_refresh_home") : false;
        in.swiggy.android.mvvm.services.k kVar = this.B;
        if (kVar == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        String string = kVar.getString(in.swiggy.android.commonapp.m.quick_refresh);
        in.swiggy.android.mvvm.services.k kVar2 = this.B;
        if (kVar2 == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        String string2 = kVar2.getString(in.swiggy.android.commonapp.m.settings_update_description);
        in.swiggy.android.mvvm.services.k kVar3 = this.B;
        if (kVar3 == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        String string3 = kVar3.getString(in.swiggy.android.commonapp.m.refresh_now);
        in.swiggy.android.commons.utils.a aVar = this.A;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        CustomDialogV4 customDialogV4M = in.swiggy.android.commonsui.ui.fragment.e.M(1, string, string2, string3, null, true, false, false, false, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.u(((in.swiggy.android.dependencyconfig.d) aVar).a()), null, 27648);
        try {
            in.swiggy.android.dodineoutwidgets.di.a.M(customDialogV4M, getSupportFragmentManager(), "SettingsUpdateActivity", false);
            customDialogV4M.A1(new com.google.android.gms.dynamic.d(this, 13));
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("SettingsUpdateActivity", e2);
        }
    }
}
