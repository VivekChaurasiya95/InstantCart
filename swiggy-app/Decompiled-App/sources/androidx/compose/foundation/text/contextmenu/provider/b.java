package androidx.compose.foundation.text.contextmenu.provider;

import kotlin.Unit;
import kotlinx.coroutines.channels.l;

/* JADX INFO: loaded from: classes.dex */
public final class b implements androidx.compose.foundation.text.contextmenu.data.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f4674a;
    public final kotlinx.coroutines.channels.b b = l.a(0, 7, null);

    public b(e eVar) {
        this.f4674a = eVar;
    }

    @Override // androidx.compose.foundation.text.contextmenu.data.g
    public final void close() {
        this.b.g(Unit.f87273a);
    }
}
