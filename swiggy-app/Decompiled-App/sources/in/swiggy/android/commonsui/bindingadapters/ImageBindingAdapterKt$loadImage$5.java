package in.swiggy.android.commonsui.bindingadapters;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonsui.bindingadapters.ImageBindingAdapterKt$loadImage$5", f = "ImageBindingAdapter.kt", l = {284}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ImageBindingAdapterKt$loadImage$5 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32131a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageView f32132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Drawable f32133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.commonsui.glide.e f32134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f32135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BucketKey$BucketKeyValue f32136g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.bumptech.glide.request.f f32137h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageBindingAdapterKt$loadImage$5(long j2, ImageView imageView, Drawable drawable, in.swiggy.android.commonsui.glide.e eVar, String str, BucketKey$BucketKeyValue bucketKey$BucketKeyValue, com.bumptech.glide.request.f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = j2;
        this.f32132c = imageView;
        this.f32133d = drawable;
        this.f32134e = eVar;
        this.f32135f = str;
        this.f32136g = bucketKey$BucketKeyValue;
        this.f32137h = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ImageBindingAdapterKt$loadImage$5(this.b, this.f32132c, this.f32133d, this.f32134e, this.f32135f, this.f32136g, this.f32137h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImageBindingAdapterKt$loadImage$5) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f32131a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f32131a = 1;
            if (kotlinx.coroutines.n.l(this.b, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        ImageView imageView = this.f32132c;
        if (!imageView.isAttachedToWindow()) {
            return Unit.f87273a;
        }
        Drawable drawable = imageView.getDrawable();
        Drawable drawable2 = this.f32133d;
        if (Intrinsics.e(drawable, drawable2)) {
            ((com.bumptech.glide.l) ((com.bumptech.glide.l) this.f32134e.t(this.f32135f).C(new com.bumptech.glide.load.engine.d(this.f32136g))).R(this.f32137h).a(new in.swiggy.android.commonsui.glide.b().w(drawable2)).g(com.bumptech.glide.load.engine.o.f15274c)).P(imageView);
        }
        return Unit.f87273a;
    }
}
