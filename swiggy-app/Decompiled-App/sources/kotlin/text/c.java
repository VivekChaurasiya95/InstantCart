package kotlin.text;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements Sequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f87548a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function2 f87549c;

    public c(CharSequence charSequence, int i2, Function2 function2) {
        charSequence.getClass();
        this.f87548a = charSequence;
        this.b = i2;
        this.f87549c = function2;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        return new b(this);
    }
}
