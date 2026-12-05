package in.swiggy.android.dls.compose.addbutton;

import android.view.View;
import androidx.compose.runtime.h1;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44133a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Haptic f44134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f44135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.d0 f44136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f44137f;

    public /* synthetic */ j(View view, Haptic haptic, a aVar, kotlinx.coroutines.d0 d0Var, h1 h1Var, int i2) {
        this.f44133a = i2;
        this.b = view;
        this.f44134c = haptic;
        this.f44135d = aVar;
        this.f44136e = d0Var;
        this.f44137f = h1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f44133a;
        h1 h1Var = this.f44137f;
        kotlinx.coroutines.d0 d0Var = this.f44136e;
        a aVar = this.f44135d;
        Haptic haptic = this.f44134c;
        View view = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, haptic);
                aVar.f44081a.invoke();
                kotlinx.coroutines.n.w(d0Var, null, null, new AddItemButtonKt$AddItemButtonImpl$1$2$1$1$2$1$1(h1Var, null), 3);
                break;
            default:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, haptic);
                aVar.f44081a.invoke();
                kotlinx.coroutines.n.w(d0Var, null, null, new AddItemButtonLegacyKt$AddItemButtonLegacyImpl$2$2$1$1$2$1$1(h1Var, null), 3);
                break;
        }
        return Unit.f87273a;
    }
}
