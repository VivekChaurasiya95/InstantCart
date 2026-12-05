package androidx.compose.runtime;

import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f6610a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f6612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.collection.b0 f6613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f6614f;

    public m0(int i2, ArrayList arrayList) {
        this.f6610a = arrayList;
        this.b = i2;
        if (i2 < 0) {
            s1.a("Invalid start index");
        }
        this.f6612d = new ArrayList();
        androidx.collection.b0 b0Var = new androidx.collection.b0();
        int size = arrayList.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            androidx.compose.runtime.composer.gapbuffer.e eVar = (androidx.compose.runtime.composer.gapbuffer.e) this.f6610a.get(i4);
            int i5 = eVar.f6381c;
            int i6 = eVar.f6382d;
            b0Var.i(i5, new androidx.compose.runtime.composer.a(i4, i3, i6));
            i3 += i6;
        }
        this.f6613e = b0Var;
        this.f6614f = LazyKt.lazy(new l0(this, 0));
    }

    public final boolean a(int i2, int i3) {
        androidx.compose.runtime.composer.a aVar;
        int i4;
        int i5;
        androidx.collection.b0 b0Var = this.f6613e;
        androidx.compose.runtime.composer.a aVar2 = (androidx.compose.runtime.composer.a) b0Var.b(i2);
        if (aVar2 == null) {
            return false;
        }
        int i6 = aVar2.b;
        int i7 = i3 - aVar2.f6314c;
        aVar2.f6314c = i3;
        if (i7 == 0) {
            return true;
        }
        Object[] objArr = b0Var.f2179c;
        long[] jArr = b0Var.f2178a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i8 = 0;
        while (true) {
            long j2 = jArr[i8];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i9 = 8 - ((~(i8 - length)) >>> 31);
                for (int i10 = 0; i10 < i9; i10++) {
                    if ((255 & j2) < 128 && (i4 = (aVar = (androidx.compose.runtime.composer.a) objArr[(i8 << 3) + i10]).b) >= i6 && aVar != aVar2 && (i5 = i4 + i7) >= 0) {
                        aVar.b = i5;
                    }
                    j2 >>= 8;
                }
                if (i9 != 8) {
                    return true;
                }
            }
            if (i8 == length) {
                return true;
            }
            i8++;
        }
    }
}
