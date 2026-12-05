package in.swiggy.android.widget.instamart.item.component;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73875a;
    public final /* synthetic */ in.swiggy.dls.im.componentkit.items.w b;

    public /* synthetic */ a(in.swiggy.dls.im.componentkit.items.w wVar, int i2) {
        this.f73875a = i2;
        this.b = wVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f73875a;
        in.swiggy.dls.im.componentkit.items.w wVar = this.b;
        switch (i2) {
            case 0:
                int i3 = BaseItemPassComponentPriceFirst.z;
                Function0 function0 = wVar.f84185e;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            default:
                int i4 = ItemPassComponent.x;
                Function0 function1 = wVar.f84185e;
                if (function1 != null) {
                    function1.invoke();
                }
                break;
        }
        return Unit.f87273a;
    }
}
