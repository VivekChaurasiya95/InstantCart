package in.swiggy.android.application;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f30185a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f30186c;

    public /* synthetic */ d(h hVar, int i2, boolean z) {
        this.f30185a = hVar;
        this.b = i2;
        this.f30186c = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        h hVar = this.f30185a;
        int i2 = this.b;
        boolean z = this.f30186c;
        synchronized (hVar) {
            try {
                if (((Boolean) hVar.f30198i.getF87262a()).booleanValue() && z) {
                    if (hVar.f30200k) {
                        hVar.a(i2, SystemThemeTracker$ChangeSource.ACTIVE);
                    } else {
                        hVar.c(i2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Unit.f87273a;
    }
}
