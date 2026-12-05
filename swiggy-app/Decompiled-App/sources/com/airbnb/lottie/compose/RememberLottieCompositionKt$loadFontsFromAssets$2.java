package com.airbnb.lottie.compose;

import android.content.Context;
import android.graphics.Typeface;
import com.airbnb.lottie.AsyncUpdates;
import defpackage.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$loadFontsFromAssets$2", f = "rememberLottieComposition.kt", l = {}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {1, 9, 0})
final class RememberLottieCompositionKt$loadFontsFromAssets$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.j f14219a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f14220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f14221d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RememberLottieCompositionKt$loadFontsFromAssets$2(com.airbnb.lottie.j jVar, Context context, String str, String str2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f14219a = jVar;
        this.b = context;
        this.f14220c = str;
        this.f14221d = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RememberLottieCompositionKt$loadFontsFromAssets$2(this.f14219a, this.b, this.f14220c, this.f14221d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RememberLottieCompositionKt$loadFontsFromAssets$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        for (com.airbnb.lottie.model.c cVar : this.f14219a.f14294f.values()) {
            Context context = this.b;
            cVar.getClass();
            String str = cVar.f14344a;
            String str2 = cVar.f14345c;
            try {
                Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), w.m(this.f14220c, str, this.f14221d));
                try {
                    typefaceCreateFromAsset.getClass();
                    str2.getClass();
                    int i2 = 0;
                    boolean zK = StringsKt.K(str2, "Italic", false);
                    boolean zK2 = StringsKt.K(str2, "Bold", false);
                    if (zK && zK2) {
                        i2 = 3;
                    } else if (zK) {
                        i2 = 2;
                    } else if (zK2) {
                        i2 = 1;
                    }
                    if (typefaceCreateFromAsset.getStyle() != i2) {
                        typefaceCreateFromAsset = Typeface.create(typefaceCreateFromAsset, i2);
                    }
                    cVar.f14346d = typefaceCreateFromAsset;
                } catch (Exception unused) {
                    com.airbnb.lottie.utils.d.f14540a.getClass();
                    AsyncUpdates asyncUpdates = com.airbnb.lottie.d.f14273a;
                }
            } catch (Exception unused2) {
                com.airbnb.lottie.utils.d.f14540a.getClass();
                AsyncUpdates asyncUpdates2 = com.airbnb.lottie.d.f14273a;
            }
        }
        return Unit.f87273a;
    }
}
