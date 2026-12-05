package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.foundation.text.contextmenu.provider.g;
import androidx.compose.foundation.text.s;
import androidx.compose.foundation.text.selection.g0;
import androidx.compose.foundation.text.selection.j;
import androidx.compose.material.d0;
import androidx.compose.material.e1;
import androidx.compose.material.s5;
import androidx.compose.runtime.o;
import androidx.compose.runtime.retain.a;
import androidx.compose.runtime.x;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.b1;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.text.r0;
import androidx.lifecycle.SavedStateViewModelFactory;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.lang.reflect.Method;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.random.Random;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.d;
import kotlinx.coroutines.scheduling.e;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27483a;

    public /* synthetic */ h(int i2) {
        this.f27483a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Class<?> returnType;
        switch (this.f27483a) {
            case 0:
                return new Handler(Looper.getMainLooper());
            case 1:
                Random.f87473a.getClass();
                return Integer.valueOf(Random.b.c(2147418112) + Streams.DEFAULT_BUFFER_SIZE);
            case 2:
                return new b1(i0.b(1308617531));
            case 3:
                z2 z2Var = s.f5033a;
                return null;
            case 4:
                x xVar = g.f4681a;
                return null;
            case 5:
                e eVar = o0.f88175a;
                return d.f88225a;
            case 6:
                x xVar2 = g0.f5158a;
                return null;
            case 7:
                return j.f5167a;
            case 8:
                return d0.c(0L, 0L, 0L, 0L, 0L, 0L, 4095);
            case 9:
                x xVar3 = androidx.compose.material.g0.f5606a;
                return Float.valueOf(1.0f);
            case 10:
                z2 z2Var2 = e1.f5543a;
                return androidx.compose.material.o0.f5793a;
            case 11:
                return new androidx.compose.ui.unit.g(b.DEFAULT_ASPECT_RATIO);
            case 12:
                return s5.b();
            case 13:
                o.b("Unexpected call to default provider");
                throw new KotlinNothingValueException();
            case 14:
                throw new IllegalStateException("CompositionLocal LocalHostDefaultProvider not present");
            case 15:
                z2 z2Var3 = androidx.compose.runtime.retain.b.f6646a;
                return a.f6645a;
            case 16:
                z2 z2Var4 = androidx.compose.runtime.saveable.h.f6682a;
                return null;
            case 17:
                z2 z2Var5 = androidx.compose.runtime.tooling.g.f6807a;
                return null;
            case 18:
                return LocalLifecycleOwnerKt.LocalLifecycleOwner$lambda$0$1();
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new SavedStateViewModelFactory();
            case 20:
                InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
                initializerViewModelFactoryBuilder.addInitializer(q.a(androidx.navigation.internal.b.class), new r0(14));
                return initializerViewModelFactoryBuilder.build();
            case 21:
                return Unit.f87273a;
            case 22:
                return Unit.f87273a;
            case 23:
                return Boolean.TRUE;
            case 24:
                throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
            case 25:
                try {
                    Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (Throwable unused) {
                    return null;
                }
            case 26:
                try {
                    String[] strArr = androidx.sqlite.db.framework.b.b;
                    Method method = (Method) androidx.sqlite.db.framework.b.f11998d.getF87262a();
                    if (method == null || (returnType = method.getReturnType()) == null) {
                        return null;
                    }
                    Class cls = Integer.TYPE;
                    return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
                } catch (Throwable unused2) {
                    return null;
                }
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "Core_SessionHandler onEventTracked() : Session expired.";
            case 28:
                return "Core_SessionHandler onEventTracked() : ";
            default:
                return "Core_SessionHandler batchPreviousDataAndCreateNewSession() : Will batch data and create a new session.";
        }
    }

    public /* synthetic */ h(Object obj, int i2) {
        this.f27483a = i2;
    }
}
