package in.swiggy.android.menupage.componentviewmodel.toing;

import in.swiggy.android.menu.componentviewmodel.pop.b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.i;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends b {
    public final Lazy O;
    public final Lazy P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(io.reactivex.disposables.a aVar, i iVar, in.swiggy.android.menupage.helper.a aVar2, in.swiggy.android.menupage.viewmodel.a aVar3, in.swiggy.android.menupage.helper.a aVar4) {
        super(aVar, iVar, aVar2, aVar3, aVar4);
        aVar.getClass();
        iVar.getClass();
        aVar3.getClass();
        this.O = LazyKt.lazy(new in.swiggy.android.lottieloader.b(4));
        this.P = LazyKt.lazy(new in.swiggy.android.lottieloader.b(5));
    }

    @Override // in.swiggy.android.menu.componentviewmodel.pop.b
    public final boolean B4() {
        return false;
    }

    @Override // in.swiggy.android.menu.componentviewmodel.pop.b
    public final int s4() {
        return ((Number) this.O.getF87262a()).intValue();
    }

    @Override // in.swiggy.android.menu.componentviewmodel.pop.b
    public final int w4() {
        return ((Number) this.P.getF87262a()).intValue();
    }
}
