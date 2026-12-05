package in.swiggy.android.systemcheck.ui;

import android.os.Bundle;
import androidx.fragment.app.q1;
import coil3.network.g;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.systemcheck.d;
import in.swiggy.android.systemcheck.e;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/systemcheck/ui/SystemCheckActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "<init>", "()V", "in/swiggy/android/widget/grid/rxcards/view/di/b", "detectapktamper"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SystemCheckActivity extends DaggerAppCompatActivity {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f66136k = 0;

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(e.activity_system_check);
        if (bundle == null) {
            q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
            int i2 = d.container;
            int i3 = SystemCheckFragment.c0;
            q1VarBeginTransaction.j(i2, g.J(), null);
            q1VarBeginTransaction.e();
        }
    }
}
