package kotlin.jvm.internal;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: loaded from: classes3.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f87457a;

    static {
        r rVar = null;
        try {
            rVar = (r) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (rVar == null) {
            rVar = new r();
        }
        f87457a = rVar;
    }

    public static f a(Class cls) {
        f87457a.getClass();
        return new f(cls);
    }

    public static a0 b(a0 a0Var) {
        f87457a.getClass();
        return new a0(a0Var.f87432a, a0Var.b, a0Var.f87433c, a0Var.f87434d | 2);
    }

    public static a0 c(Class cls) {
        f fVarA = a(cls);
        List list = Collections.EMPTY_LIST;
        f87457a.getClass();
        return r.b(fVarA, list, false);
    }

    public static a0 d(Class cls, KTypeProjection kTypeProjection) {
        f fVarA = a(cls);
        List listSingletonList = Collections.singletonList(kTypeProjection);
        f87457a.getClass();
        return r.b(fVarA, listSingletonList, false);
    }

    public static a0 e(Class cls, KTypeProjection kTypeProjection, KTypeProjection kTypeProjection2) {
        f fVarA = a(cls);
        List listAsList = Arrays.asList(kTypeProjection, kTypeProjection2);
        f87457a.getClass();
        return r.b(fVarA, listAsList, false);
    }

    public static a0 f(Class cls, KTypeProjection... kTypeProjectionArr) {
        f fVarA = a(cls);
        List listS = kotlin.collections.x.S(kTypeProjectionArr);
        f87457a.getClass();
        return r.b(fVarA, listS, false);
    }
}
