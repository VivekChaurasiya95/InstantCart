package in.swiggy.android.dls.compose.inputfield.core;

import android.view.View;
import in.swiggy.android.dls.compose.inputfield.model.u;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.widget.instamart.item.component.HorizontalOpenItemComponent;
import in.swiggy.dls.im.componentkit.items.n0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class p implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44382a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f44383c;

    public /* synthetic */ p(u uVar, boolean z) {
        this.b = z;
        this.f44383c = uVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        n0 n0Var;
        Function0 function0;
        int i2 = this.f44382a;
        boolean z = this.b;
        Object obj = this.f44383c;
        switch (i2) {
            case 0:
                u uVar = (u) obj;
                if (z) {
                    uVar.b.invoke();
                }
                break;
            default:
                HorizontalOpenItemComponent horizontalOpenItemComponent = (HorizontalOpenItemComponent) obj;
                in.swiggy.android.widget.grid.meals.view.di.a.C(horizontalOpenItemComponent.f73794c.f79159k, Haptic.Weak);
                if (z && (n0Var = horizontalOpenItemComponent.f73795d) != null && (function0 = n0Var.B) != null) {
                    function0.invoke();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ p(HorizontalOpenItemComponent horizontalOpenItemComponent, boolean z) {
        this.f44383c = horizontalOpenItemComponent;
        this.b = z;
    }
}
