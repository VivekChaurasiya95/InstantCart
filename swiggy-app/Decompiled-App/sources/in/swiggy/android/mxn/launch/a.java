package in.swiggy.android.mxn.launch;

import android.os.Bundle;
import com.facebook.appevents.j;
import com.google.android.gms.maps.model.LatLng;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dataencryption.userdetails.g;
import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.mxn.swiggyats.c;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.tejas.feature.google.googlereversegeocode.model.GeocodedAddress;
import in.swiggy.android.tejas.oldapi.network.responses.m0;
import in.swiggy.koordinates.compass.core.dataModels.k;
import in.swiggy.koordinates.core.e;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.b;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.swiggyats.a f59997a;
    public final in.swiggy.android.commons.utils.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f59998c;

    public a(in.swiggy.android.swiggyats.a aVar, in.swiggy.android.commons.utils.a aVar2) {
        aVar.getClass();
        aVar2.getClass();
        this.f59997a = aVar;
        this.b = aVar2;
    }

    public final void a(Bundle bundle) {
        bundle.getClass();
        if (((d) this.b).f()) {
            String string = bundle.getString("launch_argument_swuid");
            in.swiggy.android.swiggyats.a aVar = this.f59997a;
            c cVar = null;
            if (string != null) {
                if (StringsKt.T(string)) {
                    string = null;
                }
                if (string != null) {
                    aVar.a(string);
                }
            }
            String string2 = bundle.getString("launch_argument_json");
            if (string2 != null) {
                if (StringsKt.T(string2)) {
                    string2 = null;
                }
                if (string2 != null) {
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < string2.length(); i2++) {
                        char cCharAt = string2.charAt(i2);
                        if (!CharsKt.c(cCharAt)) {
                            sb.append(cCharAt);
                        }
                    }
                    String string3 = sb.toString();
                    dagger.a aVar2 = aVar.f64713d;
                    if (aVar.f64714e == null) {
                        try {
                            cVar = (c) ((b) aVar.f64715f.getF87262a()).b(string3, c.Companion.serializer());
                        } catch (Exception e2) {
                            w.l("ATSService", e2);
                        }
                        aVar.f64714e = cVar;
                    }
                    c cVar2 = aVar.f64714e;
                    if (cVar2 != null) {
                        m0 m0Var = new m0();
                        m0Var.mToken = cVar2.n();
                        m0Var.mPhoneNumber = cVar2.i();
                        m0Var.mEmail = cVar2.e();
                        m0Var.mName = cVar2.h();
                        m0Var.mCustomerId = cVar2.o();
                        in.swiggy.android.tejas.commons.api.models.a aVar3 = new in.swiggy.android.tejas.commons.api.models.a(null, 200, null, null, cVar2.m(), cVar2.k(), m0Var);
                        GeocodedAddress geocodedAddress = new GeocodedAddress(new LatLng(cVar2.f(), cVar2.g()), cVar2.d(), cVar2.b(), cVar2.a(), cVar2.j());
                        in.swiggy.android.repositories.interfaces.a aVar4 = (in.swiggy.android.repositories.interfaces.a) aVar.f64711a.get();
                        ((g) aVar2.get()).b();
                        ((f) aVar4).k0(aVar3);
                        ((g) aVar2.get()).j((m0) aVar3.getData());
                        in.swiggy.koordinates.compass.core.b bVar = (in.swiggy.koordinates.compass.core.b) aVar.f64712c.get();
                        e eVar = new e(geocodedAddress.getLatitude(), geocodedAddress.getLongitude());
                        String strP = in.swiggy.android.utils.toolargetool.d.p(geocodedAddress);
                        String strE = geocodedAddress.e();
                        if (strE == null) {
                            strE = "";
                        }
                        String strB = geocodedAddress.b();
                        if (strB == null) {
                            strB = "";
                        }
                        String strD = geocodedAddress.getCity();
                        ((in.swiggy.koordinates.compass.impl.c) bVar).h(eVar, new k(strP, strE, strD != null ? strD : "", strB));
                        aVar.a(cVar2.l());
                    }
                }
            }
            String string4 = bundle.getString("launch_argument_automation");
            if (string4 != null) {
                this.f59998c = j.O(string4, false);
            }
        }
    }
}
