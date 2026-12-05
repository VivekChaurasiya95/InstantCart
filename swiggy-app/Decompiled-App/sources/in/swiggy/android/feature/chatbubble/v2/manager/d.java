package in.swiggy.android.feature.chatbubble.v2.manager;

import android.media.SoundPool;
import androidx.concurrent.futures.q;
import in.swiggy.android.commons.utils.p;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f47916a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SoundPool f47917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f47918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f47919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u1 f47920f;

    public d(dagger.a aVar) {
        aVar.getClass();
        this.f47916a = aVar;
        this.f47918d = -1;
        this.f47919e = n.a(new coil.f(this).plus(o0.f88175a));
    }

    public final void a() {
        if (!this.b || this.f47917c == null) {
            this.b = false;
            return;
        }
        u1 u1Var = this.f47920f;
        if (u1Var != null) {
            p.c(u1Var);
        }
        this.f47920f = n.w(this.f47919e, null, null, new ChatBubbleSoundManager$destroy$1(this, null), 3);
    }
}
