package in.swiggy.android.discovery.services;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.k1;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class z implements k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42443a;
    public final /* synthetic */ Ref$IntRef b;

    public /* synthetic */ z(Ref$IntRef ref$IntRef, int i2) {
        this.f42443a = i2;
        this.b = ref$IntRef;
    }

    @Override // androidx.fragment.app.k1
    public final void a(FragmentManager fragmentManager, Fragment fragment) {
        int i2 = this.f42443a;
        Ref$IntRef ref$IntRef = this.b;
        switch (i2) {
            case 0:
                fragment.getClass();
                if ((fragment instanceof DialogFragment) && ((DialogFragment) fragment).isAdded()) {
                    ref$IntRef.f87427a++;
                    break;
                }
                break;
            default:
                fragment.getClass();
                if ((fragment instanceof DialogFragment) && ((DialogFragment) fragment).isAdded()) {
                    ref$IntRef.f87427a++;
                    break;
                }
                break;
        }
    }
}
