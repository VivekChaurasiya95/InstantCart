package in.swiggy.android.dagger;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.WorkerParameters;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.cachemanager.CachePartitionLoggerWorker;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dash.backgroundjobs.RefundFeedbackWorker;
import in.swiggy.android.dash.feedback.DashFeedbackWorker;
import in.swiggy.android.feature.cache.ClearCacheWorker;
import in.swiggy.android.feature.deviceId.DeviceIdWorker;
import in.swiggy.android.feature.dynamicAppIcon.AppIconSchedulerWorker;
import in.swiggy.android.feature.fingerprint.FingerprintEventWorker;
import in.swiggy.android.feature.home.SyncAdIdWorker;
import in.swiggy.android.notificationkit.chatnotification.worker.ChatNotificationReplyWorker;
import in.swiggy.android.notificationkit.services.KabootarDismissNotification;
import in.swiggy.android.screenshotcapture.internal.upload.ScreenshotUploadWorker;
import in.swiggy.android.services.ClearCachePeriodicWorker;
import in.swiggy.android.services.EdmPostFeedbackWorker;
import in.swiggy.android.services.FetchUserAddressesWorker;
import in.swiggy.android.services.FetchUserProfileWorker;
import in.swiggy.android.services.ImRatingSubmitWorker;
import in.swiggy.android.services.ImageCachingUtilWorker;
import in.swiggy.android.services.OverlaysEventWorker;
import in.swiggy.android.services.SendFeedBackWorker;
import in.swiggy.android.services.SyncSettingsWorker;
import in.swiggy.android.services.UserLogoutWorker;
import in.swiggy.android.services.WebAssetBackupWorker;
import in.swiggy.android.services.WebResourceDownloadWorker;
import in.swiggy.android.services.devicedetails.DeviceDetailsPeriodicWorker;
import in.swiggy.android.services.devicedetails.DeviceDetailsWorker;
import in.swiggy.android.services.network.NetworkPreHeatWorker;
import in.swiggy.android.services.precache.AssetPreCacheWorker;
import in.swiggy.android.services.precache.NetworkAssetPreCacheWorker;
import in.swiggy.android.tejas.feature.chatnotification.api.IChatNotificationApi;
import in.swiggy.android.tejas.feature.edm.IEdmApi;
import in.swiggy.android.tejas.feature.tns.IFnaApi;
import in.swiggy.android.tejas.rating.IRatingDismissApi;
import in.swiggy.android.tejas.rating.IRatingSubmitApi;
import in.swiggy.android.utils.deviceinfo.DeviceInfoLoggerWorker;
import in.swiggy.android.utils.media.MediaCodecLoggerWorker;
import org.bouncycastle.crypto.params.Argon2Parameters;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class s1 implements in.swiggy.android.commons.dagger.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40259a;
    public final /* synthetic */ v1 b;

    public /* synthetic */ s1(v1 v1Var, int i2) {
        this.f40259a = i2;
        this.b = v1Var;
    }

    @Override // in.swiggy.android.commons.dagger.a
    public final androidx.work.q a(Context context, WorkerParameters workerParameters) {
        int i2 = this.f40259a;
        v1 v1Var = this.b;
        switch (i2) {
            case 0:
                w1 w1Var = v1Var.f40412a;
                return new RefundFeedbackWorker(context, workerParameters, new in.swiggy.android.tejas.feature.order.refund.c(in.swiggy.android.food.pageviewmodels.a0.u((Retrofit) w1Var.W.get()), in.swiggy.android.launchApi.aggregated.b.r((Retrofit) w1Var.c6.get())));
            case 1:
                w1 w1Var2 = v1Var.f40412a;
                return new FingerprintEventWorker(context, workerParameters, (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get(), new in.swiggy.android.feature.fingerprint.c((in.swiggy.android.feature.fingerprint.b) w1Var2.w6.get(), new androidx.constraintlayout.core.motion.utils.f((in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get(), (Context) w1Var2.f40460e.f27364a, (SharedPreferences) w1Var2.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get(), (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get(), (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get(), (IFeatureFlags) w1Var2.f40463h.get(), (in.swiggy.android.commoninterfaces.d) w1Var2.f40461f.get())), (in.swiggy.android.feature.fingerprint.b) w1Var2.w6.get(), (in.swiggy.android.tejas.feature.dataplatform.b) w1Var2.m2.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get(), (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get(), (in.swiggy.android.feature.fingerprint.a) w1Var2.x6.get(), (SharedPreferences) w1Var2.f40459d.get());
            case 2:
                w1 w1Var3 = v1Var.f40412a;
                return new ClearCachePeriodicWorker(context, workerParameters, (in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get(), (SharedPreferences) w1Var3.f40459d.get(), in.swiggy.android.tejas.feature.trackv3.b.d((Application) w1Var3.f40460e.f27364a));
            case 3:
                w1 w1Var4 = v1Var.f40412a;
                return new ClearCacheWorker(context, workerParameters, (SharedPreferences) w1Var4.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get());
            case 4:
                w1 w1Var5 = v1Var.f40412a;
                in.swiggy.android.notificationkit.chatnotification.utils.a aVar = (in.swiggy.android.notificationkit.chatnotification.utils.a) w1Var5.C6.get();
                Retrofit retrofit = (Retrofit) w1Var5.U5.get();
                in.swiggy.android.tejas.a aVar2 = in.swiggy.android.tejas.a.INSTANCE;
                return new ChatNotificationReplyWorker(context, workerParameters, aVar, new in.swiggy.android.tejas.feature.chatnotification.a((IChatNotificationApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, IChatNotificationApi.class), new in.swiggy.android.tejas.e()), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get());
            case 5:
                w1 w1Var6 = v1Var.f40412a;
                return new AssetPreCacheWorker(context, workerParameters, (in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get(), w1Var6.e());
            case 6:
                w1 w1Var7 = v1Var.f40412a;
                return new NetworkAssetPreCacheWorker(context, workerParameters, (in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get(), w1Var7.e());
            case 7:
                w1 w1Var8 = v1Var.f40412a;
                return new NetworkPreHeatWorker(context, workerParameters, (in.swiggy.android.analytics.newrelic.b) w1Var8.f40465j.get(), new in.swiggy.android.services.network.handlers.a(w1Var8.w().build()));
            case 8:
                w1 w1Var9 = v1Var.f40412a;
                Retrofit retrofit3 = (Retrofit) w1Var9.R5.get();
                in.swiggy.android.tejas.a aVar3 = in.swiggy.android.tejas.a.INSTANCE;
                aVar3.getClass();
                retrofit3.getClass();
                Object objCreate = retrofit3.create(IEdmApi.class);
                objCreate.getClass();
                in.swiggy.android.commons.utils.gson.c cVarK = in.swiggy.android.config.e.k();
                Retrofit retrofit4 = (Retrofit) w1Var9.G3.get();
                aVar3.getClass();
                retrofit4.getClass();
                Object objCreate2 = retrofit4.create(IRatingDismissApi.class);
                objCreate2.getClass();
                return new EdmPostFeedbackWorker(context, workerParameters, (IEdmApi) objCreate, cVarK, (IRatingDismissApi) objCreate2);
            case 9:
                return new DashFeedbackWorker(context, workerParameters, in.swiggy.android.config.e.k(), new in.swiggy.android.tejas.feature.feedback.b(v1Var.f40412a.C()));
            case 10:
                w1 w1Var10 = v1Var.f40412a;
                return new FetchUserProfileWorker(context, workerParameters, (in.swiggy.android.repositories.interfaces.a) w1Var10.o.get(), new in.swiggy.android.tejas.feature.user.l(w1Var10.Q0()), w1Var10.h0(), (in.swiggy.android.commons.ozone.a) w1Var10.M5.get(), dagger.internal.b.a(w1Var10.P));
            case 11:
                w1 w1Var11 = v1Var.f40412a;
                return new OverlaysEventWorker(context, workerParameters, (SharedPreferences) w1Var11.f40459d.get(), (in.swiggy.android.analytics.interfaces.a) w1Var11.N.get(), (in.swiggy.android.overlay.handler.b) w1Var11.J6.get(), (IFeatureFlags) w1Var11.f40463h.get());
            case 12:
                w1 w1Var12 = v1Var.f40412a;
                return new ImageCachingUtilWorker(context, workerParameters, new in.swiggy.android.utils.r((in.swiggy.android.commoninterfaces.e) w1Var12.f40464i.get(), (in.swiggy.android.analytics.newrelic.b) w1Var12.f40465j.get(), (SharedPreferences) w1Var12.f40459d.get()));
            case 13:
                return new SyncAdIdWorker(context, workerParameters, (SharedPreferences) v1Var.f40412a.f40459d.get());
            case 14:
                w1 w1Var13 = v1Var.f40412a;
                return new DeviceInfoLoggerWorker(context, workerParameters, (in.swiggy.android.analytics.newrelic.b) w1Var13.f40465j.get(), (SharedPreferences) w1Var13.f40459d.get());
            case 15:
                return new MediaCodecLoggerWorker(context, workerParameters, (in.swiggy.android.analytics.newrelic.b) v1Var.f40412a.f40465j.get());
            case 16:
                w1 w1Var14 = v1Var.f40412a;
                return new DeviceDetailsWorker(context, workerParameters, (in.swiggy.android.tejas.feature.dataplatform.b) w1Var14.m2.get(), (SharedPreferences) w1Var14.f40459d.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var14.t.get());
            case 17:
                w1 w1Var15 = v1Var.f40412a;
                return new DeviceDetailsPeriodicWorker(context, workerParameters, (in.swiggy.android.tejas.feature.dataplatform.b) w1Var15.m2.get(), (SharedPreferences) w1Var15.f40459d.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var15.t.get());
            case 18:
                w1 w1Var16 = v1Var.f40412a;
                return new DeviceIdWorker(context, workerParameters, (IFnaApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var16.M6.get(), IFnaApi.class), (in.swiggy.android.commons.utils.contextservice.c) w1Var16.t.get(), (SharedPreferences) w1Var16.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var16.v.get(), (in.swiggy.android.repositories.interfaces.a) w1Var16.o.get());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.commons.utils.gson.c cVarK2 = in.swiggy.android.config.e.k();
                Retrofit retrofit5 = (Retrofit) v1Var.f40412a.L5.get();
                in.swiggy.android.tejas.a.INSTANCE.getClass();
                retrofit5.getClass();
                Object objCreate3 = retrofit5.create(IRatingSubmitApi.class);
                objCreate3.getClass();
                return new ImRatingSubmitWorker(context, workerParameters, cVarK2, (IRatingSubmitApi) objCreate3);
            case 20:
                w1 w1Var17 = v1Var.f40412a;
                return new FetchUserAddressesWorker(context, workerParameters, (in.swiggy.android.repositories.interfaces.a) w1Var17.o.get(), w1Var17.v());
            case 21:
                return new AppIconSchedulerWorker(context, workerParameters, (in.swiggy.android.feature.dynamicAppIcon.d) v1Var.f40412a.V6.get());
            case 22:
                return new CachePartitionLoggerWorker(context, workerParameters, (in.swiggy.android.analytics.newrelic.b) v1Var.f40412a.f40465j.get());
            case 23:
                w1 w1Var18 = v1Var.f40412a;
                return new ScreenshotUploadWorker(context, workerParameters, (in.swiggy.android.screenshotcapture.kit.n) w1Var18.q2.get(), w1Var18.g());
            case 24:
                w1 w1Var19 = v1Var.f40412a;
                return new KabootarDismissNotification(context, workerParameters, (in.swiggy.android.analytics.interfaces.a) w1Var19.N.get(), (in.swiggy.android.tejas.network.b) w1Var19.f6.get());
            case 25:
                return new SendFeedBackWorker(context, workerParameters, in.swiggy.android.config.e.k(), (in.swiggy.android.tejas.network.b) v1Var.f40412a.f6.get());
            case 26:
                w1 w1Var20 = v1Var.f40412a;
                return new SyncSettingsWorker(context, workerParameters, (SharedPreferences) w1Var20.f40459d.get(), (in.swiggy.android.repositories.interfaces.b) w1Var20.f40466k.get(), (in.swiggy.android.analytics.newrelic.b) w1Var20.f40465j.get(), (in.swiggy.android.tejas.network.b) w1Var20.f6.get(), (in.swiggy.android.tejas.feature.settings.repository.a) w1Var20.k6.get(), dagger.internal.b.a(w1Var20.f40463h), dagger.internal.b.a(w1Var20.f40464i), (in.swiggy.android.feature.featureFlags.v2.d) w1Var20.l6.get(), (in.swiggy.android.feature.featureFlags.v2.usecase.a) w1Var20.m6.get(), (in.swiggy.android.feature.featureFlags.v2.conflict.b) w1Var20.n6.get());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                w1 w1Var21 = v1Var.f40412a;
                return new UserLogoutWorker(context, workerParameters, (in.swiggy.android.differentialapps.b) w1Var21.s.get(), (in.swiggy.android.tejas.network.b) w1Var21.f6.get());
            case 28:
                w1 w1Var22 = v1Var.f40412a;
                return new WebResourceDownloadWorker(context, workerParameters, new in.swiggy.android.web.utility.e((Context) w1Var22.f40460e.f27364a, new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g((in.swiggy.android.web.tejas.resources.g) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var22.q6.get(), in.swiggy.android.web.tejas.resources.g.class), new in.swiggy.android.mxn_common.helpers.b(10)), new in.swiggy.android.mndutils.m(22, (in.swiggy.android.web.tejas.filedownload.e) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var22.r6.get(), in.swiggy.android.web.tejas.filedownload.e.class), new in.swiggy.android.mxn.feature.floatingwidget.view.a(10)), (in.swiggy.android.web.utility.f) w1Var22.s6.get(), (SharedPreferences) w1Var22.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var22.f40465j.get(), (IFeatureFlags) w1Var22.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var22.s.get()));
            default:
                w1 w1Var23 = v1Var.f40412a;
                return new WebAssetBackupWorker(context, workerParameters, new in.swiggy.android.web.utility.d((Context) w1Var23.f40460e.f27364a, (in.swiggy.android.web.utility.f) w1Var23.s6.get(), (SharedPreferences) w1Var23.f40459d.get()), (in.swiggy.android.commons.utils.a) w1Var23.f40467l.get());
        }
    }
}
