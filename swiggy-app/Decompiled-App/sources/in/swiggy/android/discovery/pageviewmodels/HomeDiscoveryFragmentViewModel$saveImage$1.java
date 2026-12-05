package in.swiggy.android.discovery.pageviewmodels;

import android.graphics.Bitmap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.HomeDiscoveryFragmentViewModel$saveImage$1", f = "HomeDiscoveryFragmentViewModel.kt", l = {3063}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeDiscoveryFragmentViewModel$saveImage$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42177a;
    public final /* synthetic */ c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bitmap f42178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f42179d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeDiscoveryFragmentViewModel$saveImage$1(c0 c0Var, Bitmap bitmap, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = c0Var;
        this.f42178c = bitmap;
        this.f42179d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeDiscoveryFragmentViewModel$saveImage$1(this.b, this.f42178c, this.f42179d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeDiscoveryFragmentViewModel$saveImage$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42177a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.commons.utils.contextservice.c cVarY3 = this.b.Y3();
            Bitmap bitmap = this.f42178c;
            String str = this.f42179d;
            this.f42177a = 1;
            try {
                File filesDir = ((in.swiggy.android.commons.utils.contextservice.b) cVarY3).f31949a.getFilesDir();
                if (filesDir == null) {
                    throw new IllegalStateException("no storage available");
                }
                File file = new File(filesDir, "images");
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, str + ".png");
                File file3 = new File(file, str + ".meta");
                if (file2.exists()) {
                    file2.delete();
                }
                if (file3.exists()) {
                    file3.delete();
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.close();
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(file3));
                try {
                    objectOutputStream.writeLong(System.currentTimeMillis() + 7776000000L);
                    objectOutputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        com.facebook.appevents.c.j(objectOutputStream, th);
                        throw th2;
                    }
                }
            } catch (IOException e2) {
                in.swiggy.android.commons.utils.w.l("b", e2);
            }
            if (Unit.f87273a == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
