package in.swiggy.android.web.tejas.filedownload;

import in.swiggy.android.commons.utils.p;
import in.swiggy.android.track.v4.service.a0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ a f68618a = new a();
    public static final Lazy b;

    static {
        a0 a0Var = new a0(15);
        Lazy lazy = p.f32020a;
        b = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) a0Var);
    }
}
