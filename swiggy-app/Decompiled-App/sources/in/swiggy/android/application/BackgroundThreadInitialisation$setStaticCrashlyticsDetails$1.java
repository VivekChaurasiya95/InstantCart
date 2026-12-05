package in.swiggy.android.application;

import android.app.Application;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import in.swiggy.android.commons.utils.w;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.application.BackgroundThreadInitialisation$setStaticCrashlyticsDetails$1", f = "BackgroundThreadInitialisation.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class BackgroundThreadInitialisation$setStaticCrashlyticsDetails$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f30170a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackgroundThreadInitialisation$setStaticCrashlyticsDetails$1(b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f30170a = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new BackgroundThreadInitialisation$setStaticCrashlyticsDetails$1(this.f30170a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BackgroundThreadInitialisation$setStaticCrashlyticsDetails$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        b bVar = this.f30170a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        try {
            Application application = bVar.f30172a;
            Application application2 = bVar.f30172a;
            String installerPackageName = application.getPackageManager().getInstallerPackageName(application2.getPackageName());
            String str = "";
            if (com.bumptech.glide.d.a0(installerPackageName)) {
                installerPackageName = "";
            }
            FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
            if (installerPackageName == null) {
                installerPackageName = "";
            }
            firebaseCrashlytics.setCustomKey("installerPackage", installerPackageName);
            FirebaseCrashlytics firebaseCrashlytics2 = FirebaseCrashlytics.getInstance();
            dagger.a aVar = bVar.f30179i;
            if (aVar == null) {
                Intrinsics.l("buildConfigDataProvider");
                throw null;
            }
            ((in.swiggy.android.commoninterfaces.d) aVar.get()).getClass();
            firebaseCrashlytics2.setCustomKey("commitHash", "29893e7c3d5edb67e01f09beee4bd2d6c9df8147");
            int i2 = application2.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
            String str2 = application2.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionName;
            if (str2 != null) {
                str = str2;
            }
            FirebaseCrashlytics.getInstance().setCustomKey("GPlayVersion", str + " (" + i2 + ")");
            return Unit.f87273a;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            w.l("b", e3);
        }
    }
}
