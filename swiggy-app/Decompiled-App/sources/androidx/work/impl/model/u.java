package androidx.work.impl.model;

import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12667a;
    public final /* synthetic */ x b;

    public /* synthetic */ u(x xVar, int i2) {
        this.f12667a = i2;
        this.b = xVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f12667a;
        x xVar = this.b;
        HashMap map = (HashMap) obj;
        switch (i2) {
            case 0:
                xVar.b(map);
                break;
            default:
                xVar.a(map);
                break;
        }
        return Unit.f87273a;
    }
}
