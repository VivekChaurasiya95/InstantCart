package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.v;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class h implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f4663a;

    public h(j jVar) {
        this.f4663a = jVar;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(v vVar, kotlin.coroutines.d dVar) {
        Object objB = androidx.compose.foundation.text.contextmenu.gestures.a.b(vVar, new TextContextMenuGestureNode$1$1(this.f4663a), dVar);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : Unit.f87273a;
    }
}
