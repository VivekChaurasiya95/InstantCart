package kotlin.ranges;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u00042\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/ranges/IntRange;", "Lkotlin/ranges/i;", "", "", "e", "kotlin/ranges/k", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class IntRange extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final k f87476e = new k(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final IntRange f87477f = new IntRange(1, 0, 1);

    @Override // kotlin.ranges.i
    public final boolean equals(Object obj) {
        if (!(obj instanceof IntRange)) {
            return false;
        }
        if (isEmpty() && ((IntRange) obj).isEmpty()) {
            return true;
        }
        IntRange intRange = (IntRange) obj;
        return this.f87487a == intRange.f87487a && this.b == intRange.b;
    }

    @Override // kotlin.ranges.i
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f87487a * 31) + this.b;
    }

    @Override // kotlin.ranges.i
    public final boolean isEmpty() {
        return this.f87487a > this.b;
    }

    @Override // kotlin.ranges.i
    public final String toString() {
        return this.f87487a + ".." + this.b;
    }
}
