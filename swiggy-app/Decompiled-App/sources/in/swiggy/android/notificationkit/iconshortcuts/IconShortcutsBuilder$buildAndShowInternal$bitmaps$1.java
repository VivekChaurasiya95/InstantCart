package in.swiggy.android.notificationkit.iconshortcuts;

import android.graphics.Bitmap;
import defpackage.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.f;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "", "Landroid/graphics/Bitmap;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@c(c = "in.swiggy.android.notificationkit.iconshortcuts.IconShortcutsBuilder$buildAndShowInternal$bitmaps$1", f = "IconShortcutsBuilder.kt", l = {195}, m = "invokeSuspend", v = 1)
public final class IconShortcutsBuilder$buildAndShowInternal$bitmaps$1 extends SuspendLambda implements Function2<d0, d<? super List<? extends Bitmap>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60361a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f60362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IconShortcutsBuilder f60363d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconShortcutsBuilder$buildAndShowInternal$bitmaps$1(ArrayList arrayList, IconShortcutsBuilder iconShortcutsBuilder, d dVar) {
        super(2, dVar);
        this.f60362c = arrayList;
        this.f60363d = iconShortcutsBuilder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        IconShortcutsBuilder$buildAndShowInternal$bitmaps$1 iconShortcutsBuilder$buildAndShowInternal$bitmaps$1 = new IconShortcutsBuilder$buildAndShowInternal$bitmaps$1(this.f60362c, this.f60363d, dVar);
        iconShortcutsBuilder$buildAndShowInternal$bitmaps$1.b = obj;
        return iconShortcutsBuilder$buildAndShowInternal$bitmaps$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IconShortcutsBuilder$buildAndShowInternal$bitmaps$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60361a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        ArrayList arrayList = this.f60362c;
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(n.e(d0Var, null, null, new IconShortcutsBuilder$buildAndShowInternal$bitmaps$1$1$1((b) it.next(), this.f60363d, null), 3));
        }
        this.b = null;
        this.f60361a = 1;
        Object objB = f.b(arrayList2, this);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }
}
