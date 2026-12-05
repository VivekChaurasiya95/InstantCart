package in.swiggy.android.foodcart.overlay;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q0 f51154a;
    public final e0 b;

    public a() {
        q0 q0VarA = i.a(new in.swiggy.android.foodcart_kit.overlay.a());
        this.f51154a = q0VarA;
        this.b = i.d(q0VarA);
    }

    public final void a(String str) {
        q0 q0Var;
        Object value;
        in.swiggy.android.foodcart_kit.overlay.a aVar;
        str.getClass();
        do {
            q0Var = this.f51154a;
            value = q0Var.getValue();
            aVar = (in.swiggy.android.foodcart_kit.overlay.a) value;
            if (Intrinsics.e(aVar.f51275a, str)) {
                aVar = new in.swiggy.android.foodcart_kit.overlay.a();
            }
        } while (!q0Var.j(value, aVar));
    }
}
