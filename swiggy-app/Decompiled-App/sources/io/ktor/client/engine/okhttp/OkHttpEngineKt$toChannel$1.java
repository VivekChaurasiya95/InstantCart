package io.ktor.client.engine.okhttp;

import com.google.android.gms.ads.internal.client.r;
import in.swiggy.android.widget.grid.dish.first.compose.factory.j;
import io.ktor.utils.io.o;
import io.ktor.utils.io.w;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.l;
import kotlinx.coroutines.n;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.engine.okhttp.OkHttpEngineKt$toChannel$1", f = "OkHttpEngine.kt", l = {171, 180}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lio/ktor/utils/io/w;", "", "<anonymous>", "(Lio/ktor/utils/io/w;)V"}, k = 3, mv = {2, 3, 0})
final class OkHttpEngineKt$toChannel$1 extends SuspendLambda implements Function2<w, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Closeable f85856a;
    public CoroutineContext b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r f85857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BufferedSource f85858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Ref$IntRef f85859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f85860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f85861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f85862h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f85863i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ BufferedSource f85864j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ CoroutineContext f85865k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ r f85866l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OkHttpEngineKt$toChannel$1(BufferedSource bufferedSource, CoroutineContext coroutineContext, r rVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f85864j = bufferedSource;
        this.f85865k = coroutineContext;
        this.f85866l = rVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        OkHttpEngineKt$toChannel$1 okHttpEngineKt$toChannel$1 = new OkHttpEngineKt$toChannel$1(this.f85864j, this.f85865k, this.f85866l, dVar);
        okHttpEngineKt$toChannel$1.f85863i = obj;
        return okHttpEngineKt$toChannel$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OkHttpEngineKt$toChannel$1) create((w) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a7, code lost:
    
        if (r13.a(r16) == r2) goto L31;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00a7 -> B:8:0x0024). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        Closeable closeable;
        int i2;
        CoroutineContext coroutineContext;
        r rVar;
        BufferedSource bufferedSource;
        Closeable closeable2;
        Ref$IntRef ref$IntRef;
        int i3;
        int i4;
        int i5;
        w wVar = (w) this.f85863i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i6 = this.f85862h;
        Throwable th2 = null;
        try {
            try {
                if (i6 == 0) {
                    l.b(obj);
                    BufferedSource bufferedSource2 = this.f85864j;
                    Ref$IntRef ref$IntRef2 = new Ref$IntRef();
                    i2 = 0;
                    coroutineContext = this.f85865k;
                    rVar = this.f85866l;
                    bufferedSource = bufferedSource2;
                    closeable2 = bufferedSource;
                    ref$IntRef = ref$IntRef2;
                    i3 = 0;
                    if (!bufferedSource.isOpen() && n.t(coroutineContext) && ref$IntRef.f87427a >= 0) {
                        o oVar = wVar.f86425a;
                        j jVar = new j(ref$IntRef, bufferedSource, rVar, coroutineContext, 13);
                        this.f85863i = wVar;
                        this.f85856a = closeable2;
                        this.b = coroutineContext;
                        this.f85857c = rVar;
                        this.f85858d = bufferedSource;
                        this.f85859e = ref$IntRef;
                        this.f85860f = i3;
                        this.f85861g = i2;
                        this.f85862h = 1;
                        if (io.ktor.utils.io.n.c(oVar, jVar, this) != coroutineSingletons) {
                            i4 = i3;
                            i5 = i2;
                            closeable = closeable2;
                            o oVar2 = wVar.f86425a;
                            this.f85863i = wVar;
                            this.f85856a = closeable;
                            this.b = coroutineContext;
                            this.f85857c = rVar;
                            this.f85858d = bufferedSource;
                            this.f85859e = ref$IntRef;
                            this.f85860f = i4;
                            this.f85861g = i5;
                            this.f85862h = 2;
                        }
                        return coroutineSingletons;
                    }
                    if (closeable2 != null) {
                        try {
                            closeable2.close();
                        } catch (Throwable th3) {
                            th2 = th3;
                        }
                    }
                    if (th2 == null) {
                        return Unit.f87273a;
                    }
                    throw th2;
                }
                if (i6 == 1) {
                    i5 = this.f85861g;
                    i4 = this.f85860f;
                    ref$IntRef = this.f85859e;
                    bufferedSource = this.f85858d;
                    rVar = this.f85857c;
                    coroutineContext = this.b;
                    closeable = this.f85856a;
                    l.b(obj);
                    o oVar3 = wVar.f86425a;
                    this.f85863i = wVar;
                    this.f85856a = closeable;
                    this.b = coroutineContext;
                    this.f85857c = rVar;
                    this.f85858d = bufferedSource;
                    this.f85859e = ref$IntRef;
                    this.f85860f = i4;
                    this.f85861g = i5;
                    this.f85862h = 2;
                } else {
                    if (i6 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i5 = this.f85861g;
                    i4 = this.f85860f;
                    ref$IntRef = this.f85859e;
                    bufferedSource = this.f85858d;
                    rVar = this.f85857c;
                    coroutineContext = this.b;
                    closeable = this.f85856a;
                    l.b(obj);
                }
                i2 = i5;
                i3 = i4;
                closeable2 = closeable;
                if (!bufferedSource.isOpen()) {
                }
                if (closeable2 != null) {
                    closeable2.close();
                }
            } catch (Throwable th4) {
                th = th4;
                closeable = closeable2;
                if (closeable != null) {
                    try {
                        closeable.close();
                    } catch (Throwable th5) {
                        kotlin.e.a(th, th5);
                    }
                }
                th2 = th;
            }
        } catch (Throwable th6) {
            th = th6;
        }
        if (th2 == null) {
            return Unit.f87273a;
        }
        throw th2;
    }
}
