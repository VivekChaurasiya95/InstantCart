package kotlinx.datetime.internal.format;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f88362a;
    public final OptionalFormatStructure$PropertyWithDefault$isDefaultComparisonPredicate$1 b;

    public e(Object obj, OptionalFormatStructure$PropertyWithDefault$isDefaultComparisonPredicate$1 optionalFormatStructure$PropertyWithDefault$isDefaultComparisonPredicate$1) {
        this.f88362a = obj;
        this.b = optionalFormatStructure$PropertyWithDefault$isDefaultComparisonPredicate$1;
    }

    @Override // kotlinx.datetime.internal.format.p
    public final boolean test(Object obj) {
        return Intrinsics.e(this.b.invoke(obj), this.f88362a);
    }
}
