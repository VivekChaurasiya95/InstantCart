package androidx.compose.ui.layout;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7639a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f7640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f7641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f7642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f7643f;

    public h(int i2, int i3, Map map, Function1 function1, Function1 function2, i iVar) {
        this.f7642e = function2;
        this.f7643f = iVar;
        this.f7639a = i2;
        this.b = i3;
        this.f7640c = map;
        this.f7641d = function1;
    }

    @Override // androidx.compose.ui.layout.a1
    public final Map a() {
        return this.f7640c;
    }

    @Override // androidx.compose.ui.layout.a1
    public final void b() {
        this.f7642e.invoke(this.f7643f.f7646a.f7851l);
    }

    @Override // androidx.compose.ui.layout.a1
    public final Function1 c() {
        return this.f7641d;
    }

    @Override // androidx.compose.ui.layout.a1
    public final int getHeight() {
        return this.b;
    }

    @Override // androidx.compose.ui.layout.a1
    public final int getWidth() {
        return this.f7639a;
    }
}
