package in.swiggy.android.reels.activity;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.q1;
import in.swiggy.android.accounts.utils.b;
import in.swiggy.android.commoninterfaces.c;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.reels.d;
import in.swiggy.android.reels.fragment.ReelsFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/reels/activity/ReelsActivity;", "Lin/swiggy/android/commonsui/ui/arch/BaseMvvmActivity;", "Lin/swiggy/android/reels/activity/a;", "Lin/swiggy/android/reels/databinding/a;", "Lin/swiggy/android/commoninterfaces/c;", "<init>", "()V", "reels"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ReelsActivity extends BaseMvvmActivity<a, in.swiggy.android.reels.databinding.a> implements c {
    public ReelsActivity() {
        super(d.activity_reels, q.a(a.class));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, android.app.Activity, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            b.w(this, ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) K0().get())).u());
        } catch (Exception unused) {
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View view = ((in.swiggy.android.reels.databinding.a) C0()).f10142e;
        q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        int id = view.getId();
        ReelsFragment reelsFragment = new ReelsFragment();
        reelsFragment.setArguments(getIntent().getExtras());
        q1VarBeginTransaction.j(id, reelsFragment, null);
        ((androidx.fragment.app.a) q1VarBeginTransaction).p(false);
        com.facebook.appevents.c.b0(getWindow(), false);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        if (Build.VERSION.SDK_INT >= 29) {
            getWindow().setNavigationBarContrastEnforced(false);
            getWindow().setStatusBarContrastEnforced(false);
        }
    }

    @Override // in.swiggy.android.commoninterfaces.c
    public final String s() {
        return "swiggy-bites-video";
    }
}
