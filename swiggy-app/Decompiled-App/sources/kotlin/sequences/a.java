package kotlin.sequences;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Sequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f87505a;

    public a(Sequence sequence) {
        this.f87505a = new AtomicReference(sequence);
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        Sequence sequence = (Sequence) this.f87505a.getAndSet(null);
        if (sequence != null) {
            return sequence.iterator();
        }
        defpackage.e.f("This sequence can be consumed only once.");
        return null;
    }
}
