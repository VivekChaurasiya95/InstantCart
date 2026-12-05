package androidx.fragment.app;

import android.util.Log;
import androidx.activity.result.ActivityResult;

/* JADX INFO: loaded from: classes.dex */
public final class w0 implements androidx.activity.result.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentManager f10809a;

    public w0(FragmentManager fragmentManager) {
        this.f10809a = fragmentManager;
    }

    @Override // androidx.activity.result.a
    public final void a(Object obj) {
        ActivityResult activityResult = (ActivityResult) obj;
        FragmentManager fragmentManager = this.f10809a;
        FragmentManager.LaunchedFragmentInfo launchedFragmentInfoPollLast = fragmentManager.mLaunchedFragments.pollLast();
        if (launchedFragmentInfoPollLast == null) {
            Log.w(FragmentManager.TAG, "No Activities were started for result for " + this);
            return;
        }
        String str = launchedFragmentInfoPollLast.f10662a;
        int i2 = launchedFragmentInfoPollLast.b;
        Fragment fragmentC = fragmentManager.mFragmentStore.c(str);
        if (fragmentC != null) {
            fragmentC.onActivityResult(i2, activityResult.f189a, activityResult.b);
            return;
        }
        Log.w(FragmentManager.TAG, "Activity result delivered for unknown Fragment " + str);
    }
}
