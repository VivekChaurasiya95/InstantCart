package in.swiggy.android.widget.instamart.item.component;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class j implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73972a;
    public final /* synthetic */ in.swiggy.dls.im.componentkit.items.g0 b;

    public /* synthetic */ j(in.swiggy.dls.im.componentkit.items.g0 g0Var, int i2) {
        this.f73972a = i2;
        this.b = g0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f73972a;
        in.swiggy.dls.im.componentkit.items.g0 g0Var = this.b;
        switch (i2) {
            case 0:
                int i3 = DescriptionContainerV4View.f73765g;
                Function1 function1 = g0Var.f83834h;
                String str = g0Var.f83833g;
                function1.invoke(str != null ? str : "");
                break;
            case 1:
                Function1 function2 = g0Var.f83834h;
                String str2 = g0Var.f83833g;
                function2.invoke(str2 != null ? str2 : "");
                break;
            case 2:
                Function1 function3 = g0Var.f83834h;
                String str3 = g0Var.f83833g;
                function3.invoke(str3 != null ? str3 : "");
                break;
            default:
                Function1 function4 = g0Var.f83834h;
                String str4 = g0Var.f83833g;
                function4.invoke(str4 != null ? str4 : "");
                break;
        }
        return Unit.f87273a;
    }
}
