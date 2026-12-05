package androidx.work.impl.model;

import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12624a;
    public final /* synthetic */ g b;

    public /* synthetic */ f(g gVar, int i2) {
        this.f12624a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f12624a;
        g gVar = this.b;
        HashMap map = (HashMap) obj;
        switch (i2) {
            case 0:
                gVar.b(map);
                break;
            default:
                gVar.a(map);
                break;
        }
        return Unit.f87273a;
    }
}
