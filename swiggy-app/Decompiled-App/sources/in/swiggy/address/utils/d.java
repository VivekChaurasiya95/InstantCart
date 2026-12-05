package in.swiggy.address.utils;

import android.view.View;
import androidx.activity.compose.l;
import androidx.compose.animation.core.p1;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.h1;
import androidx.core.view.o;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28928a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f28929c;

    public /* synthetic */ d(View view, h1 h1Var, int i2) {
        this.f28928a = i2;
        this.b = view;
        this.f28929c = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Lifecycle lifecycle;
        int i2 = this.f28928a;
        h1 h1Var = this.f28929c;
        View view = this.b;
        d0 d0Var = (d0) obj;
        switch (i2) {
            case 0:
                d0Var.getClass();
                e eVar = new e(0, view, h1Var);
                view.getViewTreeObserver().addOnPreDrawListener(eVar);
                return new l(9, view, eVar);
            case 1:
                d0Var.getClass();
                LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(view);
                lifecycle = lifecycleOwner != null ? lifecycleOwner.getLifecycle() : null;
                if (lifecycle == null) {
                    return new p1(2);
                }
                in.swiggy.address.v5.utils.d dVar = new in.swiggy.address.v5.utils.d(h1Var, 1);
                lifecycle.addObserver(dVar);
                return new l(26, lifecycle, dVar);
            default:
                d0Var.getClass();
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                h1 h1Var2 = this.f28929c;
                o oVar = new o(2, ref$BooleanRef, h1Var2);
                View view2 = this.b;
                in.juspay.hypersdk.safe.a aVar = new in.juspay.hypersdk.safe.a(ref$BooleanRef, ref$ObjectRef, view2, h1Var2, oVar, 4);
                LifecycleOwner lifecycleOwner2 = ViewTreeLifecycleOwner.get(view2);
                lifecycle = lifecycleOwner2 != null ? lifecycleOwner2.getLifecycle() : null;
                if (lifecycle != null) {
                    ref$ObjectRef.f87429a = lifecycle;
                    lifecycle.addObserver(oVar);
                } else {
                    view2.post(aVar);
                }
                return new in.swiggy.android.widget.discovery.facets.compose.o(ref$BooleanRef, view2, aVar, ref$ObjectRef, oVar, h1Var2);
        }
    }
}
