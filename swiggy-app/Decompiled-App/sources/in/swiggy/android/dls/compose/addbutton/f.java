package in.swiggy.android.dls.compose.addbutton;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44111a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f44112c;

    public /* synthetic */ f(Context context, int i2, int i3) {
        this.f44111a = i3;
        this.b = i2;
        this.f44112c = context;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String strValueOf;
        String strValueOf2;
        int i2 = this.f44111a;
        Context context = this.f44112c;
        int i3 = this.b;
        androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
        switch (i2) {
            case 0:
                b0Var.getClass();
                if (i3 == 0) {
                    strValueOf = context.getString(in.swiggy.android.dls.p.add_button_description);
                    strValueOf.getClass();
                } else {
                    strValueOf = String.valueOf(i3);
                }
                androidx.compose.ui.semantics.y.h(b0Var, strValueOf);
                break;
            default:
                b0Var.getClass();
                if (i3 == 0) {
                    strValueOf2 = context.getString(in.swiggy.android.dls.p.add_button_description);
                    strValueOf2.getClass();
                } else {
                    strValueOf2 = String.valueOf(i3);
                }
                androidx.compose.ui.semantics.y.h(b0Var, strValueOf2);
                break;
        }
        return Unit.f87273a;
    }
}
