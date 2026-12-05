package in.swiggy.android.widget.background.layout.compose;

import app.rive.runtime.kotlin.controllers.RiveFileController;
import app.rive.runtime.kotlin.core.RiveEvent;
import in.swiggy.android.widget.background.layout.compose.kit.i;
import in.swiggy.android.widget.background.layout.compose.kit.j;
import in.swiggy.android.widget.compose.kit.y;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements RiveFileController.RiveEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.background.layout.compose.kit.e f68960a;
    public final /* synthetic */ y b;

    public d(in.swiggy.android.widget.background.layout.compose.kit.e eVar, y yVar) {
        this.f68960a = eVar;
        this.b = yVar;
    }

    @Override // app.rive.runtime.kotlin.controllers.RiveFileController.RiveEventListener
    public final void notifyEvent(RiveEvent riveEvent) {
        Object hVar;
        riveEvent.getClass();
        if (this.f68960a.f69022h.contains(riveEvent.getName())) {
            hVar = new in.swiggy.android.widget.background.layout.compose.kit.h(riveEvent.getName());
        } else if (Intrinsics.e(riveEvent.getName(), "click")) {
            hVar = j.f69031a;
        } else if (!Intrinsics.e(riveEvent.getName(), "tap")) {
            return;
        } else {
            hVar = i.f69030a;
        }
        this.b.f69998a.invoke(hVar);
    }
}
