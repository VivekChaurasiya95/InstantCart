package in.swiggy.android.adapters;

import android.view.View;
import coil3.network.g;
import com.airbnb.lottie.LottieAnimationView;
import in.swiggy.android.imPdp.i;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29936a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LottieAnimationView f29937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ io.reactivex.disposables.b f29938d;

    public /* synthetic */ b(View view, LottieAnimationView lottieAnimationView, io.reactivex.disposables.b bVar, int i2) {
        this.f29936a = i2;
        this.b = view;
        this.f29937c = lottieAnimationView;
        this.f29938d = bVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i2 = this.f29936a;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        int i2 = this.f29936a;
        io.reactivex.disposables.b bVar = this.f29938d;
        LottieAnimationView lottieAnimationView = this.f29937c;
        View view2 = this.b;
        switch (i2) {
            case 0:
                view2.removeOnAttachStateChangeListener(this);
                g.B(lottieAnimationView);
                bVar.dispose();
                lottieAnimationView.k();
                lottieAnimationView.f();
                break;
            default:
                view2.removeOnAttachStateChangeListener(this);
                i.d(lottieAnimationView);
                bVar.dispose();
                lottieAnimationView.k();
                lottieAnimationView.f();
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
