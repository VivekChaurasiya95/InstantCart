package curtains;

import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.camera.core.impl.utils.executor.i;
import com.facebook.appevents.iap.t;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f27330a = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) WindowsKt$tooltipString$2.b);

    public static final Window a(View view) {
        view.getClass();
        Lazy lazy = curtains.internal.h.f27344a;
        View rootView = view.getRootView();
        rootView.getClass();
        return curtains.internal.h.a(rootView);
    }

    public static final void b(Window window, final Function0 function0) {
        window.getClass();
        Function1<View, Unit> function1 = new Function1<View, Unit>() { // from class: curtains.WindowsKt$onNextDraw$1
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:10:0x002a  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                View view = (View) obj;
                view.getClass();
                curtains.internal.c cVar = new curtains.internal.c(view, function0);
                if (Build.VERSION.SDK_INT < 26) {
                    ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                    viewTreeObserver.getClass();
                    if (viewTreeObserver.isAlive() && i.i(view)) {
                        view.getViewTreeObserver().addOnDrawListener(cVar);
                    } else {
                        view.addOnAttachStateChangeListener(cVar);
                    }
                } else {
                    view.getViewTreeObserver().addOnDrawListener(cVar);
                }
                return Unit.f87273a;
            }
        };
        View viewPeekDecorView = window.peekDecorView();
        if (viewPeekDecorView != null) {
            function1.invoke(viewPeekDecorView);
            return;
        }
        Lazy lazy = curtains.internal.f.f27337d;
        androidx.appcompat.view.f fVarB = t.B(window);
        fVarB.J().add(new g(fVarB, window, function1));
    }
}
