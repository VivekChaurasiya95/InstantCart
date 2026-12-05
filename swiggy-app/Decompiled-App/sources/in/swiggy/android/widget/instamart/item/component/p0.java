package in.swiggy.android.widget.instamart.item.component;

import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class p0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73991a;
    public final /* synthetic */ StealDealOpenItemV3Component b;

    public /* synthetic */ p0(StealDealOpenItemV3Component stealDealOpenItemV3Component, int i2) {
        this.f73991a = i2;
        this.b = stealDealOpenItemV3Component;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        in.swiggy.android.dls.addbutton.g gVar;
        Function0 function0;
        Function1 function1;
        int i2 = this.f73991a;
        StealDealOpenItemV3Component stealDealOpenItemV3Component = this.b;
        switch (i2) {
            case 0:
                in.swiggy.dls.im.componentkit.items.n0 n0Var = stealDealOpenItemV3Component.b;
                if (n0Var != null && (gVar = n0Var.r) != null && (function0 = gVar.f43955d) != null) {
                    function0.invoke();
                    break;
                }
                break;
            default:
                in.swiggy.dls.im.componentkit.items.n0 n0Var2 = stealDealOpenItemV3Component.b;
                if (n0Var2 != null && (function1 = n0Var2.s) != null) {
                    function1.invoke(stealDealOpenItemV3Component);
                    break;
                }
                break;
        }
    }
}
