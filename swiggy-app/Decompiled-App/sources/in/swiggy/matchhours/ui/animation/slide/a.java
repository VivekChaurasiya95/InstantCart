package in.swiggy.matchhours.ui.animation.slide;

import android.view.View;
import android.view.ViewPropertyAnimator;
import in.swiggy.matchhours.ui.animation.b;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.k;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements in.swiggy.matchhours.ui.animation.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f85217a;
    public ViewPropertyAnimator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f85218c;

    public a(View view) {
        view.getClass();
        this.f85217a = view;
        this.f85218c = view.getWidth();
    }

    @Override // in.swiggy.matchhours.ui.animation.a
    public final void a() {
        try {
            k kVar = Result.b;
            ViewPropertyAnimator viewPropertyAnimator = this.b;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.setListener(null);
                viewPropertyAnimator.setUpdateListener(null);
                viewPropertyAnimator.cancel();
            }
            this.b = null;
        } catch (Throwable th) {
            k kVar2 = Result.b;
            new Result.Failure(th);
        }
    }

    @Override // in.swiggy.matchhours.ui.animation.a
    public final void b() {
        this.f85217a.setTranslationX(this.f85218c);
        CopyOnWriteArrayList copyOnWriteArrayList = b.f85178a;
        b.f85178a.remove(this);
    }
}
