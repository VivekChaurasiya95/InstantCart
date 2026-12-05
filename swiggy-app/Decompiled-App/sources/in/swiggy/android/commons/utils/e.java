package in.swiggy.android.commons.utils;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes.dex */
public final class e implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f31961a = new e();
    public static final kotlinx.coroutines.android.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final kotlinx.coroutines.scheduling.d f31962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final kotlinx.coroutines.scheduling.e f31963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final kotlinx.coroutines.android.d f31964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Lazy f31965f;

    static {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
        b = dVar;
        f31962c = kotlinx.coroutines.scheduling.d.f88225a;
        f31963d = o0.f88175a;
        f31964e = dVar;
        f31965f = LazyKt.lazy(new in.swiggy.android.cappingsdk.periodic.module.b(19));
    }

    @Override // in.swiggy.android.commons.utils.s
    public final kotlinx.coroutines.b0 L1() {
        return (kotlinx.coroutines.b0) f31965f.getF87262a();
    }

    @Override // in.swiggy.android.commons.utils.s
    public final kotlinx.coroutines.z R0() {
        return f31962c;
    }

    @Override // in.swiggy.android.commons.utils.s
    public final kotlinx.coroutines.z Z2() {
        return f31964e;
    }

    @Override // in.swiggy.android.commons.utils.s
    public final kotlinx.coroutines.z getDefault() {
        return f31963d;
    }

    @Override // in.swiggy.android.commons.utils.s
    public final kotlinx.coroutines.z w2() {
        return b;
    }
}
