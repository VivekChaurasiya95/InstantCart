package in.swiggy.koordinates.addressDefaulting.impl;

import in.swiggy.localsearch.searchable.g;
import java.util.Comparator;
import java.util.Map;
import okio.internal.i;
import org.jetbrains.compose.resources.DensityQualifier;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f84780a;

    public /* synthetic */ c(int i2) {
        this.f84780a = i2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f84780a) {
            case 0:
                Float fValueOf = Float.valueOf(100.0f);
                Float f2 = ((in.swiggy.koordinates.core.a) obj).f85042c;
                if (f2 == null) {
                    f2 = fValueOf;
                }
                Float f3 = ((in.swiggy.koordinates.core.a) obj2).f85042c;
                if (f3 != null) {
                    fValueOf = f3;
                }
                return f2.compareTo(fValueOf);
            case 1:
                return kotlin.comparisons.a.b((Float) ((Map.Entry) obj2).getValue(), (Float) ((Map.Entry) obj).getValue());
            case 2:
                return Float.valueOf(((g) obj2).f85074a).compareTo(Float.valueOf(((g) obj).f85074a));
            case 3:
                return kotlin.comparisons.a.b(((i) obj).f88857a, ((i) obj2).f88857a);
            case 4:
                return Integer.valueOf(((DensityQualifier) obj).getDpi()).compareTo(Integer.valueOf(((DensityQualifier) obj2).getDpi()));
            default:
                return Integer.valueOf(((DensityQualifier) obj2).getDpi()).compareTo(Integer.valueOf(((DensityQualifier) obj).getDpi()));
        }
    }
}
