package in.swiggy.android.commonsui.bindingadapters;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonsui.bindingadapters.ImageBindingAdapterKt$loadImage$1", f = "ImageBindingAdapter.kt", l = {61}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ImageBindingAdapterKt$loadImage$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32115a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppCompatImageView f32116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Drawable f32117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.bumptech.glide.o f32118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Uri f32119f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f32120g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f32121h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f32122i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageBindingAdapterKt$loadImage$1(long j2, AppCompatImageView appCompatImageView, Drawable drawable, com.bumptech.glide.o oVar, Uri uri, String str, float f2, float f3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = j2;
        this.f32116c = appCompatImageView;
        this.f32117d = drawable;
        this.f32118e = oVar;
        this.f32119f = uri;
        this.f32120g = str;
        this.f32121h = f2;
        this.f32122i = f3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ImageBindingAdapterKt$loadImage$1(this.b, this.f32116c, this.f32117d, this.f32118e, this.f32119f, this.f32120g, this.f32121h, this.f32122i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImageBindingAdapterKt$loadImage$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Drawable drawable = this.f32117d;
        AppCompatImageView appCompatImageView = this.f32116c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f32115a;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                long j2 = this.b;
                this.f32115a = 1;
                if (kotlinx.coroutines.n.l(j2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            if (!appCompatImageView.isAttachedToWindow()) {
                return Unit.f87273a;
            }
            if (Intrinsics.e(appCompatImageView.getDrawable(), drawable)) {
                ((com.bumptech.glide.l) ((com.bumptech.glide.l) this.f32118e.r(this.f32119f).w(drawable)).C(new com.bumptech.glide.signature.d(this.f32120g))).a(((com.bumptech.glide.request.g) ((com.bumptech.glide.request.g) new in.swiggy.android.commonsui.glide.b().u((int) this.f32121h, (int) this.f32122i)).h()).d()).P(appCompatImageView);
            }
            return Unit.f87273a;
        } catch (Throwable th) {
            in.swiggy.android.commons.utils.w.l("l", th);
        }
    }
}
