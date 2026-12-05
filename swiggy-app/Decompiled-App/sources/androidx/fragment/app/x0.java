package androidx.fragment.app;

import android.util.Log;
import androidx.activity.result.ActivityResult;

/* JADX INFO: loaded from: classes.dex */
public final class x0 implements androidx.activity.result.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentManager f10827a;

    public x0(FragmentManager fragmentManager) {
        this.f10827a = fragmentManager;
    }

    @Override // androidx.activity.result.a
    public final void a(Object obj) {
        ActivityResult activityResult = (ActivityResult) obj;
        FragmentManager fragmentManager = this.f10827a;
        FragmentManager.LaunchedFragmentInfo launchedFragmentInfoPollFirst = fragmentManager.mLaunchedFragments.pollFirst();
        if (launchedFragmentInfoPollFirst == null) {
            Log.w(FragmentManager.TAG, "No IntentSenders were started for " + this);
            return;
        }
        String str = launchedFragmentInfoPollFirst.f10662a;
        int i2 = launchedFragmentInfoPollFirst.b;
        Fragment fragmentC = fragmentManager.mFragmentStore.c(str);
        if (fragmentC != null) {
            fragmentC.onActivityResult(i2, activityResult.f189a, activityResult.b);
            return;
        }
        Log.w(FragmentManager.TAG, "Intent Sender result delivered for unknown Fragment " + str);
    }
}
