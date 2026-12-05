package com.moengage.core.internal.data;

import android.content.Context;
import androidx.compose.foundation.text.input.internal.n;
import androidx.work.impl.model.j;
import com.moengage.core.internal.data.userattributes.h;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.AttributeType;
import com.moengage.core.internal.model.i;
import com.moengage.core.internal.model.t;
import kotlin.Lazy;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24007a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f24008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.moengage.core.internal.model.d f24009d;

    public /* synthetic */ b(j jVar, Context context, com.moengage.core.internal.model.d dVar, int i2) {
        this.f24007a = i2;
        this.b = jVar;
        this.f24008c = context;
        this.f24009d = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f24007a;
        com.moengage.core.internal.model.d dVar = this.f24009d;
        Context context = this.f24008c;
        j jVar = this.b;
        switch (i2) {
            case 0:
                h hVar = (h) ((Lazy) jVar.f12631d).getF87262a();
                hVar.getClass();
                context.getClass();
                t tVar = hVar.f24066a;
                g.a(tVar.a(), 4, null, new com.moengage.core.internal.data.userattributes.a(dVar, 0), new com.moengage.core.internal.data.reports.b(hVar, 28), 2);
                Object obj = dVar.b;
                obj.getClass();
                if ((obj instanceof String) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Double)) {
                    hVar.e(context, com.moengage.core.internal.model.d.a(dVar, obj.toString()));
                } else {
                    g.a(tVar.a(), 2, null, null, new com.moengage.core.internal.data.userattributes.f(hVar, 0), 6);
                }
                break;
            default:
                com.moengage.core.internal.b bVar = (com.moengage.core.internal.b) jVar.b;
                t tVar2 = bVar.f23994a;
                context.getClass();
                try {
                    g.a(tVar2.a(), 0, null, null, new androidx.compose.animation.core.d(9, bVar, dVar), 7);
                    if (com.google.android.gms.dynamite.f.w0(context, tVar2)) {
                        AttributeType attributeType = dVar.f24218c;
                        String str = dVar.f24217a;
                        Object obj2 = dVar.b;
                        if (attributeType == AttributeType.DEVICE && com.moengage.core.internal.b.c(obj2)) {
                            String string = obj2.toString();
                            n nVar = new n(str, string);
                            n nVarL = com.moengage.core.internal.h.f(context, tVar2).b.L(str);
                            if (nVarL != null && str.equals((String) nVarL.b) && string.equals((String) nVarL.f4810c)) {
                                g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.data.deviceattributes.b(bVar, 2), 7);
                            } else {
                                g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.data.deviceattributes.b(bVar, 3), 7);
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put(str, obj2);
                                com.google.android.gms.dynamite.f.K0(context, new i("EVENT_ACTION_DEVICE_ATTRIBUTE", com.facebook.appevents.c.G0(jSONObject)), tVar2);
                                com.facebook.appevents.j.q(context, bVar.f23994a).b.v(nVar);
                            }
                        }
                    }
                } catch (Throwable th) {
                    g.a(tVar2.a(), 1, th, null, new com.moengage.core.internal.data.deviceattributes.b(bVar, 4), 4);
                    return;
                }
                break;
        }
    }
}
