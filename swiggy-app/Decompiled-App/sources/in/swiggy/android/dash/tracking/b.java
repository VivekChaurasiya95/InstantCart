package in.swiggy.android.dash.tracking;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.tejas.feature.timeline.model.TimelineResponseData;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fragment f41209a;
    public final io.reactivex.disposables.a b;

    public b(Fragment fragment, io.reactivex.disposables.a aVar) {
        fragment.getClass();
        aVar.getClass();
        this.f41209a = fragment;
        this.b = aVar;
    }

    public final void a(TimelineResponseData timelineResponseData) {
        FragmentManager supportFragmentManager;
        Fragment fragment = this.f41209a;
        Fragment targetFragment = fragment.getTargetFragment();
        if (targetFragment != null) {
            int targetRequestCode = fragment.getTargetRequestCode();
            Intent intent = new Intent();
            intent.putExtra("TIMELINE_STATES", timelineResponseData);
            targetFragment.onActivityResult(targetRequestCode, -1, intent);
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
            return;
        }
        supportFragmentManager.popBackStack();
    }
}
