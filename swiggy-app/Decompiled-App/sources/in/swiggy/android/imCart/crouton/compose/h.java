package in.swiggy.android.imCart.crouton.compose;

import androidx.navigation.i;
import androidx.work.impl.model.t;
import in.swiggy.android.imCart.y;
import in.swiggy.android.widget.cart.crouton.compose.kit.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.flow.l0;
import kotlinx.coroutines.flow.q;
import kotlinx.coroutines.flow.s;
import kotlinx.coroutines.flow.z;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f52098a;
    public final in.swiggy.android.dochatbot.databinding.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f52099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a f52100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j0 f52101e;

    public h(y yVar, in.swiggy.android.dochatbot.databinding.b bVar, i iVar, in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar) {
        yVar.getClass();
        this.f52098a = yVar;
        this.b = bVar;
        this.f52099c = iVar;
        this.f52100d = aVar;
        this.f52101e = k.b(0, 1, null, 5);
    }

    public final e0 a(String str, d0 d0Var) {
        d0Var.getClass();
        y yVar = this.f52098a;
        return kotlinx.coroutines.flow.i.u(new t(new z(new e(null, null, null, null, null, null, new l(60)), new q(new InstamartCartCroutonStateProvider$croutonState$1(2, null), kotlinx.coroutines.flow.i.q(new coil.compose.h(yVar.x(), 13), new coil.compose.h(yVar.D(), 14), kotlinx.coroutines.flow.i.v(yVar.a(), new InstamartCartCroutonStateProvider$croutonState$$inlined$flatMapLatest$1(null, this)), kotlinx.coroutines.flow.i.v(new coil.compose.h(yVar.q(), 12), new InstamartCartCroutonStateProvider$croutonState$$inlined$flatMapLatest$2(3, null)), kotlinx.coroutines.flow.i.v(kotlinx.coroutines.flow.i.q(new t(new s(yVar.L(), 1), 2), new coil.compose.h(this.f52101e, 15)), new InstamartCartCroutonStateProvider$croutonState$$inlined$flatMapLatest$3(null, this)))), new InstamartCartCroutonStateProvider$croutonState$2(this, str, null)), 3), d0Var, l0.f88055a, new l(60));
    }
}
