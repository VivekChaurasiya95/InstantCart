package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements Sequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Sequence f87519a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f87520c;

    public i(Sequence sequence, boolean z, Function1 function1) {
        sequence.getClass();
        function1.getClass();
        this.f87519a = sequence;
        this.b = z;
        this.f87520c = function1;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        return new f(this);
    }
}
