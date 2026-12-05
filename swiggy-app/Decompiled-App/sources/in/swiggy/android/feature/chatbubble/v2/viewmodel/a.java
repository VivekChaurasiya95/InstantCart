package in.swiggy.android.feature.chatbubble.v2.viewmodel;

import androidx.concurrent.futures.q;
import coil.f;
import in.swiggy.android.commons.utils.p;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.d;
import kotlinx.coroutines.scheduling.e;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.chathead.repository.b f47963a;
    public long b = 30000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u1 f47964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f47965d;

    public a(in.swiggy.android.tejas.feature.chathead.repository.b bVar) {
        this.f47963a = bVar;
        f fVar = new f(this);
        e eVar = o0.f88175a;
        this.f47965d = n.a(fVar.plus(d.f88225a));
    }

    public final void a() {
        u1 u1Var = this.f47964c;
        if (u1Var != null) {
            u1Var.e(null);
        }
    }

    public final void b(com.google.android.gms.dynamic.d dVar) {
        u1 u1Var = this.f47964c;
        if (u1Var != null) {
            p.c(u1Var);
        }
        this.f47964c = n.w(this.f47965d, null, null, new ChatPollingV2ViewModel$pollActiveChats$1(this, dVar, null), 3);
    }
}
