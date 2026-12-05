package in.swiggy.android.imCart.usecase;

import android.content.SharedPreferences;
import defpackage.e;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.instamart.repository.i;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.l;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f52474a;
    public final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.imCart.data.persistance.a f52475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f52476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f52477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f52478f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f52479g;

    public b(IFeatureFlags iFeatureFlags, i iVar, in.swiggy.android.imCart.data.persistance.a aVar, in.swiggy.android.analytics.newrelic.b bVar) {
        this.f52474a = iFeatureFlags;
        this.b = iVar;
        this.f52475c = aVar;
        this.f52476d = bVar;
        final int i2 = 0;
        this.f52477e = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imCart.usecase.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String value;
                int i3 = i2;
                b bVar2 = this.b;
                switch (i3) {
                    case 0:
                        value = bVar2.f52474a.getValue("an_enable_im_cart_sync");
                        break;
                    case 1:
                        String value2 = bVar2.f52474a.getValue("android_im_cart_expired_ttl");
                        return value2 == null ? "20" : value2;
                    default:
                        value = bVar2.f52474a.getValue("im_cart_sync_fix");
                        break;
                }
                return com.airbnb.lottie.compose.a.i("true", value, false);
            }
        });
        final int i3 = 1;
        this.f52478f = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imCart.usecase.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String value;
                int i4 = i3;
                b bVar2 = this.b;
                switch (i4) {
                    case 0:
                        value = bVar2.f52474a.getValue("an_enable_im_cart_sync");
                        break;
                    case 1:
                        String value2 = bVar2.f52474a.getValue("android_im_cart_expired_ttl");
                        return value2 == null ? "20" : value2;
                    default:
                        value = bVar2.f52474a.getValue("im_cart_sync_fix");
                        break;
                }
                return com.airbnb.lottie.compose.a.i("true", value, false);
            }
        });
        final int i4 = 2;
        this.f52479g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imCart.usecase.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String value;
                int i5 = i4;
                b bVar2 = this.b;
                switch (i5) {
                    case 0:
                        value = bVar2.f52474a.getValue("an_enable_im_cart_sync");
                        break;
                    case 1:
                        String value2 = bVar2.f52474a.getValue("android_im_cart_expired_ttl");
                        return value2 == null ? "20" : value2;
                    default:
                        value = bVar2.f52474a.getValue("im_cart_sync_fix");
                        break;
                }
                return com.airbnb.lottie.compose.a.i("true", value, false);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object a(in.swiggy.android.imCart.data.i iVar, boolean z, ContinuationImpl continuationImpl) {
        FlushCartIfTtlExpiredUseCaseImpl$invoke$1 flushCartIfTtlExpiredUseCaseImpl$invoke$1;
        long j2;
        long j3;
        long j4;
        i iVar2 = this.b;
        LinkedHashMap linkedHashMap = iVar2.f54083c;
        if (continuationImpl instanceof FlushCartIfTtlExpiredUseCaseImpl$invoke$1) {
            flushCartIfTtlExpiredUseCaseImpl$invoke$1 = (FlushCartIfTtlExpiredUseCaseImpl$invoke$1) continuationImpl;
            int i2 = flushCartIfTtlExpiredUseCaseImpl$invoke$1.f52472f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flushCartIfTtlExpiredUseCaseImpl$invoke$1.f52472f = i2 - Integer.MIN_VALUE;
            } else {
                flushCartIfTtlExpiredUseCaseImpl$invoke$1 = new FlushCartIfTtlExpiredUseCaseImpl$invoke$1(this, continuationImpl);
            }
        } else {
            flushCartIfTtlExpiredUseCaseImpl$invoke$1 = new FlushCartIfTtlExpiredUseCaseImpl$invoke$1(this, continuationImpl);
        }
        Object obj = flushCartIfTtlExpiredUseCaseImpl$invoke$1.f52470d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = flushCartIfTtlExpiredUseCaseImpl$invoke$1.f52472f;
        if (i3 == 0) {
            l.b(obj);
            if (!((Boolean) this.f52477e.getF87262a()).booleanValue() || !((Boolean) this.f52479g.getF87262a()).booleanValue()) {
                return Boolean.FALSE;
            }
            if (z) {
                linkedHashMap.put("CART_TTL_CHECK_DONE_THIS_SESSION", String.valueOf(false));
            }
            String str = (String) linkedHashMap.get("CART_TTL_CHECK_DONE_THIS_SESSION");
            if (str != null ? Boolean.parseBoolean(str) : false) {
                return Boolean.FALSE;
            }
            long j5 = ((SharedPreferences) iVar2.f54082a.get()).getLong("PREF_CART_LAST_UPDATED_TS", 0L);
            Long lValueOf = j5 != 0 ? Long.valueOf(j5) : null;
            long jLongValue = lValueOf != null ? lValueOf.longValue() : 0L;
            Long lT0 = StringsKt.t0((String) this.f52478f.getF87262a());
            long jLongValue2 = lT0 != null ? lT0.longValue() : 30L;
            if (jLongValue2 <= 0) {
                return Boolean.FALSE;
            }
            linkedHashMap.put("CART_TTL_CHECK_DONE_THIS_SESSION", String.valueOf(true));
            long millis = TimeUnit.MINUTES.toMillis(jLongValue2);
            if (iVar == null || System.currentTimeMillis() - jLongValue <= millis) {
                iVar2.d(new Long(System.currentTimeMillis()));
                return Boolean.FALSE;
            }
            flushCartIfTtlExpiredUseCaseImpl$invoke$1.f52468a = jLongValue;
            flushCartIfTtlExpiredUseCaseImpl$invoke$1.b = jLongValue2;
            flushCartIfTtlExpiredUseCaseImpl$invoke$1.f52469c = millis;
            flushCartIfTtlExpiredUseCaseImpl$invoke$1.f52472f = 1;
            Unit unitA = this.f52475c.f52324a.a();
            if (unitA != coroutineSingletons) {
                unitA = Unit.f87273a;
            }
            if (unitA == coroutineSingletons) {
                return coroutineSingletons;
            }
            j2 = jLongValue;
            j3 = millis;
            j4 = jLongValue2;
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j3 = flushCartIfTtlExpiredUseCaseImpl$invoke$1.f52469c;
            j4 = flushCartIfTtlExpiredUseCaseImpl$invoke$1.b;
            j2 = flushCartIfTtlExpiredUseCaseImpl$invoke$1.f52468a;
            l.b(obj);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f52476d.a("im_cart_flush_nr", p0.e(new Pair("im_cart_flush_reason", "ttl_expired"), new Pair("im_cart_flush_ttl_minutes", Long.valueOf(j4)), new Pair("im_cart_flush_ttl_millis", Long.valueOf(j3)), new Pair("im_cart_flush_elapsed_millis", Long.valueOf(jCurrentTimeMillis - j2)), new Pair("im_cart_flush_last_updated", Long.valueOf(j2)), new Pair("im_cart_flush_logged_at", Long.valueOf(jCurrentTimeMillis))));
        iVar2.d(new Long(System.currentTimeMillis()));
        return Boolean.TRUE;
    }
}
