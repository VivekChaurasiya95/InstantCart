package coil.size;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements g {
    public final View b;

    public e(ImageView imageView) {
        this.b = imageView;
    }

    @Override // coil.size.g
    public final Object a(kotlin.coroutines.d dVar) {
        f fVarP = in.swiggy.android.feature.fingerprint.e.P(this);
        if (fVarP != null) {
            return fVarP;
        }
        m mVar = new m(1, kotlin.coroutines.intrinsics.a.c(dVar));
        mVar.t();
        final ViewTreeObserver viewTreeObserver = this.b.getViewTreeObserver();
        final h hVar = new h(this, viewTreeObserver, mVar);
        viewTreeObserver.addOnPreDrawListener(hVar);
        mVar.v(new Function1<Throwable, Unit>() { // from class: coil.size.ViewSizeResolver$size$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ViewTreeObserver viewTreeObserver2 = viewTreeObserver;
                boolean zIsAlive = viewTreeObserver2.isAlive();
                h hVar2 = hVar;
                if (zIsAlive) {
                    viewTreeObserver2.removeOnPreDrawListener(hVar2);
                } else {
                    this.b.b.getViewTreeObserver().removeOnPreDrawListener(hVar2);
                }
                return Unit.f87273a;
            }
        });
        Object objS = mVar.s();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objS;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            return Intrinsics.e(this.b, ((e) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.b.hashCode() * 31);
    }
}
