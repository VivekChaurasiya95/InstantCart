package androidx.compose.ui.text;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h implements CharSequence {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f8468e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f8469a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f8470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f8471d;

    static {
        androidx.work.impl.model.e eVar = q0.f8614a;
    }

    public h(List list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.f8469a = list;
        this.b = str;
        if (list != null) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i2 = 0; i2 < size; i2++) {
                f fVar = (f) list.get(i2);
                Object obj = fVar.f8400a;
                if (obj instanceof s0) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    arrayList.add(fVar);
                } else if (obj instanceof c0) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    arrayList2.add(fVar);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.f8470c = arrayList;
        this.f8471d = arrayList2;
        List listS0 = arrayList2 != null ? CollectionsKt.s0(new g(0), arrayList2) : null;
        List list2 = listS0;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        int i3 = ((f) CollectionsKt.U(listS0)).f8401c;
        androidx.collection.a0 a0Var = androidx.collection.o.f2176a;
        androidx.collection.a0 a0Var2 = new androidx.collection.a0(1);
        a0Var2.a(i3);
        int size2 = listS0.size();
        for (int i4 = 1; i4 < size2; i4++) {
            f fVar2 = (f) listS0.get(i4);
            while (a0Var2.b != 0) {
                int iD = a0Var2.d();
                int i5 = fVar2.b;
                int i6 = fVar2.f8401c;
                if (i5 < iD) {
                    if (i6 > iD) {
                        androidx.compose.ui.text.internal.a.a("Paragraph overlap not allowed, end " + i6 + " should be less than or equal to " + iD);
                        break;
                    }
                    break;
                }
                a0Var2.f(a0Var2.b - 1);
            }
            a0Var2.a(fVar2.f8401c);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    public final List a(int i2) {
        ?? arrayList;
        List list = this.f8469a;
        if (list != null) {
            arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                Object obj = list.get(i3);
                f fVar = (f) obj;
                if ((fVar.f8400a instanceof v) && i.c(0, i2, fVar.b, fVar.f8401c)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = EmptyList.f87280a;
        }
        arrayList.getClass();
        return arrayList;
    }

    public final List b(int i2, int i3, String str) {
        List list = this.f8469a;
        if (list == null) {
            return EmptyList.f87280a;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            f fVar = (f) list.get(i4);
            if ((fVar.f8400a instanceof u0) && str.equals(fVar.f8402d) && i.c(i2, i3, fVar.b, fVar.f8401c)) {
                arrayList.add(in.swiggy.android.discovery.services.b0.g0(fVar));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009d  */
    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final h subSequence(int i2, int i3) {
        ArrayList arrayList;
        if (!(i2 <= i3)) {
            androidx.compose.ui.text.internal.a.a("start (" + i2 + ") should be less or equal to end (" + i3 + ')');
        }
        String str = this.b;
        if (i2 == 0 && i3 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i2, i3);
        h hVar = i.f8473a;
        if (i2 > i3) {
            androidx.compose.ui.text.internal.a.a("start (" + i2 + ") should be less than or equal to end (" + i3 + ')');
        }
        List list = this.f8469a;
        if (list == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                f fVar = (f) list.get(i4);
                int i5 = fVar.b;
                int i6 = fVar.f8401c;
                if (i.c(i2, i3, i5, i6)) {
                    arrayList.add(new f(fVar.f8402d, Math.max(i2, fVar.b) - i2, Math.min(i3, i6) - i2, fVar.f8400a));
                }
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
        }
        return new h(arrayList, strSubstring);
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i2) {
        return this.b.charAt(i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.b, hVar.b) && Intrinsics.e(this.f8469a, hVar.f8469a);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        List list = this.f8469a;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.b.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.b;
    }

    public h(String str) {
        this(str, EmptyList.f87280a);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h(String str, List list, List list2) {
        h hVar = i.f8473a;
        if (list.isEmpty() && list2.isEmpty()) {
            list = null;
        } else if (!list2.isEmpty()) {
            if (list.isEmpty()) {
                list = list2;
            } else {
                ArrayList arrayList = new ArrayList(list2.size() + list.size());
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    arrayList.add((f) list.get(i2));
                }
                int size2 = list2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    arrayList.add((f) list2.get(i3));
                }
                list = arrayList;
            }
        }
        this(list, str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h(String str, List list) {
        List list2 = list;
        this(list2.isEmpty() ? null : list2, str);
    }
}
