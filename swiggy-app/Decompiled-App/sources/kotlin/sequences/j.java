package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements Sequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Sequence f87521a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f87522c;

    public j(Sequence sequence, Function1 function1, Function1 function2) {
        sequence.getClass();
        function1.getClass();
        this.f87521a = sequence;
        this.b = function1;
        this.f87522c = function2;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        return new f(this);
    }
}
