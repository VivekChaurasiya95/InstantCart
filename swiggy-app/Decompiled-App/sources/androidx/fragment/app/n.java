package androidx.fragment.app;

import android.content.Intent;
import android.util.Log;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import in.swiggy.android.activities.IMLauncherActivity;
import in.swiggy.android.menupage.MenuV2Activity;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements Observer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10750a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n(Object obj, int i2) {
        this.f10750a = i2;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i2 = this.f10750a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                DialogFragment dialogFragment = (DialogFragment) obj2;
                if (((LifecycleOwner) obj) != null && dialogFragment.mShowsDialog) {
                    View viewRequireView = dialogFragment.requireView();
                    if (viewRequireView.getParent() != null) {
                        defpackage.e.f("DialogFragment can not be attached to a container view");
                    } else if (dialogFragment.mDialog != null) {
                        if (FragmentManager.isLoggingEnabled(3)) {
                            Log.d(FragmentManager.TAG, "DialogFragment " + this + " setting the content view on " + dialogFragment.mDialog);
                        }
                        dialogFragment.mDialog.setContentView(viewRequireView);
                    }
                    break;
                }
                break;
            case 1:
                obj.getClass();
                if (((Boolean) obj).booleanValue()) {
                    int i3 = IMLauncherActivity.L;
                    ((IMLauncherActivity) obj2).d1();
                }
                break;
            default:
                obj.getClass();
                if (((Boolean) obj).booleanValue()) {
                    MenuV2Activity menuV2Activity = (MenuV2Activity) obj2;
                    Intent intent = menuV2Activity.getIntent();
                    intent.getClass();
                    menuV2Activity.onNewIntent(intent);
                }
                break;
        }
    }
}
