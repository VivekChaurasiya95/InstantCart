package in.swiggy.android.widget.instamart.item.component;

import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73937a;
    public final /* synthetic */ in.swiggy.dls.im.componentkit.items.n0 b;

    public /* synthetic */ e(in.swiggy.dls.im.componentkit.items.n0 n0Var, int i2) {
        this.f73937a = i2;
        this.b = n0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f73937a;
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.b;
        switch (i2) {
            case 0:
                int i3 = BxGyFreebieComponent.y;
                Function1 function1 = n0Var.s;
                if (function1 != null) {
                    view.getClass();
                    function1.invoke(view);
                }
                break;
            default:
                int i4 = OpenItemV4LiteComponent.A;
                Function0 function0 = n0Var.D;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
        }
    }
}
