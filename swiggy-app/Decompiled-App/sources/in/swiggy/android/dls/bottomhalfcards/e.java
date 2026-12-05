package in.swiggy.android.dls.bottomhalfcards;

import android.content.DialogInterface;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.mvvm.aarch.MvvmDialogFragment;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44001a;
    public final /* synthetic */ DialogFragment b;

    public /* synthetic */ e(DialogFragment dialogFragment, int i2) {
        this.f44001a = i2;
        this.b = dialogFragment;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i2 = this.f44001a;
        DialogFragment dialogFragment = this.b;
        switch (i2) {
            case 0:
                View view = ((DlsBottomHalfCard) dialogFragment).getView();
                if (view != null) {
                    in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                }
                break;
            default:
                kotlin.reflect.k[] kVarArr = MvvmDialogFragment.V;
                ((MvvmDialogFragment) dialogFragment).v1().getClass();
                break;
        }
    }
}
