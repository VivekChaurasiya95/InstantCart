package in.swiggy.android.menu.header;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55819a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f55819a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f55819a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                c cVar = (c) obj;
                cVar.o.f(false);
                cVar.f55837e.k(true);
                return Unit.f87273a;
            case 1:
                in.swiggy.android.mvvm.services.k kVar = ((g) obj).v;
                if (kVar != null) {
                    return new ObservableInt(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_178dp));
                }
                Intrinsics.l("resourcesService");
                throw null;
            case 2:
                p0 p0Var = (p0) obj;
                String str = p0Var.f55975h;
                ObservableBoolean observableBoolean = p0Var.o;
                if (str != null && !StringsKt.T(str)) {
                    p0Var.a().d(p0Var.a().i("menu", "click-rnr-widget-read-top-reviews", p0Var.f55969a.mId, "", p0Var.b(), p0Var.b));
                    observableBoolean.f(true);
                    observableBoolean.b();
                    in.swiggy.android.menu.impl.a aVar = p0Var.f55970c;
                    if (aVar == null) {
                        Intrinsics.l("menuClickNavigationService");
                        throw null;
                    }
                    aVar.c(str);
                }
                return Unit.f87273a;
            default:
                return ((q0) obj).f55982a.f(com.bumptech.glide.d.Q());
        }
    }
}
