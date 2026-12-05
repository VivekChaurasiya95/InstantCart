package in.swiggy.android.rive;

import android.os.Handler;
import android.os.Looper;
import app.rive.runtime.kotlin.controllers.RiveFileController;
import app.rive.runtime.kotlin.core.RiveEvent;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements RiveFileController.RiveEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f62919a;

    public h(j jVar) {
        this.f62919a = jVar;
    }

    @Override // app.rive.runtime.kotlin.controllers.RiveFileController.RiveEventListener
    public final void notifyEvent(RiveEvent riveEvent) {
        riveEvent.getClass();
        new Handler(Looper.getMainLooper()).post(new in.swiggy.android.imshoppinglist.shoppingListV2.popup.f(this, this.f62919a, riveEvent));
    }
}
