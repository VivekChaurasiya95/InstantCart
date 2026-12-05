package com.swiggy.android.dw.renderer.compose.view.lottie;

import android.graphics.Bitmap;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.swiggy.android.dw.renderer.compose.view.lottie.TemplatingKt$loadDynamicImages$2", f = "Templating.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/d0;", "", "", "Landroid/graphics/Bitmap;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/Map;"}, k = 3, mv = {2, 2, 0})
final class TemplatingKt$loadDynamicImages$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Map<String, Bitmap>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f25633a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplatingKt$loadDynamicImages$2(List list, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f25633a = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TemplatingKt$loadDynamicImages$2(this.f25633a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TemplatingKt$loadDynamicImages$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair pair : this.f25633a) {
            String str = (String) pair.f87263a;
            String str2 = (String) pair.b;
            try {
                if (StringsKt.T(str2)) {
                    continue;
                } else {
                    Bitmap bitmap = null;
                    try {
                        URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(new URL(str2).openConnection());
                        uRLConnectionOpenConnection.setConnectTimeout(10000);
                        uRLConnectionOpenConnection.setReadTimeout(10000);
                        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
                        try {
                            Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(inputStream);
                            com.facebook.appevents.c.j(inputStream, null);
                            bitmap = bitmapDecodeStream;
                            if (bitmap != null) {
                                linkedHashMap.put(str, bitmap);
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                com.facebook.appevents.c.j(inputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
            }
        }
        return linkedHashMap;
    }
}
