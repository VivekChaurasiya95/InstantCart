package kotlin.internal;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes3.dex */
public class b {
    public void a(Throwable th, Throwable th2) {
        th.getClass();
        th2.getClass();
        Method method = a.b;
        if (method != null) {
            method.invoke(th, th2);
        }
    }

    public List b(Throwable th) {
        Object objInvoke;
        th.getClass();
        Method method = a.f87385c;
        if (method == null || (objInvoke = method.invoke(th, null)) == null) {
            return EmptyList.f87280a;
        }
        List listAsList = Arrays.asList((Throwable[]) objInvoke);
        listAsList.getClass();
        return listAsList;
    }
}
