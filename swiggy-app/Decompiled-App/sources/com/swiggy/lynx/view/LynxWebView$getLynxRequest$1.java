package com.swiggy.lynx.view;

import com.swiggy.lynx.webinterface.f;
import defpackage.e;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes5.dex */
@c(c = "com.swiggy.lynx.view.LynxWebView$getLynxRequest$1", f = "LynxWebView.kt", l = {148, 149, 150, 155}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\b\u0012\u0004\u0012\u00020\u0003`\u00040\u0000H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Larrow/typeclasses/c;", "Larrow/a;", "", "Lin/swiggy/android/widget_item_large_dinersone_restaurant/di/a;", "Larrow/core/EitherPartialOf;", "Lcom/swiggy/lynx/model/request/c;", "<anonymous>", "(Larrow/typeclasses/c;)Lcom/swiggy/lynx/model/request/c;"}, k = 3, mv = {1, 7, 1})
final class LynxWebView$getLynxRequest$1 extends RestrictedSuspendLambda implements Function2<arrow.typeclasses.c, d<? super com.swiggy.lynx.model.request.c>, Object> {
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f27008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f27010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f27011f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f27012g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxWebView$getLynxRequest$1(String str, Map map, d dVar) {
        super(2, dVar);
        this.f27011f = str;
        this.f27012g = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        LynxWebView$getLynxRequest$1 lynxWebView$getLynxRequest$1 = new LynxWebView$getLynxRequest$1(this.f27011f, this.f27012g, dVar);
        lynxWebView$getLynxRequest$1.f27010e = obj;
        return lynxWebView$getLynxRequest$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LynxWebView$getLynxRequest$1) create((arrow.typeclasses.c) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00da  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:51:0x013e A[PHI: r1 r3 r4 r13
  0x013e: PHI (r1v6 kotlinx.serialization.json.z) = (r1v5 kotlinx.serialization.json.z), (r1v14 kotlinx.serialization.json.z) binds: [B:49:0x013b, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]
  0x013e: PHI (r3v2 java.lang.Object) = (r3v1 java.lang.Object), (r3v6 java.lang.Object) binds: [B:49:0x013b, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]
  0x013e: PHI (r4v4 arrow.typeclasses.c) = (r4v3 arrow.typeclasses.c), (r4v8 arrow.typeclasses.c) binds: [B:49:0x013b, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]
  0x013e: PHI (r13v12 java.lang.String) = (r13v11 java.lang.String), (r13v16 java.lang.String) binds: [B:49:0x013b, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x0153  */
    /* JADX WARN: Code duplicated, block: B:60:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ef A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IllegalAccessException {
        arrow.typeclasses.c cVar;
        arrow.core.c aVar;
        z zVar;
        arrow.typeclasses.c cVar2;
        String str;
        l lVar;
        String strA;
        ArrayList arrayList;
        arrow.core.c bVar;
        Object objA;
        com.swiggy.lynx.plugin.d dVar;
        CoroutineSingletons coroutineSingletonsA;
        String str2;
        com.swiggy.lynx.plugin.d dVar2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f27009d;
        int i3 = 1;
        if (i2 == 0) {
            kotlin.l.b(obj);
            cVar = (arrow.typeclasses.c) this.f27010e;
            String str3 = this.f27011f;
            str3.getClass();
            try {
                aVar = new arrow.core.b(m.j(kotlinx.serialization.json.b.f88604d.e(str3)));
            } catch (SerializationException unused) {
                aVar = new arrow.core.a(new com.swiggy.lynx.exception.b(0));
            }
            this.f27010e = cVar;
            this.f27009d = 1;
            obj = cVar.a(aVar, this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            cVar = (arrow.typeclasses.c) this.f27010e;
            kotlin.l.b(obj);
        } else {
            if (i2 == 2) {
                zVar = (z) this.b;
                cVar2 = (arrow.typeclasses.c) this.f27010e;
                kotlin.l.b(obj);
                str = (String) obj;
                Set setKeySet = this.f27012g.keySet();
                zVar.getClass();
                str.getClass();
                setKeySet.getClass();
                lVar = (l) zVar.get("type");
                if (lVar != null) {
                    strA = m.k(lVar).a();
                } else {
                    strA = null;
                }
                arrayList = new ArrayList();
                for (Object obj2 : setKeySet) {
                    if (Intrinsics.e(((com.swiggy.lynx.plugin.d) obj2).f27007a, strA)) {
                        arrayList.add(obj2);
                    }
                }
                bVar = (strA == null && !arrayList.isEmpty()) ? new arrow.core.b(CollectionsKt.U(arrayList)) : new arrow.core.a(new com.swiggy.lynx.exception.a(strA, str));
                this.f27010e = cVar2;
                this.b = zVar;
                this.f27008c = str;
                this.f27009d = 3;
                objA = cVar2.a(bVar, this);
                if (objA != coroutineSingletons) {
                    dVar = (com.swiggy.lynx.plugin.d) objA;
                    arrow.core.c cVarA = f.a(zVar, dVar, str);
                    this.f27010e = str;
                    this.b = dVar;
                    this.f27008c = null;
                    this.f27009d = 4;
                    coroutineSingletonsA = cVar2.a(cVarA, this);
                    if (coroutineSingletonsA != coroutineSingletons) {
                        String str4 = str;
                        obj = coroutineSingletonsA;
                        str2 = str4;
                        dVar2 = dVar;
                    }
                }
                return coroutineSingletons;
            }
            if (i2 == 3) {
                String str5 = this.f27008c;
                z zVar2 = (z) this.b;
                cVar2 = (arrow.typeclasses.c) this.f27010e;
                kotlin.l.b(obj);
                objA = obj;
                str = str5;
                zVar = zVar2;
                dVar = (com.swiggy.lynx.plugin.d) objA;
                arrow.core.c cVarA2 = f.a(zVar, dVar, str);
                this.f27010e = str;
                this.b = dVar;
                this.f27008c = null;
                this.f27009d = 4;
                coroutineSingletonsA = cVar2.a(cVarA2, this);
                if (coroutineSingletonsA != coroutineSingletons) {
                    String str6 = str;
                    obj = coroutineSingletonsA;
                    str2 = str6;
                    dVar2 = dVar;
                }
                return coroutineSingletons;
            }
            if (i2 != 4) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dVar2 = (com.swiggy.lynx.plugin.d) this.b;
            str2 = (String) this.f27010e;
            kotlin.l.b(obj);
        }
        return new com.swiggy.lynx.model.request.c(dVar2, str2, (com.swiggy.lynx.model.request.f) obj);
        z zVar3 = (z) obj;
        zVar3.getClass();
        l lVar2 = (l) zVar3.get("requestId");
        String strA2 = lVar2 != null ? m.k(lVar2).a() : null;
        arrow.core.c bVar2 = strA2 != null ? new arrow.core.b(strA2) : new arrow.core.a(new com.swiggy.lynx.exception.b(i3));
        this.f27010e = cVar;
        this.b = zVar3;
        this.f27009d = 2;
        CoroutineSingletons coroutineSingletonsA2 = cVar.a(bVar2, this);
        if (coroutineSingletonsA2 != coroutineSingletons) {
            arrow.typeclasses.c cVar3 = cVar;
            zVar = zVar3;
            obj = coroutineSingletonsA2;
            cVar2 = cVar3;
            str = (String) obj;
            Set setKeySet2 = this.f27012g.keySet();
            zVar.getClass();
            str.getClass();
            setKeySet2.getClass();
            lVar = (l) zVar.get("type");
            if (lVar != null) {
                strA = m.k(lVar).a();
            } else {
                strA = null;
            }
            arrayList = new ArrayList();
            while (r5.hasNext()) {
                if (Intrinsics.e(((com.swiggy.lynx.plugin.d) obj2).f27007a, strA)) {
                    arrayList.add(obj2);
                }
            }
            if (strA == null) {
                bVar = new arrow.core.a(new com.swiggy.lynx.exception.a(strA, str));
            }
            this.f27010e = cVar2;
            this.b = zVar;
            this.f27008c = str;
            this.f27009d = 3;
            objA = cVar2.a(bVar, this);
            if (objA != coroutineSingletons) {
                dVar = (com.swiggy.lynx.plugin.d) objA;
                arrow.core.c cVarA3 = f.a(zVar, dVar, str);
                this.f27010e = str;
                this.b = dVar;
                this.f27008c = null;
                this.f27009d = 4;
                coroutineSingletonsA = cVar2.a(cVarA3, this);
                if (coroutineSingletonsA != coroutineSingletons) {
                    String str7 = str;
                    obj = coroutineSingletonsA;
                    str2 = str7;
                    dVar2 = dVar;
                    return new com.swiggy.lynx.model.request.c(dVar2, str2, (com.swiggy.lynx.model.request.f) obj);
                }
            }
        }
        return coroutineSingletons;
    }
}
