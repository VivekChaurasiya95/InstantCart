package in.swiggy.android.analytics_sdk;

import android.content.SharedPreferences;
import com.google.android.gms.maps.l;
import com.google.android.gms.measurement.internal.w;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.analytics.gtm.h;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.g;
import in.swiggy.koordinates.compass.core.dataModels.j;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.b1;
import kotlinx.coroutines.n;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicBoolean f30144e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f30145a;
    public final in.swiggy.android.analytics.newrelic.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.exoplayer2.text.pgs.c f30146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f30147d;

    public d(h hVar, in.swiggy.android.analytics.newrelic.b bVar, com.google.android.exoplayer2.text.pgs.c cVar, f fVar) {
        hVar.getClass();
        bVar.getClass();
        fVar.getClass();
        this.f30145a = hVar;
        this.b = bVar;
        this.f30146c = cVar;
        this.f30147d = fVar;
    }

    public final void a(Function0 function0) {
        String name;
        if (f30144e.compareAndSet(false, true)) {
            f fVar = this.f30147d;
            fVar.getClass();
            if (f.class.isAnonymousClass()) {
                name = f.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = f.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            LogInstrumentation.d(name, "Initializing Klytics SDK");
            in.swiggy.klytics.singleton.b.f84654a = new g(fVar.f30160a);
            String string = fVar.f30161c.getString("adId", "");
            boolean z = fVar.f30161c.getBoolean(in.swiggy.android.tejas.commons.oldapi.utils.a.FREEBIE_TYPE_OPTIN, false);
            String strT = com.bumptech.glide.d.T(fVar.f30162d, fVar.f30161c);
            in.swiggy.klytics.singleton.b.a();
            l lVar = in.swiggy.klytics.singleton.a.f84653c;
            if (lVar == null) {
                Intrinsics.l(CLConstants.DYNAMIC_DATA_FIELD);
                throw null;
            }
            ((co.touchlab.kermit.e) lVar.f21199h).f12960a = strT;
            in.swiggy.klytics.model.input.a aVar = new in.swiggy.klytics.model.input.a(string != null ? string : "", z);
            in.swiggy.klytics.singleton.b.a();
            l lVar2 = in.swiggy.klytics.singleton.a.f84653c;
            if (lVar2 == null) {
                Intrinsics.l(CLConstants.DYNAMIC_DATA_FIELD);
                throw null;
            }
            ((co.touchlab.kermit.e) lVar2.f21194c).f12960a = aVar;
            in.swiggy.android.web.intentChooser.a aVar2 = fVar.b;
            in.swiggy.koordinates.core.e eVar = ((j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar2.b)).f85010f.getValue()).f84864a;
            in.swiggy.klytics.model.input.d dVar = new in.swiggy.klytics.model.input.d(eVar.f85061a, eVar.b);
            if (in.swiggy.klytics.singleton.b.f84654a == null) {
                Intrinsics.l("core");
                throw null;
            }
            l lVar3 = in.swiggy.klytics.singleton.a.f84653c;
            if (lVar3 == null) {
                Intrinsics.l(CLConstants.DYNAMIC_DATA_FIELD);
                throw null;
            }
            ((co.touchlab.kermit.e) lVar3.b).f12960a = dVar;
            n.w(b1.f87717a, null, null, new KlyticsDataSyncer$startListeningForLocationChanges$2(aVar2, null), 3);
            e eVar2 = new e(aVar2);
            in.swiggy.android.repositories.interfaces.a aVar3 = (in.swiggy.android.repositories.interfaces.a) aVar2.f68555c;
            com.payu.otpparser.d.c0(aVar3);
            ((in.swiggy.android.repositories.saveablecontexts.f) aVar3).V.add(eVar2);
            String str = in.swiggy.android.analytics.gtm.b.f30011c;
            if (str == null) {
                str = "-";
            }
            in.swiggy.klytics.singleton.b.a();
            l lVar4 = in.swiggy.klytics.singleton.a.f84653c;
            if (lVar4 == null) {
                Intrinsics.l(CLConstants.DYNAMIC_DATA_FIELD);
                throw null;
            }
            ((co.touchlab.kermit.e) lVar4.f21198g).f12960a = str;
            String str2 = com.bumptech.glide.d.e0(in.swiggy.android.analytics.gtm.b.f30014f) ? in.swiggy.android.analytics.gtm.b.f30014f : "-";
            in.swiggy.klytics.singleton.b.a();
            l lVar5 = in.swiggy.klytics.singleton.a.f84653c;
            if (lVar5 == null) {
                Intrinsics.l(CLConstants.DYNAMIC_DATA_FIELD);
                throw null;
            }
            ((co.touchlab.kermit.e) lVar5.f21197f).f12960a = str2;
            in.swiggy.android.analytics.gtm.b.f30012d = new w(28);
        }
        long jA = in.swiggy.android.analytics.gtm.c.a((SharedPreferences) this.f30146c.b);
        if (in.swiggy.klytics.singleton.b.f84654a == null) {
            Intrinsics.l("core");
            throw null;
        }
        l lVar6 = in.swiggy.klytics.singleton.a.f84653c;
        if (lVar6 == null) {
            Intrinsics.l(CLConstants.DYNAMIC_DATA_FIELD);
            throw null;
        }
        ((co.touchlab.kermit.e) lVar6.f21200i).f12960a = Long.valueOf(jA);
        in.swiggy.klytics.model.output.g gVar = (in.swiggy.klytics.model.output.g) function0.invoke();
        int i2 = c.f30143a[gVar.f84642a.ordinal()];
        if (i2 == 1) {
            this.f30145a.f(gVar, this.b);
        } else {
            if (i2 != 2) {
                return;
            }
            this.f30145a.f(gVar, this.b);
        }
    }
}
