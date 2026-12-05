package kotlin.text;

import java.util.Iterator;
import java.util.regex.Matcher;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends kotlin.collections.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f87563a;

    public m(n nVar) {
        this.f87563a = nVar;
    }

    public final MatchGroup a(int i2) {
        Matcher matcher = this.f87563a.f87564a;
        IntRange intRangeK = kotlin.ranges.r.k(matcher.start(i2), matcher.end(i2));
        if (intRangeK.f87487a < 0) {
            return null;
        }
        String strGroup = matcher.group(i2);
        strGroup.getClass();
        return new MatchGroup(strGroup, intRangeK);
    }

    @Override // kotlin.collections.a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof MatchGroup) {
            return super.contains((MatchGroup) obj);
        }
        return false;
    }

    @Override // kotlin.collections.a
    public final int getSize() {
        return this.f87563a.f87564a.groupCount() + 1;
    }

    @Override // kotlin.collections.a, java.util.Collection
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return kotlin.sequences.s.l(new kotlin.collections.w(kotlin.collections.a0.h(this), 1), new l(this, 0)).iterator();
    }
}
