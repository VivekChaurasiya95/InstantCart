package org.jetbrains.compose.resources;

import androidx.compose.material.e2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.jetbrains.compose.resources.ImageResourcesKt$vectorResource$imageVector$3$1", f = "ImageResources.kt", l = {98}, m = "invokeSuspend", v = 2)
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lorg/jetbrains/compose/resources/l;", "env", "Landroidx/compose/ui/graphics/vector/f;", "<anonymous>", "(Lorg/jetbrains/compose/resources/l;)Landroidx/compose/ui/graphics/vector/f;"}, k = 3, mv = {2, 3, 0})
final class ImageResourcesKt$vectorResource$imageVector$3$1 extends SuspendLambda implements Function2<l, kotlin.coroutines.d<? super androidx.compose.ui.graphics.vector.f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f90120a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f90121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f90122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.unit.d f90123e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageResourcesKt$vectorResource$imageVector$3$1(d dVar, b bVar, androidx.compose.ui.unit.d dVar2, kotlin.coroutines.d dVar3) {
        super(2, dVar3);
        this.f90121c = dVar;
        this.f90122d = bVar;
        this.f90123e = dVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ImageResourcesKt$vectorResource$imageVector$3$1 imageResourcesKt$vectorResource$imageVector$3$1 = new ImageResourcesKt$vectorResource$imageVector$3$1(this.f90121c, this.f90122d, this.f90123e, dVar);
        imageResourcesKt$vectorResource$imageVector$3$1.b = obj;
        return imageResourcesKt$vectorResource$imageVector$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImageResourcesKt$vectorResource$imageVector$3$1) create((l) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        l lVar = (l) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f90120a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            String str = n.a(this.f90121c, lVar).b;
            e2 e2Var = new e2(this.f90123e, 3);
            this.b = null;
            this.f90120a = 1;
            obj = g.a(str, str, this.f90122d, e2Var, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        obj.getClass();
        return ((f) obj).f90129a;
    }
}
