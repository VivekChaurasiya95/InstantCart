package androidx.compose.ui.layout;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class x implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7730a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f7731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f7732d;

    public x(int i2, int i3, Map map, Function1 function1) {
        this.f7730a = i2;
        this.b = i3;
        this.f7731c = map;
        this.f7732d = function1;
    }

    @Override // androidx.compose.ui.layout.a1
    public final Map a() {
        return this.f7731c;
    }

    @Override // androidx.compose.ui.layout.a1
    public final void b() {
    }

    @Override // androidx.compose.ui.layout.a1
    public final Function1 c() {
        return this.f7732d;
    }

    @Override // androidx.compose.ui.layout.a1
    public final int getHeight() {
        return this.b;
    }

    @Override // androidx.compose.ui.layout.a1
    public final int getWidth() {
        return this.f7730a;
    }
}
