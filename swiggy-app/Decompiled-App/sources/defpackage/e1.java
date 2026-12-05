package defpackage;

import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;

/* JADX INFO: loaded from: classes3.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EmptyList f27412a = EmptyList.f87280a;

    public static void a() {
        try {
            f27412a.getClass();
            i0.f87341a.getClass();
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
        }
    }
}
