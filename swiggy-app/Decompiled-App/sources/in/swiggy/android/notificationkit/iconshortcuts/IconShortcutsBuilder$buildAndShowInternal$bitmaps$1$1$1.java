package in.swiggy.android.notificationkit.iconshortcuts;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.notificationkit.iconshortcuts.IconShortcutsBuilder$buildAndShowInternal$bitmaps$1$1$1", f = "IconShortcutsBuilder.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Landroid/graphics/Bitmap;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Landroid/graphics/Bitmap;"}, k = 3, mv = {2, 2, 0})
final class IconShortcutsBuilder$buildAndShowInternal$bitmaps$1$1$1 extends SuspendLambda implements Function2<d0, d<? super Bitmap>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f60364a;
    public final /* synthetic */ IconShortcutsBuilder b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconShortcutsBuilder$buildAndShowInternal$bitmaps$1$1$1(b bVar, IconShortcutsBuilder iconShortcutsBuilder, d dVar) {
        super(2, dVar);
        this.f60364a = bVar;
        this.b = iconShortcutsBuilder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new IconShortcutsBuilder$buildAndShowInternal$bitmaps$1$1$1(this.f60364a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IconShortcutsBuilder$buildAndShowInternal$bitmaps$1$1$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        b bVar = this.f60364a;
        String str = bVar.f60365a;
        String str2 = bVar.b;
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return null;
        }
        return this.b.downloadBitmap(str2);
    }
}
