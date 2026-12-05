package in.swiggy.android.composer.common;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.h1;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.common.GlideImageKt$GlideImage$1$1", f = "GlideImage.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GlideImageKt$GlideImage$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f37619a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f37620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f37621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f37622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.layout.p f37623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f37624g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f37625h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f37626i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlideImageKt$GlideImage$1$1(String str, h1 h1Var, Context context, int i2, int i3, androidx.compose.ui.layout.p pVar, String str2, int i4, int i5, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f37619a = str;
        this.b = h1Var;
        this.f37620c = context;
        this.f37621d = i2;
        this.f37622e = i3;
        this.f37623f = pVar;
        this.f37624g = str2;
        this.f37625h = i4;
        this.f37626i = i5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GlideImageKt$GlideImage$1$1(this.f37619a, this.b, this.f37620c, this.f37621d, this.f37622e, this.f37623f, this.f37624g, this.f37625h, this.f37626i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GlideImageKt$GlideImage$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        String str = this.f37619a;
        int length = str.length();
        int i2 = this.f37621d;
        Context context = this.f37620c;
        if (length == 0) {
            Drawable drawable = context.getDrawable(i2);
            this.b.setValue(drawable != null ? com.facebook.appevents.iap.t.S(drawable, 0, 0, 7) : null);
            return Unit.f87273a;
        }
        in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(context);
        eVar.getClass();
        in.swiggy.android.commonsui.glide.d dVar = (in.swiggy.android.commonsui.glide.d) eVar.y().Y(str);
        int i3 = this.f37622e;
        in.swiggy.android.commonsui.glide.d dVarI0 = dVar.n0(i3).i0(i2);
        dVarI0.getClass();
        androidx.compose.ui.layout.n nVar = androidx.compose.ui.layout.o.f7679a;
        androidx.compose.ui.layout.p pVar = this.f37623f;
        if (Intrinsics.e(pVar, nVar)) {
            dVarI0 = dVarI0.g0();
            dVarI0.getClass();
        } else if (Intrinsics.e(pVar, androidx.compose.ui.layout.o.f7682e)) {
            dVarI0 = (in.swiggy.android.commonsui.glide.d) dVarI0.d();
        } else if (Intrinsics.e(pVar, androidx.compose.ui.layout.o.b)) {
            dVarI0 = (in.swiggy.android.commonsui.glide.d) dVarI0.l();
        }
        String str2 = this.f37624g;
        if (!com.google.android.play.core.appupdate.b.v0(str2)) {
            str2 = str;
        }
        in.swiggy.android.commonsui.glide.d dVarF0 = ((in.swiggy.android.commonsui.glide.d) dVarI0.Y(new in.swiggy.android.commonsui.glide.a(str, str2))).p0(new com.bumptech.glide.load.engine.d(BucketKey$BucketKeyValue.AGGRESSIVE)).f0(new in.swiggy.android.commonsui.glide.b().v(i3));
        dVarF0.Q(new in.swiggy.android.mxn.bindingadapters.b(this.f37625h, this.f37626i, this.b, this.f37620c, this.f37622e, this.f37621d), null, dVarF0, com.bumptech.glide.util.f.f15609a);
        return Unit.f87273a;
    }
}
