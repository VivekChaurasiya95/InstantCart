package in.swiggy.android.blpathways.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.foundation.gestures.k0;
import com.google.android.material.textview.MaterialTextView;
import in.swiggy.android.dls.DLSLottieAnimationView;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i extends LinearLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f30694k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f30695a;
    public in.swiggy.android.blpathways.datamodel.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.blpathways.databinding.h f30696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.blpathways.databinding.g f30697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ValueAnimator f30698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public s f30700g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.concurrent.futures.q f30701h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public u1 f30702i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f f30703j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context, AttributeSet attributeSet, int i2, int i3, int i4) {
        super(context, attributeSet);
        context.getClass();
        this.f30703j = new f(0, this);
        setOrientation(i2);
        setGravity(i3);
        setBaselineAligned(false);
        setHapticFeedbackEnabled(true);
        setPadding(getPaddingLeft(), getResources().getDimensionPixelSize(i4), getPaddingRight(), getResources().getDimensionPixelSize(in.swiggy.android.blpathways.h.bl_pathways_bottom_spacing));
    }

    public final void a() {
        s sVar = this.f30700g;
        if (sVar == null) {
            return;
        }
        boolean z = false;
        if (getWidth() > 0 && sVar.getViewportWidth() > 0) {
            int scrollX = sVar.getRowView().getScrollX();
            int iMin = Math.min(getRight(), sVar.getViewportWidth() + scrollX) - Math.max(getLeft(), scrollX);
            if (iMin < 0) {
                iMin = 0;
            }
            if (iMin >= getWidth() * 0.5f) {
                z = true;
            }
        }
        if (z && !this.f30699f) {
            in.swiggy.android.blpathways.datamodel.g gVar = this.b;
            if (gVar != null) {
                gVar.f30592d.invoke();
            }
            in.swiggy.android.blpathways.datamodel.g gVar2 = this.b;
            if (gVar2 != null) {
                gVar2.f30593e.invoke();
            }
        }
        this.f30699f = z;
    }

    public void b(in.swiggy.android.blpathways.datamodel.a aVar, h hVar) {
        aVar.getClass();
        hVar.getClass();
        AppCompatImageView appCompatImageView = hVar.f30690a;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(aVar.f30569c, aVar.f30570d);
        layoutParams.gravity = 16;
        appCompatImageView.setLayoutParams(layoutParams);
    }

    public void c(in.swiggy.android.blpathways.datamodel.e eVar, h hVar) {
        hVar.getClass();
    }

    public void d(in.swiggy.android.blpathways.datamodel.g gVar, h hVar) {
        gVar.getClass();
        hVar.getClass();
    }

    public void e() {
    }

    public final void f(in.swiggy.android.blpathways.datamodel.a aVar) {
        in.swiggy.android.blpathways.databinding.g gVar = this.f30697d;
        if (gVar == null) {
            return;
        }
        AppCompatImageView appCompatImageView = gVar.b;
        AppCompatImageView appCompatImageView2 = gVar.f30562c;
        int i2 = aVar.f30569c;
        in.swiggy.android.dls.imageloading.e eVar = aVar.f30568a;
        int i3 = aVar.f30570d;
        appCompatImageView2.setLayoutParams(h(i2, i3, getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_6dp)));
        appCompatImageView2.setImageTintList(null);
        eVar.f45174c.a(eVar.b.b(i3, aVar.f30569c, eVar.f45173a), appCompatImageView2, new k0(new e(gVar, 1), aVar.b, 10));
        appCompatImageView.setVisibility(0);
        appCompatImageView.setAlpha(aVar.f30571e);
    }

    public final void g(in.swiggy.android.blpathways.datamodel.b bVar) {
        in.swiggy.android.blpathways.databinding.h hVar = this.f30696c;
        if (hVar == null) {
            return;
        }
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) hVar.f30564c;
        dLSLottieAnimationView.getClass();
        dLSLottieAnimationView.setLayoutParams(h(bVar.b, bVar.f30573c, getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_xx_small)));
        Context context = dLSLottieAnimationView.getContext();
        context.getClass();
        dLSLottieAnimationView.setFontAssetDelegate(new in.swiggy.android.dls.utils.a(context));
        com.airbnb.lottie.n.k(dLSLottieAnimationView.getContext(), bVar.f30572a).b(new com.swiggy.android.dw.renderer.view.ui.view.e(1, dLSLottieAnimationView, bVar));
        ((DLSLottieAnimationView) hVar.b).setVisibility(0);
    }

    public final h getContentBinding() {
        return this.f30695a;
    }

    public final in.swiggy.android.blpathways.datamodel.g getDataModel() {
        return this.b;
    }

    public LinearLayout.LayoutParams h(int i2, int i3, int i4) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, i3);
        layoutParams.gravity = 16;
        layoutParams.setMarginStart(i4);
        return layoutParams;
    }

    public final void i(in.swiggy.android.blpathways.datamodel.g gVar) {
        AppCompatImageView appCompatImageView;
        DLSLottieAnimationView dLSLottieAnimationView;
        AppCompatImageView appCompatImageView2;
        DLSLottieAnimationView dLSLottieAnimationView2;
        h hVar = this.f30695a;
        if (hVar == null) {
            return;
        }
        ViewStub viewStub = hVar.f30692d;
        ViewStub viewStub2 = hVar.f30693e;
        MaterialTextView materialTextView = hVar.f30691c;
        in.swiggy.android.blpathways.datamodel.c cVar = gVar.f30590a;
        View view = hVar.b;
        AppCompatImageView appCompatImageView3 = hVar.f30690a;
        boolean z = cVar instanceof in.swiggy.android.blpathways.datamodel.a;
        final int i2 = 0;
        view.setVisibility(z ? 0 : 8);
        if (z) {
            in.swiggy.android.blpathways.datamodel.a aVar = (in.swiggy.android.blpathways.datamodel.a) cVar;
            in.swiggy.android.dls.imageloading.e eVar = aVar.f30568a;
            b(aVar, hVar);
            appCompatImageView3.setImageTintList(null);
            eVar.f45174c.a(eVar.b.b(aVar.f30570d, aVar.f30569c, eVar.f45173a), appCompatImageView3, new k0(new e(hVar, 0), aVar.b, 10));
            appCompatImageView3.setAlpha(aVar.f30571e);
        }
        in.swiggy.android.blpathways.datamodel.e eVar2 = gVar.b;
        c(eVar2, hVar);
        androidx.work.impl.utils.a.m(materialTextView, eVar2.f30584e);
        materialTextView.setText(eVar2.f30581a);
        materialTextView.setAlpha(eVar2.f30585f);
        int iQ = com.facebook.appevents.internal.e.Q(eVar2.f30583d, 0);
        if (eVar2.f30586g) {
            ColorStateList textColors = materialTextView.getTextColors();
            int defaultColor = textColors != null ? textColors.getDefaultColor() : iQ;
            if (defaultColor != iQ) {
                ValueAnimator valueAnimator = this.f30698e;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(defaultColor, iQ);
                valueAnimatorOfArgb.setDuration(150L);
                valueAnimatorOfArgb.addUpdateListener(new d(materialTextView, 0));
                valueAnimatorOfArgb.start();
                this.f30698e = valueAnimatorOfArgb;
            }
        } else {
            materialTextView.setTextColor(ColorStateList.valueOf(iQ));
        }
        final in.swiggy.android.blpathways.datamodel.c cVar2 = gVar.f30591c;
        if (cVar2 == null) {
            in.swiggy.android.blpathways.databinding.h hVar2 = this.f30696c;
            if (hVar2 != null && (dLSLottieAnimationView2 = (DLSLottieAnimationView) hVar2.b) != null) {
                dLSLottieAnimationView2.setVisibility(8);
            }
            in.swiggy.android.blpathways.databinding.g gVar2 = this.f30697d;
            if (gVar2 != null && (appCompatImageView2 = gVar2.b) != null) {
                appCompatImageView2.setVisibility(8);
            }
        } else if (cVar2 instanceof in.swiggy.android.blpathways.datamodel.a) {
            in.swiggy.android.blpathways.databinding.h hVar3 = this.f30696c;
            if (hVar3 != null && (dLSLottieAnimationView = (DLSLottieAnimationView) hVar3.b) != null) {
                dLSLottieAnimationView.setVisibility(8);
            }
            f((in.swiggy.android.blpathways.datamodel.a) cVar2);
            if (viewStub2 != null) {
                viewStub2.setOnInflateListener(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.android.blpathways.view.g
                    public final /* synthetic */ i b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.ViewStub.OnInflateListener
                    public final void onInflate(ViewStub viewStub3, View view2) {
                        int i3 = i2;
                        in.swiggy.android.blpathways.datamodel.c cVar3 = cVar2;
                        i iVar = this.b;
                        switch (i3) {
                            case 0:
                                if (view2 == null) {
                                    com.google.gson.internal.c.s("rootView");
                                } else {
                                    AppCompatImageView appCompatImageView4 = (AppCompatImageView) view2;
                                    iVar.f30697d = new in.swiggy.android.blpathways.databinding.g(appCompatImageView4, appCompatImageView4, 0);
                                    iVar.f((in.swiggy.android.blpathways.datamodel.a) cVar3);
                                }
                                break;
                            default:
                                if (view2 == null) {
                                    com.google.gson.internal.c.s("rootView");
                                } else {
                                    DLSLottieAnimationView dLSLottieAnimationView3 = (DLSLottieAnimationView) view2;
                                    iVar.f30696c = new in.swiggy.android.blpathways.databinding.h(dLSLottieAnimationView3, dLSLottieAnimationView3, 0);
                                    iVar.g((in.swiggy.android.blpathways.datamodel.b) cVar3);
                                }
                                break;
                        }
                    }
                });
            }
            if (viewStub2 != null) {
                viewStub2.setVisibility(0);
            }
        } else {
            if (!(cVar2 instanceof in.swiggy.android.blpathways.datamodel.b)) {
                androidx.work.impl.model.p.j();
                return;
            }
            in.swiggy.android.blpathways.databinding.g gVar3 = this.f30697d;
            if (gVar3 != null && (appCompatImageView = gVar3.b) != null) {
                appCompatImageView.setVisibility(8);
            }
            g((in.swiggy.android.blpathways.datamodel.b) cVar2);
            if (viewStub != null) {
                final int i3 = 1;
                viewStub.setOnInflateListener(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.android.blpathways.view.g
                    public final /* synthetic */ i b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.ViewStub.OnInflateListener
                    public final void onInflate(ViewStub viewStub3, View view2) {
                        int i4 = i3;
                        in.swiggy.android.blpathways.datamodel.c cVar3 = cVar2;
                        i iVar = this.b;
                        switch (i4) {
                            case 0:
                                if (view2 == null) {
                                    com.google.gson.internal.c.s("rootView");
                                } else {
                                    AppCompatImageView appCompatImageView4 = (AppCompatImageView) view2;
                                    iVar.f30697d = new in.swiggy.android.blpathways.databinding.g(appCompatImageView4, appCompatImageView4, 0);
                                    iVar.f((in.swiggy.android.blpathways.datamodel.a) cVar3);
                                }
                                break;
                            default:
                                if (view2 == null) {
                                    com.google.gson.internal.c.s("rootView");
                                } else {
                                    DLSLottieAnimationView dLSLottieAnimationView3 = (DLSLottieAnimationView) view2;
                                    iVar.f30696c = new in.swiggy.android.blpathways.databinding.h(dLSLottieAnimationView3, dLSLottieAnimationView3, 0);
                                    iVar.g((in.swiggy.android.blpathways.datamodel.b) cVar3);
                                }
                                break;
                        }
                    }
                });
            }
            if (viewStub != null) {
                viewStub.setVisibility(0);
            }
        }
        d(gVar, hVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        s sVar;
        super.onAttachedToWindow();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.f30701h = kotlinx.coroutines.n.a(kotlinx.coroutines.internal.m.f88127a);
        this.f30699f = false;
        ViewParent parent = getParent();
        while (true) {
            if (parent == null) {
                sVar = null;
                break;
            } else {
                if (parent instanceof s) {
                    sVar = (s) parent;
                    break;
                }
                parent = parent.getParent();
            }
        }
        this.f30700g = sVar;
        if (sVar != null) {
            sVar.a(this.f30703j);
        }
        post(new b(this, 1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e();
        s sVar = this.f30700g;
        if (sVar != null) {
            sVar.h(this.f30703j);
        }
        this.f30700g = null;
        this.f30699f = false;
        u1 u1Var = this.f30702i;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f30702i = null;
        androidx.concurrent.futures.q qVar = this.f30701h;
        if (qVar != null) {
            kotlinx.coroutines.n.h(qVar, null);
        }
        this.f30701h = null;
    }

    @Override // android.view.View
    public final boolean performClick() {
        performHapticFeedback(3);
        return super.performClick();
    }

    public final void setDataModel(in.swiggy.android.blpathways.datamodel.g gVar) {
        if (gVar == null) {
            return;
        }
        this.b = gVar;
        i(gVar);
    }
}
