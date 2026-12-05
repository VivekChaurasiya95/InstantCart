package com.airbnb.lottie.compose;

import android.content.Context;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import com.google.firebase.sessions.settings.RemoteSettings;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.d0;
import org.apache.commons.io.IOUtils;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$rememberLottieComposition$3", f = "rememberLottieComposition.kt", l = {93, 95}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {1, 9, 0})
final class RememberLottieCompositionKt$rememberLottieComposition$3 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f14229a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.c f14231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f14232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f14233f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f14234g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h1 f14235h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RememberLottieCompositionKt$rememberLottieComposition$3(kotlin.jvm.functions.c cVar, Context context, s sVar, String str, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f14231d = cVar;
        this.f14232e = context;
        this.f14233f = sVar;
        this.f14234g = str;
        this.f14235h = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RememberLottieCompositionKt$rememberLottieComposition$3(this.f14231d, this.f14232e, this.f14233f, this.f14234g, this.f14235h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RememberLottieCompositionKt$rememberLottieComposition$3) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0042 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0044  */
    /* JADX WARN: Code duplicated, block: B:23:0x0067 A[PHI: r0 r6
  0x0067: PHI (r0v20 int) = (r0v22 int), (r0v23 int) binds: [B:22:0x0065, B:17:0x0042] A[DONT_GENERATE, DONT_INLINE]
  0x0067: PHI (r6v4 java.lang.Throwable) = (r6v6 java.lang.Throwable), (r6v7 java.lang.Throwable) binds: [B:22:0x0065, B:17:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    /* JADX WARN: Code duplicated, block: B:36:0x0092  */
    /* JADX WARN: Code duplicated, block: B:37:0x0094 A[Catch: all -> 0x0019, TryCatch #1 {all -> 0x0019, blocks: (B:7:0x0012, B:51:0x00c9, B:52:0x00d3, B:55:0x00e5, B:24:0x006a, B:26:0x0074, B:29:0x007b, B:34:0x008a, B:41:0x00a3, B:48:0x00b9, B:44:0x00ae, B:47:0x00b5, B:37:0x0094, B:40:0x009c, B:32:0x0082, B:58:0x00f3, B:62:0x00fb, B:53:0x00d4, B:57:0x00e7), top: B:83:0x0012, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x009c A[Catch: all -> 0x0019, TryCatch #1 {all -> 0x0019, blocks: (B:7:0x0012, B:51:0x00c9, B:52:0x00d3, B:55:0x00e5, B:24:0x006a, B:26:0x0074, B:29:0x007b, B:34:0x008a, B:41:0x00a3, B:48:0x00b9, B:44:0x00ae, B:47:0x00b5, B:37:0x0094, B:40:0x009c, B:32:0x0082, B:58:0x00f3, B:62:0x00fb, B:53:0x00d4, B:57:0x00e7), top: B:83:0x0012, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x012e A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:73:0x0130 A[Catch: all -> 0x013e, TRY_ENTER, TRY_LEAVE, TryCatch #2 {, blocks: (B:69:0x0120, B:73:0x0130), top: B:85:0x0120 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0120 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
    
        if (r7 == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0065, code lost:
    
        if (((java.lang.Boolean) r7).booleanValue() != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c6, code lost:
    
        if (r7 == r1) goto L50;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00c6 -> B:51:0x00c9). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i2;
        Throwable th;
        int i3;
        l lVar;
        Throwable th2;
        String strConcat;
        String strConcat2;
        String strConcat3;
        Object objE;
        Object obj2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = this.f14230c;
        if (i4 == 0) {
            kotlin.l.b(obj);
            i2 = 0;
            th = null;
            if (!((l) this.f14235h.getValue()).f()) {
                if (i2 != 0) {
                    kotlin.jvm.functions.c cVar = this.f14231d;
                    Integer num = new Integer(i2);
                    th.getClass();
                    this.f14229a = th;
                    this.b = i2;
                    this.f14230c = 1;
                    ((RememberLottieCompositionKt$rememberLottieComposition$1) cVar).invoke(num, th, this);
                    obj2 = Boolean.FALSE;
                } else {
                    Throwable th3 = th;
                    i3 = i2;
                    th2 = th3;
                    Context context = this.f14232e;
                    s sVar = this.f14233f;
                    strConcat = this.f14234g;
                    if (strConcat != null || StringsKt.T(strConcat)) {
                        strConcat = null;
                    } else if (!StringsKt.N(strConcat, IOUtils.DIR_SEPARATOR_UNIX)) {
                        strConcat = strConcat.concat(RemoteSettings.FORWARD_SLASH_STRING);
                    }
                    if (StringsKt.T("fonts/")) {
                        strConcat2 = null;
                    } else {
                        strConcat2 = StringsKt.N("fonts/", IOUtils.DIR_SEPARATOR_UNIX) ? "fonts/" : "fonts/".concat(RemoteSettings.FORWARD_SLASH_STRING);
                    }
                    strConcat3 = ".ttf";
                    if (!StringsKt.T(".ttf") && !x.x(".ttf", CLConstants.DOT_SALT_DELIMETER, false)) {
                        strConcat3 = CLConstants.DOT_SALT_DELIMETER.concat(".ttf");
                    }
                    this.f14229a = th2;
                    this.b = i3;
                    this.f14230c = 2;
                    objE = c.e(context, sVar, strConcat, strConcat2, strConcat3, "__LottieInternalDefaultCacheKey__", this);
                }
                return coroutineSingletons;
            }
            if (!((Boolean) ((l) this.f14235h.getValue()).f14255d.getValue()).booleanValue() && th != null) {
                lVar = (l) this.f14235h.getValue();
                synchronized (lVar) {
                    if (((Boolean) lVar.f14255d.getValue()).booleanValue()) {
                        ((w2) lVar.f14254c).setValue(th);
                        lVar.f14253a.i0(th);
                    }
                }
            }
            return Unit.f87273a;
        }
        if (i4 == 1) {
            i2 = this.b;
            th = this.f14229a;
            kotlin.l.b(obj);
            obj2 = obj;
        } else {
            if (i4 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i3 = this.b;
            th2 = this.f14229a;
            try {
                kotlin.l.b(obj);
                objE = obj;
            } catch (Throwable th4) {
                int i5 = i3;
                th = th4;
                i2 = i5 + 1;
            }
        }
        com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) objE;
        l lVar2 = (l) this.f14235h.getValue();
        synchronized (lVar2) {
        }
        jVar.getClass();
        if (!((Boolean) lVar2.f14255d.getValue()).booleanValue()) {
            ((w2) lVar2.b).setValue(jVar);
            lVar2.f14253a.W(jVar);
        }
        int i6 = i3;
        th = th2;
        i2 = i6;
        if (!((l) this.f14235h.getValue()).f()) {
            if (i2 != 0) {
                kotlin.jvm.functions.c cVar2 = this.f14231d;
                Integer num2 = new Integer(i2);
                th.getClass();
                this.f14229a = th;
                this.b = i2;
                this.f14230c = 1;
                ((RememberLottieCompositionKt$rememberLottieComposition$1) cVar2).invoke(num2, th, this);
                obj2 = Boolean.FALSE;
            } else {
                Throwable th5 = th;
                i3 = i2;
                th2 = th5;
                Context context2 = this.f14232e;
                s sVar2 = this.f14233f;
                strConcat = this.f14234g;
                if (strConcat != null) {
                    strConcat = null;
                } else {
                    strConcat = null;
                }
                if (StringsKt.T("fonts/")) {
                    strConcat2 = StringsKt.N("fonts/", IOUtils.DIR_SEPARATOR_UNIX) ? "fonts/" : "fonts/".concat(RemoteSettings.FORWARD_SLASH_STRING);
                } else {
                    strConcat2 = null;
                }
                strConcat3 = ".ttf";
                if (!StringsKt.T(".ttf")) {
                    strConcat3 = CLConstants.DOT_SALT_DELIMETER.concat(".ttf");
                }
                this.f14229a = th2;
                this.b = i3;
                this.f14230c = 2;
                objE = c.e(context2, sVar2, strConcat, strConcat2, strConcat3, "__LottieInternalDefaultCacheKey__", this);
            }
            return coroutineSingletons;
        }
        if (!((Boolean) ((l) this.f14235h.getValue()).f14255d.getValue()).booleanValue()) {
            lVar = (l) this.f14235h.getValue();
            synchronized (lVar) {
                if (((Boolean) lVar.f14255d.getValue()).booleanValue()) {
                    ((w2) lVar.f14254c).setValue(th);
                    lVar.f14253a.i0(th);
                }
            }
        }
        return Unit.f87273a;
    }
}
