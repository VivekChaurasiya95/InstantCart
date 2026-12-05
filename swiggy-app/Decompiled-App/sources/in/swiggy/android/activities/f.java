package in.swiggy.android.activities;

import android.view.View;
import android.view.ViewStub;
import androidx.compose.ui.platform.ComposeView;
import in.swiggy.android.commonapp.databinding.r7;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements ViewStub.OnInflateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29840a;
    public final /* synthetic */ BaseMvvmActivity b;

    public /* synthetic */ f(BaseMvvmActivity baseMvvmActivity, int i2) {
        this.f29840a = i2;
        this.b = baseMvvmActivity;
    }

    @Override // android.view.ViewStub.OnInflateListener
    public final void onInflate(ViewStub viewStub, View view) {
        int i2 = this.f29840a;
        BaseMvvmActivity baseMvvmActivity = this.b;
        switch (i2) {
            case 0:
                DeepLinkActivity deepLinkActivity = (DeepLinkActivity) baseMvvmActivity;
                int i3 = DeepLinkActivity.P;
                r7 r7Var = (r7) androidx.databinding.h.a(view);
                if (r7Var != null) {
                    r7Var.Z((in.swiggy.android.mvvm.viewmodels.o) deepLinkActivity.D0());
                    r7Var.j();
                }
                break;
            default:
                HomeActivity homeActivity = (HomeActivity) baseMvvmActivity;
                int i4 = HomeActivity.r2;
                homeActivity.E1(view instanceof ComposeView ? (ComposeView) view : null);
                break;
        }
    }
}
