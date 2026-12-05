package kotlin.text;

import java.util.Iterator;
import kotlin.Pair;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f87543a = -1;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f87544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public IntRange f87545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f87546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f87547f;

    public b(c cVar) {
        this.f87547f = cVar;
        int iD = kotlin.ranges.r.d(0, 0, cVar.f87548a.length());
        this.b = iD;
        this.f87544c = iD;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:18:0x006f  */
    public final void a() {
        Pair pair;
        c cVar = this.f87547f;
        CharSequence charSequence = cVar.f87548a;
        int i2 = this.f87544c;
        if (i2 < 0) {
            this.f87543a = 0;
            this.f87545d = null;
            return;
        }
        int i3 = cVar.b;
        if (i3 > 0) {
            int i4 = this.f87546e + 1;
            this.f87546e = i4;
            if (i4 >= i3) {
                this.f87545d = new IntRange(this.b, StringsKt.O(charSequence), 1);
                this.f87544c = -1;
            } else if (i2 > charSequence.length() && (pair = (Pair) cVar.f87549c.invoke(charSequence, Integer.valueOf(this.f87544c))) != null) {
                int iIntValue = ((Number) pair.f87263a).intValue();
                int iIntValue2 = ((Number) pair.b).intValue();
                this.f87545d = kotlin.ranges.r.k(this.b, iIntValue);
                int i5 = iIntValue + iIntValue2;
                this.b = i5;
                this.f87544c = i5 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                this.f87545d = new IntRange(this.b, StringsKt.O(charSequence), 1);
                this.f87544c = -1;
            }
        } else if (i2 > charSequence.length()) {
            this.f87545d = new IntRange(this.b, StringsKt.O(charSequence), 1);
            this.f87544c = -1;
        } else {
            int iIntValue3 = ((Number) pair.f87263a).intValue();
            int iIntValue4 = ((Number) pair.b).intValue();
            this.f87545d = kotlin.ranges.r.k(this.b, iIntValue3);
            int i6 = iIntValue3 + iIntValue4;
            this.b = i6;
            this.f87544c = i6 + (iIntValue4 == 0 ? 1 : 0);
        }
        this.f87543a = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f87543a == -1) {
            a();
        }
        return this.f87543a == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f87543a == -1) {
            a();
        }
        if (this.f87543a == 0) {
            retrofit2.b.a();
            return null;
        }
        IntRange intRange = this.f87545d;
        intRange.getClass();
        this.f87545d = null;
        this.f87543a = -1;
        return intRange;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
