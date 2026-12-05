package androidx.compose.foundation.gestures;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3408a;
    public final /* synthetic */ kotlinx.coroutines.channels.e b;

    public /* synthetic */ p0(kotlinx.coroutines.channels.e eVar, int i2) {
        this.f3408a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f3408a;
        kotlinx.coroutines.channels.e eVar = this.b;
        switch (i2) {
            case 0:
                return (q0) kotlinx.coroutines.channels.h.b(eVar.i());
            default:
                return (o1) kotlinx.coroutines.channels.h.b(eVar.i());
        }
    }
}
