package androidx.fragment.app;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class q0 implements androidx.activity.result.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentManager f10769a;

    public q0(FragmentManager fragmentManager) {
        this.f10769a = fragmentManager;
    }

    @Override // androidx.activity.result.a
    public final void a(Object obj) {
        Map map = (Map) obj;
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            iArr[i2] = ((Boolean) arrayList.get(i2)).booleanValue() ? 0 : -1;
        }
        FragmentManager fragmentManager = this.f10769a;
        FragmentManager.LaunchedFragmentInfo launchedFragmentInfoPollFirst = fragmentManager.mLaunchedFragments.pollFirst();
        if (launchedFragmentInfoPollFirst == null) {
            Log.w(FragmentManager.TAG, "No permissions were requested for " + this);
            return;
        }
        String str = launchedFragmentInfoPollFirst.f10662a;
        int i3 = launchedFragmentInfoPollFirst.b;
        Fragment fragmentC = fragmentManager.mFragmentStore.c(str);
        if (fragmentC != null) {
            fragmentC.onRequestPermissionsResult(i3, strArr, iArr);
            return;
        }
        Log.w(FragmentManager.TAG, "Permission request result delivered for unknown Fragment " + str);
    }
}
