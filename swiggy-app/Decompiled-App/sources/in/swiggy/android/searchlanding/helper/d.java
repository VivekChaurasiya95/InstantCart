package in.swiggy.android.searchlanding.helper;

import android.transition.AutoTransition;
import android.transition.Transition;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.q;
import in.swiggy.android.imPdp.views.g;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f63688a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f63689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f63690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f63691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f63692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f63693g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f63694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f63695i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f63696j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f63697k = LazyKt.lazy(new in.swiggy.android.nux.loginsignup.ui.otp.a(this, 22));

    public d(ConstraintLayout constraintLayout, b bVar, Function1 function1, Function1 function2, boolean z, int i2) {
        this.f63688a = constraintLayout;
        this.b = bVar;
        this.f63689c = function1;
        this.f63690d = function2;
        this.f63691e = z;
        this.f63692f = i2;
        this.f63694h = constraintLayout != null ? constraintLayout.findViewById(bVar.f63683a) : null;
        this.f63695i = constraintLayout != null ? constraintLayout.findViewById(bVar.b) : null;
    }

    public final void a(boolean z) {
        a aVar;
        View view;
        b bVar = this.b;
        int i2 = bVar.f63684c;
        int i3 = bVar.f63683a;
        int i4 = bVar.b;
        if (this.f63693g == z) {
            return;
        }
        this.f63693g = z;
        ConstraintLayout constraintLayout = this.f63688a;
        if (z) {
            q qVar = new q();
            qVar.g(constraintLayout);
            qVar.e(i4, 4);
            qVar.e(i4, 3);
            qVar.h(i4, 4, i3, 4);
            int i5 = this.f63692f;
            if (i5 == -1) {
                qVar.h(i4, 3, i3, 4);
            } else {
                qVar.w(i4, 4, i5);
            }
            qVar.n(i3).f9489c.f9521d = 1.0f;
            qVar.x(i2, 8);
            AutoTransition autoTransition = new AutoTransition();
            autoTransition.addListener((Transition.TransitionListener) new c(this, 3));
            autoTransition.addListener((Transition.TransitionListener) new c(this, 2));
            aVar = new a(qVar, autoTransition);
        } else {
            q qVar2 = new q();
            qVar2.g(constraintLayout);
            qVar2.h(i4, 3, bVar.f63685d, 4);
            qVar2.h(i4, 4, bVar.f63686e, 4);
            qVar2.w(i4, 4, 0);
            qVar2.x(i2, 0);
            qVar2.n(i3).f9489c.f9521d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            AutoTransition autoTransition2 = new AutoTransition();
            autoTransition2.addListener((Transition.TransitionListener) new c(this, 1));
            autoTransition2.addListener((Transition.TransitionListener) new c(this, 0));
            aVar = new a(qVar2, autoTransition2);
        }
        if (this.f63691e && (view = this.f63695i) != null) {
            view.setVisibility(4);
        }
        if (constraintLayout != null) {
            constraintLayout.postDelayed(new g(28, this, aVar), 0L);
        }
    }
}
