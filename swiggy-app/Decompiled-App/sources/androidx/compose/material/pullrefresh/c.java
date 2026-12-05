package androidx.compose.material.pullrefresh;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5836a;
    public final /* synthetic */ g b;

    public /* synthetic */ c(g gVar, int i2) {
        this.f5836a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f5836a;
        g gVar = this.b;
        switch (i2) {
            case 0:
                return Float.valueOf(gVar.a() / gVar.f5850g.i() < 1.0f ? 0.3f : 1.0f);
            default:
                return Float.valueOf(gVar.f5849f.i() * 0.5f);
        }
    }
}
