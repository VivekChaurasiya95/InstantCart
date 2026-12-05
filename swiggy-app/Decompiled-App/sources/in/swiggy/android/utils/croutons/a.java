package in.swiggy.android.utils.croutons;

import androidx.compose.ui.text.font.n;
import in.swiggy.android.commons.utils.f;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f68009a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f68010c;

    public a(in.swiggy.android.analytics.interfaces.a aVar) {
        aVar.getClass();
        this.f68009a = aVar;
        this.f68010c = new n(a0.f87708a, 7);
    }

    public final void a(String str, d0 d0Var) {
        d0Var.getClass();
        if (Intrinsics.e(str, this.b)) {
            return;
        }
        this.b = str;
        kotlinx.coroutines.n.w(d0Var, f.b().R0().plus(this.f68010c), null, new HudDebugTracking$hudPayloadData$1(this, str, null), 2);
    }
}
