package androidx.compose.ui.input.pointer;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class x implements u {
    public Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b0 f7593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f7595e = new w(this);

    @Override // androidx.compose.ui.input.pointer.u
    public final t getPointerInputFilter() {
        return this.f7595e;
    }
}
