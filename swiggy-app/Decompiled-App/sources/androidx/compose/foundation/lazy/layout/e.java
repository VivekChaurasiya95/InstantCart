package androidx.compose.foundation.lazy.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3968a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f3969c;

    public /* synthetic */ e(f fVar, g gVar, int i2) {
        this.f3968a = i2;
        this.b = fVar;
        this.f3969c = gVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f3968a;
        g gVar = this.f3969c;
        f fVar = this.b;
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                fVar.h(gVar, iIntValue, iIntValue2);
                break;
            default:
                fVar.h(gVar, iIntValue, iIntValue2);
                break;
        }
        return Unit.f87273a;
    }
}
