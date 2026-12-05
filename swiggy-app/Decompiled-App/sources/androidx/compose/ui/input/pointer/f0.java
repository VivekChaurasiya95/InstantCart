package androidx.compose.ui.input.pointer;

import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f7520a = new j(EmptyList.f87280a, null);

    public static final androidx.compose.ui.q a(androidx.compose.ui.q qVar, Object obj, PointerInputEventHandler pointerInputEventHandler) {
        return qVar.then(new e0(obj, null, pointerInputEventHandler, 6));
    }

    public static final androidx.compose.ui.q b(androidx.compose.ui.q qVar, Object obj, Object obj2, PointerInputEventHandler pointerInputEventHandler) {
        return qVar.then(new e0(obj, obj2, pointerInputEventHandler, 4));
    }
}
