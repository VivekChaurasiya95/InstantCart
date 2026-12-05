package in.swiggy.android.perfkit.perfprofiling.network;

import android.content.Context;
import android.content.pm.ShortcutInfo;
import com.google.android.exoplayer2.r;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoPlayerFactory;
import in.swiggy.android.tejas.api.SwiggyGenericErrorException;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.feature.recommends.i;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements io.reactivex.functions.b, in.swiggy.android.tejas.oldapi.d, com.google.android.gms.tasks.e, io.reactivex.functions.c, in.swiggy.android.commonsui.exoplayerpool.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61981a;

    public /* synthetic */ a(int i2) {
        this.f61981a = i2;
    }

    public static /* bridge */ /* synthetic */ ShortcutInfo b(Object obj) {
        return (ShortcutInfo) obj;
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.a
    public r a(Context context) {
        context.getClass();
        return ExoPlayerCustomVideoPlayerFactory.INSTANCE.build(context);
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        switch (this.f61981a) {
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 7:
                w.l("ChatBubbleService", (Throwable) obj);
                break;
            case 9:
                w.i("SendFeedBackWorker", "Send Feedback ratings API failed", (Throwable) obj);
                break;
            case 10:
                w.l("SyncSettingsWorker", (Throwable) obj);
                break;
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
            case 15:
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                break;
            case 28:
                break;
            default:
                break;
        }
    }

    @Override // io.reactivex.functions.c
    public Object apply(Object obj) {
        switch (this.f61981a) {
            case 16:
                f fVar = (f) obj;
                if (fVar instanceof h) {
                    return (in.swiggy.android.tejas.commons.api.models.a) ((h) fVar).c();
                }
                if (fVar instanceof g) {
                    g gVar = (g) fVar;
                    kotlinx.io.a.s(gVar.b() != null ? gVar.b() : "Settings API failed");
                } else {
                    kotlinx.io.a.s("Unknown response type");
                }
                return null;
            case 17:
                obj.getClass();
                return (Response) obj;
            case 18:
                obj.getClass();
                return (i) obj;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                androidx.core.util.b bVar = (androidx.core.util.b) obj;
                bVar.getClass();
                return new SwiggyGenericErrorException(bVar);
            case 20:
                androidx.core.util.b bVar2 = (androidx.core.util.b) obj;
                bVar2.getClass();
                return new SwiggyGenericErrorException(bVar2);
            default:
                androidx.core.util.b bVar3 = (androidx.core.util.b) obj;
                bVar3.getClass();
                return new SwiggyGenericErrorException(bVar3);
        }
    }

    @Override // in.swiggy.android.tejas.oldapi.d
    public void g(Object obj) {
        switch (this.f61981a) {
            case 6:
                ((in.swiggy.android.tejas.commons.api.models.a) obj).getClass();
                break;
            default:
                w.e("SendFeedBackWorker", "Send Feedback ratings API success");
                break;
        }
    }

    @Override // com.google.android.gms.tasks.e
    public void onFailure(Exception exc) {
        w.l("SwiggyLynxCorePlugin", exc);
    }

    public /* synthetic */ a(int i2, Function1 function1) {
        this.f61981a = i2;
    }
}
