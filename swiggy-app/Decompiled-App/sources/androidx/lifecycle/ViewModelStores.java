package androidx.lifecycle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class ViewModelStores {
    private ViewModelStores() {
    }

    @NonNull
    @Deprecated
    public static ViewModelStore of(@NonNull FragmentActivity fragmentActivity) {
        return fragmentActivity.get$viewModelStore();
    }

    @NonNull
    @Deprecated
    public static ViewModelStore of(@NonNull Fragment fragment) {
        return fragment.get$viewModelStore();
    }
}
