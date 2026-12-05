package in.swiggy.android.composer.feature.remindNudge;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.y;
import androidx.compose.ui.semantics.z;
import androidx.core.content.res.m;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.dls.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38823a;

    public /* synthetic */ c(int i2) {
        this.f38823a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f38823a) {
            case 0:
                b0 b0Var = (b0) obj;
                b0Var.getClass();
                y.h(b0Var, "");
                y.j(b0Var, false);
                return Unit.f87273a;
            case 1:
                b0 b0Var2 = (b0) obj;
                b0Var2.getClass();
                y.h(b0Var2, "");
                y.j(b0Var2, false);
                return Unit.f87273a;
            case 2:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 3:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 4:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 5:
                Context context = (Context) obj;
                context.getClass();
                Typeface typefaceA = m.a(context, j.gilroy_regular);
                TextView textView = new TextView(context);
                textView.setTypeface(typefaceA);
                textView.setTextSize(2, 14.0f);
                textView.setLetterSpacing(context.getResources().getDimension(in.swiggy.android.composer.b.subtitleLetterSpacing));
                textView.setLineSpacing(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.2f);
                return textView;
            case 6:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 7:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 8:
                b0 b0Var3 = (b0) obj;
                b0Var3.getClass();
                y.h(b0Var3, "");
                return Unit.f87273a;
            case 9:
                b0 b0Var4 = (b0) obj;
                b0Var4.getClass();
                y.h(b0Var4, "LISTEN TEXT TITLE");
                return Unit.f87273a;
            case 10:
                b0 b0Var5 = (b0) obj;
                b0Var5.getClass();
                y.h(b0Var5, "LISTEN SUGGESTION TEXT");
                return Unit.f87273a;
            case 11:
                b0 b0Var6 = (b0) obj;
                b0Var6.getClass();
                y.h(b0Var6, "LOTTIE LISTEN");
                return Unit.f87273a;
            case 12:
                b0 b0Var7 = (b0) obj;
                b0Var7.getClass();
                y.h(b0Var7, "");
                return Unit.f87273a;
            case 13:
                b0 b0Var8 = (b0) obj;
                b0Var8.getClass();
                y.h(b0Var8, "LISTEN TEXT TITLE");
                return Unit.f87273a;
            case 14:
                b0 b0Var9 = (b0) obj;
                b0Var9.getClass();
                y.h(b0Var9, "LISTEN RUNNING TEXT");
                return Unit.f87273a;
            case 15:
                b0 b0Var10 = (b0) obj;
                b0Var10.getClass();
                y.h(b0Var10, "LOTTIE LISTEN");
                return Unit.f87273a;
            case 16:
                b0 b0Var11 = (b0) obj;
                b0Var11.getClass();
                y.h(b0Var11, "");
                return Unit.f87273a;
            case 17:
                b0 b0Var12 = (b0) obj;
                b0Var12.getClass();
                y.h(b0Var12, "LISTEN RESULT");
                return Unit.f87273a;
            case 18:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 20:
                b0 b0Var13 = (b0) obj;
                b0Var13.getClass();
                y.h(b0Var13, "LISTEN RESULT TITLE");
                return Unit.f87273a;
            case 21:
                b0 b0Var14 = (b0) obj;
                b0Var14.getClass();
                y.h(b0Var14, "LOTTIE TICK");
                return Unit.f87273a;
            case 22:
                b0 b0Var15 = (b0) obj;
                b0Var15.getClass();
                y.h(b0Var15, "Sorry, voice search didn’t get what you are searching for. You can try saying something like pizza, domino's, biryani");
                return Unit.f87273a;
            case 23:
                b0 b0Var16 = (b0) obj;
                b0Var16.getClass();
                y.h(b0Var16, "Voice search is on, please say what you want to search, for example, masala dosa");
                return Unit.f87273a;
            case 24:
                b0 b0Var17 = (b0) obj;
                b0Var17.getClass();
                z.a(b0Var17);
                return Unit.f87273a;
            case 25:
                b0 b0Var18 = (b0) obj;
                b0Var18.getClass();
                z.a(b0Var18);
                return Unit.f87273a;
            case 26:
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Unit.f87273a;
            case 28:
                ComposeHostRoute composeHostRoute = (ComposeHostRoute) obj;
                composeHostRoute.getClass();
                return Boolean.valueOf(composeHostRoute instanceof SearchRoute);
            default:
                ComposeHostRoute composeHostRoute2 = (ComposeHostRoute) obj;
                composeHostRoute2.getClass();
                return Boolean.valueOf(composeHostRoute2 instanceof SearchRoute);
        }
    }
}
