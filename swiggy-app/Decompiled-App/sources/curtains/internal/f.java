package curtains.internal;

import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.compose.runtime.s0;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy f27337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy f27338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final WeakHashMap f27339f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f27340g;
    public final androidx.appcompat.view.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Window.Callback f27341c;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        f27337d = LazyKt.lazy(lazyThreadSafetyMode, (Function0) WindowCallbackWrapper$Companion$jetpackWrapperClass$2.b);
        f27338e = LazyKt.lazy(lazyThreadSafetyMode, (Function0) WindowCallbackWrapper$Companion$jetpackWrappedField$2.b);
        f27339f = new WeakHashMap();
        f27340g = new Object();
    }

    public f(Window.Callback callback) {
        super(callback);
        this.f27341c = callback;
        this.b = new androidx.appcompat.view.f(26);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Window.Callback callback = this.f27341c;
        if (keyEvent == null) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b.f369c).iterator();
        it.getClass();
        if (!it.hasNext()) {
            return (callback.dispatchKeyEvent(keyEvent) ? curtains.b.b : curtains.d.f27327a) instanceof curtains.b;
        }
        it.next().getClass();
        defpackage.e.c();
        return false;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        curtains.d dVarIntercept;
        Window.Callback callback = this.f27341c;
        if (motionEvent == null) {
            return callback.dispatchTouchEvent(motionEvent);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b.b).iterator();
        it.getClass();
        s0 s0Var = new s0(2, this, it);
        if (it.hasNext()) {
            dVarIntercept = ((curtains.f) it.next()).intercept(motionEvent, s0Var);
        } else {
            dVarIntercept = callback.dispatchTouchEvent(motionEvent) ? curtains.b.b : curtains.d.f27327a;
        }
        return dVarIntercept instanceof curtains.b;
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        for (curtains.g gVar : (CopyOnWriteArrayList) this.b.f370d) {
            ((CopyOnWriteArrayList) gVar.f27328a.f370d).remove(gVar);
            Function1 function1 = gVar.f27329c;
            View viewPeekDecorView = gVar.b.peekDecorView();
            viewPeekDecorView.getClass();
            function1.invoke(viewPeekDecorView);
        }
        this.f27341c.onContentChanged();
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        Iterator it = ((CopyOnWriteArrayList) this.b.f371e).iterator();
        if (!it.hasNext()) {
            this.f27341c.onWindowFocusChanged(z);
        } else {
            it.next().getClass();
            defpackage.e.c();
        }
    }
}
