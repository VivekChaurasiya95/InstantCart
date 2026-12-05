package androidx.swiperefreshlayout.widget;

import android.view.View;
import android.view.animation.Animation;
import androidx.compose.foundation.gestures.k0;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.commonsui.ui.fragment.DataBindingFragment;
import in.swiggy.android.commonsui.view.storyView.BrandPagesView;
import in.swiggy.android.commonsui.view.storyView.progress.StoriesProgressView;
import in.swiggy.android.feature.scratchCards.ui.ScratchCardsActivity;
import in.swiggy.android.menu.header.o0;
import in.swiggy.android.menu.header.t;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12053a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(Object obj, int i2) {
        this.f12053a = i2;
        this.b = obj;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        int i2 = this.f12053a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                g gVar = new g(mVar, 1);
                mVar.A = gVar;
                gVar.setDuration(150L);
                a aVar = mVar.s;
                aVar.f12025a = null;
                aVar.clearAnimation();
                mVar.s.startAnimation(mVar.A);
                return;
            case 1:
                animation.getClass();
                kotlinx.coroutines.m mVar2 = (kotlinx.coroutines.m) obj;
                if (mVar2.x()) {
                    kotlin.k kVar = Result.b;
                    mVar2.resumeWith(Unit.f87273a);
                    return;
                }
                return;
            case 2:
                Function0 function0 = (Function0) obj;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 3:
                animation.getClass();
                View view = ((BaseFragment) obj).getView();
                if (view != null) {
                    view.setLayerType(0, null);
                    return;
                }
                return;
            case 4:
                animation.getClass();
                View view2 = ((DataBindingFragment) obj).getView();
                if (view2 != null) {
                    view2.setLayerType(0, null);
                    return;
                }
                return;
            case 5:
                animation.getClass();
                in.swiggy.android.commonsui.view.storyView.progress.a aVar2 = ((in.swiggy.android.commonsui.view.storyView.progress.c) obj).f32976e;
                if (aVar2 != null) {
                    StoriesProgressView storiesProgressView = (StoriesProgressView) ((k0) aVar2).f3388c;
                    int i3 = storiesProgressView.f32969e;
                    ArrayList arrayList = storiesProgressView.f32967c;
                    if (i3 + 1 <= arrayList.size() - 1) {
                        in.swiggy.android.commonsui.view.storyView.progress.d dVar = storiesProgressView.f32970f;
                        if (dVar != null) {
                            ((BrandPagesView) dVar).q();
                        }
                        storiesProgressView.f32969e++;
                        return;
                    }
                    storiesProgressView.setComplete(true);
                    int size = arrayList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        ((in.swiggy.android.commonsui.view.storyView.progress.c) arrayList.get(i4)).a();
                    }
                    in.swiggy.android.commonsui.view.storyView.progress.d dVar2 = storiesProgressView.f32970f;
                    if (dVar2 != null) {
                        ((BrandPagesView) dVar2).p();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                animation.getClass();
                ScratchCardsActivity scratchCardsActivity = (ScratchCardsActivity) obj;
                if (scratchCardsActivity.isDestroyed() || scratchCardsActivity.isFinishing()) {
                    return;
                }
                ((in.swiggy.android.commonapp.databinding.h) scratchCardsActivity.C0()).E.clearAnimation();
                androidx.camera.core.imagecapture.k kVar2 = scratchCardsActivity.M;
                if (kVar2 != null) {
                    kVar2.H(scratchCardsActivity.E);
                    return;
                } else {
                    Intrinsics.l("scratchCardsService");
                    throw null;
                }
            case 7:
                ((t) obj).N.f(false);
                return;
            default:
                ((o0) obj).u.f(false);
                return;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        switch (this.f12053a) {
            case 1:
                animation.getClass();
                break;
            case 3:
                animation.getClass();
                break;
            case 4:
                animation.getClass();
                break;
            case 5:
                animation.getClass();
                break;
            case 6:
                animation.getClass();
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        switch (this.f12053a) {
            case 1:
                animation.getClass();
                break;
            case 3:
                animation.getClass();
                break;
            case 4:
                animation.getClass();
                break;
            case 5:
                animation.getClass();
                in.swiggy.android.commonsui.view.storyView.progress.c cVar = (in.swiggy.android.commonsui.view.storyView.progress.c) this.b;
                View view = cVar.f32973a;
                if (view != null) {
                    view.setVisibility(0);
                }
                in.swiggy.android.commonsui.view.storyView.progress.a aVar = cVar.f32976e;
                if (aVar != null) {
                    k0 k0Var = (k0) aVar;
                    ((StoriesProgressView) k0Var.f3388c).f32969e = k0Var.b;
                }
                break;
            case 6:
                animation.getClass();
                break;
        }
    }

    private final void a(Animation animation) {
    }

    private final void b(Animation animation) {
    }

    private final void c(Animation animation) {
    }

    private final void d(Animation animation) {
    }

    private final void e(Animation animation) {
    }

    private final void f(Animation animation) {
    }

    private final void g(Animation animation) {
    }

    private final void h(Animation animation) {
    }
}
