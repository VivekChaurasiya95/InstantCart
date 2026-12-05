package in.swiggy.android.accounts.activity;

import android.os.Bundle;
import androidx.activity.u;
import androidx.databinding.z;
import com.moengage.richnotification.internal.builder.e;
import in.swiggy.android.accounts.f;
import in.swiggy.android.base.activities.MvvmSwiggyBaseActivity;
import in.swiggy.android.differentialapps.b;
import in.swiggy.android.mvvm.base.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/accounts/activity/AccountContainerActivity;", "Lin/swiggy/android/base/activities/MvvmSwiggyBaseActivity;", "<init>", "()V", "in/swiggy/android/widget/instamart/grid/di/a", "accounts"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AccountContainerActivity extends MvvmSwiggyBaseActivity {
    public static final /* synthetic */ int C = 0;
    public b A;
    public final Lazy B = LazyKt.lazy(new e(this, 26));

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final a C0() {
        return (in.swiggy.android.accounts.viewmodel.a) this.B.getF87262a();
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final int D0() {
        return f.activity_accounts_container;
    }

    @Override // in.swiggy.android.commoninterfaces.b
    public final String l() {
        return CLConstants.LABEL_ACCOUNT;
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        u.b(this);
        z zVar = this.f57526l;
        zVar.getClass();
        if (((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) this.o.get())).T() || this.A != null) {
            ((in.swiggy.android.accounts.viewmodel.a) this.B.getF87262a()).p4();
        } else {
            Intrinsics.l("differentialAppExperienceProvider");
            throw null;
        }
    }
}
