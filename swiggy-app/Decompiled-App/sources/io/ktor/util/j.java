package io.ktor.util;

import androidx.collection.x;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public class j implements h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f86273i = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f86274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f86275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List[] f86276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f86277f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f86278g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f86279h;

    public j(Map map, boolean z) {
        map.getClass();
        this.f86274c = z;
        if (map.isEmpty()) {
            this.f86277f = 0;
            this.f86275d = new String[0];
            this.f86276e = new List[0];
            this.f86278g = new int[0];
            this.f86279h = new int[0];
            return;
        }
        if (!z) {
            int size = map.size();
            this.f86277f = size;
            this.f86275d = new String[size];
            this.f86276e = new List[size];
            int iA = in.swiggy.dls.componentkit.view.recycler.c.a(size);
            int[] iArr = new int[iA];
            for (int i2 = 0; i2 < iA; i2++) {
                iArr[i2] = -1;
            }
            this.f86278g = iArr;
            int i3 = this.f86277f;
            int[] iArr2 = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                iArr2[i4] = -1;
            }
            this.f86279h = iArr2;
            int i5 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                List list = (List) entry.getValue();
                this.f86275d[i5] = str;
                List[] listArr = this.f86276e;
                int size2 = list.size();
                ArrayList arrayList = new ArrayList(size2);
                for (int i6 = 0; i6 < size2; i6++) {
                    arrayList.add((String) list.get(i6));
                }
                listArr[i5] = arrayList;
                int iE = e(str) & (iA - 1);
                int[] iArr3 = this.f86279h;
                int[] iArr4 = this.f86278g;
                iArr3[i5] = iArr4[iE];
                iArr4[iE] = i5;
                i5++;
            }
            return;
        }
        d dVar = new d();
        dVar.f86252a = d.f86249i;
        dVar.b = d.f86250j;
        dVar.f86254d = d.f86251k;
        for (Map.Entry entry2 : map.entrySet()) {
            String str2 = (String) entry2.getKey();
            List list2 = (List) entry2.getValue();
            List list3 = (List) dVar.get(str2);
            if (list3 != null) {
                dVar.put(CollectionsKt.j0(list2, list3), str2);
            } else {
                dVar.put(list2, str2);
            }
        }
        int i7 = dVar.f86253c;
        this.f86277f = i7;
        this.f86275d = new String[i7];
        this.f86276e = new List[i7];
        int iA2 = in.swiggy.dls.componentkit.view.recycler.c.a(i7);
        int[] iArr5 = new int[iA2];
        for (int i8 = 0; i8 < iA2; i8++) {
            iArr5[i8] = -1;
        }
        this.f86278g = iArr5;
        int i9 = this.f86277f;
        int[] iArr6 = new int[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            iArr6[i10] = -1;
        }
        this.f86279h = iArr6;
        int i11 = 0;
        for (Map.Entry entry3 : (c) dVar.entrySet()) {
            String str3 = (String) entry3.getKey();
            List list4 = (List) entry3.getValue();
            this.f86275d[i11] = str3;
            List[] listArr2 = this.f86276e;
            int size3 = list4.size();
            ArrayList arrayList2 = new ArrayList(size3);
            for (int i12 = 0; i12 < size3; i12++) {
                arrayList2.add((String) list4.get(i12));
            }
            listArr2[i11] = arrayList2;
            int iE2 = e(str3) & (iA2 - 1);
            int[] iArr7 = this.f86279h;
            int[] iArr8 = this.f86278g;
            iArr7[i11] = iArr8[iE2];
            iArr8[iE2] = i11;
            i11++;
        }
    }

    @Override // io.ktor.util.h
    public final Set a() {
        int i2 = this.f86277f;
        if (i2 == 0) {
            return EmptySet.f87282a;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i3 = 0; i3 < i2; i3++) {
            linkedHashSet.add(new x(this.f86275d[i3], this.f86276e[i3]));
        }
        return linkedHashSet;
    }

    @Override // io.ktor.util.h
    public final void b(Function2 function2) {
        for (int i2 = 0; i2 < this.f86277f; i2++) {
            function2.invoke(this.f86275d[i2], this.f86276e[i2]);
        }
    }

    @Override // io.ktor.util.h
    public final boolean c() {
        return this.f86274c;
    }

    @Override // io.ktor.util.h
    public final List d(String str) {
        str.getClass();
        return f(str);
    }

    public final int e(String str) {
        if (!this.f86274c) {
            return str.hashCode();
        }
        int length = str.length();
        int lowerCase = 0;
        for (int i2 = 0; i2 < length; i2++) {
            lowerCase = (lowerCase * 31) + Character.toLowerCase(str.charAt(i2));
        }
        return lowerCase;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f86274c != hVar.c()) {
            return false;
        }
        return Intrinsics.e(a(), hVar.a());
    }

    public final List f(String str) {
        if (this.f86277f == 0) {
            return null;
        }
        int iE = e(str);
        int[] iArr = this.f86278g;
        int i2 = iArr[iE & (iArr.length - 1)];
        while (i2 >= 0) {
            if (kotlin.text.x.q(this.f86275d[i2], str, this.f86274c)) {
                return this.f86276e[i2];
            }
            i2 = this.f86279h[i2];
        }
        return null;
    }

    @Override // io.ktor.util.h
    public final String get(String str) {
        List listF = f(str);
        if (listF != null) {
            return (String) CollectionsKt.firstOrNull(listF);
        }
        return null;
    }

    public final int hashCode() {
        Set setA = a();
        return setA.hashCode() + (Boolean.hashCode(this.f86274c) * 961);
    }

    @Override // io.ktor.util.h
    public final boolean isEmpty() {
        return this.f86277f == 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StringValues(case=");
        sb.append(!this.f86274c);
        sb.append(") ");
        sb.append(a());
        return sb.toString();
    }
}
