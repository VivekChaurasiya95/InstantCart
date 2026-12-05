package in.swiggy.android.widgetitem.dishfirst.kit;

import androidx.lifecycle.ViewModel;
import in.swiggy.android.widgetitem.dishfirst.o;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.camera.view.c f79491a;
    public o b;

    public final androidx.camera.view.c J3() {
        return this.f79491a;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.b = null;
        this.f79491a = null;
        super.onCleared();
    }
}
