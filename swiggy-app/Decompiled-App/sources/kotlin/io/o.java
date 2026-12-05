package kotlin.io;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements Sequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f87416a;
    public final Object b;

    public /* synthetic */ o(Object obj, int i2) {
        this.f87416a = i2;
        this.b = obj;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        int i2 = this.f87416a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return new n(this);
            case 1:
                return kotlin.sequences.o.a((Function2) obj);
            case 2:
                return (Iterator) obj;
            default:
                return new kotlin.text.k((CharSequence) obj);
        }
    }
}
