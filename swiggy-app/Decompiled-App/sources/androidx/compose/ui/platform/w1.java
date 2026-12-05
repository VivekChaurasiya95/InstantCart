package androidx.compose.ui.platform;

/* JADX INFO: loaded from: classes.dex */
public final class w1 implements androidx.compose.runtime.retain.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.retain.c f8157a;

    public w1() {
        androidx.compose.runtime.retain.c cVar = new androidx.compose.runtime.retain.c();
        this.f8157a = cVar;
        if (cVar.b) {
            return;
        }
        if (cVar.f6648c) {
            androidx.compose.runtime.retain.impl.a.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
        }
        cVar.a();
        cVar.f6648c = true;
    }
}
