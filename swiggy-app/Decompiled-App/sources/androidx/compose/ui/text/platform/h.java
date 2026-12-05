package androidx.compose.ui.text.platform;

import androidx.appcompat.app.v;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends androidx.emoji2.text.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f8591a;
    public final /* synthetic */ v b;

    public h(h1 h1Var, v vVar) {
        this.f8591a = h1Var;
        this.b = vVar;
    }

    @Override // androidx.emoji2.text.g
    public final void a() {
        this.b.b = k.f8594a;
    }

    @Override // androidx.emoji2.text.g
    public final void b() {
        ((w2) this.f8591a).setValue(Boolean.TRUE);
        this.b.b = new l(true);
    }
}
