package in.swiggy.android.widget.dish.compose.factory;

import android.os.Handler;
import android.os.Looper;
import androidx.databinding.ObservableBoolean;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends androidx.databinding.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f70772a;

    public f(i iVar) {
        this.f70772a = iVar;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, androidx.databinding.n nVar) {
        ObservableBoolean observableBoolean = nVar instanceof ObservableBoolean ? (ObservableBoolean) nVar : null;
        if (observableBoolean == null || !observableBoolean.b) {
            return;
        }
        final i iVar = this.f70772a;
        DishComposeViewModel$HostCartTransition dishComposeViewModel$HostCartTransition = iVar.E;
        if (dishComposeViewModel$HostCartTransition == DishComposeViewModel$HostCartTransition.Added || dishComposeViewModel$HostCartTransition == DishComposeViewModel$HostCartTransition.Increased) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: in.swiggy.android.widget.dish.compose.factory.e
                @Override // java.lang.Runnable
                public final void run() {
                    iVar.E = null;
                }
            }, 500L);
        }
    }
}
