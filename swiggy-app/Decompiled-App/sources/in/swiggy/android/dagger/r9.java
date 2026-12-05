package in.swiggy.android.dagger;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r9 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40246a;
    public final /* synthetic */ s9 b;

    public /* synthetic */ r9(s9 s9Var, int i2) {
        this.f40246a = i2;
        this.b = s9Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f40246a;
        s9 s9Var = this.b;
        Unit unit = (Unit) obj;
        switch (i2) {
            case 0:
                unit.getClass();
                return s9Var.getActiveCartEntries();
            default:
                unit.getClass();
                return s9Var.getAllActiveCartEntries();
        }
    }
}
