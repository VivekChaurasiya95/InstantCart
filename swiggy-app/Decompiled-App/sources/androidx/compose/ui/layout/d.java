package androidx.compose.ui.layout;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7620a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f7621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f7622d;

    public d(int i2, int i3, Map map, Function1 function1) {
        this.f7620a = i2;
        this.b = i3;
        this.f7621c = map;
        this.f7622d = function1;
    }

    @Override // androidx.compose.ui.layout.a1
    public final Map a() {
        return this.f7621c;
    }

    @Override // androidx.compose.ui.layout.a1
    public final void b() {
    }

    @Override // androidx.compose.ui.layout.a1
    public final Function1 c() {
        return this.f7622d;
    }

    @Override // androidx.compose.ui.layout.a1
    public final int getHeight() {
        return this.b;
    }

    @Override // androidx.compose.ui.layout.a1
    public final int getWidth() {
        return this.f7620a;
    }
}
