package androidx.compose.ui.layout;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class n0 implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7670a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f7671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f7672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0 f7673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t0 f7674f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function1 f7675g;

    public n0(int i2, int i3, Map map, Function1 function1, o0 o0Var, t0 t0Var, Function1 function2) {
        this.f7670a = i2;
        this.b = i3;
        this.f7671c = map;
        this.f7672d = function1;
        this.f7673e = o0Var;
        this.f7674f = t0Var;
        this.f7675g = function2;
    }

    @Override // androidx.compose.ui.layout.a1
    public final Map a() {
        return this.f7671c;
    }

    @Override // androidx.compose.ui.layout.a1
    public final void b() {
        androidx.compose.ui.node.s sVar;
        androidx.compose.ui.node.f0 f0Var = this.f7674f.f7699a;
        boolean zM = this.f7673e.M();
        Function1 function1 = this.f7675g;
        if (!zM || (sVar = ((androidx.compose.ui.node.t) f0Var.G.f7780d).Y) == null) {
            function1.invoke(((androidx.compose.ui.node.t) f0Var.G.f7780d).f7851l);
        } else {
            function1.invoke(sVar.f7851l);
        }
    }

    @Override // androidx.compose.ui.layout.a1
    public final Function1 c() {
        return this.f7672d;
    }

    @Override // androidx.compose.ui.layout.a1
    public final int getHeight() {
        return this.b;
    }

    @Override // androidx.compose.ui.layout.a1
    public final int getWidth() {
        return this.f7670a;
    }
}
