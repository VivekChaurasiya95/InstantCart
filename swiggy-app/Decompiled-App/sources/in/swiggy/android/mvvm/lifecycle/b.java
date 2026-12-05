package in.swiggy.android.mvvm.lifecycle;

import android.graphics.drawable.Drawable;
import androidx.compose.ui.layout.c0;
import androidx.compose.ui.unit.m;
import in.swiggy.android.dls.compose.tooltip.DismissType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57878a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ b(int i2, Function1 function1) {
        this.f57878a = i2;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f57878a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                function1.invoke(obj);
                break;
            case 1:
                DismissType dismissType = (DismissType) obj;
                dismissType.getClass();
                function1.invoke(dismissType);
                break;
            case 2:
                DismissType dismissType2 = (DismissType) obj;
                dismissType2.getClass();
                function1.invoke(dismissType2);
                break;
            case 3:
                Drawable drawable = (Drawable) obj;
                drawable.getClass();
                function1.invoke(drawable);
                break;
            case 4:
                Drawable drawable2 = (Drawable) obj;
                drawable2.getClass();
                function1.invoke(drawable2);
                break;
            case 5:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                function1.invoke(bool);
                break;
            case 6:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                function1.invoke(bool2);
                break;
            case 7:
                c0 c0Var = (c0) obj;
                c0Var.getClass();
                function1.invoke(in.swiggy.android.widget.compose.kit.e.k(c0Var));
                break;
            case 8:
                c0 c0Var2 = (c0) obj;
                c0Var2.getClass();
                function1.invoke(in.swiggy.android.widget.compose.kit.e.k(c0Var2));
                break;
            case 9:
                c0 c0Var3 = (c0) obj;
                c0Var3.getClass();
                function1.invoke(in.swiggy.android.widget.compose.kit.e.k(c0Var3));
                break;
            case 10:
                function1.invoke(Integer.valueOf((int) (((m) obj).f8737a & 4294967295L)));
                break;
            default:
                function1.invoke(Integer.valueOf((int) (((m) obj).f8737a & 4294967295L)));
                break;
        }
        return Unit.f87273a;
    }
}
