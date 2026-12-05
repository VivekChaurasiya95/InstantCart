package androidx.datastore.preferences.core;

import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.datastore.preferences.core.PreferencesKt$edit$2", f = "Preferences.kt", l = {358}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/datastore/preferences/core/g;", "it", "<anonymous>", "(Landroidx/datastore/preferences/core/g;)Landroidx/datastore/preferences/core/g;"}, k = 3, mv = {1, 8, 0})
final class PreferencesKt$edit$2 extends SuspendLambda implements Function2<g, kotlin.coroutines.d<? super g>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10377a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2 f10378c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreferencesKt$edit$2(Function2 function2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f10378c = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        PreferencesKt$edit$2 preferencesKt$edit$2 = new PreferencesKt$edit$2(this.f10378c, dVar);
        preferencesKt$edit$2.b = obj;
        return preferencesKt$edit$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PreferencesKt$edit$2) create((g) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f10377a;
        if (i2 == 0) {
            l.b(obj);
            b bVar = new b(new LinkedHashMap(((g) this.b).a()), false);
            this.b = bVar;
            this.f10377a = 1;
            return this.f10378c.invoke(bVar, this) == coroutineSingletons ? coroutineSingletons : bVar;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b bVar2 = (b) this.b;
        l.b(obj);
        return bVar2;
    }
}
