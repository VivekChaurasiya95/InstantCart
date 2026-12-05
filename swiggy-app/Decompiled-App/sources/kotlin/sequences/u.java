package kotlin.sequences;

import androidx.core.view.f0;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class u implements Sequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Sequence f87531a;
    public final Function1 b;

    public u(Sequence sequence, Function1 function1) {
        sequence.getClass();
        function1.getClass();
        this.f87531a = sequence;
        this.b = function1;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        return new f0(this);
    }
}
