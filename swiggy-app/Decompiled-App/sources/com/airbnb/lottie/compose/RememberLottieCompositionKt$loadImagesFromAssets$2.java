package com.airbnb.lottie.compose;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import com.airbnb.lottie.y;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$loadImagesFromAssets$2", f = "rememberLottieComposition.kt", l = {}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {1, 9, 0})
final class RememberLottieCompositionKt$loadImagesFromAssets$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.j f14222a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f14223c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RememberLottieCompositionKt$loadImagesFromAssets$2(com.airbnb.lottie.j jVar, Context context, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f14222a = jVar;
        this.b = context;
        this.f14223c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RememberLottieCompositionKt$loadImagesFromAssets$2(this.f14222a, this.b, this.f14223c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RememberLottieCompositionKt$loadImagesFromAssets$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        for (y yVar : ((HashMap) this.f14222a.c()).values()) {
            yVar.getClass();
            String str2 = yVar.f14608d;
            if (yVar.f14610f == null && x.x(str2, "data:", false) && StringsKt.R(str2, "base64,", 0, false, 6) > 0) {
                try {
                    byte[] bArrDecode = Base64.decode(str2.substring(StringsKt.Q(str2, ',', 0, 6) + 1), 0);
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = 160;
                    yVar.f14610f = BitmapFactoryInstrumentation.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                } catch (IllegalArgumentException e2) {
                    com.airbnb.lottie.utils.d.c("data URL did not have correct base64 format.", e2);
                }
            }
            Context context = this.b;
            if (yVar.f14610f == null && (str = this.f14223c) != null) {
                try {
                    InputStream inputStreamOpen = context.getAssets().open(str + str2);
                    inputStreamOpen.getClass();
                    Bitmap bitmapDecodeStream = null;
                    try {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inScaled = true;
                        options2.inDensity = 160;
                        bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(inputStreamOpen, null, options2);
                    } catch (IllegalArgumentException e3) {
                        com.airbnb.lottie.utils.d.c("Unable to decode image.", e3);
                    }
                    if (bitmapDecodeStream != null) {
                        yVar.f14610f = com.airbnb.lottie.utils.k.e(bitmapDecodeStream, yVar.f14606a, yVar.b);
                    }
                } catch (IOException e4) {
                    com.airbnb.lottie.utils.d.c("Unable to open asset.", e4);
                }
            }
        }
        return Unit.f87273a;
    }
}
