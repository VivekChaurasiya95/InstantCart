package in.swiggy.android.apputils.services.worker;

import android.content.ComponentName;
import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.accounts.components.ui.header.c;
import in.swiggy.android.accounts.servicelines.o;
import in.swiggy.android.commonsFeature.b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/apputils/services/worker/AbstractWorker;", "Landroidx/work/Worker;", "Lin/swiggy/android/commonsFeature/b;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroidx/work/WorkerParameters;", "workerParams", "Lin/swiggy/android/tejas/network/b;", "apiGeneratedService", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/tejas/network/b;)V", "workmanagerutils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class AbstractWorker extends Worker implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f30397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.tejas.network.b f30398f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f30399g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f30400h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull in.swiggy.android.tejas.network.b bVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        bVar.getClass();
        this.f30397e = context;
        this.f30398f = bVar;
        this.f30399g = LazyKt.lazy(new c(this, 6));
        this.f30400h = LazyKt.lazy(new o(this));
    }

    @Override // in.swiggy.android.mvvm.services.h
    public final ComponentName getComponentName() {
        return new ComponentName(this.f30397e, "AbstractWorker");
    }

    @Override // in.swiggy.android.mvvm.services.h
    /* JADX INFO: renamed from: getContext, reason: from getter */
    public final Context getF30397e() {
        return this.f30397e;
    }

    @Override // in.swiggy.android.commonsFeature.b
    public final in.swiggy.android.tejas.network.c j0() {
        return (in.swiggy.android.tejas.network.c) this.f30400h.getF87262a();
    }
}
