package in.swiggy.swiggy.mxn_kit.common;

import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import java.util.ArrayList;
import kotlin.collections.f0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f85369a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f85370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f85371d;

    public a(GridLayout gridLayout, int i2, int i3, in.swiggy.android.commons.utils.contextservice.c cVar) {
        gridLayout.getClass();
        cVar.getClass();
        this.f85369a = i2;
        this.b = i3;
        this.f85370c = cVar;
        this.f85371d = gridLayout.getItemOrdering() == GridItemOrdering.ROW_WISE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ArrayList a(ArrayList arrayList, int i2, int i3) {
        int i4;
        in.swiggy.android.commons.utils.contextservice.c cVar;
        ArrayList arrayList2 = new ArrayList();
        if (this.f85371d && (i4 = this.f85369a) != 1) {
            int i5 = this.b;
            if (i4 > 1 || i5 > 1) {
                int i6 = i4 * i5;
                in.swiggy.android.widget.commons.d[] dVarArr = new in.swiggy.android.widget.commons.d[i6];
                int i7 = 0;
                while (true) {
                    cVar = this.f85370c;
                    if (i7 >= i6) {
                        break;
                    }
                    dVarArr[i7] = new e(i3, i2, cVar);
                    i7++;
                }
                int size = i6 - arrayList.size();
                if (size > 0) {
                    for (int i8 = 0; i8 < size; i8++) {
                        arrayList.add(new e(i3, i2, cVar));
                    }
                }
                int i9 = 0;
                for (int i10 = 0; i10 < i4; i10++) {
                    for (int i11 = 0; i11 < i5; i11++) {
                        dVarArr[(i11 * i4) + i10] = arrayList.get(i9);
                        i9++;
                    }
                }
                f0.v(arrayList2, dVarArr);
                return arrayList2;
            }
        }
        arrayList2.addAll(arrayList);
        return arrayList2;
    }
}
