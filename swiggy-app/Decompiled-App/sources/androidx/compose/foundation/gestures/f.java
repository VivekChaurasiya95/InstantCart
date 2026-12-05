package androidx.compose.foundation.gestures;

import kotlin.jvm.functions.Function0;
import kotlin.text.CharsKt;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f3350a;
    public final kotlinx.coroutines.m b;

    public f(Function0 function0, kotlinx.coroutines.m mVar) {
        this.f3350a = function0;
        this.b = mVar;
    }

    public final String toString() {
        kotlinx.coroutines.m mVar = this.b;
        kotlinx.coroutines.c0 c0Var = (kotlinx.coroutines.c0) mVar.f88160e.get(kotlinx.coroutines.c0.b);
        String str = c0Var != null ? c0Var.f87723a : null;
        StringBuilder sb = new StringBuilder("Request@");
        String string = Integer.toString(hashCode(), CharsKt.checkRadix(16));
        string.getClass();
        sb.append(string);
        sb.append(str != null ? defpackage.w.D("[", str, "](") : "(");
        sb.append("currentBounds()=");
        sb.append(this.f3350a.invoke());
        sb.append(", continuation=");
        sb.append(mVar);
        sb.append(')');
        return sb.toString();
    }
}
