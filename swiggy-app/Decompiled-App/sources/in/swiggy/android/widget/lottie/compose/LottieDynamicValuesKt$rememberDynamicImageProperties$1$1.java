package in.swiggy.android.widget.lottie.compose;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.runtime.h1;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.lottie.compose.LottieDynamicValuesKt$rememberDynamicImageProperties$1$1", f = "LottieDynamicValues.kt", l = {96}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LottieDynamicValuesKt$rememberDynamicImageProperties$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h1 f74718a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.j f74719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f74720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f74721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BusinessLine f74722f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f74723g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h1 f74724h;

    /* JADX INFO: renamed from: in.swiggy.android.widget.lottie.compose.LottieDynamicValuesKt$rememberDynamicImageProperties$1$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.lottie.compose.LottieDynamicValuesKt$rememberDynamicImageProperties$1$1$1", f = "LottieDynamicValues.kt", l = {PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/d0;", "", "", "Landroid/graphics/Bitmap;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/Map;"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Map<String, ? extends Bitmap>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f74725a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ LinkedHashMap f74726c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Map f74727d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Context f74728e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ BusinessLine f74729f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ float f74730g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LinkedHashMap linkedHashMap, Map map, Context context, BusinessLine businessLine, float f2, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f74726c = linkedHashMap;
            this.f74727d = map;
            this.f74728e = context;
            this.f74729f = businessLine;
            this.f74730g = f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f74726c, this.f74727d, this.f74728e, this.f74729f, this.f74730g, dVar);
            anonymousClass1.b = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objB;
            d0 d0Var = (d0) this.b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f74725a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                LinkedHashMap linkedHashMap = this.f74726c;
                ArrayList arrayList = new ArrayList(linkedHashMap.size());
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    arrayList.add(kotlinx.coroutines.n.e(d0Var, null, null, new LottieDynamicValuesKt$rememberDynamicImageProperties$1$1$1$1$1(this.f74727d, (String) entry.getKey(), this.f74728e, (g) entry.getValue(), this.f74729f, this.f74730g, null), 3));
                }
                this.b = null;
                this.f74725a = 1;
                objB = kotlinx.coroutines.f.b(arrayList, this);
                if (objB == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
                objB = obj;
            }
            return p0.n(CollectionsKt.S((Iterable) objB));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieDynamicValuesKt$rememberDynamicImageProperties$1$1(com.airbnb.lottie.j jVar, Map map, Context context, BusinessLine businessLine, float f2, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f74719c = jVar;
        this.f74720d = map;
        this.f74721e = context;
        this.f74722f = businessLine;
        this.f74723g = f2;
        this.f74724h = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LottieDynamicValuesKt$rememberDynamicImageProperties$1$1(this.f74719c, this.f74720d, this.f74721e, this.f74722f, this.f74723g, this.f74724h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LottieDynamicValuesKt$rememberDynamicImageProperties$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Map mapC;
        h1 h1Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            com.airbnb.lottie.j jVar = this.f74719c;
            if (jVar == null || (mapC = jVar.c()) == null) {
                return Unit.f87273a;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : this.f74720d.entrySet()) {
                String str = (String) entry.getKey();
                g gVar = (g) entry.getValue();
                if (((HashMap) mapC).containsKey(str) && !StringsKt.T(gVar.f74781a)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            if (linkedHashMap.isEmpty()) {
                return Unit.f87273a;
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(linkedHashMap, mapC, this.f74721e, this.f74722f, this.f74723g, null);
            h1 h1Var2 = this.f74724h;
            this.f74718a = h1Var2;
            this.b = 1;
            Object objK = kotlinx.coroutines.n.k(anonymousClass1, this);
            if (objK == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objK;
            h1Var = h1Var2;
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            h1Var = this.f74718a;
            kotlin.l.b(obj);
        }
        h1Var.setValue((Map) obj);
        return Unit.f87273a;
    }
}
