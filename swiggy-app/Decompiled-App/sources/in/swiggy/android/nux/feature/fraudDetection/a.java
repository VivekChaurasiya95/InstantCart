package in.swiggy.android.nux.feature.fraudDetection;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.f;
import in.swiggy.android.nux.g;
import in.swiggy.android.perfmetrics.k;
import in.swiggy.android.tejas.commons.feature.referral.model.ContactSynWidget;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.network.utils.i;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.logging.Logger;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;
import kotlin.random.Random;
import kotlinx.coroutines.h1;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.w1;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.s;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60584a;

    public /* synthetic */ a(int i2) {
        this.f60584a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f60584a) {
            case 0:
                return new e(z1.f88597a, 0);
            case 1:
                return p0.e(new Pair(in.swiggy.android.nux.onboarding.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, g.country_code_item)));
            case 2:
                return new GetPhoneNumberHintIntentRequest(0);
            case 3:
                h1 h1VarD = f.d();
                return n.a(com.airbnb.lottie.compose.a.u(h1VarD, h1VarD).plus(f.b().R0()));
            case 4:
                h1 h1VarD2 = f.d();
                return n.a(com.airbnb.lottie.compose.a.u(h1VarD2, h1VarD2).plus(f.b().getDefault()));
            case 5:
                return new in.swiggy.android.overlay.handler.e();
            case 6:
                return new io.reactivex.disposables.a();
            case 7:
                w1 w1VarD = n.d();
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                return n.a(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.scheduling.d.f88225a));
            case 8:
                return new Handler(Looper.getMainLooper());
            case 9:
                return new in.swiggy.android.perfkit.startup.c();
            case 10:
                in.swiggy.android.perfkit.perfprofiling.a aVar = in.swiggy.android.perfkit.perfprofiling.a.f61960a;
                return in.swiggy.android.perfkit.perfprofiling.a.b(1);
            case 11:
                return f.a();
            case 12:
                return new in.swiggy.android.perfkit.perfprofiling.utils.a(3, null);
            case 13:
                return Logger.getLogger("SwiggyPerfProfiling");
            case 14:
                return new in.swiggy.android.perfkit.perfprofiling.utils.a(1, null);
            case 15:
                in.swiggy.android.perfmetrics.model.a aVar2 = new in.swiggy.android.perfmetrics.model.a("event-app-start-screen-global", new LinkedHashMap(), k.a(), k.a(), 32);
                k.b.put(aVar2.f62141g, aVar2);
                return aVar2;
            case 16:
                h1 h1VarD3 = f.d();
                return n.a(com.airbnb.lottie.compose.a.u(h1VarD3, h1VarD3).plus(f.b().R0()));
            case 17:
                Random.f87473a.getClass();
                return Integer.valueOf(Random.b.c(100));
            case 18:
                return Long.valueOf(System.currentTimeMillis());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new r0(z1.f88597a, kotlinx.serialization.json.n.f88699a);
            case 20:
                return Unit.f87273a;
            case 21:
                return Boolean.valueOf(Build.VERSION.SDK_INT >= 31);
            case 22:
                return s.a(new in.swiggy.android.referral.c(26));
            case 23:
                return new e(z1.f88597a, 0);
            case 24:
                return LabelFont._init_$_anonymous_();
            case 25:
                in.swiggy.android.tejas.commons.utils.a aVar3 = in.swiggy.android.tejas.commons.utils.a.INSTANCE;
                return m.t();
            case 26:
                in.swiggy.android.tejas.commons.utils.a aVar4 = in.swiggy.android.tejas.commons.utils.a.INSTANCE;
                in.swiggy.android.tejas.commons.oldapi.utils.d dVar = new in.swiggy.android.tejas.commons.oldapi.utils.d();
                in.swiggy.android.tejas.commons.oldapi.utils.e eVar2 = new in.swiggy.android.tejas.commons.oldapi.utils.e();
                in.swiggy.android.tejas.commons.feature.tracking.cards.typeadapter.b bVar = new in.swiggy.android.tejas.commons.feature.tracking.cards.typeadapter.b();
                in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.adapterfactories.a.INSTANCE.getClass();
                return new in.swiggy.android.commons.utils.gson.d(a0.j(dVar, eVar2, bVar, in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.adapterfactories.a.a(), new in.swiggy.android.tejas.commons.utils.d()), new Pair(ContactSynWidget.class, new in.swiggy.android.tejas.commons.feature.referral.typeadapter.a()), false);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.tejas.commons.utils.a aVar5 = in.swiggy.android.tejas.commons.utils.a.INSTANCE;
                in.swiggy.android.tejas.commons.oldapi.utils.d dVar2 = new in.swiggy.android.tejas.commons.oldapi.utils.d();
                in.swiggy.android.tejas.commons.oldapi.utils.e eVar3 = new in.swiggy.android.tejas.commons.oldapi.utils.e();
                in.swiggy.android.tejas.commons.feature.tracking.cards.typeadapter.b bVar2 = new in.swiggy.android.tejas.commons.feature.tracking.cards.typeadapter.b();
                in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.adapterfactories.a.INSTANCE.getClass();
                return new in.swiggy.android.commons.utils.gson.d(a0.j(dVar2, eVar3, bVar2, in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.adapterfactories.a.a(), new in.swiggy.android.tejas.commons.utils.d()), new Pair(ContactSynWidget.class, new in.swiggy.android.tejas.commons.feature.referral.typeadapter.a()), true);
            case 28:
                return in.swiggy.android.tejas.network.retrofit.calladapterfactory.a.a();
            default:
                i iVar = i.INSTANCE;
                return new LinkedList();
        }
    }
}
