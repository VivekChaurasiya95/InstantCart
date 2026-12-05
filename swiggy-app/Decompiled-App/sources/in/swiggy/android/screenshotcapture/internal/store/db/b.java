package in.swiggy.android.screenshotcapture.internal.store.db;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63193a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f63194c;

    public /* synthetic */ b(String str, List list, int i2) {
        this.f63193a = i2;
        this.b = str;
        this.f63194c = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        int i2 = this.f63193a;
        int i3 = 1;
        List<Integer> list = this.f63194c;
        String str = this.b;
        androidx.sqlite.a aVar = (androidx.sqlite.a) obj;
        switch (i2) {
            case 0:
                aVar.getClass();
                androidx.sqlite.c cVarU1 = aVar.u1(str);
                try {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        cVarU1.y(i3, (String) it.next());
                        i3++;
                    }
                    cVarU1.s1();
                    return Unit.f87273a;
                } finally {
                    cVarU1.close();
                }
            case 1:
                aVar.getClass();
                androidx.sqlite.c cVarU2 = aVar.u1(str);
                try {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        cVarU2.y(i3, (String) it2.next());
                        i3++;
                    }
                    cVarU2.s1();
                    return Integer.valueOf(androidx.room.util.a.c(aVar));
                } finally {
                    cVarU2.close();
                }
            case 2:
                aVar.getClass();
                androidx.sqlite.c cVarU3 = aVar.u1(str);
                try {
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        cVarU3.y(i3, (String) it3.next());
                        i3++;
                    }
                    cVarU3.s1();
                    return Integer.valueOf(androidx.room.util.a.c(aVar));
                } finally {
                    cVarU3.close();
                }
            case 3:
                aVar.getClass();
                androidx.sqlite.c cVarU4 = aVar.u1(str);
                try {
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        cVarU4.y(i3, (String) it4.next());
                        i3++;
                    }
                    cVarU4.s1();
                    return Integer.valueOf(androidx.room.util.a.c(aVar));
                } finally {
                    cVarU4.close();
                }
            case 4:
                aVar.getClass();
                androidx.sqlite.c cVarU5 = aVar.u1(str);
                try {
                    Iterator it5 = list.iterator();
                    while (it5.hasNext()) {
                        cVarU5.b(i3, ((Number) it5.next()).intValue());
                        i3++;
                    }
                    cVarU5.s1();
                    return Integer.valueOf(androidx.room.util.a.c(aVar));
                } finally {
                    cVarU5.close();
                }
            case 5:
                aVar.getClass();
                androidx.sqlite.c cVarU6 = aVar.u1(str);
                try {
                    if (list == null) {
                        cVarU6.i(1);
                    } else {
                        for (Integer num : list) {
                            if (num == null) {
                                cVarU6.i(i3);
                            } else {
                                cVarU6.b(i3, num.intValue());
                            }
                            i3++;
                        }
                    }
                    cVarU6.s1();
                    int iC = androidx.room.util.a.c(aVar);
                    cVarU6.close();
                    return Integer.valueOf(iC);
                } catch (Throwable th) {
                    cVarU6.close();
                    throw th;
                }
            default:
                aVar.getClass();
                androidx.sqlite.c cVarU7 = aVar.u1(str);
                try {
                    if (list == null) {
                        cVarU7.i(1);
                    } else {
                        for (Integer num2 : list) {
                            if (num2 == null) {
                                cVarU7.i(i3);
                            } else {
                                cVarU7.b(i3, num2.intValue());
                            }
                            i3++;
                        }
                    }
                    cVarU7.s1();
                    int iC2 = androidx.room.util.a.c(aVar);
                    cVarU7.close();
                    return Integer.valueOf(iC2);
                } catch (Throwable th2) {
                    cVarU7.close();
                    throw th2;
                }
        }
    }
}
