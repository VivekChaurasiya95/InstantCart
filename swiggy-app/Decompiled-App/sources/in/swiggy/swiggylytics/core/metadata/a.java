package in.swiggy.swiggylytics.core.metadata;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85598a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f85599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f85600d;

    public /* synthetic */ a(int i2, long j2, String str, List list) {
        this.f85598a = i2;
        this.b = str;
        this.f85599c = j2;
        this.f85600d = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        int i2 = this.f85598a;
        int i3 = 2;
        List list = this.f85600d;
        long j2 = this.f85599c;
        String str = this.b;
        androidx.sqlite.a aVar = (androidx.sqlite.a) obj;
        switch (i2) {
            case 0:
                aVar.getClass();
                androidx.sqlite.c cVarU1 = aVar.u1(str);
                try {
                    cVarU1.b(1, j2);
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
                    cVarU2.b(1, j2);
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
                    cVarU3.b(1, j2);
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
