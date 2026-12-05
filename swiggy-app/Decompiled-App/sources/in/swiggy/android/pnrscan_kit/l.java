package in.swiggy.android.pnrscan_kit;

import android.os.HandlerThread;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.screenshotcapture.kit.CaptureTrigger;
import in.swiggy.android.searchlanding.w;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.w1;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import okhttp3.OkHttpClient;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62242a;

    public /* synthetic */ l(int i2) {
        this.f62242a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f62242a) {
            case 0:
                return new kotlinx.serialization.internal.e(z1.f88597a, 0);
            case 1:
                return new in.swiggy.android.viewmodelfactoryutils.f(in.swiggy.android.commonsui.ui.h.connection_error, null);
            case 2:
                return Unit.f87273a;
            case 3:
                return Unit.f87273a;
            case 4:
                return in.swiggy.android.commons.utils.imageutil.g.f31992d;
            case 5:
                return Unit.f87273a;
            case 6:
                return Unit.f87273a;
            case 7:
                return Unit.f87273a;
            case 8:
                return new in.swiggy.android.menucommons.generator.b();
            case 9:
                HandlerThread handlerThread = new HandlerThread("swiggy-screenshot-pixelcopy");
                handlerThread.start();
                return handlerThread;
            case 10:
                return new r0(z1.f88597a, kotlinx.serialization.json.n.f88699a);
            case 11:
                return new kotlinx.serialization.internal.e(z1.f88597a, 0);
            case 12:
                z1 z1Var = z1.f88597a;
                return new r0(z1Var, z1Var);
            case 13:
                return new r0(z1.f88597a, kotlinx.serialization.json.n.f88699a);
            case 14:
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                return builder.connectTimeout(30L, timeUnit).writeTimeout(60L, timeUnit).readTimeout(30L, timeUnit).build();
            case 15:
                return CaptureTrigger._init_$_anonymous_();
            case 16:
                return CaptureTrigger.Companion.serializer();
            case 17:
                z1 z1Var2 = z1.f88597a;
                return new r0(z1Var2, z1Var2);
            case 18:
                return new r0(z1.f88597a, kotlinx.serialization.json.n.f88699a);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Unit.f87273a;
            case 20:
                return p0.e(new Pair(in.swiggy.android.searchcommons.tabs.k.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.searchcommons.k.search_tab_item_ux4)), new Pair(in.swiggy.android.searchcommons.tabs.g.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.searchcommons.k.im_search_tab_item)), new Pair(in.swiggy.android.searchcommons.tabs.i.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.searchcommons.k.im_search_tab_item_v2)));
            case 21:
                return new w();
            case 22:
                return new in.swiggy.android.searchlanding.pmm.b();
            case 23:
                return p0.e(new Pair(in.swiggy.android.searchpagecommons.filterpopup.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.searchpagecommons.e.filter_popup_item)), new Pair(in.swiggy.android.searchpagecommons.filterpopup.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.searchpagecommons.e.filter_popup_clearall_item)));
            case 24:
                w1 w1VarD = kotlinx.coroutines.n.d();
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                return kotlinx.coroutines.n.a(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.internal.m.f88127a.f87714d));
            case 25:
                return new kotlinx.serialization.internal.e(z1.f88597a, 0);
            case 26:
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Unit.f87273a;
            case 28:
                return new in.swiggy.android.viewmodelfactoryutils.f(in.swiggy.android.commonsui.ui.h.connection_error, null);
            default:
                return p0.e(new Pair(in.swiggy.android.searchresults.categories.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.searchresults.k.search_category_item)));
        }
    }
}
