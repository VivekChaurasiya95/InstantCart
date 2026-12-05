package io.ktor.http.cio;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.u;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends io.ktor.utils.io.pool.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f86169f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i2, int i3) {
        super(i2);
        this.f86169f = i3;
    }

    @Override // io.ktor.utils.io.pool.b
    public Object a(Object obj) {
        switch (this.f86169f) {
            case 0:
                b bVar = (b) obj;
                ArrayList arrayList = bVar.f86165a;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    e.f86170a.k1((int[]) it.next());
                }
                arrayList.clear();
                return bVar;
            case 1:
                int[] iArr = (int[]) obj;
                u.m(-1, 0, 6, iArr);
                return iArr;
            default:
                return obj;
        }
    }

    @Override // io.ktor.utils.io.pool.b
    public final Object d() {
        switch (this.f86169f) {
            case 0:
                b bVar = new b();
                bVar.f86165a = new ArrayList();
                return bVar;
            case 1:
                int[] iArr = new int[768];
                for (int i2 = 0; i2 < 768; i2++) {
                    iArr[i2] = -1;
                }
                return iArr;
            case 2:
                return new char[Barcode.FORMAT_PDF417];
            default:
                return new byte[4096];
        }
    }
}
