package coil3.decode;

import android.graphics.ImageDecoder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageDecoder.Source f13560a;
    public final AutoCloseable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final coil3.request.l f13561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.sync.f f13562d;

    public t(ImageDecoder.Source source, AutoCloseable autoCloseable, coil3.request.l lVar, kotlinx.coroutines.sync.f fVar) {
        this.f13560a = source;
        this.b = autoCloseable;
        this.f13561c = lVar;
        this.f13562d = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // coil3.decode.i
    public final Object a(kotlin.coroutines.d dVar) {
        StaticImageDecoder$decode$1 staticImageDecoder$decode$1;
        kotlinx.coroutines.sync.f fVar;
        if (dVar instanceof StaticImageDecoder$decode$1) {
            staticImageDecoder$decode$1 = (StaticImageDecoder$decode$1) dVar;
            int i2 = staticImageDecoder$decode$1.f13532d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                staticImageDecoder$decode$1.f13532d = i2 - Integer.MIN_VALUE;
            } else {
                staticImageDecoder$decode$1 = new StaticImageDecoder$decode$1(this, (ContinuationImpl) dVar);
            }
        } else {
            staticImageDecoder$decode$1 = new StaticImageDecoder$decode$1(this, (ContinuationImpl) dVar);
        }
        Object obj = staticImageDecoder$decode$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = staticImageDecoder$decode$1.f13532d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.sync.f fVar2 = this.f13562d;
            staticImageDecoder$decode$1.f13530a = fVar2;
            staticImageDecoder$decode$1.f13532d = 1;
            if (fVar2.b(staticImageDecoder$decode$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            fVar = fVar2;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fVar = staticImageDecoder$decode$1.f13530a;
            kotlin.l.b(obj);
        }
        try {
            AutoCloseable autoCloseable = this.b;
            try {
                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                f fVar3 = new f(new coil3.a(ImageDecoder.decodeBitmap(this.f13560a, new s(this, ref$BooleanRef))), ref$BooleanRef.f87424a);
                com.google.android.gms.dynamite.f.S(autoCloseable, null);
                fVar.f();
                return fVar3;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.google.android.gms.dynamite.f.S(autoCloseable, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            fVar.f();
            throw th3;
        }
    }
}
