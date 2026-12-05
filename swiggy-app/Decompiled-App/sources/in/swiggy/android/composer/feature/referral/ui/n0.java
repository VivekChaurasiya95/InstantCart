package in.swiggy.android.composer.feature.referral.ui;

import androidx.compose.runtime.h1;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class n0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38474a = 0;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f38475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f38476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f38477e;

    public /* synthetic */ n0(h1 h1Var, h1 h1Var2, kotlinx.coroutines.d0 d0Var, h1 h1Var3) {
        this.b = h1Var;
        this.f38475c = h1Var2;
        this.f38477e = d0Var;
        this.f38476d = h1Var3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f38474a;
        Object obj2 = this.f38477e;
        Object obj3 = this.f38476d;
        h1 h1Var = this.b;
        Object obj4 = this.f38475c;
        switch (i2) {
            case 0:
                h1 h1Var2 = (h1) obj4;
                kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) obj2;
                h1 h1Var3 = (h1) obj3;
                String str = (String) obj;
                str.getClass();
                h1Var.setValue(str);
                g1 g1Var = (g1) h1Var2.getValue();
                if (g1Var != null) {
                    g1Var.e(null);
                }
                h1Var2.setValue(kotlinx.coroutines.n.w(d0Var, null, null, new SearchBarViewKt$BasicDebounceEditTextView$1$1$1$1(h1Var3, h1Var, null), 3));
                break;
            default:
                List list = (List) obj4;
                androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj;
                lVar.getClass();
                androidx.compose.foundation.lazy.l.o(lVar, list.size(), new in.swiggy.android.composer.common.u(list, 1), new androidx.compose.runtime.internal.f(new in.swiggy.address.v5.ui.common.b(2, list, (Function2) obj3, (String) obj2), true, 557349241), 4);
                if (Intrinsics.e(h1Var.getValue(), in.swiggy.android.composer.feature.referral.data.d.f38179a)) {
                    androidx.compose.foundation.lazy.l.m(lVar, null, c.f38385a, 3);
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ n0(List list, h1 h1Var, Function2 function2, String str) {
        this.f38475c = list;
        this.b = h1Var;
        this.f38476d = function2;
        this.f38477e = str;
    }
}
