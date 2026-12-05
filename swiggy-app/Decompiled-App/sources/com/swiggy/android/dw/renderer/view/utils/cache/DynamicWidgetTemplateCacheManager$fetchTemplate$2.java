package com.swiggy.android.dw.renderer.view.utils.cache;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.e;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.s;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes4.dex */
@c(c = "com.swiggy.android.dw.renderer.view.utils.cache.DynamicWidgetTemplateCacheManager$fetchTemplate$2", f = "DynamicWidgetTemplateCacheManager.kt", l = {PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, 55, 64}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lkotlin/Result;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lkotlin/Result;"}, k = 3, mv = {2, 2, 0})
final class DynamicWidgetTemplateCacheManager$fetchTemplate$2 extends SuspendLambda implements Function2<d0, d<? super Result<? extends String>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.sync.a f25815a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f25816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f25819f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function2 f25820g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicWidgetTemplateCacheManager$fetchTemplate$2(String str, Function2 function2, d dVar) {
        super(2, dVar);
        this.f25819f = str;
        this.f25820g = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new DynamicWidgetTemplateCacheManager$fetchTemplate$2(this.f25819f, this.f25820g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DynamicWidgetTemplateCacheManager$fetchTemplate$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00de A[Catch: all -> 0x001d, Exception -> 0x0020, TryCatch #1 {Exception -> 0x0020, blocks: (B:8:0x0018, B:51:0x00cf, B:55:0x00da, B:57:0x00de, B:58:0x00e3), top: B:75:0x0018 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.swiggy.android.dw.renderer.view.utils.cache.DynamicWidgetTemplateCacheManager$fetchTemplate$2, java.lang.Object, kotlin.coroutines.d] */
    /* JADX WARN: Type inference failed for: r10v1, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r10v4 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        kotlinx.coroutines.sync.a aVar;
        int i2;
        Function2 function2;
        Throwable th;
        Exception e2;
        kotlinx.coroutines.sync.a aVar2;
        s sVar;
        kotlinx.coroutines.sync.a aVar3;
        Object obj2;
        Object obj3;
        String str2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f25818e;
        try {
            try {
                if (i3 == 0) {
                    l.b(obj);
                    ConcurrentHashMap concurrentHashMap = a.b;
                    str = this.f25819f;
                    String str3 = (String) concurrentHashMap.get(str);
                    if (str3 != null) {
                        return new Result(str3);
                    }
                    aVar = a.f25823d;
                    this.f25815a = aVar;
                    this.b = str;
                    Function2 function3 = this.f25820g;
                    this.f25816c = function3;
                    i2 = 0;
                    this.f25817d = 0;
                    this.f25818e = 1;
                    if (aVar.a(this) != coroutineSingletons) {
                        function2 = function3;
                    }
                    return coroutineSingletons;
                }
                if (i3 != 1) {
                    if (i3 == 2) {
                        aVar3 = this.f25815a;
                        l.b(obj);
                        aVar3.e(null);
                        return obj;
                    }
                    if (i3 != 3) {
                        e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    sVar = (s) this.f25816c;
                    str = this.b;
                    aVar2 = this.f25815a;
                    try {
                        try {
                            l.b(obj);
                            obj2 = ((Result) obj).f87264a;
                            if (obj2 instanceof Result.Failure) {
                                obj3 = null;
                            } else {
                                obj3 = obj2;
                            }
                            str2 = (String) obj3;
                            if (str2 != null) {
                                a.b.put(str, str2);
                            }
                            ((t) sVar).W(new Result(obj2));
                            a.f25822c.remove(str);
                        } catch (Exception e3) {
                            e2 = e3;
                            k kVar = Result.b;
                            Result.Failure failure = new Result.Failure(e2);
                            ((t) sVar).W(new Result(failure));
                            a.f25822c.remove(str);
                            obj2 = failure;
                        }
                        Result result = new Result(obj2);
                        aVar2.e(null);
                        return result;
                    } catch (Throwable th2) {
                        th = th2;
                        a.f25822c.remove(str);
                        throw th;
                    }
                }
                int i4 = this.f25817d;
                function2 = (Function2) this.f25816c;
                String str4 = this.b;
                kotlinx.coroutines.sync.a aVar4 = this.f25815a;
                l.b(obj);
                aVar = aVar4;
                i2 = i4;
                str = str4;
                String str5 = (String) a.b.get(str);
                if (str5 != null) {
                    Result result2 = new Result(str5);
                    aVar.e(null);
                    return result2;
                }
                ConcurrentHashMap concurrentHashMap2 = a.f25822c;
                s sVar2 = (s) concurrentHashMap2.get(str);
                if (sVar2 != null) {
                    this.f25815a = aVar;
                    this.b = null;
                    this.f25816c = null;
                    this.f25817d = i2;
                    this.f25818e = 2;
                    Object objW = ((t) sVar2).w(this);
                    if (objW != coroutineSingletons) {
                        kotlinx.coroutines.sync.a aVar5 = aVar;
                        obj = objW;
                        aVar3 = aVar5;
                        aVar3.e(null);
                        return obj;
                    }
                } else {
                    t tVar = new t();
                    concurrentHashMap2.put(str, tVar);
                    try {
                        this.f25815a = aVar;
                        this.b = str;
                        this.f25816c = tVar;
                        this.f25817d = i2;
                        this.f25818e = 3;
                        Object objInvoke = function2.invoke(str, this);
                        if (objInvoke != coroutineSingletons) {
                            kotlinx.coroutines.sync.a aVar6 = aVar;
                            obj = objInvoke;
                            aVar2 = aVar6;
                            sVar = tVar;
                            obj2 = ((Result) obj).f87264a;
                            if (obj2 instanceof Result.Failure) {
                                obj3 = null;
                            } else {
                                obj3 = obj2;
                            }
                            str2 = (String) obj3;
                            if (str2 != null) {
                                a.b.put(str, str2);
                            }
                            ((t) sVar).W(new Result(obj2));
                            a.f25822c.remove(str);
                            Result result3 = new Result(obj2);
                            aVar2.e(null);
                            return result3;
                        }
                    } catch (Exception e4) {
                        kotlinx.coroutines.sync.a aVar7 = aVar;
                        e2 = e4;
                        aVar2 = aVar7;
                        sVar = tVar;
                        k kVar2 = Result.b;
                        Result.Failure failure2 = new Result.Failure(e2);
                        ((t) sVar).W(new Result(failure2));
                        a.f25822c.remove(str);
                        obj2 = failure2;
                    } catch (Throwable th3) {
                        th = th3;
                        a.f25822c.remove(str);
                        throw th;
                    }
                }
                return coroutineSingletons;
            } catch (Throwable th4) {
                kotlinx.coroutines.sync.a aVar8 = aVar;
                th = th4;
                this = aVar8;
                this.e(null);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }
}
