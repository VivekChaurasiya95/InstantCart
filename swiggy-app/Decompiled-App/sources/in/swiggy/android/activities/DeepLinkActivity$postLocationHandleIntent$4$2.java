package in.swiggy.android.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.location.LocationManager;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.DeepLinkActivity$postLocationHandleIntent$4$2", f = "DeepLinkActivity.kt", l = {619}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DeepLinkActivity$postLocationHandleIntent$4$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29761a;
    public final /* synthetic */ DeepLinkActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f29762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f29763d;

    /* JADX INFO: renamed from: in.swiggy.android.activities.DeepLinkActivity$postLocationHandleIntent$4$2$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.DeepLinkActivity$postLocationHandleIntent$4$2$2", f = "DeepLinkActivity.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ DeepLinkActivity f29764a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DeepLinkActivity deepLinkActivity, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f29764a = deepLinkActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass2(this.f29764a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            DeepLinkActivity deepLinkActivity = this.f29764a;
            Object obj2 = deepLinkActivity.N0().get();
            obj2.getClass();
            if (in.swiggy.android.apputils.g0.a((IFeatureFlags) obj2)) {
                String dataString = deepLinkActivity.getIntent().getDataString();
                if (dataString == null) {
                    dataString = "";
                }
                kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                Map mapQ = androidx.compose.ui.unit.a.q("deeplink", dataString);
                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                rVar2.getClass();
                z1 z1Var = z1.f88597a;
                deepLinkActivity.a1().a(deepLinkActivity.a1().f(9999, "DeepLinkActivity", "start_up_flow", "deeplink_handler_reached", rVar2.d(new kotlinx.serialization.internal.r0(z1Var, z1Var), mapQ)));
            }
            dagger.a aVar = deepLinkActivity.F;
            if (aVar == null) {
                Intrinsics.l("deepLinkHandler");
                throw null;
            }
            Object obj3 = aVar.get();
            obj3.getClass();
            Intent intent = deepLinkActivity.getIntent();
            intent.getClass();
            if (((in.swiggy.android.deeplink.c) obj3).a(intent, deepLinkActivity, true) == null) {
                String dataString2 = deepLinkActivity.getIntent().getDataString();
                Object obj4 = deepLinkActivity.N0().get();
                obj4.getClass();
                if (androidx.camera.core.c.v((IFeatureFlags) obj4, dataString2)) {
                    int i2 = HomeActivity.r2;
                    Intent intent2 = new Intent(deepLinkActivity, (Class<?>) HomeActivity.class);
                    intent2.addFlags(603979776);
                    intent2.putExtra("launchReferrer", (String) null);
                    deepLinkActivity.startActivity(intent2);
                } else {
                    Intent intent3 = deepLinkActivity.getIntent();
                    intent3.getClass();
                    deepLinkActivity.k1(intent3);
                }
            } else {
                in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
                LocationManager locationManager = deepLinkActivity.C;
                if (locationManager == null) {
                    Intrinsics.l("locationManager");
                    throw null;
                }
                in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.a("", com.facebook.appevents.c.f(deepLinkActivity, locationManager), new LinkedHashMap()));
            }
            in.swiggy.android.perfmetrics.b bVar2 = in.swiggy.android.perfmetrics.h.f62120a;
            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.e(in.swiggy.android.perfmetrics.h.f62127i ? "notification" : "deeplink", false));
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeepLinkActivity$postLocationHandleIntent$4$2(DeepLinkActivity deepLinkActivity, String str, String str2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = deepLinkActivity;
        this.f29762c = str;
        this.f29763d = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DeepLinkActivity$postLocationHandleIntent$4$2(this.b, this.f29762c, this.f29763d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeepLinkActivity$postLocationHandleIntent$4$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0082 A[EDGE_INSN: B:30:0x0082->B:31:0x0084 BREAK  A[LOOP:0: B:25:0x006c->B:38:?]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f29761a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            DeepLinkActivity deepLinkActivity = this.b;
            SharedPreferences.Editor editorEdit = ((SharedPreferences) deepLinkActivity.d1().get()).edit();
            String str2 = this.f29762c;
            editorEdit.putString("app_launch_url", str2).apply();
            String str3 = this.f29763d;
            editorEdit.putString("app_launch_referrer", str3 == null ? "" : str3).apply();
            if (!com.google.android.play.core.appupdate.b.t0(str2)) {
                if (str3 != null && str3.length() != 0) {
                    List list = in.swiggy.android.constants.h.f39059c;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                str = "external";
                                break;
                            }
                            if (kotlin.text.x.x(str3, (String) it.next(), false)) {
                                str = "seo";
                                break;
                            }
                        }
                    } else {
                        str = "external";
                        break;
                    }
                } else {
                    str = "external";
                    break;
                }
            } else {
                str = "direct";
            }
            editorEdit.putString("app_launch_source", str).apply();
            kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
            kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(deepLinkActivity, null);
            this.f29761a = 1;
            if (kotlinx.coroutines.n.D(dVar, anonymousClass2, this) == coroutineSingletons) {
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
