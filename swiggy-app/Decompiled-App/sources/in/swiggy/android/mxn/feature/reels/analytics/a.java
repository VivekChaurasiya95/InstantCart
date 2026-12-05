package in.swiggy.android.mxn.feature.reels.analytics;

import android.view.View;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.z;
import androidx.fragment.app.FragmentActivity;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.genai.prompt.GenerateContentRequest;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.listingkit.interfaces.n;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.network.dns.c;
import in.swiggy.android.nux.loginsignup.notificationpermission.fragment.NotificationPermissionFragment;
import in.swiggy.android.nux.loginsignup.ui.otp.OtpFragmentV3;
import in.swiggy.android.tejas.oldapi.models.cart.a0;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.g;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59123a;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Long endTimestamp;
        switch (this.f59123a) {
            case 0:
                String str = (String) obj;
                str.getClass();
                return str.length() == 0 ? "null" : str;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                return str2.length() == 0 ? "null" : str2;
            case 2:
                w.l("BaseGridCardViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 3:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 4:
                w.l("AutoscrollHelper", (Throwable) obj);
                return Unit.f87273a;
            case 5:
                n nVar = (n) obj;
                nVar.getClass();
                nVar.c();
                return Unit.f87273a;
            case 6:
                w.l("h", (Throwable) obj);
                return Unit.f87273a;
            case 7:
                w.l("t", (Throwable) obj);
                return Unit.f87273a;
            case 8:
                u uVar = (u) obj;
                uVar.getClass();
                return CollectionsKt.L(uVar.I);
            case 9:
                ((Integer) obj).intValue();
                return Unit.f87273a;
            case 10:
                ((View) obj).getClass();
                return Unit.f87273a;
            case 11:
                c cVar = (c) obj;
                cVar.getClass();
                return Long.valueOf(-cVar.b);
            case 12:
                c cVar2 = (c) obj;
                cVar2.getClass();
                return Float.valueOf(cVar2.f60209c);
            case 13:
                w0 w0Var = (w0) obj;
                w0Var.getClass();
                w0Var.d(false);
                return Unit.f87273a;
            case 14:
                ((g) obj).f88615c = true;
                return Unit.f87273a;
            case 15:
                FragmentActivity fragmentActivity = (FragmentActivity) obj;
                int i2 = NotificationPermissionFragment.x1;
                fragmentActivity.getClass();
                return Boolean.valueOf(fragmentActivity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS"));
            case 16:
                b0 b0Var = (b0) obj;
                int i3 = OtpFragmentV3.y1;
                b0Var.getClass();
                z.a(b0Var);
                return Unit.f87273a;
            case 17:
                w.e("j", "smsVerificationTimerExpired: Timer expired after 5 secs or not?");
                w.e("j", "handleSmsNotVerified: Not verified SMS");
                return Unit.f87273a;
            case 18:
                w.l("j", (Throwable) obj);
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                w.l("j", (Throwable) obj);
                return Unit.f87273a;
            case 20:
                w.l("LoginSignupServices", (Throwable) obj);
                return Unit.f87273a;
            case 21:
                w.l("n", (Throwable) obj);
                return Unit.f87273a;
            case 22:
                GenerateContentRequest.Builder builder = (GenerateContentRequest.Builder) obj;
                builder.getClass();
                builder.setTemperature(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                builder.setTopK(3);
                builder.setMaxOutputTokens(256);
                return Unit.f87273a;
            case 23:
                MatchResult matchResult = (MatchResult) obj;
                matchResult.getClass();
                return StringsKt.toIntOrNull((String) matchResult.a().get(1));
            case 24:
                MatchResult matchResult2 = (MatchResult) obj;
                matchResult2.getClass();
                return StringsKt.toIntOrNull(matchResult2.getValue());
            case 25:
                w.l("AipPartialCartController", (Throwable) obj);
                return Unit.f87273a;
            case 26:
                in.swiggy.android.tejas.oldapi.models.cart.z zVar = (in.swiggy.android.tejas.oldapi.models.cart.z) obj;
                zVar.getClass();
                return Boolean.valueOf(Intrinsics.e(zVar.getType(), "RX_CLOSING_TIMER"));
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.tejas.oldapi.models.cart.z zVar2 = (in.swiggy.android.tejas.oldapi.models.cart.z) obj;
                zVar2.getClass();
                a0 data = zVar2.getData();
                String str3 = null;
                if (data == null || (endTimestamp = data.getEndTimestamp()) == null) {
                    return null;
                }
                long jLongValue = endTimestamp.longValue();
                if (!data.getShowTimer() || jLongValue <= 0) {
                    return null;
                }
                String text = data.getText();
                if (text != null && !StringsKt.T(text)) {
                    str3 = text;
                }
                return new in.swiggy.android.partialcart.n(str3, jLongValue * 1000);
            case 28:
                g gVar = (g) obj;
                gVar.getClass();
                gVar.f88615c = true;
                return Unit.f87273a;
            default:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return Boolean.valueOf(new Regex("[A-Za-z][A-Za-z0-9_]{0,39}").f((String) entry.getKey()));
        }
    }

    public /* synthetic */ a(int i2) {
        this.f59123a = i2;
    }
}
