package in.swiggy.android.composer.feature.voiceSearch.ui;

import androidx.compose.runtime.h1;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.perfkit.logging.PerfkitLogLevel;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.k;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38992a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ f(int i2, Function0 function0) {
        this.f38992a = i2;
        this.b = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object failure;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2 = this.f38992a;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                function0.invoke();
                return Unit.f87273a;
            case 1:
                function0.invoke();
                return Unit.f87273a;
            case 2:
                function0.invoke();
                return Unit.f87273a;
            case 3:
                function0.invoke();
                return Unit.f87273a;
            case 4:
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.f87273a;
            case 5:
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.f87273a;
            case 6:
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.f87273a;
            case 7:
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.f87273a;
            case 8:
                function0.invoke();
                return Unit.f87273a;
            case 9:
                function0.invoke();
                return Boolean.TRUE;
            case 10:
                function0.invoke();
                return Boolean.TRUE;
            case 11:
                function0.invoke();
                return Boolean.TRUE;
            case 12:
                function0.invoke();
                return Unit.f87273a;
            case 13:
                function0.invoke();
                return Unit.f87273a;
            case 14:
                function0.invoke();
                return Boolean.TRUE;
            case 15:
                function0.invoke();
                return Boolean.TRUE;
            case 16:
                function0.invoke();
                return Unit.f87273a;
            case 17:
                function0.invoke();
                return Unit.f87273a;
            case 18:
                function0.invoke();
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                function0.invoke();
                return Unit.f87273a;
            case 20:
                return (in.swiggy.android.commonsFeature.floatingbubble.b) ((h1) function0.invoke()).getValue();
            case 21:
                function0.invoke();
                return Unit.f87273a;
            case 22:
                return (function0 == null || (arrayList = (ArrayList) function0.invoke()) == null) ? new ArrayList() : arrayList;
            case 23:
                return (function0 == null || (arrayList2 = (ArrayList) function0.invoke()) == null) ? new ArrayList() : arrayList2;
            case 24:
                try {
                    k kVar = Result.b;
                    failure = function0.invoke();
                    break;
                } catch (Throwable th) {
                    k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                Throwable thA = Result.a(failure);
                if (thA != null) {
                    in.swiggy.android.perfkit.jankstats.b bVar = in.swiggy.android.perfkit.jankstats.b.f61864a;
                    in.swiggy.android.perfkit.jankstats.b.d("lifecycle_dispatch_failed", PerfkitLogLevel.ERROR, "JankMonitor lifecycle work failed safely", thA);
                }
                return Unit.f87273a;
            case 25:
                function0.invoke();
                return Boolean.TRUE;
            case 26:
                function0.invoke();
                return Boolean.TRUE;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                function0.invoke();
                return Boolean.TRUE;
            case 28:
                function0.invoke();
                return Unit.f87273a;
            default:
                function0.invoke();
                return Unit.f87273a;
        }
    }
}
