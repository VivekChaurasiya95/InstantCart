package in.swiggy.android.dls.compose.addbutton;

import android.content.Context;
import android.view.View;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44114a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f44115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Haptic f44116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f44117e;

    public /* synthetic */ g(Context context, View view, Haptic haptic, a aVar, int i2) {
        this.f44114a = i2;
        this.b = context;
        this.f44115c = view;
        this.f44116d = haptic;
        this.f44117e = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f44114a;
        a aVar = this.f44117e;
        Haptic haptic = this.f44116d;
        View view = this.f44115c;
        Context context = this.b;
        androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
        switch (i2) {
            case 0:
                b0Var.getClass();
                String string = context.getString(in.swiggy.android.dls.p.cart_button_description);
                string.getClass();
                androidx.compose.ui.semantics.y.h(b0Var, string);
                androidx.compose.ui.semantics.y.e(b0Var, context.getString(in.swiggy.android.dls.p.cart_button_cta), new c(view, haptic, aVar, 0));
                break;
            default:
                b0Var.getClass();
                String string2 = context.getString(in.swiggy.android.dls.p.cart_button_description);
                string2.getClass();
                androidx.compose.ui.semantics.y.h(b0Var, string2);
                androidx.compose.ui.semantics.y.e(b0Var, context.getString(in.swiggy.android.dls.p.cart_button_cta), new c(view, haptic, aVar, 2));
                break;
        }
        return Unit.f87273a;
    }
}
