package in.swiggy.android.nux.feature.address;

import androidx.concurrent.futures.q;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;
import kotlinx.coroutines.sync.c;
import kotlinx.coroutines.sync.d;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {
    public static u1 a(g gVar, Function0 function0, Function1 function1) {
        c cVarA = d.a();
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        e eVar = o0.f88175a;
        q qVarA = n.a(kotlinx.coroutines.scheduling.d.f88225a);
        u1 u1VarW = n.w(qVarA, null, null, new LoginAddressSyncKt$syncAddress$addressJob$1(gVar, cVarA, ref$BooleanRef, function0, function1, null), 3);
        n.w(qVarA, null, null, new LoginAddressSyncKt$syncAddress$1(cVarA, ref$BooleanRef, function0, null), 3);
        n.w(qVarA, null, null, new LoginAddressSyncKt$syncAddress$2(2, null), 3).E(new in.swiggy.android.menupage.service.a(u1VarW, 27));
        return u1VarW;
    }
}
