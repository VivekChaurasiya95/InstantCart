package in.swiggy.android.widget.lottie.compose;

import android.content.Context;
import android.graphics.Bitmap;
import com.airbnb.lottie.y;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.widget.compose.kit.r;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.lottie.compose.LottieDynamicValuesKt$rememberDynamicImageProperties$1$1$1$1$1", f = "LottieDynamicValues.kt", l = {100}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/d0;", "Lkotlin/Pair;", "", "Landroid/graphics/Bitmap;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lkotlin/Pair;"}, k = 3, mv = {2, 2, 0})
final class LottieDynamicValuesKt$rememberDynamicImageProperties$1$1$1$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Pair<? extends String, ? extends Bitmap>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f74731a;
    public final /* synthetic */ Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f74732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f74733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f74734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BusinessLine f74735f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f74736g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieDynamicValuesKt$rememberDynamicImageProperties$1$1$1$1$1(Map map, String str, Context context, g gVar, BusinessLine businessLine, float f2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = map;
        this.f74732c = str;
        this.f74733d = context;
        this.f74734e = gVar;
        this.f74735f = businessLine;
        this.f74736g = f2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LottieDynamicValuesKt$rememberDynamicImageProperties$1$1$1$1$1(this.b, this.f74732c, this.f74733d, this.f74734e, this.f74735f, this.f74736g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LottieDynamicValuesKt$rememberDynamicImageProperties$1$1$1$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objA;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f74731a;
        String str = this.f74732c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            y yVar = (y) p0.d(this.b, str);
            g gVar = this.f74734e;
            String strA = r.a(yVar.f14606a, yVar.b, 240, this.f74735f, gVar.f74781a, false, false, false, false);
            int i3 = yVar.f14606a;
            int i4 = yVar.b;
            float f2 = gVar.b * this.f74736g;
            this.f74731a = 1;
            objA = i.a(this.f74733d, strA, i3, i4, f2, this);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            objA = obj;
        }
        Bitmap bitmap = (Bitmap) objA;
        if (bitmap != null) {
            return new Pair(str, bitmap);
        }
        return null;
    }
}
