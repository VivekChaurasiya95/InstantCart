package androidx.room;

import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.collections.builders.SetBuilder;
import kotlin.collections.x0;

/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f11827a;
    public final int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f11828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f11829d;

    public m(h hVar, int[] iArr, String[] strArr) {
        hVar.getClass();
        iArr.getClass();
        strArr.getClass();
        this.f11827a = hVar;
        this.b = iArr;
        this.f11828c = strArr;
        if (iArr.length == strArr.length) {
            this.f11829d = !(strArr.length == 0) ? x0.b(strArr[0]) : EmptySet.f87282a;
        } else {
            defpackage.e.f("Check failed.");
            throw null;
        }
    }

    public final int[] a() {
        return this.b;
    }

    public final void b(Set set) {
        Set setA;
        set.getClass();
        int[] iArr = this.b;
        int length = iArr.length;
        if (length != 0) {
            int i2 = 0;
            if (length != 1) {
                SetBuilder setBuilder = new SetBuilder();
                int length2 = iArr.length;
                int i3 = 0;
                while (i2 < length2) {
                    int i4 = i3 + 1;
                    if (set.contains(Integer.valueOf(iArr[i2]))) {
                        setBuilder.add(this.f11828c[i3]);
                    }
                    i2++;
                    i3 = i4;
                }
                setA = x0.a(setBuilder);
            } else {
                setA = set.contains(Integer.valueOf(iArr[0])) ? this.f11829d : EmptySet.f87282a;
            }
        } else {
            setA = EmptySet.f87282a;
        }
        if (setA.isEmpty()) {
            return;
        }
        this.f11827a.b(setA);
    }
}
