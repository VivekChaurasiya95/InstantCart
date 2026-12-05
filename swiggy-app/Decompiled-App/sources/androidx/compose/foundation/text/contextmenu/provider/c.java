package androidx.compose.foundation.text.contextmenu.provider;

import androidx.compose.foundation.t1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.internal.f f4675a;
    public final t1 b = new t1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h1 f4676c = t.p(null);

    public c(androidx.compose.runtime.internal.f fVar) {
        this.f4675a = fVar;
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.f
    public final Object a(e eVar, SuspendLambda suspendLambda) {
        Object objB = t1.b(this.b, new BasicTextContextMenuProvider$showTextContextMenu$2(this, new b(eVar), null), suspendLambda);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : Unit.f87273a;
    }

    public final void b(final Function0 function0, m mVar, final int i2) {
        final Function0 function1;
        i0 i0Var = (i0) mVar;
        i0Var.l0(723898654);
        int i3 = (i0Var.g(this) ? 32 : 16) | i2;
        final int i4 = 0;
        final int i5 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            b bVar = (b) ((w2) this.f4676c).getValue();
            if (bVar == null) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2(this, function0, i2, i4) { // from class: androidx.compose.foundation.text.contextmenu.provider.a

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f4672a;
                        public final /* synthetic */ c b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ Function0 f4673c;

                        {
                            this.f4672a = i4;
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = this.f4672a;
                            m mVar2 = (m) obj;
                            ((Integer) obj2).getClass();
                            switch (i6) {
                                case 0:
                                    this.b.b(this.f4673c, mVar2, j.t(7));
                                    break;
                                default:
                                    this.b.b(this.f4673c, mVar2, j.t(7));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            function1 = function0;
            this.f4675a.c0(bVar, bVar.f4674a, function1, i0Var, 384);
        } else {
            function1 = function0;
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new Function2(this, function1, i2, i5) { // from class: androidx.compose.foundation.text.contextmenu.provider.a

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f4672a;
                public final /* synthetic */ c b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function0 f4673c;

                {
                    this.f4672a = i5;
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = this.f4672a;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            this.b.b(this.f4673c, mVar2, j.t(7));
                            break;
                        default:
                            this.b.b(this.f4673c, mVar2, j.t(7));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }
}
