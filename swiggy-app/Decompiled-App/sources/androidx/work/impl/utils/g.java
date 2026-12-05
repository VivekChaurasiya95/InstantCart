package androidx.work.impl.utils;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetFileDescriptor;
import android.media.MediaDrm;
import android.os.Handler;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.EditText;
import androidx.appcompat.app.w;
import androidx.work.impl.WorkDatabase;
import com.facebook.internal.x;
import com.facebook.network.connectionclass.ConnectionQuality;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.installations.FirebaseInstallations;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.nux.services.LoginSignupServices;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuOfferNudge;
import in.swiggy.android.view.SwiggyEditText;
import in.swiggy.swiggylytics.core.impl.EventStorage;
import in.swiggy.swiggylytics.core.impl.SwiggylyticsCore;
import in.swiggy.swiggylytics.core.interfaces.ILogger;
import in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker;
import in.swiggy.swiggylytics.core.metadata.MetaStore;
import in.swiggy.swiggylytics.core.models.Batch;
import in.swiggy.swiggylytics.core.models.Event;
import java.io.ByteArrayInputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import pl.bclogic.pulsator4droid.library.PulsatorLayout;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12755a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i2) {
        this.f12755a = i2;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2;
        byte[] propertyByteArray = null;
        int i3 = 0;
        switch (this.f12755a) {
            case 0:
                WorkDatabase workDatabase = (WorkDatabase) ((w) this.b).f330a;
                Long lI = workDatabase.y().i("next_alarm_manager_id");
                int iLongValue = lI != null ? (int) lI.longValue() : 0;
                workDatabase.y().k(new androidx.work.impl.model.d("next_alarm_manager_id", Long.valueOf(iLongValue != Integer.MAX_VALUE ? iLongValue + 1 : 0)));
                return Integer.valueOf(iLongValue);
            case 1:
                return (AssetFileDescriptor) this.b;
            case 2:
                return com.airbnb.lottie.n.g(x.G0((ByteArrayInputStream) this.b), null);
            case 3:
                return ((FirebaseInstallations) this.b).deleteFirebaseInstallationId();
            case 4:
                CommonAppApplication commonAppApplication = (CommonAppApplication) this.b;
                String str = CommonAppApplication.c0;
                dagger.a aVar = commonAppApplication.f29220f;
                if (aVar == null) {
                    Intrinsics.l("mUser");
                    throw null;
                }
                ((in.swiggy.android.swiggylocation.persistable.a) ((in.swiggy.android.repositories.interfaces.a) aVar.get())).f();
                dagger.a aVar2 = commonAppApplication.f29227m;
                if (aVar2 == null) {
                    Intrinsics.l("cartOperationsService");
                    throw null;
                }
                ((ICartOperationsService) aVar2.get()).saveAllFoodCartsForAllScopes();
                dagger.a aVar3 = commonAppApplication.f29227m;
                if (aVar3 == null) {
                    Intrinsics.l("cartOperationsService");
                    throw null;
                }
                ((ICartOperationsService) aVar3.get()).saveInstamartCart();
                dagger.a aVar4 = commonAppApplication.p;
                if (aVar4 != null) {
                    ((in.swiggy.android.repositories.saveablecontexts.d) aVar4.get()).f();
                    return Boolean.TRUE;
                }
                Intrinsics.l("lazyRestaurantsContext");
                throw null;
            case 5:
                in.swiggy.android.application.b bVar = (in.swiggy.android.application.b) this.b;
                if (bVar.h().get() != null && ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) bVar.h().get())).T()) {
                    FirebaseCrashlytics.getInstance().setUserId(((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) bVar.h().get())).t());
                }
                return Boolean.TRUE;
            case 6:
                EditText editText = (EditText) this.b;
                editText.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0));
                editText.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0));
                return Boolean.TRUE;
            case 7:
                ((in.swiggy.android.feature.landing.service.c) this.b).a().P.scrollBy(1, 0);
                return Unit.f87273a;
            case 8:
                ((in.swiggy.android.feature.web.service.e) this.b).f50682j.O0().clearHistory();
                return null;
            case 9:
                ((MenuOfferNudge) ((Ref$ObjectRef) this.b).f87429a).t();
                return Unit.f87273a;
            case 10:
                in.swiggy.android.menu.tabsection.a aVar5 = (in.swiggy.android.menu.tabsection.a) this.b;
                if (aVar5.f56028g == aVar5.f56030i.b) {
                    aVar5.o.f(true);
                    aVar5.p.f(in.swiggy.android.menu.d.menu_category_tab_item_gredient);
                }
                return Unit.f87273a;
            case 11:
                new Handler().postDelayed(new in.swiggy.android.imOverlay.ui.b((SwiggyEditText) this.b, 3), 10L);
                return Boolean.TRUE;
            case 12:
                PulsatorLayout pulsatorLayout = (PulsatorLayout) this.b;
                synchronized (pulsatorLayout) {
                    AnimatorSet animatorSet = pulsatorLayout.f90854h;
                    if (animatorSet != null && pulsatorLayout.f90859m) {
                        animatorSet.end();
                    }
                }
                return Boolean.TRUE;
            case 13:
                in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) this.b;
                if (!oVar.s().getBoolean("drm-id", false)) {
                    in.swiggy.android.repositories.interfaces.a aVar6 = oVar.x;
                    if (aVar6 == null) {
                        Intrinsics.l(LogSubCategory.Action.USER);
                        throw null;
                    }
                    if (((in.swiggy.android.repositories.saveablecontexts.f) aVar6).T()) {
                        in.swiggy.android.analytics.interfaces.a aVarO = oVar.o();
                        UUID uuid = in.swiggy.android.commons.utils.d.b;
                        try {
                            propertyByteArray = new MediaDrm(com.google.android.exoplayer2.h.f17825d).getPropertyByteArray("deviceUniqueId");
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        if (propertyByteArray == null || propertyByteArray.length == 0) {
                            try {
                                propertyByteArray = new MediaDrm(com.google.android.exoplayer2.h.f17826e).getPropertyByteArray("deviceUniqueId");
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                        }
                        if (propertyByteArray == null || propertyByteArray.length == 0) {
                            try {
                                propertyByteArray = new MediaDrm(com.google.android.exoplayer2.h.f17824c).getPropertyByteArray("deviceUniqueId");
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                        }
                        if (propertyByteArray == null || propertyByteArray.length == 0) {
                            try {
                                propertyByteArray = new MediaDrm(in.swiggy.android.commons.utils.d.b).getPropertyByteArray("deviceUniqueId");
                            } catch (Exception e5) {
                                e5.printStackTrace();
                            }
                        }
                        in.swiggy.android.analytics.gtm.c cVarT = aVarO.t("ux4-home-page", "drm-id", propertyByteArray != null ? com.google.android.gms.common.util.d.a(propertyByteArray).toLowerCase() : "", 9999);
                        cVarT.getClass();
                        oVar.o().a(cVarT);
                        SharedPreferences.Editor editorEdit = oVar.s().edit();
                        editorEdit.putBoolean("drm-id", true);
                        editorEdit.apply();
                    }
                    break;
                }
                return Boolean.TRUE;
            case 14:
                in.swiggy.android.networkutils.c cVar = (in.swiggy.android.networkutils.c) this.b;
                in.swiggy.android.repositories.interfaces.a aVar7 = cVar.f60314a;
                com.bumptech.glide.manager.q qVarD = com.bumptech.glide.manager.q.d();
                Context applicationContext = ((CommonAppApplication) cVar.f60317e).getApplicationContext();
                applicationContext.getClass();
                ConnectionQuality connectionQualityC = qVarD.c(applicationContext);
                if (connectionQualityC != null && connectionQualityC == ConnectionQuality.POOR) {
                    int i4 = in.swiggy.android.networkutils.c.f60312g + 1;
                    in.swiggy.android.networkutils.c.f60312g = i4;
                    if (i4 >= in.swiggy.android.networkutils.c.f60313h) {
                        ((in.swiggy.android.repositories.saveablecontexts.f) aVar7).T.onNext(Boolean.TRUE);
                        in.swiggy.android.networkutils.c.f60312g = 0;
                    }
                } else if (connectionQualityC != ConnectionQuality.MODERATE || (i2 = in.swiggy.android.networkutils.c.f60312g) < in.swiggy.android.networkutils.c.f60313h / 2) {
                    in.swiggy.android.networkutils.c.f60312g = 0;
                } else {
                    int i5 = i2 + 1;
                    in.swiggy.android.networkutils.c.f60312g = i5;
                    if (i5 >= in.swiggy.android.networkutils.c.f60313h) {
                        ((in.swiggy.android.repositories.saveablecontexts.f) aVar7).T.onNext(Boolean.TRUE);
                        in.swiggy.android.networkutils.c.f60312g = 0;
                    }
                }
                return Boolean.TRUE;
            case 15:
                new Handler().postDelayed(new in.swiggy.android.nux.services.c((LoginSignupServices) this.b, i3), 10L);
                return Boolean.TRUE;
            case 16:
                in.swiggy.android.swiggylocation.persistable.a aVar8 = (in.swiggy.android.swiggylocation.persistable.a) this.b;
                com.facebook.appevents.internal.e.P(aVar8.b, aVar8.d(), in.swiggy.android.tejas.commons.utils.a.a().c(aVar8.b()));
                return Unit.f87273a;
            case 17:
                Batch batch = (Batch) this.b;
                MetaStore metaStore = EventStorage.f85498a;
                Iterator it = batch.f85615a.iterator();
                while (it.hasNext()) {
                    EventStorage.f85499c.x().c(((Event) it.next()).j());
                }
                DbEventMetadataTracker.get().a(EventStorage.f85498a, batch.f85615a);
                return Boolean.TRUE;
            default:
                SwiggylyticsCore swiggylyticsCore = (SwiggylyticsCore) this.b;
                ILogger iLogger = swiggylyticsCore.b;
                try {
                    SwiggylyticsCore.DbCountSnapshot dbCountSnapshotE = swiggylyticsCore.e();
                    HashMap map = new HashMap();
                    map.put("timestamp_ms", Long.valueOf(System.currentTimeMillis()));
                    SwiggylyticsCore.r(map, dbCountSnapshotE);
                    swiggylyticsCore.f("swiggylytics_app_background_db_snapshot", map);
                    break;
                } catch (Exception e6) {
                    iLogger.e("SwiggylyticsCore", "Failed background DB snapshot instrumentation: " + e6.getMessage());
                    iLogger.b(e6);
                }
                return new Object();
        }
    }
}
