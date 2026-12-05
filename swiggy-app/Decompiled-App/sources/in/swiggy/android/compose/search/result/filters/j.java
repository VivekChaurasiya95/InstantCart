package in.swiggy.android.compose.search.result.filters;

import androidx.compose.runtime.h1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36751a = 0;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f36752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f36753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f36754e;

    public /* synthetic */ j(b bVar, h1 h1Var, h1 h1Var2, h1 h1Var3) {
        this.f36753d = bVar;
        this.b = h1Var;
        this.f36752c = h1Var2;
        this.f36754e = h1Var3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f36751a;
        h1 h1Var = this.f36752c;
        h1 h1Var2 = this.b;
        Object obj = this.f36754e;
        Object obj2 = this.f36753d;
        switch (i2) {
            case 0:
                h1 h1Var3 = (h1) obj;
                if (Intrinsics.e((String) h1Var2.getValue(), ((b) obj2).f36676a)) {
                    ((Function0) h1Var.getValue()).invoke();
                    ((Function0) h1Var3.getValue()).invoke();
                }
                break;
            default:
                Function0 function0 = (Function0) obj2;
                u uVar = (u) obj;
                if (((Boolean) function0.invoke()).booleanValue()) {
                    uVar.f36842g.invoke((Function2) h1Var2.getValue(), function0);
                }
                h1Var.setValue(Boolean.FALSE);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ j(Function0 function0, u uVar, h1 h1Var, h1 h1Var2) {
        this.f36753d = function0;
        this.f36754e = uVar;
        this.b = h1Var;
        this.f36752c = h1Var2;
    }
}
