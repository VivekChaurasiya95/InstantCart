package com.moengage.campaigns.core.internal.repository.util;

import android.content.Context;
import android.os.Bundle;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.p;
import com.bumptech.glide.e;
import com.google.android.gms.common.api.internal.e0;
import com.moengage.campaigns.core.internal.model.ulink.c;
import com.moengage.campaigns.core.internal.model.ulink.f;
import com.moengage.campaigns.core.internal.model.ulink.g;
import com.moengage.campaigns.core.internal.model.ulink.j;
import com.moengage.campaigns.core.internal.model.ulink.m;
import com.moengage.campaigns.core.internal.model.ulink.q;
import com.moengage.core.internal.initialisation.d;
import com.moengage.core.internal.model.t;
import com.moengage.pushbase.internal.n;
import java.util.Map;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f23907a;

    public a(t tVar, int i2) {
        switch (i2) {
            case 1:
                this.f23907a = tVar;
                break;
            default:
                tVar.getClass();
                this.f23907a = tVar;
                break;
        }
    }

    public q a(e0 e0Var, g gVar, p pVar, String str, String str2) {
        e0Var.getClass();
        gVar.getClass();
        str.getClass();
        str2.getClass();
        j jVar = gVar.f23870e;
        Map mapQ = androidx.compose.ui.unit.a.q("MOE-REQUEST-ID", jVar.f23872a);
        t tVar = this.f23907a;
        d dVar = tVar.b;
        String str3 = dVar.f24133a;
        String str4 = jVar.f23872a;
        boolean zT = StringsKt.T(dVar.e().f23959a);
        z zVar = null;
        com.moengage.campaigns.core.internal.model.ulink.p pVar2 = new com.moengage.campaigns.core.internal.model.ulink.p(str3, str4, !zT ? tVar.b.e().f23959a : null, String.valueOf(com.moengage.core.internal.utils.d.l()), String.valueOf(pVar.f6494a), str, str2);
        m mVar = new m(gVar.b, gVar.f23868c);
        f fVar = gVar.f23869d;
        if (fVar != null) {
            r rVar = com.moengage.core.internal.utils.g.f24609a;
            rVar.getClass();
            zVar = (z) com.facebook.appevents.f.P(rVar, fVar, com.facebook.appevents.j.x(f.Companion.serializer()));
        }
        return new q(e0Var, mapQ, new c(pVar2, mVar, zVar));
    }

    public void b(Context context, Bundle bundle) {
        String string;
        try {
            if (!e.K(this.f23907a)) {
                com.moengage.core.internal.logger.g.a(this.f23907a.a(), 0, null, null, new n(this, 8), 7);
                return;
            }
            com.moengage.pushbase.a aVar = com.moengage.pushbase.a.b;
            if (aVar == null) {
                synchronized (com.moengage.pushbase.a.class) {
                    try {
                        aVar = com.moengage.pushbase.a.b;
                        if (aVar == null) {
                            aVar = new com.moengage.pushbase.a(0);
                        }
                        com.moengage.pushbase.a.b = aVar;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (aVar.C(bundle) && (string = bundle.getString("gcm_campaign_id", "")) != null && !StringsKt.T(string)) {
                t tVar = this.f23907a;
                com.moengage.core.internal.j.g(context, tVar, new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a(bundle, tVar).G());
                com.facebook.appevents.ml.g.G(context, bundle, this.f23907a);
            }
        } catch (Throwable th2) {
            com.moengage.core.internal.logger.g.a(this.f23907a.a(), 1, th2, null, new n(this, 9), 4);
        }
    }
}
