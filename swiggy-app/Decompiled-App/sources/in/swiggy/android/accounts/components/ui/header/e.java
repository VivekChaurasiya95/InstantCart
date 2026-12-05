package in.swiggy.android.accounts.components.ui.header;

import android.content.Context;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.y;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.accounts.fragment.AccountFragment;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.button.TextButton;
import in.swiggy.android.dls.button.TextButtonSize;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.oldapi.models.cart.x0;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29441a;

    public /* synthetic */ e(int i2) {
        this.f29441a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f29441a) {
            case 0:
                String str = (String) obj;
                str.getClass();
                String string = StringsKt.y0(str).toString();
                if (string.length() <= 0) {
                    return string;
                }
                char cCharAt = string.charAt(0);
                if (Character.isLetter(cCharAt)) {
                    cCharAt = Character.toTitleCase(cCharAt);
                }
                return cCharAt + string.substring(1);
            case 1:
                b0 b0Var = (b0) obj;
                b0Var.getClass();
                y.h(b0Var, "Swiggy One dropdown arrow");
                return Unit.f87273a;
            case 2:
                b0 b0Var2 = (b0) obj;
                b0Var2.getClass();
                y.h(b0Var2, "My Account dropdown arrow");
                return Unit.f87273a;
            case 3:
                b0 b0Var3 = (b0) obj;
                b0Var3.getClass();
                y.h(b0Var3, "Swiggy One dropdown arrow");
                return Unit.f87273a;
            case 4:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 5:
                b0 b0Var4 = (b0) obj;
                b0Var4.getClass();
                y.d(b0Var4);
                return Unit.f87273a;
            case 6:
                b0 b0Var5 = (b0) obj;
                b0Var5.getClass();
                y.l(b0Var5, 0);
                return Unit.f87273a;
            case 7:
                Context context = (Context) obj;
                context.getClass();
                TextButton textButton = new TextButton(context, null);
                textButton.setButtonSize(TextButtonSize.Medium);
                textButton.setTextColor(TextColor.SPECIAL_BUTTON_TEXT);
                return textButton;
            case 8:
                b0 b0Var6 = (b0) obj;
                b0Var6.getClass();
                y.h(b0Var6, "BROWSE PAST ORDERS");
                return Unit.f87273a;
            case 9:
                in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.a aVar = (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.a) obj;
                int i2 = AccountFragment.U1;
                aVar.getClass();
                return in.swiggy.android.accounts.utils.e.a(aVar, null);
            case 10:
                kotlinx.serialization.json.g gVar = (kotlinx.serialization.json.g) obj;
                gVar.getClass();
                gVar.f88615c = true;
                return Unit.f87273a;
            case 11:
                String str2 = (String) obj;
                str2.getClass();
                return Boolean.valueOf(com.facebook.appevents.j.O(str2, false));
            case 12:
                String str3 = (String) obj;
                str3.getClass();
                return Boolean.valueOf(com.facebook.appevents.j.O(str3, false));
            case 13:
                String str4 = (String) obj;
                str4.getClass();
                return Boolean.valueOf(com.facebook.appevents.j.O(str4, false));
            case 14:
                String str5 = (String) obj;
                str5.getClass();
                return Boolean.valueOf(com.facebook.appevents.j.O(str5, false));
            case 15:
                w.l("m", (Throwable) obj);
                return Unit.f87273a;
            case 16:
                w.l("m", (Throwable) obj);
                return Unit.f87273a;
            case 17:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 18:
                ((Integer) obj).intValue();
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Integer) obj).intValue();
                return Unit.f87273a;
            case 20:
                ((Integer) obj).intValue();
                return Unit.f87273a;
            case 21:
                ((Integer) obj).intValue();
                return Unit.f87273a;
            case 22:
                ((Integer) obj).intValue();
                return Unit.f87273a;
            case 23:
                ((Integer) obj).intValue();
                return Unit.f87273a;
            case 24:
                ((Integer) obj).intValue();
                return Unit.f87273a;
            case 25:
                ((String) obj).getClass();
                return Unit.f87273a;
            case 26:
                ((Integer) obj).intValue();
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                Object obj2 = ((Result) obj).f87264a;
                if (!(obj2 instanceof Result.Failure)) {
                    com.mixpanel.android.sessionreplay.h hVar = (com.mixpanel.android.sessionreplay.h) obj2;
                    in.swiggy.android.analytics.mixpanel.b.f30076d = 0;
                    if (hVar != null) {
                        in.swiggy.android.analytics.mixpanel.b.h(hVar);
                    }
                }
                if (Result.a(obj2) != null && in.swiggy.android.analytics.mixpanel.b.f30076d < 2) {
                    in.swiggy.android.analytics.mixpanel.b.f30075c = false;
                }
                return Unit.f87273a;
            case 28:
                return String.valueOf(((x0) obj).getName());
            default:
                String str6 = (String) obj;
                str6.getClass();
                return str6;
        }
    }
}
