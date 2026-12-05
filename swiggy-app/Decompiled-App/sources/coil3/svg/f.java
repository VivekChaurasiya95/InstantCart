package coil3.svg;

import androidx.compose.ui.text.r0;
import coil3.decode.i;
import coil3.decode.n;
import coil3.request.l;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final r0 f13860g = new r0(27);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f13861a;
    public final l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f13862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f13863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f13864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f13865f;

    public f(n nVar, l lVar, c cVar, Function1 function1, boolean z, boolean z2) {
        this.f13861a = nVar;
        this.b = lVar;
        this.f13862c = cVar;
        this.f13863d = function1;
        this.f13864e = z;
        this.f13865f = z2;
    }

    @Override // coil3.decode.i
    public final Object a(kotlin.coroutines.d dVar) {
        return kotlinx.coroutines.f.f(EmptyCoroutineContext.f87364a, new androidx.activity.e(this, 29), (ContinuationImpl) dVar);
    }
}
