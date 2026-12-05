package in.swiggy.android.tejas.network.utils;

import in.swiggy.android.commons.utils.v;
import in.swiggy.android.tejas.network.retrofit.interceptors.o;
import in.swiggy.android.tejas.network.retrofit.interceptors.t;
import in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem;
import in.swiggy.swiggylytics.core.impl.ConstraintManager;
import in.swiggy.swiggylytics.core.utils.BoundedSchedulers;
import io.reactivex.s;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.json.b0;
import kotlinx.serialization.json.e0;
import kotlinx.serialization.json.u;
import kotlinx.serialization.json.x;
import okhttp3.logging.HttpLoggingInterceptor;
import org.bouncycastle.crypto.params.Argon2Parameters;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66154a;

    public /* synthetic */ g(int i2) {
        this.f66154a = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = 1;
        switch (this.f66154a) {
            case 0:
                i iVar = i.INSTANCE;
                in.swiggy.android.tejas.network.gson.b.Companion.getClass();
                return new in.swiggy.android.tejas.network.gson.b(in.swiggy.android.tejas.commons.utils.a.b());
            case 1:
                i iVar2 = i.INSTANCE;
                return new t();
            case 2:
                i iVar3 = i.INSTANCE;
                return new o();
            case 3:
                i iVar4 = i.INSTANCE;
                return new HttpLoggingInterceptor(null, i2, null == true ? 1 : 0);
            case 4:
                i iVar5 = i.INSTANCE;
                return RxJava2CallAdapterFactory.create();
            case 5:
                i iVar6 = i.INSTANCE;
                return new h();
            case 6:
                i iVar7 = i.INSTANCE;
                in.swiggy.android.tejas.network.gson.b.Companion.getClass();
                return new in.swiggy.android.tejas.network.gson.b(in.swiggy.android.tejas.commons.utils.a.a());
            case 7:
                i iVar8 = i.INSTANCE;
                return GsonConverterFactory.create(in.swiggy.android.tejas.commons.utils.a.c().f31976a);
            case 8:
                i iVar9 = i.INSTANCE;
                in.swiggy.android.tejas.network.proto.f.Companion.getClass();
                return new in.swiggy.android.tejas.network.proto.f();
            case 9:
                i iVar10 = i.INSTANCE;
                in.swiggy.android.tejas.network.proto.g.Companion.getClass();
                return in.swiggy.android.tejas.network.proto.g.a.a();
            case 10:
                int i3 = BaseAddressSelectorItem.p;
                return 70;
            case 11:
                int i4 = BaseAddressSelectorItem.p;
                return 44;
            case 12:
                return ConstraintManager.f85459j;
            case 13:
                if (!BoundedSchedulers.b) {
                    s sVar = io.reactivex.schedulers.f.f86927c;
                    sVar.getClass();
                    return sVar;
                }
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(8, 64, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new v(i2));
                threadPoolExecutor.allowCoreThreadTimeOut(true);
                s sVar2 = io.reactivex.schedulers.f.f86926a;
                return new io.reactivex.internal.schedulers.h(threadPoolExecutor);
            case 14:
                if (!BoundedSchedulers.b) {
                    s sVar3 = io.reactivex.schedulers.f.b;
                    sVar3.getClass();
                    return sVar3;
                }
                int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                if (iAvailableProcessors < 4) {
                    iAvailableProcessors = 4;
                }
                ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(iAvailableProcessors, new com.newrelic.agent.android.sessionReplay.d(3));
                s sVar4 = io.reactivex.schedulers.f.f86926a;
                return new io.reactivex.internal.schedulers.h(executorServiceNewFixedThreadPool);
            case 15:
                AtomicInteger atomicInteger = BoundedSchedulers.f85692a;
                ExecutorService executorServiceNewFixedThreadPool2 = Executors.newFixedThreadPool(32, new com.newrelic.agent.android.sessionReplay.d(2));
                s sVar5 = io.reactivex.schedulers.f.f86926a;
                return new io.reactivex.internal.schedulers.h(executorServiceNewFixedThreadPool2);
            case 16:
                AtomicInteger atomicInteger2 = BoundedSchedulers.f85692a;
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new com.newrelic.agent.android.sessionReplay.d(i2));
                s sVar6 = io.reactivex.schedulers.f.f86926a;
                return new io.reactivex.internal.schedulers.h(executorServiceNewSingleThreadExecutor);
            case 17:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getDefault());
                String str = simpleDateFormat.format(new Date());
                str.getClass();
                return str;
            case 18:
                return e0.b;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return x.f88704a.getDescriptor();
            case 20:
                return u.b;
            case 21:
                return b0.b;
            default:
                return kotlinx.serialization.json.f.f88612a.getDescriptor();
        }
    }
}
