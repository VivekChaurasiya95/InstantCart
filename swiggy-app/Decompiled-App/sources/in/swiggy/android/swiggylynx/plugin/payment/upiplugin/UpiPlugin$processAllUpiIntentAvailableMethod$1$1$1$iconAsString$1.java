package in.swiggy.android.swiggylynx.plugin.payment.upiplugin;

import android.graphics.Bitmap;
import android.util.Base64;
import in.swiggy.android.commons.utils.imageutil.g;
import in.swiggy.android.commons.utils.w;
import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.payment.upiplugin.UpiPlugin$processAllUpiIntentAvailableMethod$1$1$1$iconAsString$1", f = "UpiPlugin.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
final class UpiPlugin$processAllUpiIntentAvailableMethod$1$1$1$iconAsString$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super String>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bitmap f65622a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpiPlugin$processAllUpiIntentAvailableMethod$1$1$1$iconAsString$1(Bitmap bitmap, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f65622a = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new UpiPlugin$processAllUpiIntentAvailableMethod$1$1$1$iconAsString$1(this.f65622a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UpiPlugin$processAllUpiIntentAvailableMethod$1$1$1$iconAsString$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        g gVar = g.f31990a;
        Bitmap bitmap = this.f65622a;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
        } catch (Exception e2) {
            w.h("ImageUrlBuilder", e2.getMessage());
            return null;
        }
    }
}
