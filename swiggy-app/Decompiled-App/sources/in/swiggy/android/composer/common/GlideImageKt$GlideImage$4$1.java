package in.swiggy.android.composer.common;

import android.content.Context;
import androidx.compose.runtime.h1;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.common.GlideImageKt$GlideImage$4$1", f = "GlideImage.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GlideImageKt$GlideImage$4$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f37627a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f37628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.layout.p f37629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f37630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f37631f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f37632g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function0 f37633h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Function0 f37634i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlideImageKt$GlideImage$4$1(String str, h1 h1Var, Context context, androidx.compose.ui.layout.p pVar, String str2, int i2, int i3, Function0 function0, Function0 function1, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f37627a = str;
        this.b = h1Var;
        this.f37628c = context;
        this.f37629d = pVar;
        this.f37630e = str2;
        this.f37631f = i2;
        this.f37632g = i3;
        this.f37633h = function0;
        this.f37634i = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GlideImageKt$GlideImage$4$1(this.f37627a, this.b, this.f37628c, this.f37629d, this.f37630e, this.f37631f, this.f37632g, this.f37633h, this.f37634i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GlideImageKt$GlideImage$4$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        String str = this.f37627a;
        if (str.length() == 0) {
            this.b.setValue(null);
            return Unit.f87273a;
        }
        in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(this.f37628c);
        eVar.getClass();
        in.swiggy.android.commonsui.glide.d dVarG0 = (in.swiggy.android.commonsui.glide.d) eVar.y().Y(str);
        dVarG0.getClass();
        androidx.compose.ui.layout.n nVar = androidx.compose.ui.layout.o.f7679a;
        androidx.compose.ui.layout.p pVar = this.f37629d;
        if (pVar.equals(nVar)) {
            dVarG0 = dVarG0.g0();
            dVarG0.getClass();
        } else if (pVar.equals(androidx.compose.ui.layout.o.f7682e)) {
            dVarG0 = (in.swiggy.android.commonsui.glide.d) dVarG0.d();
        } else if (pVar.equals(androidx.compose.ui.layout.o.b)) {
            dVarG0 = (in.swiggy.android.commonsui.glide.d) dVarG0.l();
        }
        String str2 = this.f37630e;
        if (!com.google.android.play.core.appupdate.b.v0(str2)) {
            str2 = str;
        }
        in.swiggy.android.commonsui.glide.d dVarF0 = ((in.swiggy.android.commonsui.glide.d) dVarG0.Y(new in.swiggy.android.commonsui.glide.a(str, str2))).p0(new com.bumptech.glide.load.engine.d(BucketKey$BucketKeyValue.AGGRESSIVE)).f0(new in.swiggy.android.commonsui.glide.b());
        int i2 = this.f37631f;
        int i3 = i2 == 0 ? Integer.MIN_VALUE : i2;
        int i4 = this.f37632g;
        dVarF0.Q(new l(this.b, this.f37633h, this.f37634i, i3, i4 == 0 ? Integer.MIN_VALUE : i4), null, dVarF0, com.bumptech.glide.util.f.f15609a);
        return Unit.f87273a;
    }
}
