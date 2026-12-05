package in.swiggy.android.activityservices.impl.quickOverlayAnimation;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import androidx.activity.d0;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.input.pointer.b0;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.u;
import com.google.android.play.core.splitinstall.o;
import in.swiggy.android.activities.QuickOverlayActivity;
import in.swiggy.android.databinding.a2;
import in.swiggy.android.databinding.b2;
import in.swiggy.android.fragments.quickoverlay.v;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mxn.grid.viewmodels.a0;
import in.swiggy.dls.im.componentkit.items.AutoScrollRecyclerView;
import in.swiggy.dls.im.componentkit.items.c0;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final QuickOverlayActivity f29903a;
    public final v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b2 f29904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f29905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonapp_kit.feature.header.location.a f29906e;

    public g(QuickOverlayActivity quickOverlayActivity, v vVar, b2 b2Var, String str, in.swiggy.android.commonapp_kit.feature.header.location.a aVar) {
        vVar.getClass();
        b2Var.getClass();
        aVar.getClass();
        this.f29903a = quickOverlayActivity;
        this.b = vVar;
        this.f29904c = b2Var;
        this.f29905d = str;
        this.f29906e = aVar;
    }

    public final void a() {
        final QuickOverlayActivity quickOverlayActivity = this.f29903a;
        o.u(quickOverlayActivity.getOnBackPressedDispatcher(), quickOverlayActivity, new Function1() { // from class: in.swiggy.android.activityservices.impl.quickOverlayAnimation.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((d0) obj).getClass();
                QuickOverlayActivity quickOverlayActivity2 = quickOverlayActivity;
                if (quickOverlayActivity2.getSupportFragmentManager().getBackStackEntryCount() > 0) {
                    quickOverlayActivity2.getSupportFragmentManager().popBackStack();
                } else {
                    quickOverlayActivity2.finishAfterTransition();
                }
                return Unit.f87273a;
            }
        });
    }

    public final void b() {
        v vVar = this.b;
        Variation variationM5 = vVar.m5();
        in.swiggy.dls.im.componentkit.items.d0 d0VarW4 = vVar.w4();
        if (d0VarW4 != null) {
            e(z.c(d0VarW4), vVar.v4());
        }
        if (variationM5 != null) {
            e(vVar.O4(variationM5), new in.swiggy.android.dls.imageloading.e(in.swiggy.android.instamart.utils.b.f(variationM5), (in.swiggy.android.dls.imageloading.h) vVar.J3.getF87262a(), (in.swiggy.android.dls.imageloading.g) vVar.L3.getF87262a()));
        }
    }

    public final void c() {
        QuickOverlayActivity quickOverlayActivity = this.f29903a;
        dagger.a aVar = quickOverlayActivity.w;
        if (aVar != null) {
            ((p) aVar.get()).f().observe(quickOverlayActivity, new in.swiggy.android.commons.utils.m(new b0(this, 1)));
        } else {
            Intrinsics.l("clickActionNavigationService");
            throw null;
        }
    }

    public final void d() {
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this.f29903a), null, null, new QuickOverlayActivityService$listenPDPEventsEvents$1(this, null), 3);
    }

    public final void e(List list, in.swiggy.android.dls.imageloading.e eVar) {
        if (eVar != null) {
            in.swiggy.android.dls.imageloading.h hVar = eVar.b;
            in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
            v vVar = this.b;
            int iIntValue = ((Number) vVar.K3.getF87262a()).intValue();
            AutoScrollRecyclerView autoScrollRecyclerView = this.f29904c.D.O;
            autoScrollRecyclerView.getClass();
            if (list.isEmpty()) {
                autoScrollRecyclerView.setVisibility(4);
            } else {
                autoScrollRecyclerView.D0();
                c0 c0Var = new c0(list, hVar, gVar, iIntValue, iIntValue, new com.moengage.pushbase.internal.action.b(autoScrollRecyclerView, this, false, 27), new QuickOverlayActivityService$setMediaItems$adapter$2(1, this, g.class, "handleCarouselItemVisibility", "handleCarouselItemVisibility(Lin/swiggy/dls/im/componentkit/items/ItemVisibilityHandle;)V", 0));
                c0Var.f83774j = false;
                autoScrollRecyclerView.setAdapter(c0Var);
                autoScrollRecyclerView.setVisibility(0);
                autoScrollRecyclerView.setOnScrollListener(new u(this, 2));
            }
            Variation variationM5 = vVar.m5();
            if (variationM5 != null) {
                a0 a0Var = (a0) vVar.O3.b;
                if (a0Var != null) {
                    a0Var.c(vVar.P4(variationM5) > 1);
                }
                vVar.e2.f(true);
            }
        }
    }

    public final void f() {
        View view = this.f29904c.H.f10142e;
        view.getClass();
        if (view.getVisibility() == 0) {
            return;
        }
        v vVar = this.b;
        vVar.A0 = false;
        vVar.f3.f(true);
        vVar.g3.f(true);
        h(0.75f, 1.0f, new c(this, 1));
    }

    public final void g() {
        View view = this.f29904c.H.f10142e;
        view.getClass();
        if (view.getVisibility() == 0) {
            return;
        }
        v vVar = this.b;
        vVar.A0 = true;
        vVar.f3.f(false);
        vVar.g3.f(false);
        h(1.0f, 0.75f, new c(this, 0));
    }

    public final void h(float f2, float f3, Function0 function0) {
        CardView cardView = this.f29904c.w;
        cardView.getClass();
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(175L);
        animatorSet.setInterpolator(new in.swiggy.android.commons.utils.interpolator.a());
        animatorSet.playTogether(ObjectAnimator.ofFloat(cardView, (Property<CardView, Float>) View.SCALE_X, f2, f3), ObjectAnimator.ofFloat(cardView, (Property<CardView, Float>) View.SCALE_Y, f2, f3));
        animatorSet.addListener(new f(0, function0));
        animatorSet.start();
    }

    public final void i() {
        b();
        b2 b2Var = this.f29904c;
        final int i2 = 0;
        b2Var.H.w.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.activityservices.impl.quickOverlayAnimation.e
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                g gVar = this.b;
                switch (i3) {
                    case 0:
                        gVar.f29903a.finishAfterTransition();
                        break;
                    case 1:
                        gVar.f29903a.finishAfterTransition();
                        break;
                    case 2:
                        gVar.b.F5();
                        break;
                    default:
                        gVar.b.F5();
                        break;
                }
            }
        });
        a2 a2Var = b2Var.D;
        final int i3 = 1;
        a2Var.A.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.activityservices.impl.quickOverlayAnimation.e
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                g gVar = this.b;
                switch (i4) {
                    case 0:
                        gVar.f29903a.finishAfterTransition();
                        break;
                    case 1:
                        gVar.f29903a.finishAfterTransition();
                        break;
                    case 2:
                        gVar.b.F5();
                        break;
                    default:
                        gVar.b.F5();
                        break;
                }
            }
        });
        final int i4 = 2;
        b2Var.H.x.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.activityservices.impl.quickOverlayAnimation.e
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = i4;
                g gVar = this.b;
                switch (i5) {
                    case 0:
                        gVar.f29903a.finishAfterTransition();
                        break;
                    case 1:
                        gVar.f29903a.finishAfterTransition();
                        break;
                    case 2:
                        gVar.b.F5();
                        break;
                    default:
                        gVar.b.F5();
                        break;
                }
            }
        });
        final int i5 = 3;
        a2Var.e1.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.activityservices.impl.quickOverlayAnimation.e
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                g gVar = this.b;
                switch (i6) {
                    case 0:
                        gVar.f29903a.finishAfterTransition();
                        break;
                    case 1:
                        gVar.f29903a.finishAfterTransition();
                        break;
                    case 2:
                        gVar.b.F5();
                        break;
                    default:
                        gVar.b.F5();
                        break;
                }
            }
        });
    }

    public final void j() {
        v vVar = this.b;
        vVar.m2.f(true);
        vVar.n2.f(false);
        vVar.l2.f(false);
    }
}
