package in.swiggy.android.widget.instamart.item.component;

import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class x implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74115a;
    public final /* synthetic */ OpenItemV3Component b;

    public /* synthetic */ x(OpenItemV3Component openItemV3Component, int i2) {
        this.f74115a = i2;
        this.b = openItemV3Component;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        in.swiggy.android.dls.addbutton.g gVar;
        Function0 function0;
        Function1 function1;
        int i2 = this.f74115a;
        OpenItemV3Component openItemV3Component = this.b;
        switch (i2) {
            case 0:
                in.swiggy.dls.im.componentkit.items.n0 n0Var = openItemV3Component.f73836d;
                if (n0Var != null && (gVar = n0Var.r) != null && (function0 = gVar.f43955d) != null) {
                    function0.invoke();
                    break;
                }
                break;
            default:
                in.swiggy.dls.im.componentkit.items.n0 n0Var2 = openItemV3Component.f73836d;
                if (n0Var2 != null && (function1 = n0Var2.s) != null) {
                    function1.invoke(openItemV3Component);
                    break;
                }
                break;
        }
    }
}
