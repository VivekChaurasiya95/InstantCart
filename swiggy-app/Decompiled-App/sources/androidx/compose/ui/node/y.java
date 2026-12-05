package androidx.compose.ui.node;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements androidx.compose.ui.layout.a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.layout.a1 f7909a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7910c;

    public y(androidx.compose.ui.layout.a1 a1Var, z zVar) {
        this.f7909a = a1Var;
        x xVar = zVar.Z;
        xVar.getClass();
        this.b = xVar.f7711a;
        x xVar2 = zVar.Z;
        xVar2.getClass();
        this.f7910c = xVar2.b;
    }

    @Override // androidx.compose.ui.layout.a1
    public final Map a() {
        return this.f7909a.a();
    }

    @Override // androidx.compose.ui.layout.a1
    public final void b() {
        this.f7909a.b();
    }

    @Override // androidx.compose.ui.layout.a1
    public final Function1 c() {
        return this.f7909a.c();
    }

    @Override // androidx.compose.ui.layout.a1
    public final int getHeight() {
        return this.f7910c;
    }

    @Override // androidx.compose.ui.layout.a1
    public final int getWidth() {
        return this.b;
    }
}
