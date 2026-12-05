package androidx.compose.ui.node;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class m0 implements androidx.compose.ui.layout.a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7840a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f7841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f7842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f7843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n0 f7844f;

    public m0(int i2, int i3, Map map, Function1 function1, Function1 function2, n0 n0Var) {
        this.f7840a = i2;
        this.b = i3;
        this.f7841c = map;
        this.f7842d = function1;
        this.f7843e = function2;
        this.f7844f = n0Var;
    }

    @Override // androidx.compose.ui.layout.a1
    public final Map a() {
        return this.f7841c;
    }

    @Override // androidx.compose.ui.layout.a1
    public final void b() {
        this.f7843e.invoke(this.f7844f.f7851l);
    }

    @Override // androidx.compose.ui.layout.a1
    public final Function1 c() {
        return this.f7842d;
    }

    @Override // androidx.compose.ui.layout.a1
    public final int getHeight() {
        return this.b;
    }

    @Override // androidx.compose.ui.layout.a1
    public final int getWidth() {
        return this.f7840a;
    }
}
