package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements Sequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f87525a;
    public final Function1 b;

    public l(Function0 function0, Function1 function1) {
        this.f87525a = function0;
        this.b = function1;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        return new k(this);
    }
}
