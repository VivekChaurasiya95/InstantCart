package androidx.compose.ui.modifier;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w2;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f7739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h1 f7740d = t.p(null);

    public f(b bVar) {
        this.f7739c = bVar;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.o
    public final Object A(b bVar) {
        if (!(bVar == this.f7739c)) {
            androidx.compose.ui.internal.a.c("Check failed.");
        }
        Object value = ((w2) this.f7740d).getValue();
        if (value == null) {
            return null;
        }
        return value;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.o
    public final boolean t(b bVar) {
        return bVar == this.f7739c;
    }
}
