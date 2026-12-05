package in.swiggy.android.imOverlay.multivariant.viewmodel;

import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends k implements in.swiggy.swiggy.mxn_kit.multivariant.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f52618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f52619g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(HashMap map) {
        super(map);
        map.getClass();
        this.f52618f = LazyKt.lazy(new in.swiggy.android.food.pmm.g(28));
        this.f52619g = "";
    }

    @Override // in.swiggy.swiggy.mxn_kit.multivariant.a
    public final String V() {
        return this.f52619g;
    }

    @Override // in.swiggy.swiggy.mxn_kit.multivariant.a
    public final void Y(String str) {
        str.getClass();
        this.f52619g = str;
    }

    @Override // in.swiggy.android.imOverlay.multivariant.viewmodel.k
    public final in.swiggy.android.commonsui.view.decorations.d a() {
        return (in.swiggy.android.commonsui.view.decorations.d) this.f52618f.getF87262a();
    }
}
