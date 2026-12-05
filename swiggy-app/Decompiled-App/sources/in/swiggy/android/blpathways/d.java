package in.swiggy.android.blpathways;

import android.content.Context;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.room.t;
import androidx.work.e0;
import androidx.work.impl.q;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.cappingsdk.data.CappingSDKDatabase;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.h1;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30548a;

    public /* synthetic */ d(int i2) {
        this.f30548a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f30548a) {
            case 0:
                return Unit.f87273a;
            case 1:
                in.swiggy.android.mvvm.recyclerview.adapter.a aVar = f.b;
                return p0.e(new Pair(in.swiggy.android.blpathways.viewmodel.c.class, aVar), new Pair(in.swiggy.android.blpathways.viewmodel.g.class, aVar), new Pair(in.swiggy.android.blpathways.viewmodel.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.layout_bl_pathways_separators)));
            case 2:
                return (HashMap) f.f30611a.getF87262a();
            case 3:
                return (in.swiggy.android.cappingsdk.integration.b) in.swiggy.android.cappingsdk.module.a.f30958l.getF87262a();
            case 4:
                return (in.swiggy.android.cappingsdk.integration.a) in.swiggy.android.cappingsdk.module.a.f30959m.getF87262a();
            case 5:
                return in.swiggy.android.cappingsdk.module.a.b();
            case 6:
                return (in.swiggy.android.cappingsdk.core.e) in.swiggy.android.cappingsdk.module.a.f30955i.getF87262a();
            case 7:
                in.swiggy.android.cappingsdk.data.models.d dVar = (in.swiggy.android.cappingsdk.data.models.d) in.swiggy.android.cappingsdk.module.a.a().f30845f.getF87262a();
                return dVar == null ? new in.swiggy.android.cappingsdk.data.models.d() : dVar;
            case 8:
                in.swiggy.android.cappingsdk.module.b bVar = in.swiggy.android.cappingsdk.module.b.f30960a;
                Context context = in.swiggy.android.cappingsdk.module.b.f30961c;
                if (context == null) {
                    defpackage.e.f("Context must be initialized first");
                    return null;
                }
                q qVarE = q.e(context);
                qVarE.getClass();
                return qVarE;
            case 9:
                return new in.swiggy.android.cappingsdk.core.e((e0) in.swiggy.android.cappingsdk.module.a.f30954h.getF87262a(), (in.swiggy.android.cappingsdk.data.models.d) in.swiggy.android.cappingsdk.module.a.f30948a.getF87262a(), (in.swiggy.android.cappingsdk.data.b) in.swiggy.android.cappingsdk.module.a.b.getF87262a(), in.swiggy.android.cappingsdk.module.a.b());
            case 10:
                return new in.swiggy.android.cappingsdk.data.repo.a(((CappingSDKDatabase) in.swiggy.android.cappingsdk.module.a.f30953g.getF87262a()).x(), (in.swiggy.android.cappingsdk.data.models.d) in.swiggy.android.cappingsdk.module.a.f30948a.getF87262a(), in.swiggy.android.cappingsdk.module.a.b());
            case 11:
                Object f87262a = in.swiggy.android.cappingsdk.module.a.f30952f.getF87262a();
                f87262a.getClass();
                return new in.swiggy.android.cappingsdk.data.repo.b((in.swiggy.android.cappingsdk.data.c) f87262a, in.swiggy.android.cappingsdk.module.a.a().f30843d, (in.swiggy.android.cappingsdk.data.models.d) in.swiggy.android.cappingsdk.module.a.f30948a.getF87262a(), in.swiggy.android.cappingsdk.module.a.b());
            case 12:
                return new in.swiggy.android.cappingsdk.integration.b((in.swiggy.android.cappingsdk.data.repo.a) in.swiggy.android.cappingsdk.module.a.f30956j.getF87262a(), in.swiggy.android.cappingsdk.module.a.b());
            case 13:
                in.swiggy.android.cappingsdk.module.b bVar2 = in.swiggy.android.cappingsdk.module.b.f30960a;
                Context context2 = in.swiggy.android.cappingsdk.module.b.f30961c;
                if (context2 != null) {
                    return new in.swiggy.android.cappingsdk.integration.a(context2, (in.swiggy.android.cappingsdk.data.repo.a) in.swiggy.android.cappingsdk.module.a.f30956j.getF87262a(), (in.swiggy.android.cappingsdk.data.repo.c) in.swiggy.android.cappingsdk.module.a.f30957k.getF87262a(), in.swiggy.android.cappingsdk.module.a.b());
                }
                defpackage.e.f("Context must be initialized first");
                return null;
            case 14:
                in.swiggy.android.cappingsdk.module.b bVar3 = in.swiggy.android.cappingsdk.module.b.f30960a;
                Context context3 = in.swiggy.android.cappingsdk.module.b.f30961c;
                if (context3 != null) {
                    return new in.swiggy.android.cappingsdk.data.b(context3);
                }
                defpackage.e.f("Context must be initialized first");
                return null;
            case 15:
                return new in.swiggy.android.cappingsdk.core.d(in.swiggy.android.cappingsdk.module.a.a().f30841a);
            case 16:
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                return new defpackage.g(m.f88127a, o0.f88175a, kotlinx.coroutines.scheduling.d.f88225a);
            case 17:
                return n.d();
            case 18:
                return (in.swiggy.android.cappingsdk.data.c) in.swiggy.android.cappingsdk.module.a.a().b.create(in.swiggy.android.cappingsdk.data.c.class);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.cappingsdk.module.b bVar4 = in.swiggy.android.cappingsdk.module.b.f30960a;
                Context context4 = in.swiggy.android.cappingsdk.module.b.f30961c;
                if (context4 == null) {
                    defpackage.e.f("Context must be initialized first");
                    return null;
                }
                synchronized (kotlin.jvm.internal.q.a(CappingSDKDatabase.class)) {
                    if (in.swiggy.android.widget.grid.meals.view.di.a.f72394d == null) {
                        t tVarD = androidx.room.b.d(context4, CappingSDKDatabase.class, "cappingsdk-db");
                        tVarD.p = false;
                        tVarD.q = true;
                        in.swiggy.android.widget.grid.meals.view.di.a.f72394d = (CappingSDKDatabase) tVarD.b();
                    }
                    break;
                }
                CappingSDKDatabase cappingSDKDatabase = in.swiggy.android.widget.grid.meals.view.di.a.f72394d;
                if (cappingSDKDatabase != null) {
                    return cappingSDKDatabase;
                }
                Intrinsics.l("INSTANCE");
                throw null;
            case 20:
                return in.swiggy.android.cappingsdk.module.a.b();
            case 21:
                return (in.swiggy.android.cappingsdk.data.repo.a) in.swiggy.android.cappingsdk.module.a.f30956j.getF87262a();
            case 22:
                return in.swiggy.android.cappingsdk.module.a.b();
            case 23:
                return (in.swiggy.android.cappingsdk.integration.a) in.swiggy.android.cappingsdk.module.a.f30959m.getF87262a();
            case 24:
                return Unit.f87273a;
            case 25:
                h1 h1VarD = in.swiggy.android.commons.utils.f.d();
                return n.a(com.airbnb.lottie.compose.a.u(h1VarD, h1VarD).plus(in.swiggy.android.commons.utils.f.b().R0()));
            case 26:
                h1 h1VarD2 = in.swiggy.android.commons.utils.f.d();
                return n.a(com.airbnb.lottie.compose.a.u(h1VarD2, h1VarD2).plus(in.swiggy.android.commons.utils.f.b().R0()));
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new ObservableBoolean(false);
            case 28:
                return new ObservableInt();
            default:
                return new ObservableInt(0);
        }
    }
}
