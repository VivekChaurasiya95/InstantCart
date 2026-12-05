package in.swiggy.android.feature.landing.utils;

import android.view.View;
import android.view.animation.Animation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49323a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f49324c;

    public b(SlideType slideType, View view) {
        this.f49323a = 0;
        this.f49324c = slideType;
        this.b = view;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        switch (this.f49323a) {
            case 0:
                if (((SlideType) this.f49324c) == SlideType.HIDE) {
                    this.b.setVisibility(4);
                }
                break;
            case 1:
                animation.getClass();
                this.b.setVisibility(8);
                ((Function0) this.f49324c).invoke();
                break;
            default:
                this.b.setVisibility(((in.swiggy.dls.componentkit.util.SlideType) this.f49324c) == in.swiggy.dls.componentkit.util.SlideType.HIDE ? 8 : 0);
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        switch (this.f49323a) {
            case 1:
                animation.getClass();
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        switch (this.f49323a) {
            case 0:
                this.b.setVisibility(0);
                break;
            case 1:
                animation.getClass();
                break;
            default:
                this.b.setVisibility(0);
                break;
        }
    }

    public /* synthetic */ b(int i2, View view, Object obj) {
        this.f49323a = i2;
        this.b = view;
        this.f49324c = obj;
    }

    private final void a(Animation animation) {
    }

    private final void b(Animation animation) {
    }
}
