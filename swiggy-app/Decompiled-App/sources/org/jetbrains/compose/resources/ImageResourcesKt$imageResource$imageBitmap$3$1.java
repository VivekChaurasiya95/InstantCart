package org.jetbrains.compose.resources;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.jetbrains.compose.resources.ImageResourcesKt$imageResource$imageBitmap$3$1", f = "ImageResources.kt", l = {71}, m = "invokeSuspend", v = 2)
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lorg/jetbrains/compose/resources/l;", "env", "Landroidx/compose/ui/graphics/i;", "<anonymous>", "(Lorg/jetbrains/compose/resources/l;)Landroidx/compose/ui/graphics/i;"}, k = 3, mv = {2, 3, 0})
final class ImageResourcesKt$imageResource$imageBitmap$3$1 extends SuspendLambda implements Function2<l, kotlin.coroutines.d<? super androidx.compose.ui.graphics.i>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f90108a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f90109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f90110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f90111e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageResourcesKt$imageResource$imageBitmap$3$1(d dVar, l lVar, b bVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f90109c = dVar;
        this.f90110d = lVar;
        this.f90111e = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ImageResourcesKt$imageResource$imageBitmap$3$1 imageResourcesKt$imageResource$imageBitmap$3$1 = new ImageResourcesKt$imageResource$imageBitmap$3$1(this.f90109c, this.f90110d, this.f90111e, dVar);
        imageResourcesKt$imageResource$imageBitmap$3$1.b = obj;
        return imageResourcesKt$imageResource$imageBitmap$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImageResourcesKt$imageResource$imageBitmap$3$1) create((l) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        l lVar = (l) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f90108a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            o oVarA = n.a(this.f90109c, lVar);
            Iterator it = oVarA.f90140a.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((i) next) instanceof DensityQualifier));
            DensityQualifier densityQualifier = next instanceof DensityQualifier ? (DensityQualifier) next : null;
            int dpi = densityQualifier != null ? densityQualifier.getDpi() : DensityQualifier.MDPI.getDpi();
            int dpi2 = this.f90110d.f90138d.getDpi();
            String str = oVarA.b;
            in.swiggy.android.commonsui.ui.binding.i iVar = new in.swiggy.android.commonsui.ui.binding.i(dpi, dpi2, 8);
            this.b = null;
            this.f90108a = 1;
            obj = g.a(str, str + "-" + dpi2 + "dpi", this.f90111e, iVar, this);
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
        return ((e) obj).f90128a;
    }
}
