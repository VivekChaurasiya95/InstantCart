package org.jetbrains.compose.resources;

import android.app.Instrumentation;
import android.content.Context;
import android.content.res.AssetManager;
import androidx.test.platform.app.InstrumentationRegistry;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.jetbrains.compose.resources.ImageResourcesKt$loadImage$2", f = "ImageResources.kt", l = {158}, m = "invokeSuspend", v = 2)
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "<anonymous>", "()Ljava/lang/Object;"}, k = 3, mv = {2, 3, 0})
final class ImageResourcesKt$loadImage$2 extends SuspendLambda implements Function1<kotlin.coroutines.d<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function1 f90112a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f90113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f90114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f90115e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageResourcesKt$loadImage$2(Function1 function1, b bVar, String str, kotlin.coroutines.d dVar) {
        super(1, dVar);
        this.f90113c = function1;
        this.f90114d = bVar;
        this.f90115e = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d dVar) {
        return new ImageResourcesKt$loadImage$2(this.f90113c, this.f90114d, this.f90115e, dVar);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((ImageResourcesKt$loadImage$2) create((kotlin.coroutines.d) obj)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws MissingResourceException, IOException {
        AssetManager assets;
        InputStream inputStreamOpen;
        Function1 function1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            String str = this.f90115e;
            Function1 function2 = this.f90113c;
            this.f90112a = function2;
            this.b = 1;
            this.f90114d.getClass();
            try {
                try {
                    try {
                        Context context = AndroidContextProvider.f90098a;
                        AssetManager assets2 = context != null ? context.getAssets() : null;
                        if (assets2 == null || (inputStreamOpen = assets2.open(str)) == null) {
                            throw new FileNotFoundException("Current AssetManager is null.");
                        }
                    } catch (FileNotFoundException unused) {
                        ClassLoader classLoader = b.class.getClassLoader();
                        if (classLoader == null) {
                            defpackage.e.f("Cannot find class loader");
                            return null;
                        }
                        inputStreamOpen = classLoader.getResourceAsStream(str);
                        if (inputStreamOpen == null) {
                            if (AndroidContextProvider.f90098a == null) {
                                throw new MissingResourceException("Missing resource with path: ".concat(str.concat(". Android context is not initialized. If it happens in the Preview mode then call PreviewContextConfigurationEffect() function.")));
                            }
                            throw new MissingResourceException("Missing resource with path: ".concat(str));
                        }
                    }
                } catch (FileNotFoundException unused2) {
                    Instrumentation instrumentation = (Instrumentation) InstrumentationRegistry.f12074a.get();
                    if (instrumentation == null) {
                        throw new IllegalStateException("No instrumentation registered! Must run under a registering instrumentation.");
                    }
                    assets = instrumentation.getContext().getAssets();
                    if (assets != null || (inputStreamOpen = assets.open(str)) == null) {
                        throw new FileNotFoundException("Current AssetManager is null.");
                    }
                }
            } catch (NoClassDefFoundError unused3) {
                LogInstrumentation.d("ResourceReader", "Android Instrumentation context is not available.");
                assets = null;
                if (assets != null) {
                }
                throw new FileNotFoundException("Current AssetManager is null.");
            }
            try {
                obj = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.I(inputStreamOpen);
                inputStreamOpen.close();
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                function1 = function2;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.facebook.appevents.c.j(inputStreamOpen, th);
                    throw th2;
                }
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            function1 = this.f90112a;
            kotlin.l.b(obj);
        }
        return function1.invoke(obj);
    }
}
