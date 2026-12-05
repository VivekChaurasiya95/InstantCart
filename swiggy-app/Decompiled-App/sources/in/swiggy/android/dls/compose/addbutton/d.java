package in.swiggy.android.dls.compose.addbutton;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44103a;
    public final /* synthetic */ Context b;

    public /* synthetic */ d(Context context, int i2) {
        this.f44103a = i2;
        this.b = context;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f44103a;
        Context context = this.b;
        androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
        switch (i2) {
            case 0:
                b0Var.getClass();
                String string = context.getString(in.swiggy.android.dls.p.decrement_button_description);
                string.getClass();
                androidx.compose.ui.semantics.y.h(b0Var, string);
                break;
            case 1:
                b0Var.getClass();
                String string2 = context.getString(in.swiggy.android.dls.p.add_button_description);
                string2.getClass();
                androidx.compose.ui.semantics.y.h(b0Var, string2);
                break;
            case 2:
                b0Var.getClass();
                String string3 = context.getString(in.swiggy.android.dls.p.add_button_description);
                string3.getClass();
                androidx.compose.ui.semantics.y.h(b0Var, string3);
                break;
            case 3:
                b0Var.getClass();
                String string4 = context.getString(in.swiggy.android.dls.p.decrement_button_description);
                string4.getClass();
                androidx.compose.ui.semantics.y.h(b0Var, string4);
                break;
            case 4:
                b0Var.getClass();
                String string5 = context.getString(in.swiggy.android.dls.p.decrement_button_description);
                string5.getClass();
                androidx.compose.ui.semantics.y.h(b0Var, string5);
                break;
            case 5:
                b0Var.getClass();
                String string6 = context.getString(in.swiggy.android.dls.p.increment_button_description);
                string6.getClass();
                androidx.compose.ui.semantics.y.h(b0Var, string6);
                break;
            case 6:
                b0Var.getClass();
                String string7 = context.getString(in.swiggy.android.dls.p.add_button_description);
                string7.getClass();
                androidx.compose.ui.semantics.y.h(b0Var, string7);
                break;
            case 7:
                b0Var.getClass();
                String string8 = context.getString(in.swiggy.android.dls.p.decrement_button_description);
                string8.getClass();
                androidx.compose.ui.semantics.y.h(b0Var, string8);
                break;
            default:
                b0Var.getClass();
                String string9 = context.getString(in.swiggy.android.dls.p.increment_button_description);
                string9.getClass();
                androidx.compose.ui.semantics.y.h(b0Var, string9);
                break;
        }
        return Unit.f87273a;
    }
}
