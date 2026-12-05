package in.swiggy.android.dls.filterchip.dropdown;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class m implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45064a;
    public final /* synthetic */ q b;

    public /* synthetic */ m(q qVar, int i2) {
        this.f45064a = i2;
        this.b = qVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f45064a;
        q qVar = this.b;
        switch (i2) {
            case 0:
                return q.a(qVar);
            default:
                return Integer.valueOf(qVar.f45070a.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_xxx_small) / 2);
        }
    }
}
