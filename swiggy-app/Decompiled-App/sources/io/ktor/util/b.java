package io.ktor.util;

import androidx.compose.runtime.snapshots.a0;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f86245a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f86246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f86247d;

    public b(d dVar, int i2) {
        this.f86245a = i2;
        switch (i2) {
            case 1:
                this.f86247d = dVar;
                while (true) {
                    int i3 = this.b;
                    d dVar2 = this.f86247d;
                    if (i3 < dVar2.f86255e) {
                        int i4 = dVar2.f86254d[i3];
                        if (i4 < 0 || dVar2.f86252a[i4] == null) {
                            this.b = i3 + 1;
                        }
                    }
                    break;
                }
                break;
            case 2:
                this.f86247d = dVar;
                while (true) {
                    int i5 = this.b;
                    d dVar3 = this.f86247d;
                    if (i5 < dVar3.f86255e) {
                        int i6 = dVar3.f86254d[i5];
                        if (i6 < 0 || dVar3.f86252a[i6] == null) {
                            this.b = i5 + 1;
                        }
                    }
                    break;
                }
                break;
            default:
                this.f86247d = dVar;
                while (true) {
                    int i7 = this.b;
                    d dVar4 = this.f86247d;
                    if (i7 < dVar4.f86255e) {
                        int i8 = dVar4.f86254d[i7];
                        if (i8 < 0 || dVar4.f86252a[i8] == null) {
                            this.b = i7 + 1;
                        }
                    }
                    break;
                }
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.f86245a;
        d dVar = this.f86247d;
        switch (i2) {
            case 0:
                return this.b < dVar.f86255e;
            case 1:
                return this.b < dVar.f86255e;
            default:
                return this.b < dVar.f86255e;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2;
        int i3;
        int i4;
        int i5 = this.f86245a;
        Object obj = null;
        d dVar = this.f86247d;
        switch (i5) {
            case 0:
                if (!hasNext()) {
                    retrofit2.b.a();
                    return null;
                }
                int i6 = dVar.f86254d[this.b];
                String str = dVar.f86252a[i6];
                str.getClass();
                this.f86246c = str;
                Object obj2 = dVar.b[i6];
                obj2.getClass();
                a0 a0Var = new a0(dVar, str, obj2);
                this.b++;
                while (true) {
                    int i7 = this.b;
                    if (i7 < dVar.f86255e && ((i2 = dVar.f86254d[i7]) < 0 || dVar.f86252a[i2] == null)) {
                        this.b = i7 + 1;
                    }
                }
                return a0Var;
            case 1:
                if (!hasNext()) {
                    retrofit2.b.a();
                    return null;
                }
                String str2 = dVar.f86252a[dVar.f86254d[this.b]];
                str2.getClass();
                this.f86246c = str2;
                this.b++;
                while (true) {
                    int i8 = this.b;
                    if (i8 < dVar.f86255e && ((i3 = dVar.f86254d[i8]) < 0 || dVar.f86252a[i3] == null)) {
                        this.b = i8 + 1;
                    }
                }
                String str3 = this.f86246c;
                str3.getClass();
                return str3;
            default:
                if (hasNext()) {
                    int i9 = dVar.f86254d[this.b];
                    String str4 = dVar.f86252a[i9];
                    str4.getClass();
                    this.f86246c = str4;
                    obj = dVar.b[i9];
                    obj.getClass();
                    this.b++;
                    while (true) {
                        int i10 = this.b;
                        if (i10 < dVar.f86255e && ((i4 = dVar.f86254d[i10]) < 0 || dVar.f86252a[i4] == null)) {
                            this.b = i10 + 1;
                        }
                    }
                } else {
                    retrofit2.b.a();
                }
                return obj;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i2 = this.f86245a;
        d dVar = this.f86247d;
        switch (i2) {
            case 0:
                String str = this.f86246c;
                if (str == null) {
                    defpackage.e.f("next() must be called before remove()");
                } else {
                    dVar.remove(str);
                    this.f86246c = null;
                }
                break;
            case 1:
                String str2 = this.f86246c;
                if (str2 == null) {
                    defpackage.e.f("next() must be called before remove()");
                } else {
                    dVar.remove(str2);
                    this.f86246c = null;
                }
                break;
            default:
                String str3 = this.f86246c;
                if (str3 == null) {
                    defpackage.e.f("next() must be called before remove()");
                } else {
                    dVar.remove(str3);
                    this.f86246c = null;
                }
                break;
        }
    }
}
