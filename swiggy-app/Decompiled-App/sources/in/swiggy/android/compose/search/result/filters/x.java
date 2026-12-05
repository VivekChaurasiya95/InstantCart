package in.swiggy.android.compose.search.result.filters;

import androidx.compose.runtime.h1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class x implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36857a = 1;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f36858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f36859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f36860e;

    public /* synthetic */ x(h1 h1Var, u uVar, h1 h1Var2, in.swiggy.android.widget.discovery.facets.compose.kit.b bVar) {
        this.b = h1Var;
        this.f36858c = uVar;
        this.f36859d = h1Var2;
        this.f36860e = bVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f36857a;
        Object obj2 = this.f36860e;
        Object obj3 = this.f36859d;
        Object obj4 = this.f36858c;
        Object obj5 = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj4;
                Function0 function0 = (Function0) obj2;
                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                b0Var.getClass();
                androidx.compose.ui.semantics.y.h(b0Var, (String) obj5);
                if (!((in.swiggy.android.widget.discovery.facets.compose.kit.c) obj3).f70654c) {
                    androidx.compose.ui.semantics.y.e(b0Var, str, new in.swiggy.android.accounts.components.ui.screen.d(8, function0));
                }
                break;
            default:
                h1 h1Var = (h1) obj5;
                u uVar = (u) obj4;
                h1 h1Var2 = (h1) obj3;
                in.swiggy.android.widget.discovery.facets.compose.kit.b bVar = (in.swiggy.android.widget.discovery.facets.compose.kit.b) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (((Boolean) ((Function0) h1Var.getValue()).invoke()).booleanValue()) {
                    if (zBooleanValue) {
                        uVar.f36845j.invoke(new androidx.compose.foundation.lazy.o(16, h1Var));
                    }
                    ((Function1) h1Var2.getValue()).invoke(new d0(bVar.f70641a));
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ x(String str, in.swiggy.android.widget.discovery.facets.compose.kit.c cVar, String str2, Function0 function0) {
        this.b = str;
        this.f36859d = cVar;
        this.f36858c = str2;
        this.f36860e = function0;
    }
}
