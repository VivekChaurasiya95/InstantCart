package in.swiggy.swiggylytics.core.eventHandler;

import android.content.Context;
import in.swiggy.swiggylytics.core.impl.DefaultLogger;
import in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker;
import in.swiggy.swiggylytics.core.metadata.MetaStore;
import in.swiggy.swiggylytics.core.models.Batch;
import in.swiggy.swiggylytics.core.models.NetworkResponse;
import in.swiggy.swiggylytics.core.utils.DailyEventCountStore;
import in.swiggy.swiggylytics.core.utils.DailyEventPipeline;
import in.swiggy.swiggylytics.core.utils.OkHttpUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85445a;
    public final /* synthetic */ EventHandler b;

    public /* synthetic */ e(EventHandler eventHandler, int i2) {
        this.f85445a = i2;
        this.b = eventHandler;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NetworkResponse networkResponseB;
        int i2;
        int i3 = this.f85445a;
        EventHandler eventHandler = this.b;
        switch (i3) {
            case 0:
                Batch batch = (Batch) obj;
                batch.getClass();
                eventHandler.j().g(batch);
                break;
            case 1:
                eventHandler.f85422f.b((Throwable) obj);
                break;
            case 2:
                eventHandler.f85422f.b((Throwable) obj);
                break;
            default:
                Batch batch2 = (Batch) obj;
                batch2.getClass();
                eventHandler.l(false);
                in.swiggy.android.swiggylytics.eventHandlers.b bVarE = eventHandler.e();
                bVarE.getClass();
                if (!batch2.f85615a.isEmpty()) {
                    bVarE.f85433d = batch2;
                    batch2.c(true);
                    in.swiggy.android.swiggylytics.eventHandlers.c cVar = bVarE.f66124e;
                    String strConcat = cVar.o.f85647a.concat("/message-set");
                    String strA = batch2.a();
                    OkHttpClient okHttpClient = (OkHttpClient) cVar.f66125m.get();
                    DefaultLogger defaultLogger = bVarE.b;
                    Context context = cVar.n;
                    if (OkHttpUtils.f85717e == null) {
                        OkHttpUtils.f85717e = new OkHttpUtils(okHttpClient, null, defaultLogger, context);
                    }
                    OkHttpUtils okHttpUtils = OkHttpUtils.f85717e;
                    okHttpUtils.getClass();
                    try {
                        networkResponseB = okHttpUtils.b(strConcat, strA);
                    } catch (Exception e2) {
                        okHttpUtils.f85719c.b(e2);
                        networkResponseB = null;
                    }
                    boolean z = networkResponseB != null && (i2 = networkResponseB.f85628a) >= 200 && i2 < 300;
                    DbEventMetadataTracker.f85577a.getClass();
                    DbEventMetadataTracker.Companion.b.e(MetaStore.COMMON, batch2.f85615a, z, 1);
                    if (z) {
                        DailyEventCountStore dailyEventCountStoreA = DailyEventCountStore.Companion.a();
                        if (dailyEventCountStoreA != null) {
                            dailyEventCountStoreA.a(batch2.f85615a.size(), DailyEventPipeline.HIGH_PRIORITY);
                        }
                        batch2.b = true;
                    } else {
                        batch2.b = false;
                        bVarE.f85431a.onNext(batch2);
                    }
                    bVarE.f85433d = null;
                    batch2.c(false);
                    io.reactivex.subjects.c cVar2 = bVarE.f85432c;
                    if (cVar2 != null) {
                        cVar2.onNext(batch2);
                    }
                }
                break;
        }
        return Unit.f87273a;
    }
}
