package in.swiggy.android.feature.diagnostics.filestorage.items;

import androidx.databinding.ObservableInt;
import in.swiggy.android.mvvm.e;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.e0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends a {
    public final ArrayList A;
    public final ArrayList B;
    public final long C;
    public final boolean D;
    public boolean E;
    public final ObservableInt F;
    public final String G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i2, File file, e eVar, ArrayList arrayList) {
        super(i2, file);
        eVar.getClass();
        arrayList.getClass();
        this.A = arrayList;
        this.B = new ArrayList();
        File[] fileArrListFiles = file.listFiles();
        int i3 = 1;
        this.D = Intrinsics.e(fileArrListFiles != null ? Boolean.valueOf(!(fileArrListFiles.length == 0)) : null, Boolean.TRUE);
        this.E = true;
        this.F = new ObservableInt(0);
        File[] fileArrListFiles2 = file.listFiles();
        long jJ4 = 0;
        if (fileArrListFiles2 != null) {
            for (File file2 : fileArrListFiles2) {
                a bVar = file2.isDirectory() ? new b(i2 + 1, file2, eVar, this.A) : new a(i2 + 1, file2);
                jJ4 += bVar.j4();
                eVar.j(bVar);
                this.B.add(bVar);
            }
        }
        ArrayList arrayList2 = this.B;
        if (arrayList2.size() > 1) {
            e0.t(arrayList2, new in.swiggy.android.feature.address.a(i3));
        }
        this.C = jJ4;
        this.G = l4(this);
    }

    public static String l4(a aVar) {
        if (!(aVar instanceof b)) {
            return aVar.i4();
        }
        String strH4 = aVar.h4();
        Iterator it = ((b) aVar).B.iterator();
        while (it.hasNext()) {
            strH4 = com.airbnb.lottie.compose.a.l(strH4, l4((a) it.next()));
        }
        return strH4;
    }

    @Override // in.swiggy.android.feature.diagnostics.filestorage.items.a
    public final String i4() {
        return this.G;
    }

    @Override // in.swiggy.android.feature.diagnostics.filestorage.items.a
    public final long j4() {
        return this.C;
    }

    public final void m4() {
        ArrayList arrayList = this.A;
        int iIndexOf = arrayList.indexOf(this);
        if (this.E) {
            arrayList.addAll(iIndexOf + 1, this.B);
        } else {
            n4(this);
        }
        boolean z = this.E;
        this.E = !z;
        this.F.f(!z ? 0 : 180);
    }

    public final void n4(a aVar) {
        boolean z = aVar instanceof b;
        ArrayList arrayList = this.A;
        if (!z) {
            u.i(arrayList).remove(aVar);
            return;
        }
        Iterator it = ((b) aVar).B.iterator();
        while (it.hasNext()) {
            n4((a) it.next());
        }
        if (aVar != this) {
            arrayList.remove(aVar);
        }
    }
}
