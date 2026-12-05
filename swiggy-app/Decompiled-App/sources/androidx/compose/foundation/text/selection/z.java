package androidx.compose.foundation.text.selection;

import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final defpackage.e f5236a = v.b;

    public static final defpackage.e a() {
        return f5236a;
    }

    public static final boolean b(androidx.compose.ui.input.pointer.j jVar) {
        MotionEvent motionEventA;
        List list = jVar.f7545a;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((androidx.compose.ui.input.pointer.q) list.get(i2)).f7561i != 2) {
                MotionEvent motionEventA2 = jVar.a();
                if ((motionEventA2 == null || !motionEventA2.isFromSource(8194)) && ((motionEventA = jVar.a()) == null || !motionEventA.isFromSource(1048584))) {
                    return false;
                }
            }
        }
        return true;
    }
}
