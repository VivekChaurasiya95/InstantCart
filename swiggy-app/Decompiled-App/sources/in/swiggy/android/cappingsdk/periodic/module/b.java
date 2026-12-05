package in.swiggy.android.cappingsdk.periodic.module;

import android.content.res.Resources;
import com.google.gson.GsonBuilder;
import com.google.mlkit.genai.common.GenAiException;
import defpackage.g;
import in.swiggy.android.cappingsdk.ILogger$Level;
import in.swiggy.android.cappingsdk.core.d;
import in.swiggy.android.commons.breadcrumb.model.h;
import in.swiggy.android.commons.breadcrumb.model.i;
import in.swiggy.android.commons.breadcrumb.model.k;
import in.swiggy.android.commons.breadcrumb.model.l;
import in.swiggy.android.commons.breadcrumb.model.o;
import in.swiggy.android.commons.breadcrumb.model.r;
import in.swiggy.android.commons.breadcrumb.model.t;
import in.swiggy.android.commons.utils.f;
import in.swiggy.android.commons.utils.s;
import java.lang.annotation.Annotation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.h1;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;
import kotlinx.coroutines.z;
import kotlinx.serialization.KSerializer;
import okhttp3.OkHttpClient;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30994a;

    public /* synthetic */ b(int i2) {
        this.f30994a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = 2;
        switch (this.f30994a) {
            case 0:
                return new d(ILogger$Level.BASIC);
            case 1:
                e eVar = o0.f88175a;
                return new g(m.f88127a, o0.f88175a, kotlinx.coroutines.scheduling.d.f88225a);
            case 2:
                return n.d();
            case 3:
                return new in.swiggy.android.cappingsdk.periodic.data.repo.a((in.swiggy.android.cappingsdk.periodic.data.a) c.f30995a.getF87262a(), (d) c.b.getF87262a());
            case 4:
                return new in.swiggy.android.cappingsdk.periodic.usecases.d((in.swiggy.android.cappingsdk.periodic.data.repo.a) c.f30998e.getF87262a());
            case 5:
                return new in.swiggy.android.cappingsdk.periodic.usecases.a((in.swiggy.android.cappingsdk.periodic.data.repo.a) c.f30998e.getF87262a());
            case 6:
                return new in.swiggy.android.cappingsdk.periodic.usecases.e((in.swiggy.android.cappingsdk.periodic.data.repo.a) c.f30998e.getF87262a());
            case 7:
                return new in.swiggy.android.cappingsdk.periodic.usecases.b((in.swiggy.android.cappingsdk.periodic.data.repo.a) c.f30998e.getF87262a());
            case 8:
                return new in.swiggy.android.cappingsdk.periodic.usecases.c((in.swiggy.android.cappingsdk.periodic.data.repo.a) c.f30998e.getF87262a());
            case 9:
                return (in.swiggy.android.cappingsdk.periodic.usecases.d) c.f30999f.getF87262a();
            case 10:
                return (in.swiggy.android.cappingsdk.periodic.usecases.a) c.f31000g.getF87262a();
            case 11:
                return (in.swiggy.android.cappingsdk.periodic.usecases.e) c.f31001h.getF87262a();
            case 12:
                return (in.swiggy.android.cappingsdk.periodic.usecases.b) c.f31002i.getF87262a();
            case 13:
                return (in.swiggy.android.cappingsdk.periodic.usecases.c) c.f31003j.getF87262a();
            case 14:
                return (d) c.b.getF87262a();
            case 15:
                return Boolean.FALSE;
            case 16:
                return in.swiggy.android.utils.m.e();
            case 17:
                h1 h1VarD = f.d();
                return n.a(com.airbnb.lottie.compose.a.u(h1VarD, h1VarD).plus(f.b().R0()));
            case 18:
                return new kotlinx.serialization.f("in.swiggy.android.commons.breadcrumb.model.BreadCrumb", q.a(in.swiggy.android.commons.breadcrumb.model.b.class), new kotlin.reflect.c[]{q.a(in.swiggy.android.commons.breadcrumb.model.e.class), q.a(h.class), q.a(k.class), q.a(in.swiggy.android.commons.breadcrumb.model.n.class), q.a(in.swiggy.android.commons.breadcrumb.model.q.class), q.a(t.class)}, new KSerializer[]{in.swiggy.android.commons.breadcrumb.model.c.f31863a, in.swiggy.android.commons.breadcrumb.model.f.f31865a, i.f31867a, l.f31868a, o.f31870a, r.f31873a}, new Annotation[0]);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new androidx.compose.ui.text.font.n(a0.f87708a, i2);
            case 20:
                s.h1.getClass();
                com.moengage.core.internal.initialisation.i iVar = in.swiggy.android.commons.utils.r.b;
                Object obj = iVar.f24149a;
                if (obj == null) {
                    obj = in.swiggy.android.commons.utils.e.f31961a;
                    iVar.f24149a = obj;
                }
                return (s) obj;
            case 21:
                return n.d();
            case 22:
                return f.b().L1();
            case 23:
                h1 h1VarD2 = f.d();
                z zVar = f.b().getDefault();
                h1VarD2.getClass();
                return n.a(kotlin.coroutines.g.c(h1VarD2, zVar).plus(f.c()));
            case 24:
                h1 h1VarD3 = f.d();
                z zVarZ2 = f.b().Z2();
                h1VarD3.getClass();
                return n.a(kotlin.coroutines.g.c(h1VarD3, zVarZ2).plus(f.c()));
            case 25:
                return new GsonBuilder().registerTypeAdapter(androidx.collection.g.class, in.swiggy.android.commons.utils.g.f31970a).create();
            case 26:
                h1 h1VarD4 = f.d();
                return n.a(com.airbnb.lottie.compose.a.u(h1VarD4, h1VarD4).plus(f.b().R0()));
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Integer.valueOf(Resources.getSystem().getDisplayMetrics().widthPixels);
            case 28:
                return Integer.valueOf(Resources.getSystem().getDisplayMetrics().heightPixels);
            default:
                return new OkHttpClient();
        }
    }
}
