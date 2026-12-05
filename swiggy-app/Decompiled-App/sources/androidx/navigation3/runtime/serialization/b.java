package androidx.navigation3.runtime.serialization;

import androidx.compose.ui.text.r0;
import com.bumptech.glide.load.engine.p;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.moengage.core.DataCenter;
import com.moengage.core.config.c;
import com.moengage.core.config.d1;
import com.moengage.core.config.f;
import com.moengage.core.config.f0;
import com.moengage.core.config.g1;
import com.moengage.core.config.k1;
import com.moengage.core.config.l0;
import com.moengage.core.config.o;
import com.moengage.core.config.o0;
import com.moengage.core.config.s;
import com.moengage.core.config.u0;
import com.moengage.core.config.w;
import com.moengage.core.internal.initialisation.d;
import com.moengage.core.internal.model.initialisation.InitialisationConfigSource;
import com.moengage.core.model.IntegrationPartner;
import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.g;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import okio.b0;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11139a;
    public final g b;

    public b(int i2) {
        this.f11139a = i2;
        switch (i2) {
            case 1:
                this.b = x.t("InitConfig", new SerialDescriptor[0], new com.mixpanel.android.sessionreplay.models.a(5));
                break;
            default:
                this.b = x.t("androidx.navigation.runtime.NavKey", new SerialDescriptor[0], new r0(20));
                break;
        }
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        int i2 = this.f11139a;
        g gVar = this.b;
        switch (i2) {
            case 0:
                kotlinx.serialization.encoding.a aVarB = decoder.b(gVar);
                Object objX = aVarB.x(gVar, aVarB.o(gVar), b0.g(q.a(Class.forName(aVarB.m(gVar, aVarB.o(gVar))))), null);
                objX.getClass();
                ComposeHostRoute composeHostRoute = (ComposeHostRoute) objX;
                aVarB.c(gVar);
                return composeHostRoute;
            default:
                kotlinx.serialization.encoding.a aVarB2 = decoder.b(gVar);
                d dVar = new d("");
                while (true) {
                    switch (aVarB2.o(gVar)) {
                        case -1:
                            aVarB2.c(gVar);
                            return dVar;
                        case 0:
                            String strM = aVarB2.m(gVar, 0);
                            strM.getClass();
                            dVar.f24133a = strM;
                            break;
                        case 1:
                            DataCenter dataCenter = (DataCenter) aVarB2.x(gVar, 1, DataCenter.Companion.serializer(), null);
                            dataCenter.getClass();
                            dVar.b = dataCenter;
                            break;
                        case 2:
                            c cVar = (c) aVarB2.x(gVar, 2, c.Companion.serializer(), null);
                            cVar.getClass();
                            dVar.f24134c.c(cVar, d.q[0]);
                            break;
                        case 3:
                            o0 o0Var = (o0) aVarB2.x(gVar, 3, o0.Companion.serializer(), null);
                            o0Var.getClass();
                            dVar.f24135d.c(o0Var, d.q[1]);
                            break;
                        case 4:
                            dVar.j((s) aVarB2.x(gVar, 4, s.Companion.serializer(), null));
                            break;
                        case 5:
                            g1 g1Var = (g1) aVarB2.x(gVar, 5, g1.Companion.serializer(), null);
                            g1Var.getClass();
                            dVar.f24137f.c(g1Var, d.q[3]);
                            break;
                        case 6:
                            u0 u0Var = (u0) aVarB2.x(gVar, 6, u0.Companion.serializer(), null);
                            u0Var.getClass();
                            dVar.f24138g.c(u0Var, d.q[4]);
                            break;
                        case 7:
                            o oVar = (o) aVarB2.x(gVar, 7, o.Companion.serializer(), null);
                            oVar.getClass();
                            dVar.f24139h.c(oVar, d.q[5]);
                            break;
                        case 8:
                            f fVar = (f) aVarB2.x(gVar, 8, f.Companion.serializer(), null);
                            fVar.getClass();
                            dVar.f24140i.c(fVar, d.q[6]);
                            break;
                        case 9:
                            dVar.f24141j = (IntegrationPartner) aVarB2.x(gVar, 9, j.x(IntegrationPartner.Companion.serializer()), null);
                            break;
                        case 10:
                            d1 d1Var = (d1) aVarB2.x(gVar, 10, d1.Companion.serializer(), null);
                            d1Var.getClass();
                            dVar.f24142k.c(d1Var, d.q[7]);
                            break;
                        case 11:
                            f0 f0Var = (f0) aVarB2.x(gVar, 11, f0.Companion.serializer(), null);
                            f0Var.getClass();
                            dVar.f24143l.c(f0Var, d.q[8]);
                            break;
                        case 12:
                            k1 k1Var = (k1) aVarB2.x(gVar, 12, k1.Companion.serializer(), null);
                            k1Var.getClass();
                            dVar.f24144m.c(k1Var, d.q[9]);
                            break;
                        case 13:
                            w wVar = (w) aVarB2.x(gVar, 13, w.Companion.serializer(), null);
                            wVar.getClass();
                            dVar.n.c(wVar, d.q[10]);
                            break;
                        case 14:
                            InitialisationConfigSource initialisationConfigSource = (InitialisationConfigSource) aVarB2.x(gVar, 14, InitialisationConfigSource.Companion.serializer(), null);
                            initialisationConfigSource.getClass();
                            dVar.o = initialisationConfigSource;
                            break;
                        case 15:
                            l0 l0Var = (l0) aVarB2.x(gVar, 15, l0.Companion.serializer(), null);
                            l0Var.getClass();
                            dVar.p.c(l0Var, d.q[11]);
                            break;
                    }
                }
                break;
        }
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        switch (this.f11139a) {
            case 0:
                break;
        }
        return this.b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        int i2 = this.f11139a;
        g gVar = this.b;
        switch (i2) {
            case 0:
                ComposeHostRoute composeHostRoute = (ComposeHostRoute) obj;
                kotlinx.serialization.encoding.b bVarB = encoder.b(gVar);
                bVarB.z(gVar, 0, composeHostRoute.getClass().getName());
                bVarB.C(gVar, 1, b0.g(q.a(composeHostRoute.getClass())), composeHostRoute);
                bVarB.c(gVar);
                break;
            default:
                d dVar = (d) obj;
                dVar.getClass();
                kotlinx.serialization.encoding.b bVarB2 = encoder.b(gVar);
                bVarB2.z(gVar, 0, dVar.f24133a);
                bVarB2.C(gVar, 1, DataCenter.Companion.serializer(), dVar.b);
                KSerializer kSerializerSerializer = c.Companion.serializer();
                p pVar = dVar.f24134c;
                k[] kVarArr = d.q;
                bVarB2.C(gVar, 2, kSerializerSerializer, (c) pVar.b(kVarArr[0]));
                bVarB2.C(gVar, 3, o0.Companion.serializer(), dVar.f());
                bVarB2.C(gVar, 4, s.Companion.serializer(), dVar.c());
                bVarB2.C(gVar, 5, g1.Companion.serializer(), dVar.h());
                bVarB2.C(gVar, 6, u0.Companion.serializer(), (u0) dVar.f24138g.b(kVarArr[4]));
                bVarB2.C(gVar, 7, o.Companion.serializer(), (o) dVar.f24139h.b(kVarArr[5]));
                bVarB2.C(gVar, 8, f.Companion.serializer(), dVar.a());
                bVarB2.C(gVar, 9, j.x(IntegrationPartner.Companion.serializer()), dVar.f24141j);
                bVarB2.C(gVar, 10, d1.Companion.serializer(), dVar.g());
                bVarB2.C(gVar, 11, f0.Companion.serializer(), dVar.d());
                bVarB2.C(gVar, 12, k1.Companion.serializer(), dVar.i());
                bVarB2.C(gVar, 13, w.Companion.serializer(), dVar.b());
                bVarB2.C(gVar, 14, InitialisationConfigSource.Companion.serializer(), dVar.o);
                bVarB2.C(gVar, 15, l0.Companion.serializer(), dVar.e());
                bVarB2.c(gVar);
                break;
        }
    }
}
