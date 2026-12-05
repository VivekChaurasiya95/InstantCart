package kotlin.coroutines;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f87365a;
    public final h b;

    public b(h hVar, Function1 function1) {
        hVar.getClass();
        this.f87365a = function1;
        this.b = hVar instanceof b ? ((b) hVar).b : hVar;
    }
}
