package in.swiggy.swiggylytics.core.metadata;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85601a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f85602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f85603d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f85604e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f85605f;

    public /* synthetic */ b(String str, int i2, int i3, long j2, List list, int i4) {
        this.f85601a = i4;
        this.b = str;
        this.f85602c = i2;
        this.f85603d = i3;
        this.f85604e = j2;
        this.f85605f = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        int i2 = this.f85601a;
        int i3 = 4;
        List list = this.f85605f;
        long j2 = this.f85604e;
        int i4 = this.f85603d;
        int i5 = this.f85602c;
        String str = this.b;
        androidx.sqlite.a aVar = (androidx.sqlite.a) obj;
        switch (i2) {
            case 0:
                aVar.getClass();
                androidx.sqlite.c cVarU1 = aVar.u1(str);
                try {
                    cVarU1.b(1, i5);
                    cVarU1.b(2, i4);
                    cVarU1.b(3, j2);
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
                    cVarU2.b(1, i5);
                    cVarU2.b(2, i4);
                    cVarU2.b(3, j2);
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        cVarU2.y(i3, (String) it2.next());
                        i3++;
                    }
                    cVarU2.s1();
                    return Unit.f87273a;
                } finally {
                    cVarU2.close();
                }
            default:
                aVar.getClass();
                androidx.sqlite.c cVarU3 = aVar.u1(str);
                try {
                    cVarU3.b(1, i5);
                    cVarU3.b(2, i4);
                    cVarU3.b(3, j2);
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        cVarU3.y(i3, (String) it3.next());
                        i3++;
                    }
                    cVarU3.s1();
                    return Unit.f87273a;
                } finally {
                    cVarU3.close();
                }
        }
    }
}
